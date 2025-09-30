/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author JUAN
 */
import animales.interfaces.Caminar;
import animales.interfaces.Nadar;
import animales.interfaces.RespirarAire;
import animales.interfaces.RespirarAgua;

public abstract class Anfibio extends Animal implements RespirarAire, RespirarAgua, Caminar, Nadar {
    public Anfibio(String nombre) {
        super(nombre);
    }

    @Override
    public void respirarAire() {
        System.out.println(nombre + " respira aire.");
    }

    @Override
    public void respirarAgua() {
        System.out.println(nombre + " respira bajo el agua.");
    }

    @Override
    public void caminar() {
        System.out.println(nombre + " camina.");
    }

    @Override
    public void nadar() {
        System.out.println(nombre + " nada.");
    }
}
