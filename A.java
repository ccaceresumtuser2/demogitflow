/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author USER
 */
public class A {
    private int atriA;
    public double atriB;
    protected String atriC;
    public A(int atriA, double atriB, String atriC) {
        this.atriA = atriA;
        this.atriB = atriB;
        this.atriC = atriC;
    }
    public void metodo1(){
        System.out.println("metodo publico 1 clase A");
    }
    private void metodo2(){
        System.out.println("metodo privado 2 clase A");
    }
    private void metodo3(){
        System.out.println("metodo privado 3 clase A");
    }
}
