/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package io.github.frank.frankmontesapp1;

/**
 *
 * @author fgabr
 */

import java.io.Serializable;

/**
 * Classe que representa um ponto no plano cartesiano.
 * Calcula a distância entre dois pontos.
 */
public class Ponto implements Serializable {

    private double x1;
    private double y1;
    private double x2;
    private double y2;

    public Ponto(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    /**
     * Calcula a distância entre os dois pontos.
     * A fórmula utilizada é a distância euclidiana: d = sqrt((x2-x1)^2 + (y2-y1)^2)
     * @return A distância entre os pontos.
     */
    public double calcularDistancia() {
        double deltaX = x2 - x1;
        double deltaY = y2 - y1;
        return Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
    }
    
//<editor-fold defaultstate="collapsed" desc="get/set">
    

    // Getters e Setters (opcionais, mas boa prática)
    public double getX1() {
        return x1;
    }

    public void setX1(double x1) {
        this.x1 = x1;
    }

    public double getY1() {
        return y1;
    }

    public void setY1(double y1) {
        this.y1 = y1;
    }

    public double getX2() {
        return x2;
    }

    public void setX2(double x2) {
        this.x2 = x2;
    }

    public double getY2() {
        return y2;
    }

    public void setY2(double y2) {
        this.y2 = y2;
    }
    //</editor-fold>
    
}
