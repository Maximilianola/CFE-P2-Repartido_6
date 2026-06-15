import Ejercicio5.Auto;
import Ejercicio5.Motocicleta;
import Ejercicio5.Vehiculo;

static void main(String[] args) {
    Vehiculo[] vehiculos = new Vehiculo[10];

    vehiculos[0] = new Auto();
    vehiculos[1] = new Motocicleta();
    vehiculos[2] = new Motocicleta();
    vehiculos[3] = new Motocicleta();
    vehiculos[4] = new Auto();
    vehiculos[5] = new Motocicleta();
    vehiculos[6] = new Auto();
    vehiculos[7] = new Motocicleta();
    vehiculos[8] = new Auto();
    vehiculos[9] = new Auto();

    for (Vehiculo Vehiculos : vehiculos) {
        System.out.println(Vehiculos.velocidadMaximia());
    }
}