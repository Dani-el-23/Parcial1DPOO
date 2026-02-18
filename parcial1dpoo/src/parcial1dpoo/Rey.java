package parcial1dpoo;



public class Rey {
    private int fila;
    private int columna;

    public Rey(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int calcularMovimientos() {

        int movimientos = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {

                
                int nuevaFila = fila + i;
                int nuevaColumna = columna + j;

                if (restricciones.posicionValida(nuevaFila, nuevaColumna)) {
                    movimientos++;
                }
            }
        }

        return movimientos;
    }
}


