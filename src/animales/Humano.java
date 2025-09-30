/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author JUAN
 */
import animales.interfaces.Hablar;

public class Humano extends Mamifero implements Hablar {
    public Humano(String nombre) {
        super(nombre);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Soy un humano llamado " + nombre);
    }

    @Override
    public void hablar() {
        System.out.println(nombre + " dice: Hola");
    }
}
