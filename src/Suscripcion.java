public abstract class Suscripcion {
    protected String nombreUsuario;

    public Suscripcion(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    // Método abstracto, cada hija lo calcula a su manera
    public abstract double calcularCuotaMensual();

    // Método concreto, igual para todas
    public void mostrarUsuario() {
        System.out.println("Usuario: " + nombreUsuario);
    }
}