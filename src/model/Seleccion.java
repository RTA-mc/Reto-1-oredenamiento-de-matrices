package model;

public class Seleccion implements AlgoritmoOrdenamiento {
    
    @Override
    public void ordenarMatriz(int[][] matriz) {
        for (int fila = 0; fila < matriz.length; fila++) {
            ordenarFila(matriz[fila]);
        }
    }
    
    private void ordenarFila(int[] fila) {
        int n = fila.length;
        
        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;
            
            for (int j = i + 1; j < n; j++) {
                if (fila[j] < fila[indiceMinimo]) {
                    indiceMinimo = j;
                }
            }
            
            if (indiceMinimo != i) {
                int temp = fila[indiceMinimo];
                fila[indiceMinimo] = fila[i];
                fila[i] = temp;
            }
        }
    }
    
    @Override
    public String getNombre() {
        return "Ordenado por selecion";
    }
}