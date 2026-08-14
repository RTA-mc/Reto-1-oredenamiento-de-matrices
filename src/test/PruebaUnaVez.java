package test;

import model.Insercion;
import model.Seleccion;
import util.GeneradorDatos;

public class PruebaUnaVez {
    
    public static void main(String[] args) {
        System.out.println("=== PRUEBA CON DIFERENTES TAMAÑOS ===");
        System.out.println("======================================\n");
        
        // Probar con diferentes tamaños
        int[][] tamanos = {
            {100, 100},      // 10,000 elementos
            {200, 200},      // 40,000 elementos
            {500, 200},      // 100,000 elementos
            {1000, 400},     // 400,000 elementos (ya probaste)
            {1000, 800}      // 800,000 elementos (si te animas)
        };
        
        for (int[] size : tamanos) {
            int filas = size[0];
            int columnas = size[1];
            int total = filas * columnas;
            
            System.out.println("--- " + total + " elementos (" + filas + "x" + columnas + ") ---");
            
            // Prueba Inserción
            System.out.println("  Inserción:");
            int[][] matrizIns = GeneradorDatos.generarMatrizAleatoria(filas, columnas);
            Insercion insercion = new Insercion();
            long inicio = System.nanoTime();
            insercion.ordenarMatriz(matrizIns);
            long fin = System.nanoTime();
            double tiempoSeg = (fin - inicio) / 1_000_000_000.0;
            System.out.println("    Tiempo: " + String.format("%.4f", tiempoSeg) + " segundos");
            System.out.println("    Ordenado: " + (estaOrdenada(matrizIns) ? "SI" : "NO"));
            
            // Prueba Selección
            System.out.println("  Selección:");
            int[][] matrizSel = GeneradorDatos.generarMatrizAleatoria(filas, columnas);
            Seleccion seleccion = new Seleccion();
            inicio = System.nanoTime();
            seleccion.ordenarMatriz(matrizSel);
            fin = System.nanoTime();
            tiempoSeg = (fin - inicio) / 1_000_000_000.0;
            System.out.println("    Tiempo: " + String.format("%.4f", tiempoSeg) + " segundos");
            System.out.println("    Ordenado: " + (estaOrdenada(matrizSel) ? "SI" : "NO"));
            System.out.println();
        }
    }
    
    private static boolean estaOrdenada(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length - 1; j++) {
                if (matriz[i][j] > matriz[i][j + 1]) {
                    return false;
                }
            }
        }
        return true;
    }
}