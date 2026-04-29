package benchmark

import (
	"encoding/csv"
	"fmt"
	"os"
	"strconv"
	"sync"
	"time"
)

type Run struct {
	Workers     int
	Run         int
	Nanoseconds int64
	ControlMin  int32
}

type Summary struct {
	Workers      int
	AverageNs    int64
	MinNs        int64
	MaxNs        int64
	ControlMin   int32
	NumberOfRuns int
}

func GenerateWorkerCounts(maxExponent int) []int {
	counts := make([]int, 0, maxExponent+1)
	counts = append(counts, 1)
	for exponent := 1; exponent <= maxExponent; exponent++ {
		counts = append(counts, 1<<exponent)
	}
	return counts
}

func MinParallel(values []int32, workers int) int32 {
	if workers <= 0 {
		workers = 1
	}

	if len(values) == 0 {
		return 0
	}

	if workers > len(values) {
		workers = len(values)
	}

	chunkSize := (len(values) + workers - 1) / workers
	partialMins := make(chan int32, workers)
	var wg sync.WaitGroup

	for worker := 0; worker < workers; worker++ {
		start := worker * chunkSize
		if start >= len(values) {
			break
		}

		end := start + chunkSize
		if end > len(values) {
			end = len(values)
		}

		wg.Add(1)
		go func(chunk []int32) {
			defer wg.Done()

			localMin := chunk[0]
			for _, value := range chunk[1:] {
				if value < localMin {
					localMin = value
				}
			}

			partialMins <- localMin
		}(values[start:end])
	}

	go func() {
		wg.Wait()
		close(partialMins)
	}()

	globalMin := values[0]
	for partialMin := range partialMins {
		if partialMin < globalMin {
			globalMin = partialMin
		}
	}

	return globalMin
}

func RunMinimumBenchmark(values []int32, workers []int, runsPerWorker int, warmupRuns int) ([]Run, []Summary, error) {
	detailedRuns := make([]Run, 0, len(workers)*runsPerWorker)
	summaries := make([]Summary, 0, len(workers))

	for _, workerCount := range workers {
		// Warm-up
		for w := 0; w < warmupRuns; w++ {
			MinParallel(values, workerCount)
		}

		var totalElapsed int64
		var minElapsed int64
		var maxElapsed int64
		var controlMin int32

		for runIndex := 1; runIndex <= runsPerWorker; runIndex++ {
			start := time.Now()
			minimum := MinParallel(values, workerCount)
			elapsed := time.Since(start).Nanoseconds()

			if runIndex == 1 {
				minElapsed = elapsed
				maxElapsed = elapsed
				controlMin = minimum
			} else if minimum != controlMin {
				return nil, nil, fmt.Errorf("el mínimo de control cambió para %d goroutines: esperado=%d obtenido=%d", workerCount, controlMin, minimum)
			}

			if elapsed < minElapsed {
				minElapsed = elapsed
			}

			if elapsed > maxElapsed {
				maxElapsed = elapsed
			}

			totalElapsed += elapsed
			detailedRuns = append(detailedRuns, Run{
				Workers:     workerCount,
				Run:         runIndex,
				Nanoseconds: elapsed,
				ControlMin:  minimum,
			})
		}

		summaries = append(summaries, Summary{
			Workers:      workerCount,
			AverageNs:    totalElapsed / int64(runsPerWorker),
			MinNs:        minElapsed,
			MaxNs:        maxElapsed,
			ControlMin:   controlMin,
			NumberOfRuns: runsPerWorker,
		})
	}

	return detailedRuns, summaries, nil
}

func PrintSummary(summaries []Summary, totalNumbers int) {
	fmt.Printf("Archivo procesado con %d enteros int32\n", totalNumbers)
	fmt.Println("Gorutinas | Promedio (ns) | Min (ns) | Max (ns) | Control min")
	fmt.Println("--------------------------------------------------------------")

	for _, summary := range summaries {
		fmt.Printf("%9d | %13d | %8d | %8d | %d\n",
			summary.Workers,
			summary.AverageNs,
			summary.MinNs,
			summary.MaxNs,
			summary.ControlMin,
		)
	}
}

func WriteDetailedRunsCSV(path string, runs []Run) error {
	file, err := os.Create(path)
	if err != nil {
		return fmt.Errorf("crear csv detallado: %w", err)
	}
	defer file.Close()

	writer := csv.NewWriter(file)
	defer writer.Flush()

	if err := writer.Write([]string{"workers", "run", "nanoseconds", "control_min"}); err != nil {
		return fmt.Errorf("escribir encabezado csv detallado: %w", err)
	}

	for _, run := range runs {
		record := []string{
			strconv.Itoa(run.Workers),
			strconv.Itoa(run.Run),
			strconv.FormatInt(run.Nanoseconds, 10),
			strconv.FormatInt(int64(run.ControlMin), 10),
		}

		if err := writer.Write(record); err != nil {
			return fmt.Errorf("escribir fila csv detallado: %w", err)
		}
	}

	if err := writer.Error(); err != nil {
		return fmt.Errorf("cerrar csv detallado: %w", err)
	}

	return nil
}

func WriteSummaryCSV(path string, summaries []Summary) error {
	file, err := os.Create(path)
	if err != nil {
		return fmt.Errorf("crear csv resumen: %w", err)
	}
	defer file.Close()

	writer := csv.NewWriter(file)
	defer writer.Flush()

	if err := writer.Write([]string{"workers", "runs", "average_ns", "min_ns", "max_ns", "control_min"}); err != nil {
		return fmt.Errorf("escribir encabezado csv resumen: %w", err)
	}

	for _, summary := range summaries {
		record := []string{
			strconv.Itoa(summary.Workers),
			strconv.Itoa(summary.NumberOfRuns),
			strconv.FormatInt(summary.AverageNs, 10),
			strconv.FormatInt(summary.MinNs, 10),
			strconv.FormatInt(summary.MaxNs, 10),
			strconv.FormatInt(int64(summary.ControlMin), 10),
		}

		if err := writer.Write(record); err != nil {
			return fmt.Errorf("escribir fila csv resumen: %w", err)
		}
	}

	if err := writer.Error(); err != nil {
		return fmt.Errorf("cerrar csv resumen: %w", err)
	}

	return nil
}
