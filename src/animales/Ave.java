/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author JUAN
 */
import animales.interfaces.RespirarAire;
import animales.interfaces.Volar;

public abstract class Ave extends Animal implements RespirarAire, Volar {
    public Ave(String nombre) {
        super(nombre);
    }

    @Override
    public void respirarAire() {
        System.out.println(nombre + " respira aire.");
    }

    @Override
    public void volar() {
        System.out.println(nombre + " vuela.");
    }
}
