import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JavaDriveApp {

    static List<Vehiculo> flota = new ArrayList<>();
    static List<Cliente> clientes = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int contadorReservas = 0;

    public static void main(String[] args) {
        cargarDatos();
        int opcion;
        do {
            opcion = mostrarMenu();
            switch (opcion) {
                case 1 -> crearCliente();
                case 2 -> crearVehiculo();
                case 3 -> listarVehiculosDisponibles();
                case 4 -> pedirDatosReserva();
                case 0 -> {
                    guardarDatos();
                    System.out.println("Datos guardados con exito!!!!!!!");
                }
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    public static void cargarDatos() {
        // Clientes
        try (BufferedReader br = new BufferedReader(new FileReader("clientes.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(";");
                clientes.add(new Cliente(p[0], p[1], p[2]));
            }
        } catch (IOException e) {
            System.out.println("No se encontró clientes.txt");
        }

        // Vehículos
        try (BufferedReader br = new BufferedReader(new FileReader("vehiculos.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(";");

                if (p[0].equals("COCHE")) {
                    Coche c = new Coche(p[1], p[2], p[3], p[5], Integer.parseInt(p[6]));
                    c.setDisponible(Boolean.parseBoolean(p[4]));
                    flota.add(c);

                } else if (p[0].equals("FURGONETA")) {
                    Furgoneta f = new Furgoneta(p[1], p[2], p[3], Boolean.parseBoolean(p[5]), Integer.parseInt(p[6]));
                    f.setDisponible(Boolean.parseBoolean(p[4]));
                    flota.add(f);
                }
            }
        } catch (IOException e) {
            System.out.println("No se encontró vehiculos.txt");
        }
    }

    public static void guardarDatos() {
        // Clientes
        try (PrintWriter pw = new PrintWriter(new FileWriter("clientes.txt"))) {
            for (Cliente c : clientes) {
                pw.println(c.getDni() + ";" + c.getNombre() + ";" + c.getTelefono());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar clientes.");
        }

        // Vehículos
        try (PrintWriter pw = new PrintWriter(new FileWriter("vehiculos.txt"))) {
            for (Vehiculo v : flota) {
                if (v instanceof Coche c) {
                    pw.println("COCHE;" + c.getMatricula() + ";" + c.getMarca() + ";" +
                            c.getModelo() + ";" + c.isDisponible() + ";" +
                            c.getTipo() + ";" + c.getNumPlazas());

                } else if (v instanceof Furgoneta f) {
                    pw.println("FURGONETA;" + f.getMatricula() + ";" + f.getMarca() + ";" +
                            f.getModelo() + ";" + f.isDisponible() + ";" +
                            f.isEsDeCarga() + ";" + f.getCapacidad());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al guardar vehículos.");
        }
    }

    public static void exportarTicket(Reserva r) {
        String nombreFichero = "reserva_" + r.getIdReserva() + ".txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreFichero))) {
            pw.println(r.generarLineaTicket());
            System.out.println("Ticket exportado: " + nombreFichero);
        } catch (IOException e) {
            System.out.println("Error al exportar el ticket.");
        }
    }

    public static void crearCliente() {
        System.out.print("DNI: ");
        String dni = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();
        clientes.add(new Cliente(dni, nombre, telefono));
        System.out.println("Cliente creado correctamente.");
    }

    public static void crearVehiculo() {
        System.out.print("Tipo (COCHE/FURGONETA): ");
        String tipo = scanner.nextLine().toUpperCase();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        if (tipo.equals("COCHE")) {
            System.out.print("Tipo de coche (Pequeño/Familiar/Deportivo): ");
            String tipoCoche = scanner.nextLine();
            System.out.print("Número de plazas (2-7): ");
            int plazas = Integer.parseInt(scanner.nextLine());
            flota.add(new Coche(matricula, marca, modelo, tipoCoche, plazas));
        } else if (tipo.equals("FURGONETA")) {
            System.out.print("¿Es de carga? (true/false): ");
            boolean esCarga = Boolean.parseBoolean(scanner.nextLine());
            System.out.print("Capacidad (kg si carga, personas si pasajeros): ");
            int capacidad = Integer.parseInt(scanner.nextLine());
            flota.add(new Furgoneta(matricula, marca, modelo, esCarga, capacidad));
        } else {
            System.out.println("Tipo no reconocido.");
            return;
        }
        System.out.println("Vehículo creado correctamente.");
    }

    public static Cliente buscarCliente(String dni) {
        for (Cliente c : clientes) {
            if (c.getDni().equalsIgnoreCase(dni)) return c;
        }
        return null;
    }

    public static Vehiculo buscarVehiculo(String matricula) {
        for (Vehiculo v : flota) {
            if (v.getMatricula().equalsIgnoreCase(matricula)) return v;
        }
        return null;
    }

    public static void listarVehiculosDisponibles() {
        System.out.println("--- Vehículos disponibles ---");
        boolean hayAlguno = false;
        for (Vehiculo v : flota) {
            if (v.isDisponible()) {
                System.out.println(v);
                hayAlguno = true;
            }
        }
        if (!hayAlguno) System.out.println("No hay vehículos disponibles.");
    }

    public static void realizarReserva(Cliente c, Vehiculo v, LocalDate fInicio, LocalDate fFin) {
        v.setDisponible(false);
        contadorReservas++;
        Reserva reserva = new Reserva(contadorReservas, c, v, fInicio, fFin);
        exportarTicket(reserva);
        System.out.println("Reserva realizada con éxito. ID: R" + contadorReservas);
    }

    public static int mostrarMenu() {
        System.out.println("===== JAVADRIVE =====");
        System.out.println("1. Crear cliente");
        System.out.println("2. Crear vehículo");
        System.out.println("3. Listar vehículos disponibles");
        System.out.println("4. Realizar reserva");
        System.out.println("0. Salir");
        System.out.print("Selecciona una opción: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void pedirDatosReserva() {
        System.out.print("DNI del cliente: ");
        String dni = scanner.nextLine();
        Cliente cliente = buscarCliente(dni);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        System.out.print("Matrícula del vehículo: ");
        String matricula = scanner.nextLine();
        Vehiculo vehiculo = buscarVehiculo(matricula);
        if (vehiculo == null || !vehiculo.isDisponible()) {
            System.out.println("Vehículo no encontrado o no disponible.");
            return;
        }

        System.out.print("Fecha de recogida (YYYY-MM-DD): ");
        LocalDate fInicio = LocalDate.parse(scanner.nextLine());
        System.out.print("Fecha de devolución (YYYY-MM-DD): ");
        LocalDate fFin = LocalDate.parse(scanner.nextLine());

        realizarReserva(cliente, vehiculo, fInicio, fFin);
    }
}