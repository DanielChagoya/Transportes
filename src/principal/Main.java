/**
 *
 * @author daniel
 */
package principal;

import terrestre.Moto;
import terrestre.Auto;
import terrestre.Camion;
import maritimo.Barco;
import maritimo.Lancha;
import maritimo.Submarino;
import aereo.Avion;
import aereo.Helicoptero;
import aereo.Dron;

public class Main {
    public static void main(String[] args) {
        
        // 🚗 Transportes terrestres
        Moto miMoto = new Moto("Yamaha", "R1", 2);
        Auto miAuto = new Auto("Toyota", "Corolla", 4);
        Camion miCamion = new Camion("Volvo", "FH", 20);
        
        miMoto.hacerCaballito();
        miAuto.tocarClaxon();
        miCamion.cargaMercancia();
        
        miMoto.mover();
        miAuto.mover();
        miCamion.mover();
        
        // 🚢 Transportes marítimos
        Barco miBarco = new Barco("MSC", "Crucero", 3000);
        Lancha miLancha = new Lancha("Yamaha", "WaveRunner", 4);
        Submarino miSubmarino = new Submarino("Seawolf", "SSN-21", 100);
        
        miBarco.navegarPuertos();
        miLancha.hacerRegata();
        miSubmarino.sumergirse();
        
        miBarco.mover();
        miLancha.mover();
        miSubmarino.mover();
        
        // ✈️ Transportes aéreos
        Avion miAvion = new Avion("Boeing", "747", 500);
        Helicoptero miHeli = new Helicoptero("Airbus", "H145", 6);
        Dron miDron = new Dron("DJI", "Phantom", 1);
        
        miAvion.despegar();
        miHeli.encenderHelices();
        miDron.tomarFotos();
        
        miAvion.mover();
        miHeli.mover();
        miDron.mover();
        
        // 🔒 Encapsulamiento en acción
        System.out.println("\n--- Probando encapsulamiento ---");
        System.out.println("Marca de la moto: " + miMoto.getMarca());
        miMoto.setCapacidad(1);
        System.out.println("Nueva capacidad de la moto: " + miMoto.getCapacidad());
    }
}
