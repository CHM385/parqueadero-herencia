package parqueadero;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Parqueadero parqueadero = new Parqueadero();
        Scanner sc = new Scanner(System.in);

        int opcion;

        do {
            System.out.println("\n=== PARQUEADERO ===");
            System.out.println("1. Ingresar vehículo");
            System.out.println("2. Registrar salida");
            System.out.println("3. Consultar estado");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            while (!sc.hasNextInt()) {
                System.out.print("Ingrese un número válido: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar

            switch (opcion) {
                case 1 -> ingresarVehiculo(parqueadero, sc);
                case 2 -> registrarSalida(parqueadero, sc);
                case 3 -> consultarEstado(parqueadero);
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }

    private static void ingresarVehiculo(Parqueadero parqueadero, Scanner sc) {

        System.out.println("\nTipo de vehículo:");
        System.out.println("1. Automóvil");
        System.out.println("2. Motocicleta");
        System.out.println("3. Camión");
        System.out.print("Seleccione: ");

        while (!sc.hasNextInt()) {
            System.out.print("Ingrese un número válido: ");
            sc.next();
        }
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Placa: ");
        String placa = sc.nextLine();

        System.out.print("Marca: ");
        String marca = sc.nextLine();

        System.out.print("Modelo: ");
        String modelo = sc.nextLine();

        Vehiculo v = null;

        switch (tipo) {
            case 1 -> {
                System.out.print("Tipo combustible (gasolina/diésel/eléctrico): ");
                String combustible = sc.nextLine();
                v = new Automovil(placa, marca, modelo, combustible);
            }
            case 2 -> {
                System.out.print("Cilindraje (cc): ");
                while (!sc.hasNextInt()) {
                    System.out.print("Ingrese un número válido: ");
                    sc.next();
                }
                int cilindraje = sc.nextInt();
                sc.nextLine();
                v = new Motocicleta(placa, marca, modelo, cilindraje);
            }
            case 3 -> {
                System.out.print("Capacidad carga (ton): ");
                while (!sc.hasNextDouble()) {
                    System.out.print("Ingrese un número válido: ");
                    sc.next();
                }
                double carga = sc.nextDouble();
                sc.nextLine();
                v = new Camion(placa, marca, modelo, carga);
            }
            default -> System.out.println("Tipo inválido.");
        }

        if (v != null) {
            boolean ok = parqueadero.registrarEntrada(v);
            System.out.println(ok ? "Entrada registrada ✅" : "Esa placa ya está dentro ❗");
        }
    }

    private static void registrarSalida(Parqueadero parqueadero, Scanner sc) {

        System.out.print("\nPlaca a retirar: ");
        String placa = sc.nextLine();

        long total = parqueadero.registrarSalida(placa);

        if (total < 0) {
            System.out.println("No se encontró esa placa en el parqueadero.");
        } else {
            System.out.println("Salida registrada ✅ Total a pagar: $" + total);
        }
    }

    private static void consultarEstado(Parqueadero parqueadero) {

        System.out.println("\nVehículos presentes: " + parqueadero.getCantidadVehiculos());

        List<Vehiculo> lista = parqueadero.getVehiculosPresentes();

        if (lista.isEmpty()) {
            System.out.println("(vacío)");
            return;
        }

        for (Vehiculo v : lista) {
            System.out.println(" - " + v.getTipo() + " | Placa: " + v.getPlaca()
                    + " | Marca: " + v.getMarca()
                    + " | Modelo: " + v.getModelo()
                    + " | Entrada: " + v.getHoraEntrada());
        }
    }
}
