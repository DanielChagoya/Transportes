package aereo;

import transporte.Transporte;

public class Aereo extends Transporte {

    // Constructor
    public Aereo(String marca, String modelo, int capacidad) {
        super(marca, modelo, capacidad); // Llama al constructor de Transporte
    }

    // Método propio
    public void volar() {
        System.out.println("El transporte aereo está volando");
    }

    // Sobrescribimos mover() polimorfismo
    @Override
    public void mover() {
        System.out.println("El transporte aereo se esta moviendo por el aire");
    }
}
