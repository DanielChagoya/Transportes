
package maritimo;


public class Submarino extends Maritimo{
    public Submarino(String marca, String modelo, int capacidad){
        super(marca, modelo, capacidad);
    }
    
    //metodo propio
    public void sumergirse(){
        System.out.println("El submarino se esta sumergiendo");
    }
    
    //metodo sobreescrito (polimorfismo)
    @Override
    public void mover(){
        System.out.println("El submarino se desplaza por el agua");
    }
}
