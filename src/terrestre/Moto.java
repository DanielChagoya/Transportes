
package terrestre;


public class Moto extends Terrestre{   // heredamos de terrestre

    // constructor
    public Moto(String marca, String modelo, int capacidad){ 
        super(marca, modelo, capacidad);
    }
    
    public void hacerCaballito(){
        System.out.println("La moto esta siendo un caballito");
    }
    
    @Override
    public void mover(){
        System.out.println("La moto se mueve sobre dos ruedas");
    }
    
}
