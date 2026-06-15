//package Ejercicio2;

import Ejercicio2.Empleado;

static void main(String[] args) {
    double sueldoTotal = 0;
    Empleado e1 = new Empleado();
    Empleado e2 = new Empleado("Maximiliano", 12537);
    Empleado e3 = new Empleado("Guillermo", 179683, 0);


    System.out.println(e1.calcularSueldoTotal());
    System.out.println(e2.calcularSueldoTotal());
    System.out.println(e3.calcularSueldoTotal());


}