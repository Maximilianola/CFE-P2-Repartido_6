import Ejercicio1.Producto;

void main(String[] args) {
    Producto p1 =  new Producto("Toamtes", 24.5, 146);
    Producto p2 = new Producto();
    Producto p3 = new Producto("Banana ecuatoriana", 1, 7);

    p1.mostrarInfo();
    System.out.println("---------------------------------");
    p2.mostrarInfo();
    System.out.println("---------------------------------");
    p3.mostrarInfo();
}
