package lab;

import java.nio.file.Files;
import java.nio.file.Path;

public class RunBenchmarkMain {
    public static void main(String[] args) throws Exception {
        String inputPath = Config.DEFAULT_DATA_FILE;
        String detailedCsv = Config.DEFAULT_DETAILED_CSV;
        String summaryCsv = Config.DEFAULT_SUMMARY_CSV;
        int maxExponent = Config.DEFAULT_MAX_WORKERS_EXPONENT;
        int runsPerWorker = Config.DEFAULT_RUNS_PER_WORKER;
        int warmupRuns = 5;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--input" -> inputPath = args[++i];
                case "--detailed" -> detailedCsv = args[++i];
                case "--summary" -> summaryCsv = args[++i];
                case "--max-exponent" -> maxExponent = Integer.parseInt(args[++i]);
                case "--runs" -> runsPerWorker = Integer.parseInt(args[++i]);
                case "--warmup" -> warmupRuns = Integer.parseInt(args[++i]);
                default -> throw new IllegalArgumentException("Argumento desconocido: " + args[i]);
            }
        }

        if (maxExponent < 1) {
            throw new IllegalArgumentException("max-exponent debe ser mayor o igual a 1");
        }

        if (runsPerWorker < 1) {
            throw new IllegalArgumentException("runs debe ser mayor o igual a 1");
        }

        int[] values = DataGenerator.readInt32File(inputPath);
        int[] workers = MinimumBenchmark.generateWorkerCounts(maxExponent);
        MinimumBenchmark.BenchmarkResult result = MinimumBenchmark.runBenchmark(values, workers, runsPerWorker, warmupRuns);

        createParentDirectories(detailedCsv, summaryCsv);
        MinimumBenchmark.writeDetailedRunsCsv(detailedCsv, result.detailedRuns);
        MinimumBenchmark.writeSummaryCsv(summaryCsv, result.summaries);

        MinimumBenchmark.printSummary(result.summaries, values.length);
        System.out.printf("Resultados detallados guardados en %s%n", detailedCsv);
        System.out.printf("Resultados resumidos guardados en %s%n", summaryCsv);
    }

    private static void createParentDirectories(String... paths) throws Exception {
        for (String pathString : paths) {
            Path path = Path.of(pathString);
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
        }
    }
}
