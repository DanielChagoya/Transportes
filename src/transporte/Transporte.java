
package transporte;

public class Transporte {
    
    private String marca;
    private String modelo;
    private int capacidad;
    
    public Transporte(String marca, String modelo, int capacidad){
        
        this.marca = marca;
        this.modelo = modelo; 
        this.capacidad = capacidad;
        
    }
    
    // metodo a sobreescribir (polimorfismo)
    public void mover(){
        System.out.println("El transporte se esta moviendo");
    }
    
    // setter/getters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    
   
    
}
