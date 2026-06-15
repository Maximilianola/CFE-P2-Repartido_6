package Ejercicio2;

public class Empleado {
    private String nombre;
    private double sueldoBase;
    private int horasExtras;

    //cosntructor sin parametros
    public Empleado() {
        this.nombre = "Sin nombre";
        this.sueldoBase = 0.0;
        this.horasExtras = 0;
    }

    //cosntructor nombre y sueldo base
    public Empleado (String nombre, double sueldoBase) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.horasExtras = 0;
    }

    //cosntructor completo
    public Empleado (String nombre, double sueldoBase, int horasExtras) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.horasExtras = horasExtras;
    }

    public double calcularSueldoTotal() {
        return this.sueldoBase + (250 * this.horasExtras);
    }

}
