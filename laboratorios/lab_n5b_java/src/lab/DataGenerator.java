package lab;

import java.io.IOException;
import java.nio.file.*;
import java.util.Random;

public class DataGenerator {
    public static void generateRandomInt32File(String path, int count) throws IOException {
        Random rng = new Random();
        byte[] buffer = new byte[count * 4];
        
        for (int i = 0; i < count; i++) {
            int value = rng.nextInt();
            buffer[i * 4] = (byte) (value & 0xFF);
            buffer[i * 4 + 1] = (byte) ((value >> 8) & 0xFF);
            buffer[i * 4 + 2] = (byte) ((value >> 16) & 0xFF);
            buffer[i * 4 + 3] = (byte) ((value >> 24) & 0xFF);
        }
        
        Files.write(Paths.get(path), buffer);
    }
    
    public static int[] readInt32File(String path) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        
        if (bytes.length % 4 != 0) {
            throw new IOException("File size not divisible by 4");
        }
        
        int count = bytes.length / 4;
        int[] values = new int[count];
        
        for (int i = 0; i < count; i++) {
            values[i] = Byte.toUnsignedInt(bytes[i * 4]) |
                       (Byte.toUnsignedInt(bytes[i * 4 + 1]) << 8) |
                       (Byte.toUnsignedInt(bytes[i * 4 + 2]) << 16) |
                       (Byte.toUnsignedInt(bytes[i * 4 + 3]) << 24);
        }
        
        return values;
    }
}
