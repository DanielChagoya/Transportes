
package maritimo;

import transporte.Transporte;

public class Maritimo extends Transporte{  // heredamos
    
    //constructor
    public Maritimo(String marca, String modelo, int capacidad){
        super(marca, modelo, capacidad); // inicializamos la clase padre
    }
    
    //metodo
    public void navegar(){
    System.out.println("El transporte marítimo ha zarpado");
    }

    //polimorfismo
    @Override
    public void mover(){
        System.out.println("El transporte maritimo esta moviendose por el mar");
    }
}
