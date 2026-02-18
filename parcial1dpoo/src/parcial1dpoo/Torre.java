package parcial1dpoo;

public class Torre {

    private int fila;
    private int columna;

    public Torre(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }
    public int calcularMovimientos() {
        int movimientos = 0;
        for (int i = 1; i <= 8; i++) {
            if (i != fila && restricciones.posicionValida(i, columna)) {
                movimientos++;
            }
        }
        for (int j = 1; j <= 8; j++) {
            if (j != columna && restricciones.posicionValida(fila, j)) {
                movimientos++;
            }
        }
        return movimientos;
    }
}
