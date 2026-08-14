

import model.Insercion;
import model.Seleccion;
import util.GeneradorDatos;
import util.MedidorTiempo;
import util.MedidorTiempo.ResultadoMedicion;

public class PruebaMatrices {
    
    public static void main(String[] args) {
        System.out.println("SISTEMA DE ORDENAMIENTO DE MATRICES");
        System.out.println("====================================\n");
        
        int filas = 1000;
        int columnas = 800;
        
        System.out.println("Matriz de " + filas + "x" + columnas + 
                          " = " + (filas * columnas) + " elementos\n");
        
        Insercion insercion = new Insercion();
        Seleccion seleccion = new Seleccion();
        
        // ===== PRUEBA 1: MATRIZ ALEATORIA =====
        System.out.println("PRUEBA 1: Matriz Aleatoria");
        System.out.println("===========================");
        
        int[][] matrizAleatoria = GeneradorDatos.generarMatrizAleatoria(filas, columnas);
        
        System.out.println("Ordenando con Insercion...");
        ResultadoMedicion r1 = MedidorTiempo.medir(insercion, matrizAleatoria);
        r1.mostrar();
        
        System.out.println("Ordenando con Seleccion...");
        ResultadoMedicion r2 = MedidorTiempo.medir(seleccion, matrizAleatoria);
        r2.mostrar();
        
        System.out.println();
        
        // ===== PRUEBA 2: MATRIZ ASCENDENTE =====
        System.out.println("PRUEBA 2: Matriz Ascendente");
        System.out.println("============================");
        
        int[][] matrizAscendente = GeneradorDatos.generarMatrizAscendente(filas, columnas);
        
        System.out.println("Ordenando con Insercion...");
        ResultadoMedicion r3 = MedidorTiempo.medir(insercion, matrizAscendente);
        r3.mostrar();
        
        System.out.println("Ordenando con Seleccion...");
        ResultadoMedicion r4 = MedidorTiempo.medir(seleccion, matrizAscendente);
        r4.mostrar();
        
        System.out.println();
        
        // ===== PRUEBA 3: MATRIZ DESCENDENTE =====
        System.out.println("PRUEBA 3: Matriz Descendente");
        System.out.println("=============================");
        
        int[][] matrizDescendente = GeneradorDatos.generarMatrizDescendente(filas, columnas);
        
        System.out.println("Ordenando con Insercion...");
        ResultadoMedicion r5 = MedidorTiempo.medir(insercion, matrizDescendente);
        r5.mostrar();
        
        System.out.println("Ordenando con Seleccion...");
        ResultadoMedicion r6 = MedidorTiempo.medir(seleccion, matrizDescendente);
        r6.mostrar();
        
        System.out.println();
        
        // ===== ANALISIS =====
        System.out.println("ANALISIS DE RESULTADOS");
        System.out.println("======================");
        
        System.out.println("\nComparativa de tiempos (ms):");
        System.out.println("Tipo de Matriz    | Inserción | Selección");
        System.out.println("------------------+-----------+----------");
        System.out.println("Aleatoria         | " + r1.getTiempoMs() + "      | " + r2.getTiempoMs());
        System.out.println("Ascendente        | " + r3.getTiempoMs() + "      | " + r4.getTiempoMs());
        System.out.println("Descendente       | " + r5.getTiempoMs() + "      | " + r6.getTiempoMs());
        
        System.out.println("\nCONCLUSIONES:");
        System.out.println("1. Inserción es extremadamente rapido con datos ascendentes");
        System.out.println("2. Inserción es muy lento con datos descendentes");
        System.out.println("3. Selección mantiene un tiempo similar en todos los casos");
        System.out.println("4. Para datos aleatorios, Selección es ligeramente mejor");
        
        System.out.println("\n TODAS LAS PRUEBAS COMPLETADAS");
    }
}