
package maritimo;


public class Lancha extends Maritimo{
    public Lancha(String marca, String modelo, int capacidad){
        super(marca, modelo, capacidad);
    }
    
    //metodo propio
    public void hacerRegata(){
        System.out.println("");
    }
    
    //metodo sobreescrito (polimorfismo)
    @Override
    public void mover(){
        System.out.println("La lancha se desplaza rapidamente por el agua");
    }
}
