public class SuscripcionPorUso extends Suscripcion {
    private double gigasConsumidos;
    private double precioPorGiga;

    public SuscripcionPorUso(String nombreUsuario, double gigasConsumidos, double precioPorGiga) {
        super(nombreUsuario);
        if (gigasConsumidos < 0) {
            throw new IllegalArgumentException("Las gigas no pueden ser negativas");
        }
        if (precioPorGiga < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.gigasConsumidos = gigasConsumidos;
        this.precioPorGiga = precioPorGiga;
    }

    @Override
    public double calcularCuotaMensual() {
        return gigasConsumidos * precioPorGiga;
    }
}
