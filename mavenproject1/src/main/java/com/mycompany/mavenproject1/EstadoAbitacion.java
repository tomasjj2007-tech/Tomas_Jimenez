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
public class EstadoAbitacion {
    public void EstadoHabiraciones(){
        int opcion =0;
        do{
            opcion= Integer.parseInt(JOptionPane.showInputDialog(""
                    + "----Estado--Habitaciones---\n"
                    + "1.---Consultar habitacion--\n"
                    + "2.---Reservar Habitacion---\n"
                    + "3.Salir--------------------\n"
             ));
            if(opcion==1){
                Estadoh();
            }
             if(opcion==2){
                Reservarh();
             }     
        }while(opcion!=3);
    }

    public void Reservarh() {
        int NumeroHabitacion=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de habitacion que desea Reservar (1-5) "));
        Habitaciones habitacion = new Habitaciones();
        habitacion.piso=JOptionPane.showInputDialog("Digite el piso en el que esta hubicada la habitacion ");
        habitacion.TipoHabitacion=JOptionPane.showInputDialog("Que tipo de habitacion es"
                + "1--Indibidual"
                + "2--Doble"
                + "3--PREMIUM");
        habitacion.Precio=JOptionPane.showInputDialog("Digite el precio por hora ");
        habitacion.Estado=JOptionPane.showInputDialog("En que estado se encuentra la habitacion ");
        GestorHabitaciones gestorHabitaciones= new GestorHabitaciones();
        gestorHabitaciones.Reservarh(NumeroHabitacion,habitacion);
        }
    public void Estadoh(){
        int NumeroHabitacion=Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de habitacion que dese consultar"));
        String habitacion = GestorHabitaciones.Estadoh (NumeroHabitacion);
        JOptionPane.showMessageDialog(null,"Resultado"+habitacion);
                
                
    }
   
    
}
