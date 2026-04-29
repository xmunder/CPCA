package main

import (
	"encoding/binary"
	"flag"
	"fmt"
	"math/rand"
	"os"
	"path/filepath"
	"runtime"
	"sync"
	"time"
	"math"
)

func main() {
	rutaArchivo := flag.String("input", "datos.bin", "ruta del archivo binario de entrada")
	cantidadNumeros := flag.Int("count", int(math.Pow(2, 24)), "cantidad de enteros int32 a generar en el archivo")
	cantidadTrabajadores := flag.Int("workers", runtime.NumCPU(), "cantidad de gorutinas a utilizar")
	flag.Parse()

	if err := generarArchivoInt32(*rutaArchivo, *cantidadNumeros); err != nil {
		fmt.Fprintf(os.Stderr, "error al generar el archivo: %v\n", err)
		os.Exit(1)
	}

	valores, err := leerArchivoInt32(*rutaArchivo)
	if err != nil {
		fmt.Fprintf(os.Stderr, "error al leer el archivo: %v\n", err)
		os.Exit(1)
	}

	minimo, err := calcularMinimoConcurrente(valores, *cantidadTrabajadores)
	if err != nil {
		fmt.Fprintf(os.Stderr, "error al calcular el mínimo: %v\n", err)
		os.Exit(1)
	}

	fmt.Printf("Mínimo del archivo: %d\n", minimo)
}

// generarArchivoInt32 crea un archivo binario con enteros aleatorios de 32 bits.
func generarArchivoInt32(ruta string, cantidadNumeros int) error {
	if cantidadNumeros <= 0 {
		return fmt.Errorf("la cantidad de números debe ser mayor que 0")
	}

	if err := os.MkdirAll(filepath.Dir(ruta), 0o755); err != nil {
		return fmt.Errorf("crear directorio del archivo: %w", err)
	}

	archivo, err := os.Create(ruta)
	if err != nil {
		return fmt.Errorf("crear archivo: %w", err)
	}
	defer archivo.Close()

	generador := rand.New(rand.NewSource(time.Now().UnixNano()))
	valores := make([]int32, cantidadNumeros)

	for i := range valores {
		valores[i] = int32(generador.Uint32())
	}

	if err := binary.Write(archivo, binary.LittleEndian, valores); err != nil {
		return fmt.Errorf("escribir enteros int32: %w", err)
	}

	return nil
}

// leerArchivoInt32 recupera todos los enteros del archivo binario.
func leerArchivoInt32(ruta string) ([]int32, error) {
	archivo, err := os.Open(ruta)
	if err != nil {
		return nil, fmt.Errorf("abrir archivo: %w", err)
	}
	defer archivo.Close()

	info, err := archivo.Stat()
	if err != nil {
		return nil, fmt.Errorf("obtener metadata del archivo: %w", err)
	}

	if info.Size()%4 != 0 {
		return nil, fmt.Errorf("el archivo no contiene int32 válidos: tamaño=%d", info.Size())
	}

	valores := make([]int32, int(info.Size()/4))
	if err := binary.Read(archivo, binary.LittleEndian, valores); err != nil {
		return nil, fmt.Errorf("leer enteros int32: %w", err)
	}

	return valores, nil
}

// calcularMinimoConcurrente divide el arreglo en bloques.
// Cada gorutina calcula un mínimo local y lo envía por un canal.
func calcularMinimoConcurrente(valores []int32, cantidadTrabajadores int) (int32, error) {
	if len(valores) == 0 {
		return 0, fmt.Errorf("el archivo no contiene valores")
	}

	if cantidadTrabajadores <= 0 {
		cantidadTrabajadores = 1
	}

	if cantidadTrabajadores > len(valores) {
		cantidadTrabajadores = len(valores)
	}

	tamanoBloque := (len(valores) + cantidadTrabajadores - 1) / cantidadTrabajadores
	canalMinimos := make(chan int32, cantidadTrabajadores)
	var grupo sync.WaitGroup

	for trabajador := 0; trabajador < cantidadTrabajadores; trabajador++ {
		inicio := trabajador * tamanoBloque
		if inicio >= len(valores) {
			break
		}

		fin := inicio + tamanoBloque
		if fin > len(valores) {
			fin = len(valores)
		}

		grupo.Add(1)
		go func(segmento []int32) {
			defer grupo.Done()

			minimoLocal := segmento[0]
			for _, valor := range segmento[1:] {
				if valor < minimoLocal {
					minimoLocal = valor
				}
			}

			// Paso de mensajes: cada gorutina envía su resultado parcial.
			canalMinimos <- minimoLocal
		}(valores[inicio:fin])
	}

	go func() {
		grupo.Wait()
		close(canalMinimos)
	}()

	minimoGlobal := <-canalMinimos
	for minimoParcial := range canalMinimos {
		if minimoParcial < minimoGlobal {
			minimoGlobal = minimoParcial
		}
	}

	return minimoGlobal, nil
}
