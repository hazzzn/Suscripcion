public class MainSuscripcion {
    public static void main(String[] args) {

        Suscripcion[] suscripciones = new Suscripcion[4];
        suscripciones[0] = new SuscripcionFija("Hans", 15.99);
        suscripciones[1] = new SuscripcionFija("Ana", 9.99);
        suscripciones[2] = new SuscripcionPorUso("Luis", 10, 2.5);
        suscripciones[3] = new SuscripcionPorUso("Marta", 5, 3.0);

        double sumaTotal = 0;

        for (Suscripcion s : suscripciones) {
            s.mostrarUsuario();
            double cuota = s.calcularCuotaMensual();
            System.out.println("Cuota mensual: " + cuota + " €");
            System.out.println("---");
            sumaTotal += cuota;
        }

        System.out.println("Suma total de todas las cuotas: " + sumaTotal + " €");
    }
}
