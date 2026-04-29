package lab;

import java.nio.file.Files;
import java.nio.file.Path;

public class GenerateDataMain {
    public static void main(String[] args) throws Exception {
        String outputPath = Config.DEFAULT_DATA_FILE;
        int totalNumbers = Config.DEFAULT_TOTAL_NUMBERS;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--output" -> outputPath = args[++i];
                case "--count" -> totalNumbers = Integer.parseInt(args[++i]);
                default -> throw new IllegalArgumentException("Argumento desconocido: " + args[i]);
            }
        }

        if (totalNumbers <= 0) {
            throw new IllegalArgumentException("count debe ser mayor que 0");
        }

        Path output = Path.of(outputPath);
        Path parent = output.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        DataGenerator.generateRandomInt32File(outputPath, totalNumbers);
        System.out.printf("Archivo generado: %s (%d enteros int32)%n", outputPath, totalNumbers);
    }
}
