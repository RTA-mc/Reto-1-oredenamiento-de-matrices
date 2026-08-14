package util;

import java.util.Random;

public class GeneradorDatos {
    private static final Random random = new Random();
    
    public static int[][] generarMatrizAleatoria(int filas, int columnas) {
        System.out.println("  Generando " + (filas * columnas) + " números aleatorios...");
        int[][] matriz = new int[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = random.nextInt(1000000);
            }
        }
        return matriz;
    }
    
    public static int[][] generarMatrizAscendente(int filas, int columnas) {
        System.out.println("  Generando " + (filas * columnas) + " números ascendentes...");
        int[][] matriz = new int[filas][columnas];
        int contador = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = contador++;
            }
        }
        return matriz;
    }
    
    public static int[][] generarMatrizDescendente(int filas, int columnas) {
        System.out.println("  Generando " + (filas * columnas) + " números descendentes...");
        int[][] matriz = new int[filas][columnas];
        int contador = (filas * columnas) - 1;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = contador--;
            }
        }
        return matriz;
    }
    
    public static int[][] copiarMatriz(int[][] original) {
        int filas = original.length;
        int columnas = original[0].length;
        int[][] copia = new int[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                copia[i][j] = original[i][j];
            }
        }
        return copia;
    }
}