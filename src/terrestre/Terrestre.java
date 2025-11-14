
package terrestre;

import transporte.Transporte;

public class Terrestre extends Transporte{
    
    //constructor
    public Terrestre(String marca, String modelo, int capacidad){
        super(marca,modelo, capacidad);
    }
    
    //metodo
    public void conducir(){
        System.out.println("El transporte terreste esta siendo conducido");
    } 
    
    //Polimorfismo
    @Override
    public void mover(){
        System.out.println("El transporte terrestre se está moviendo por carretera");
    }
}