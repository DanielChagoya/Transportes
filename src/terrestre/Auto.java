
package terrestre;


public class Auto extends Terrestre {
    
    public Auto(String marca, String modelo, int capacidad){
        super(marca, modelo, capacidad);
    }
    
    public void tocarClaxon(){
        System.out.println("El auto esta tocando el claxon");
    }
    
    @Override
    public void mover(){
        System.out.println("El auto se mueve sobre 4 ruedas");
    }
    
}
