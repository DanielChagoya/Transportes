
package terrestre;

public class Camion extends Terrestre {
    public Camion(String marca, String modelo, int capacidad){
        super(marca, modelo, capacidad);
    }
    
    public void cargaMercancia(){
        System.out.println("El camion esta lleno de mercancia, esta muy pesado");
    }
    
    @Override
    public void mover(){
        System.out.println("El camion se mueve lento sobre varias ruedas");
    }
}
