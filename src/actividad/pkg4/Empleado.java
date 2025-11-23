/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividad.pkg4;

/**
 *
 * @author ricar
 */
public class Empleado implements Comparable<Empleado> {

    private int id;
    private String nombre;

    public Empleado(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public int compareTo(Empleado otro) {
        return Integer.compare(this.id, otro.id);
    }

    @Override
    public String toString() {
        return "(" + id + " - " + nombre + ")";
    }
}
