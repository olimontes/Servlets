/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.frank.frankmontesapp1;

/**
 *
 * @author fgabr
 */
public class Calculadora {

    private double a;
    private double b;
    
//<editor-fold defaultstate="collapsed" desc="get/set">
    

    public double getA() {    
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    //<editor-fold defaultstate="collapsed" desc="get/set">
    public void setB(double b) {
        this.b = b;
    }
//</editor-fold>
    //</editor-fold>
    
    // Método para somar dois números
    public double somar(double a, double b) {
        return a + b;
    }

    // Método para subtrair dois números
    public double subtrair(double a, double b) {
        return a - b;
    }

    // Método para multiplicar dois números
    public double multiplicar(double a, double b) {
        return a * b;
    }

    // Método para dividir dois números
    public double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Divisão por zero não é permitida.");
        }
        return a / b;
    }
    
}
