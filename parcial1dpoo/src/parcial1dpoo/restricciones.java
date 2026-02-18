package parcial1dpoo;

public class restricciones {

    public boolean posicionValida(int fila, int columna) {
        return fila >= 1 && fila <= 8 &&
               columna >= 1 && columna <= 8;
    }
}

