package main

import (
	"flag"
	"fmt"
	"os"
	"path/filepath"

	"lab_n5b/internal/config"
	"lab_n5b/internal/data"
)

func main() {
	outputPath := flag.String("output", config.DefaultDataFileName, "ruta del archivo binario a generar")
	totalNumbers := flag.Int("count", config.DefaultTotalNumbers, "cantidad de enteros int32 aleatorios")
	flag.Parse()

	if *totalNumbers <= 0 {
		fmt.Fprintln(os.Stderr, "count debe ser mayor que 0")
		os.Exit(1)
	}

	if err := os.MkdirAll(filepath.Dir(*outputPath), 0o755); err != nil {
		fmt.Fprintf(os.Stderr, "error al crear directorio destino: %v\n", err)
		os.Exit(1)
	}

	if err := data.GenerateRandomInt32File(*outputPath, *totalNumbers); err != nil {
		fmt.Fprintf(os.Stderr, "error al generar archivo: %v\n", err)
		os.Exit(1)
	}

	fmt.Printf("Archivo generado: %s (%d enteros int32)\n", *outputPath, *totalNumbers)
}
