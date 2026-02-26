package trabajador.java;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
public class Trabajador {
        private int id;
        private String nombre;
        private LocalDate fechaNac;
        
        public Trabajador(int id, String nombre, LocalDate fechaNac) {
            this.id = id;
            this.nombre = nombre;
            this.fechaNac = fechaNac;
        }    
    @Override
    public int hashCode() {
        int hash = 5;
        return hash;
    }

    /*@Override
    public boolean equals(Object obj) {
        if (this.id == obj.) {
            return false;
        }
        
    }*/

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    @Override
    public String toString(){
        return "Trabajador ( id: " + id + ", nombre: " + nombre + ",fecha de nacimiento: " + fechaNac + ")";
    }

    
}