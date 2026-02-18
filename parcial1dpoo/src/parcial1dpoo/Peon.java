package parcial1dpoo;

public class Peon {

    private int fila;
    private int columna;

    public Peon(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int calcularMovimientos() {

        int nuevaFila = fila + 1;

        if (restricciones.posicionValida(nuevaFila, columna)) {
            return 1;
        }

        return 0;
    }
}

