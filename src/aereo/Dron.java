
package aereo;




public class Dron extends Aereo{
    public Dron(String marca, String modelo, int capacidad){
        super(marca, modelo, capacidad);
    }
    
    public void tomarFotos(){
        System.out.println("El dron esta tomando fotografias aereas");
    }
    
    @Override
    public void mover(){
        System.out.println("El dron se desplaza de forma controlada por el aire");
    }
}
