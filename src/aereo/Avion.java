
package aereo;


public class Avion extends Aereo{
    public Avion(String marca, String modelo, int capacidad){
        super(marca, modelo, capacidad);
    }
    
    public void despegar(){
        System.out.println("El avion esta despegando desde la pista");
    }
    
    @Override
    public void mover(){
        System.out.println("El avion se mueve volando por el aire");
    }
    
}
