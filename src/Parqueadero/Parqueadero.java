package parqueadero;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Parqueadero {

    private final List<Vehiculo> vehiculos;

    public Parqueadero() {
        this.vehiculos = new ArrayList<>();
    }

    // Registrar entrada
    public boolean registrarEntrada(Vehiculo v) {
        if (buscarPorPlaca(v.getPlaca()) != null) {
            return false; // ya está adentro
        }
        vehiculos.add(v);
        return true;
    }

    // Registrar salida y calcular costo total
    // Retorna: -1 si no existe la placa, o el valor a pagar si existe
    public long registrarSalida(String placa) {
        Vehiculo v = buscarPorPlaca(placa);
        if (v == null) {
            return -1;
        }

        LocalDateTime salida = LocalDateTime.now();

        long minutos = Duration.between(v.getHoraEntrada(), salida).toMinutes();

        // Fracciones de hora cuentan como hora completa
        long horas = (minutos <= 0) ? 1 : (long) Math.ceil(minutos / 60.0);

        long total = horas * v.getTarifaPorHora();

        // Remover el vehículo del parqueadero
        Iterator<Vehiculo> it = vehiculos.iterator();
        while (it.hasNext()) {
            Vehiculo actual = it.next();
            if (actual.getPlaca().equalsIgnoreCase(placa)) {
                it.remove();
                break;
            }
        }

        return total;
    }

    // Consultar vehículo por placa
    public Vehiculo buscarPorPlaca(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    // Consultar estado del parqueadero
    public List<Vehiculo> getVehiculosPresentes() {
        return new ArrayList<>(vehiculos);
    }

    public int getCantidadVehiculos() {
        return vehiculos.size();
    }
}
