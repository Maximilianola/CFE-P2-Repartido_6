import Ejercicio4.Animal;
import Ejercicio4.Perro;
import Ejercicio4.Gato;

static void main(String[] args) {
    //Arreglo de Animal con perros y gatos
    Animal[] animalitos = new Animal[10];

    animalitos[0] = new Perro();
    animalitos[1] = new Gato();
    animalitos[2] = new Perro();
    animalitos[3] = new Gato();
    animalitos[4] = new Perro();
    animalitos[5] = new Gato();
    animalitos[6] = new Perro();
    animalitos[7] = new Gato();
    animalitos[8] = new Perro();
    animalitos[9] = new Perro();

    for (Animal animal : animalitos) {
        animal.hacerSonido();
    }
}
