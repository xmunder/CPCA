package lab;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class MinimumBenchmark {

    public static int minParallel(int[] values, int workers) throws InterruptedException {
        if (values.length == 0) {
            return 0;
        }
        
        if (workers <= 0) {
            workers = 1;
        }
        
        if (workers > values.length) {
            workers = values.length;
        }
        
        int chunkSize = (values.length + workers - 1) / workers;
        
        int[] partialMins = new int[workers];
        Thread[] threads = new Thread[workers];
        
        for (int i = 0; i < workers; i++) {
            final int start = i * chunkSize;
            if (start >= values.length) {
                break;
            }
            
            final int end = Math.min(start + chunkSize, values.length);
            final int workerIndex = i;
            
            threads[i] = new Thread(() -> {
                int localMin = values[start];
                for (int j = start + 1; j < end; j++) {
                    if (values[j] < localMin) {
                        localMin = values[j];
                    }
                }
                partialMins[workerIndex] = localMin;
            });
            threads[i].start();
        }
        
        for (int i = 0; i < workers; i++) {
            if (threads[i] != null) {
                threads[i].join();
            }
        }
        
        int globalMin = values[0];
        for (int i = 0; i < workers; i++) {
            if (partialMins[i] < globalMin) {
                globalMin = partialMins[i];
            }
        }
        
        return globalMin;
    }
    
    public static class Run {
        public int workers;
        public int run;
        public long nanoseconds;
        public int controlMin;

        public Run(int workers, int run, long nanoseconds, int controlMin) {
            this.workers = workers;
            this.run = run;
            this.nanoseconds = nanoseconds;
            this.controlMin = controlMin;
        }
    }

    public static class Summary {
        public int workers;
        public long averageNs;
        public long minNs;
        public long maxNs;
        public int controlMin;
        public int numberOfRuns;

        public Summary(int workers, long averageNs, long minNs, long maxNs, int controlMin, int numberOfRuns) {
            this.workers = workers;
            this.averageNs = averageNs;
            this.minNs = minNs;
            this.maxNs = maxNs;
            this.controlMin = controlMin;
            this.numberOfRuns = numberOfRuns;
        }
    }

    public static class BenchmarkResult {
        public final List<Run> detailedRuns;
        public final List<Summary> summaries;

        public BenchmarkResult(List<Run> detailedRuns, List<Summary> summaries) {
            this.detailedRuns = detailedRuns;
            this.summaries = summaries;
        }
    }

    public static int[] generateWorkerCounts(int maxExponent) {
        int[] counts = new int[maxExponent + 1];
        counts[0] = 1;

        for (int exponent = 1; exponent <= maxExponent; exponent++) {
            counts[exponent] = 1 << exponent;
        }

        return counts;
    }

    public static BenchmarkResult runBenchmark(int[] values, int[] workers, int runsPerWorker, int warmupRuns)
            throws InterruptedException {
        List<Run> detailedRuns = new ArrayList<>();
        List<Summary> summaries = new ArrayList<>();

        for (int workerCount : workers) {
            // Warm-up
            for (int w = 0; w < warmupRuns; w++) {
                minParallel(values, workerCount);
            }

            long totalElapsed = 0;
            long minElapsed = Long.MAX_VALUE;
            long maxElapsed = Long.MIN_VALUE;
            int controlMin = 0;

            for (int runIndex = 1; runIndex <= runsPerWorker; runIndex++) {
                long startTime = System.nanoTime();
                int minimum = minParallel(values, workerCount);
                long elapsed = System.nanoTime() - startTime;

                if (runIndex == 1) {
                    minElapsed = elapsed;
                    maxElapsed = elapsed;
                    controlMin = minimum;
                } else if (minimum != controlMin) {
                    throw new IllegalStateException("Control min changed for " + workerCount +
                        " threads: expected=" + controlMin + " got=" + minimum);
                }

                if (elapsed < minElapsed) {
                    minElapsed = elapsed;
                }
                if (elapsed > maxElapsed) {
                    maxElapsed = elapsed;
                }

                totalElapsed += elapsed;
                detailedRuns.add(new Run(workerCount, runIndex, elapsed, minimum));
            }

            summaries.add(new Summary(workerCount, totalElapsed / runsPerWorker,
                minElapsed, maxElapsed, controlMin, runsPerWorker));
        }

        return new BenchmarkResult(detailedRuns, summaries);
    }

    public static void printSummary(List<Summary> summaries, int totalNumbers) {
        System.out.println("Archivo procesado con " + totalNumbers + " enteros int32");
        System.out.println("Threads  | Promedio (ns) | Min (ns)  | Max (ns)  | Control min");
        System.out.println("----------------------------------------------------------------");

        for (Summary summary : summaries) {
            System.out.printf("%8d | %13d | %9d | %9d | %d%n",
                summary.workers,
                summary.averageNs,
                summary.minNs,
                summary.maxNs,
                summary.controlMin);
        }
    }

    public static void writeDetailedRunsCsv(String path, List<Run> runs) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(path))) {
            writer.println("workers,run,nanoseconds,control_min");
            for (Run run : runs) {
                writer.printf("%d,%d,%d,%d%n", run.workers, run.run, run.nanoseconds, run.controlMin);
            }
        }
    }

    public static void writeSummaryCsv(String path, List<Summary> summaries) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(path))) {
            writer.println("workers,runs,average_ns,min_ns,max_ns,control_min");
            for (Summary summary : summaries) {
                writer.printf(
                    "%d,%d,%d,%d,%d,%d%n",
                    summary.workers,
                    summary.numberOfRuns,
                    summary.averageNs,
                    summary.minNs,
                    summary.maxNs,
                    summary.controlMin
                );
            }
        }
    }
}
