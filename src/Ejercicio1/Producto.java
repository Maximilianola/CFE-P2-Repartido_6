package Ejercicio1;

public class Producto {
    private String nombre;
    private double precio;
    private int stock;

    //cosntructor sin parametros
    public Producto() {
        this.nombre = "Sin nombre";
        this.precio = 0.0;
        this.stock = 0;
    }

    //constructor: recibe nombre y precio
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = 0;
    }

    //constructor: recibe todo
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Precio: " + this.precio);
        System.out.println("Stock: " + this.stock);
    }
}