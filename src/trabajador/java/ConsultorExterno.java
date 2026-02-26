/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajador.java;

import java.time.LocalDate;

/**
 *
 * @author alumnado
 */
public class ConsultorExterno extends Trabajador{
    private int horasTrabajadas;
    public ConsultorExterno(int horasTrabajadas, int id, String nombre, LocalDate fechaNac) {
        super(id, nombre, fechaNac);
        this.horasTrabajadas = horasTrabajadas;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double calcularSalarioFinal(double precioHorasTrab){
        return horasTrabajadas * precioHorasTrab;
    }
    
   
    
}
