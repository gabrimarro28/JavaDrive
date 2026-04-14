import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {
    private int idReserva;
    private Cliente cliente;
    private Vehiculo vehiculo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    public Reserva(int idReserva, Cliente cliente, Vehiculo vehiculo, LocalDate fechaInicio, LocalDate fechaFin) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public int getIdReserva() { return idReserva; }
    public Cliente getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }

    public String generarLineaTicket() {
        long dias = ChronoUnit.DAYS.between(fechaInicio, fechaFin);
        return "==================================================\n" +
                "         CONTRATO DE ALQUILER - JAVADRIVE\n" +
                "==================================================\n" +
                "ID RESERVA: R" + idReserva + "\n" +
                "FECHA EMISIÓN: " + LocalDate.now() + "\n" +
                "--------------------------------------------------\n" +
                "DATOS DEL CLIENTE:\n" +
                "Nombre: " + cliente.getNombre() + "\n" +
                "DNI: " + cliente.getDni() + "\n" +
                "Teléfono: " + cliente.getTelefono() + "\n" +
                "--------------------------------------------------\n" +
                "DATOS DEL VEHÍCULO:\n" +
                "Marca y Modelo: " + vehiculo.getMarca() + " " + vehiculo.getModelo() + "\n" +
                "Matrícula: " + vehiculo.getMatricula() + "\n" +
                "Detalles: " + vehiculo.obtenerDetalles() + "\n" +
                "--------------------------------------------------\n" +
                "PERIODO DE ALQUILER:\n" +
                "Fecha de recogida: " + fechaInicio + "\n" +
                "Fecha de devolución: " + fechaFin + "\n" +
                "Total días: " + dias + "\n" +
                "--------------------------------------------------\n" +
                "ESTADO: Confirmado y Pendiente de pago\n" +
                "Firma del cliente:          Firma JavaDrive:\n" +
                "____________________        ____________________\n" +
                "==================================================";
    }

}