package lab;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

/**
 * Programa concurrente que:
 * 1) genera un archivo binario con enteros de 32 bits,
 * 2) lee ese archivo,
 * 3) calcula el mínimo usando Threads y memoria compartida.
 *
 * No modifica las clases originales; solamente reutiliza la lógica esencial
 * en una versión aislada y más didáctica.
 */
public class Minimo {

    public static void main(String[] args) throws Exception {
        String rutaArchivo = "datos.bin";
        int cantidadNumeros = 1 << 14;
        int cantidadHilos = 4;

        generarArchivoEnteros32(rutaArchivo, cantidadNumeros);
        int[] numeros = leerArchivoEnteros32(rutaArchivo);
        int minimo = calcularMinimoConcurrente(numeros, cantidadHilos);

        System.out.println("Archivo generado: " + rutaArchivo);
        System.out.println("Cantidad de enteros leídos: " + numeros.length);
        System.out.println("Mínimo global encontrado: " + minimo);
    }

    /**
     * Genera un archivo binario con enteros aleatorios de 32 bits.
     */
    public static void generarArchivoEnteros32(String rutaArchivo, int cantidadNumeros) throws IOException {
        if (cantidadNumeros <= 0) {
            throw new IllegalArgumentException("La cantidad de números debe ser mayor que 0");
        }

        Path ruta = Path.of(rutaArchivo);
        Path carpetaPadre = ruta.getParent();
        if (carpetaPadre != null) {
            Files.createDirectories(carpetaPadre);
        }

        Random generadorAleatorio = new Random();
        byte[] buffer = new byte[cantidadNumeros * 4];

        for (int indice = 0; indice < cantidadNumeros; indice++) {
            int valor = generadorAleatorio.nextInt();

            // Se guarda cada int en 4 bytes (32 bits) en formato little-endian.
            buffer[indice * 4] = (byte) (valor & 0xFF);
            buffer[indice * 4 + 1] = (byte) ((valor >> 8) & 0xFF);
            buffer[indice * 4 + 2] = (byte) ((valor >> 16) & 0xFF);
            buffer[indice * 4 + 3] = (byte) ((valor >> 24) & 0xFF);
        }

        Files.write(ruta, buffer);
    }

    /**
     * Lee un archivo binario de enteros de 32 bits y lo convierte en un arreglo de int.
     */
    public static int[] leerArchivoEnteros32(String rutaArchivo) throws IOException {
        byte[] bytes = Files.readAllBytes(Path.of(rutaArchivo));

        if (bytes.length % 4 != 0) {
            throw new IOException("El tamaño del archivo no es múltiplo de 4 bytes");
        }

        int cantidadNumeros = bytes.length / 4;
        int[] numeros = new int[cantidadNumeros];

        for (int indice = 0; indice < cantidadNumeros; indice++) {
            numeros[indice] = Byte.toUnsignedInt(bytes[indice * 4])
                    | (Byte.toUnsignedInt(bytes[indice * 4 + 1]) << 8)
                    | (Byte.toUnsignedInt(bytes[indice * 4 + 2]) << 16)
                    | (Byte.toUnsignedInt(bytes[indice * 4 + 3]) << 24);
        }

        return numeros;
    }

    /**
     * Calcula el mínimo global usando Threads y memoria compartida.
     *
     * La memoria compartida es el arreglo {@code minimosParciales}, donde cada
     * hilo escribe el mínimo de su bloque. Luego el hilo principal combina esos resultados.
     */
    public static int calcularMinimoConcurrente(int[] numeros, int cantidadHilos) throws InterruptedException {
        if (numeros.length == 0) {
            throw new IllegalArgumentException("El arreglo de números no puede estar vacío");
        }

        if (cantidadHilos <= 0) {
            cantidadHilos = 1;
        }

        if (cantidadHilos > numeros.length) {
            cantidadHilos = numeros.length;
        }

        int tamanioBloque = (numeros.length + cantidadHilos - 1) / cantidadHilos;
        int[] minimosParciales = new int[cantidadHilos];
        Thread[] hilos = new Thread[cantidadHilos];

        for (int indiceHilo = 0; indiceHilo < cantidadHilos; indiceHilo++) {
            final int inicio = indiceHilo * tamanioBloque;
            final int fin = Math.min(inicio + tamanioBloque, numeros.length);
            final int posicionResultado = indiceHilo;

            hilos[indiceHilo] = new Thread(() -> {
                int minimoLocal = numeros[inicio];

                for (int indice = inicio + 1; indice < fin; indice++) {
                    if (numeros[indice] < minimoLocal) {
                        minimoLocal = numeros[indice];
                    }
                }

                // Cada hilo publica su resultado en memoria compartida.
                minimosParciales[posicionResultado] = minimoLocal;
            });

            hilos[indiceHilo].start();
        }

        // El hilo principal espera a que todos terminen antes de leer la memoria compartida.
        for (Thread hilo : hilos) {
            hilo.join();
        }

        int minimoGlobal = minimosParciales[0];
        for (int indice = 1; indice < minimosParciales.length; indice++) {
            if (minimosParciales[indice] < minimoGlobal) {
                minimoGlobal = minimosParciales[indice];
            }
        }

        return minimoGlobal;
    }
}
