package parqueadero;

public class Automovil extends Vehiculo {

    private String tipoCombustible;

    private static final long TARIFA_POR_HORA = 5000; // puedes cambiar luego

    public Automovil(String placa, String marca, String modelo, String tipoCombustible) {
        super(placa, marca, modelo);
        this.tipoCombustible = tipoCombustible;
    }

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public long getTarifaPorHora() {
        return TARIFA_POR_HORA;
    }

    @Override
    public String getTipo() {
        return "Automóvil";
    }
}
