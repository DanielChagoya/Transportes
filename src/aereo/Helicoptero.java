
package aereo;



public class Helicoptero extends Aereo {
    public Helicoptero(String marca, String modelo, int capacidad){
        super(marca, modelo, capacidad);
    }
    
    public void encenderHelices(){
        System.out.println("El helicoptero enciende sus helices");
    }
    
    @Override
    public void mover(){
        System.out.println("El helicoptero se mueve elevandose verticalmente");
    }
}
