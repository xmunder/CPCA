package data

import (
	"encoding/binary"
	"fmt"
	"math/rand"
	"os"
	"time"
)

func GenerateRandomInt32File(path string, count int) error {
	file, err := os.Create(path)
	if err != nil {
		return fmt.Errorf("crear archivo: %w", err)
	}
	defer file.Close()

	rng := rand.New(rand.NewSource(time.Now().UnixNano()))
	buffer := make([]int32, count)

	for i := range buffer {
		buffer[i] = int32(rng.Uint32())
	}

	if err := binary.Write(file, binary.LittleEndian, buffer); err != nil {
		return fmt.Errorf("escribir enteros int32: %w", err)
	}

	return nil
}

func ReadInt32File(path string) ([]int32, error) {
	file, err := os.Open(path)
	if err != nil {
		return nil, fmt.Errorf("abrir archivo: %w", err)
	}
	defer file.Close()

	info, err := file.Stat()
	if err != nil {
		return nil, fmt.Errorf("obtener metadata del archivo: %w", err)
	}

	if info.Size()%4 != 0 {
		return nil, fmt.Errorf("el archivo no contiene int32 válidos: tamaño=%d", info.Size())
	}

	count := int(info.Size() / 4)
	values := make([]int32, count)

	if err := binary.Read(file, binary.LittleEndian, values); err != nil {
		return nil, fmt.Errorf("leer enteros int32: %w", err)
	}

	return values, nil
}
