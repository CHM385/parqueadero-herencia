package parqueadero;

public class Camion extends Vehiculo {

    private double capacidadCarga; // en toneladas

    private static final long TARIFA_POR_HORA = 10000; // puedes cambiar luego

    public Camion(String placa, String marca, String modelo, double capacidadCarga) {
        super(placa, marca, modelo);
        this.capacidadCarga = capacidadCarga;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public long getTarifaPorHora() {
        return TARIFA_POR_HORA;
    }

    @Override
    public String getTipo() {
        return "Camión";
    }
}
