package parqueadero;

public class Motocicleta extends Vehiculo {

    private int cilindraje;

    private static final long TARIFA_POR_HORA = 3000; // puedes cambiar luego

    public Motocicleta(String placa, String marca, String modelo, int cilindraje) {
        super(placa, marca, modelo);
        this.cilindraje = cilindraje;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(int cilindraje) {
        this.cilindraje = cilindraje;
    }

    @Override
    public long getTarifaPorHora() {
        return TARIFA_POR_HORA;
    }

    @Override
    public String getTipo() {
        return "Motocicleta";
    }
}
