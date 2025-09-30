/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author JUAN
 */
import animales.*;

public class Main {
    public static void main(String[] args) {
        Perro perro = new Perro("Firulais");
        Humano humano = new Humano("Carlos");
        Canario canario = new Canario("Piolin");
        PezPlata pez = new PezPlata("Nemo");
        Lagarto lagarto = new Lagarto("Rango");
        Rana rana = new Rana("Pepe");

        perro.mostrarInfo();
        perro.caminar();

        humano.mostrarInfo();
        humano.hablar();

        canario.mostrarInfo();
        canario.volar();

        pez.mostrarInfo();
        pez.nadar();

        lagarto.mostrarInfo();
        lagarto.caminar();

        rana.mostrarInfo();
        rana.respirarAgua();
    }
}
