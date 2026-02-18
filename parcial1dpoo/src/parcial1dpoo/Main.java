package parcial1dpoo;

public class Main {

    public static void main(String[] args) {

        Rey rey = new Rey(4, 4);
        Torre torre = new Torre(4, 4);
        Peon peon = new Peon(7, 4);

        System.out.println("Rey: " + rey.calcularMovimientos());
        System.out.println("Torre: " + torre.calcularMovimientos());
        System.out.println("Peon: " + peon.calcularMovimientos());
    }
}
