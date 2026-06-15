package Ejercicio3;

public class Conversor {
    // Metros a centímetros
    public double convertir(double metros) {
        return metros * 100;
    }

    // Kilogramos a gramos
    public double convertir(double kilogramos, String tipo) {
        if (tipo.equals("peso")) {
            return kilogramos * 1000;
        }
        return 0;
    }

    // Celsius a fahrenheit
    public double convertir(double temperatura, boolean esTemperatura) {
        if (esTemperatura=true) {
            return (temperatura * 9 / 5) + 32;
        }
        return temperatura;
    }
}