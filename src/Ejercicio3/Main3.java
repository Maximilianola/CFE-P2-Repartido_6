import Ejercicio3.Conversor;

static void main(String[] args) {
    Conversor c = new Conversor();

    System.out.println(c.convertir(10));

    System.out.println("----");
    System.out.println(c.convertir(43, "peso"));

    System.out.println("----");
    System.out.println(c.convertir(25, true));

}
