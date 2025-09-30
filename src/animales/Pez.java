/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author JUAN
 */
import animales.interfaces.Nadar;
import animales.interfaces.RespirarAgua;

public abstract class Pez extends Animal implements RespirarAgua, Nadar {
    public Pez(String nombre) {
        super(nombre);
    }

    @Override
    public void respirarAgua() {
        System.out.println(nombre + " respira bajo el agua.");
    }

    @Override
    public void nadar() {
        System.out.println(nombre + " nada.");
    }
}
