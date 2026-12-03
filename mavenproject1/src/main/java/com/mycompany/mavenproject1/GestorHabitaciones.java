/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class GestorHabitaciones {

    static String Estadoh(int NumeroHabitacion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Habitaciones habitacion1;
    public Habitaciones habitacion2;
    public Habitaciones habitacion3;
    public Habitaciones habitacion4;
    public Habitaciones habitacion5;

    public void ReservarH(int NumeroHabitacion, Habitaciones habitacion) {
        if (NumeroHabitacion == 1) {
            this.habitacion1 = habitacion;
        }
        if (NumeroHabitacion == 2) {
            this.habitacion2 = habitacion;
        }
        if (NumeroHabitacion == 3) {
            this.habitacion3 = habitacion;
        }
        if (NumeroHabitacion == 4) {
            this.habitacion4 = habitacion;
        }
        if (NumeroHabitacion == 5) {
            this.habitacion5 = habitacion;
        }
        JOptionPane.showInternalMessageDialog(null, "Habitacion reservada correctamente ");

    }

    public String EstadoH(int NumeroHabitacion) {
        if (NumeroHabitacion == 1 && this.habitacion1 != null) {
            return this.habitacion1.Estado;
        }
        if (NumeroHabitacion == 2 && this.habitacion2 != null) {
            return this.habitacion2.Estado;
        }
        if (NumeroHabitacion == 3 && this.habitacion3 != null) {
            return this.habitacion3.Estado;
        }
        if (NumeroHabitacion == 4 && this.habitacion4 != null) {
            return this.habitacion4.Estado;
        }
        if (NumeroHabitacion == 5 && this.habitacion5 != null) {
            return this.habitacion5.Estado;
        } else {
            return null;
        }
    }

    void Reservarh(int NumeroHabitacion, Habitaciones habitacion) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}