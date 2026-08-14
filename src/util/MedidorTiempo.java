package util;

import model.AlgoritmoOrdenamiento;

public class MedidorTiempo {
    
    public static ResultadoMedicion medir(AlgoritmoOrdenamiento algoritmo, int[][] matriz) {
        int[][] copia = GeneradorDatos.copiarMatriz(matriz);
        
        long inicio = System.nanoTime();
        algoritmo.ordenarMatriz(copia);
        long fin = System.nanoTime();
        
        long tiempoMilisegundos = (fin - inicio) / 1_000_000;
        double tiempoSegundos = (fin - inicio) / 1_000_000_000.0;
        
        boolean ordenado = estaOrdenada(copia);
        int totalElementos = matriz.length * matriz[0].length;
        
        return new ResultadoMedicion(
            algoritmo.getNombre(),
            totalElementos,
            tiempoMilisegundos,
            tiempoSegundos,
            ordenado
        );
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
    
    public static class ResultadoMedicion {
        private final String algoritmo;
        private final int totalElementos;
        private final long tiempoMs;
        private final double tiempoSegundos;
        private final boolean ordenado;
        
        public ResultadoMedicion(String algoritmo, int totalElementos, 
                                 long tiempoMs, double tiempoSegundos, boolean ordenado) {
            this.algoritmo = algoritmo;
            this.totalElementos = totalElementos;
            this.tiempoMs = tiempoMs;
            this.tiempoSegundos = tiempoSegundos;
            this.ordenado = ordenado;
        }
        
        public void mostrar() {
            System.out.println("Algoritmo: " + algoritmo);
            System.out.println("Elementos: " + totalElementos);
            System.out.println("Tiempo: " + tiempoMs + " ms (" + 
                             String.format("%.4f", tiempoSegundos) + " segundos)");
            System.out.println("Ordenado correctamente: " + (ordenado ? "SI" : "NO"));
            System.out.println("----------------------------------------");
        }
        
        public long getTiempoMs() {
            return tiempoMs;
        }
    }
}