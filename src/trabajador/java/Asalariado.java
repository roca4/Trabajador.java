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
public class Asalariado extends Trabajador{
    private double salarioBase;
    private int cantHorasExtra;

    public Asalariado(double salarioBase, int cantHorasExtra, int id, String nombre, LocalDate fechaNac) {
        super(id, nombre, fechaNac);
        this.salarioBase = salarioBase;
        this.cantHorasExtra = cantHorasExtra;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setCantHorasExtra(int cantHorasExtra) {
        this.cantHorasExtra = cantHorasExtra;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public int getCantHorasExtra() {
        return cantHorasExtra;
    }
    
    public double calcularSalarioFinal (double precioHoraExtra){
        return salarioBase + cantHorasExtra * precioHoraExtra;
    }


}
