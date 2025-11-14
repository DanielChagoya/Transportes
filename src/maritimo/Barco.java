
package maritimo;

public class Barco extends Maritimo{
    public Barco(String marca, String modelo, int capacidad){
        super(marca, modelo, capacidad);
    }
    
    public void navegarPuertos(){
        System.out.println("El barco esta camino a un puerto");
    }
    
    @Override
    public void mover(){
        System.out.println("El barco navega por el mar");
    }
}
