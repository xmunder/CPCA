package main

import (
	"flag"
	"fmt"
	"os"
	"path/filepath"

	"lab_n5b/internal/benchmark"
	"lab_n5b/internal/config"
	"lab_n5b/internal/data"
)

func main() {
	inputPath := flag.String("input", config.DefaultDataFileName, "ruta del archivo binario de entrada")
	detailedCSV := flag.String("detailed", config.DefaultDetailedCSVName, "ruta del csv detallado")
	summaryCSV := flag.String("summary", config.DefaultSummaryCSVName, "ruta del csv resumen")
	maxExponent := flag.Int("max-exponent", config.DefaultMaxWorkersExponent, "máximo exponente para la cantidad de goroutines (2^n)")
	runsPerWorker := flag.Int("runs", config.DefaultRunsPerWorkerCount, "cantidad de corridas por cantidad de goroutines")
	warmupRuns := flag.Int("warmup", 5, "cantidad de corridas de calentamiento")
	flag.Parse()

	if *maxExponent < 1 {
		fmt.Fprintln(os.Stderr, "max-exponent debe ser mayor o igual a 1")
		os.Exit(1)
	}

	if *runsPerWorker < 1 {
		fmt.Fprintln(os.Stderr, "runs debe ser mayor o igual a 1")
		os.Exit(1)
	}

	values, err := data.ReadInt32File(*inputPath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "error al leer archivo de entrada: %v\n", err)
		os.Exit(1)
	}

	workers := benchmark.GenerateWorkerCounts(*maxExponent)
	detailedRuns, summaries, err := benchmark.RunMinimumBenchmark(values, workers, *runsPerWorker, *warmupRuns)
	if err != nil {
		fmt.Fprintf(os.Stderr, "error al ejecutar benchmark: %v\n", err)
		os.Exit(1)
	}

	for _, path := range []string{*detailedCSV, *summaryCSV} {
		if err := os.MkdirAll(filepath.Dir(path), 0o755); err != nil {
			fmt.Fprintf(os.Stderr, "error al crear directorio de salida: %v\n", err)
			os.Exit(1)
		}
	}

	if err := benchmark.WriteDetailedRunsCSV(*detailedCSV, detailedRuns); err != nil {
		fmt.Fprintf(os.Stderr, "error al escribir csv detallado: %v\n", err)
		os.Exit(1)
	}

	if err := benchmark.WriteSummaryCSV(*summaryCSV, summaries); err != nil {
		fmt.Fprintf(os.Stderr, "error al escribir csv resumen: %v\n", err)
		os.Exit(1)
	}

	benchmark.PrintSummary(summaries, len(values))
	fmt.Printf("Resultados detallados guardados en %s\n", *detailedCSV)
	fmt.Printf("Resultados resumidos guardados en %s\n", *summaryCSV)
}
