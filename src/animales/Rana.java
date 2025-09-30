/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animales;

/**
 *
 * @author JUAN
 */
public class Rana extends Anfibio {
    public Rana(String nombre) {
        super(nombre);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Soy una rana llamada " + nombre);
    }
}
