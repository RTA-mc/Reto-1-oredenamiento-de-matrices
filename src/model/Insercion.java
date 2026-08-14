package model;

public class Insercion implements AlgoritmoOrdenamiento {
    
    @Override
    public void ordenarMatriz(int[][] matriz) {
        for (int fila = 0; fila < matriz.length; fila++) {
            ordenarFila(matriz[fila]);
        }
    }
    
    private void ordenarFila(int[] fila) {
        int n = fila.length;
        
        for (int i = 1; i < n; i++) {
            int valorActual = fila[i];
            int j = i - 1;
            
            while (j >= 0 && fila[j] > valorActual) {
                fila[j + 1] = fila[j];
                j--;
            }
            
            fila[j + 1] = valorActual;
        }
    }
    
    @Override
    public String getNombre() {
        return "Ordenamiento por insercion";
    }
}