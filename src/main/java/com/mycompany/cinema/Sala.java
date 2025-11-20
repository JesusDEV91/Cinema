/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cinema;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author Jesus Barroso
 */
public class Sala {
    int ventas;
    int capacidad;
    int precioEntrada;

    JLabel labelPelicula;
    JLabel labelSales;
    JLabel labelCapacity;
    JLabel labelIncome;
    JLabel labelPercentage;
    JTextField textInsert;

    public Sala(int capacidad, int precioEntrada, JLabel labelPelicula, JLabel labelSales, JLabel labelCapacity, JLabel labelIncome, JLabel labelPercentage, JTextField textInsert) {
        this.capacidad = capacidad;
        this.precioEntrada = precioEntrada;
        this.labelPelicula = labelPelicula;
        this.labelSales = labelSales;
        this.labelCapacity = labelCapacity;
        this.labelIncome = labelIncome;
        this.labelPercentage = labelPercentage;
        this.textInsert = textInsert;
    }

    
     public boolean addSales() {
        if (ventas >= capacidad) {
            JOptionPane.showMessageDialog(null, "La sala está llena");
            return false;
        }
        ventas++;
        return true;
    }
      public boolean removeSales() {
        if (ventas <= 0) {
            JOptionPane.showMessageDialog(null, "No puede tener números negativos");
            return false;
        }
        ventas--;
        return true;
    }
      
     
    public double calcularPorcentajeOcupacion() {
        return (ventas / (double) capacidad) * 100;
    }
    
  
    public int calcularIngresos() {
        return ventas * precioEntrada;
    }
    
   
    public void actualizarTituloPelicula() {
        labelPelicula.setText(textInsert.getText());
    }
    public int getVentas() {
        return ventas;
    }

    public void setVentas(int ventas) {
        this.ventas = ventas;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getPrecioEntrada() {
        return precioEntrada;
    }

    public void setPrecioEntrada(int precioEntrada) {
        this.precioEntrada = precioEntrada;
    }

    public JLabel getLblPeli() {
        return labelPelicula;
    }

    public void setLblPeli(JLabel lblPeli) {
        this.labelPelicula = lblPeli;
    }

    public JLabel getLblSales() {
        return labelSales;
    }

    public void setLblSales(JLabel lblSales) {
        this.labelSales = lblSales;
    }

    public JLabel getLblCapacity() {
        return labelCapacity;
    }

    public void setLblCapacity(JLabel lblCapacity) {
        this.labelCapacity = lblCapacity;
    }

    public JLabel getLblIncome() {
        return labelIncome;
    }

    public void setLblIncome(JLabel lblIncome) {
        this.labelIncome = lblIncome;
    }

    public JLabel getLblPercentage() {
        return labelPercentage;
    }

    public void setLblPercentage(JLabel lblPercentage) {
        this.labelPercentage = lblPercentage;
    }

    public JTextField getTxtInsert() {
        return textInsert;
    }

    public void setTxtInsert(JTextField txtInsert) {
        this.textInsert = txtInsert;
    }
    
    
}
    
    