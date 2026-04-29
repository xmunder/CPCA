package lab;

import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        String dataFile = Config.DEFAULT_DATA_FILE;
        String detailedCsv = Config.DEFAULT_DETAILED_CSV;
        String summaryCsv = Config.DEFAULT_SUMMARY_CSV;
        int maxExponent = Config.DEFAULT_MAX_WORKERS_EXPONENT;
        int runsPerWorker = Config.DEFAULT_RUNS_PER_WORKER;

        Path dataPath = Path.of(dataFile);
        if (Files.notExists(dataPath)) {
            System.out.println("Generando archivo con 2^14 numeros...");
            DataGenerator.generateRandomInt32File(dataFile, Config.DEFAULT_TOTAL_NUMBERS);
        }

        System.out.println("Leyendo archivo...");
        int[] values = DataGenerator.readInt32File(dataFile);
        System.out.println("Cantidad de numeros: " + values.length);

        int[] workers = MinimumBenchmark.generateWorkerCounts(maxExponent);

        System.out.println("Ejecutando benchmark...");
        int warmupRuns = 5;
        MinimumBenchmark.BenchmarkResult result = MinimumBenchmark.runBenchmark(values, workers, runsPerWorker, warmupRuns);

        MinimumBenchmark.printSummary(result.summaries, values.length);

        System.out.println("Escribiendo CSVs...");

        MinimumBenchmark.writeDetailedRunsCsv(detailedCsv, result.detailedRuns);
        MinimumBenchmark.writeSummaryCsv(summaryCsv, result.summaries);

        System.out.println("Resultados detallados en: " + detailedCsv);
        System.out.println("Resultados resumen en: " + summaryCsv);
    }
}
