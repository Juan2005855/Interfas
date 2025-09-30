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

public abstract class Reptil extends Animal implements RespirarAire, Caminar, Nadar {
    public Reptil(String nombre) {
        super(nombre);
    }

    @Override
    public void respirarAire() {
        System.out.println(nombre + " respira aire.");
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
