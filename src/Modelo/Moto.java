/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Justin
 */
public class Moto {
    String marca;

    static int cantidadMotos = 0;

    public Moto(String marca) {
        this.marca = marca;
        cantidadMotos++;
    }

    public static void mostrarCantidad() {
        System.out.println("Mi estimad@ la cantidad de motos es: " + cantidadMotos);
    }
}
