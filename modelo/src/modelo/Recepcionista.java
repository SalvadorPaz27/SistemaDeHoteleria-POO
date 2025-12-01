package modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Recepcionista extends Empleado implements IGestionRecepcion {

    // Constructor que coincide con la estructura completa de Empleado y Persona
    public Recepcionista(String dni, String nombres, String apellido1, String apellido2, 
                         String numero, Date fechaNacimiento, GrupoSanguineo grupoSanguineo, 
                         String correo, Genero genero, String direccion, 
                         String nacionalidad, EstadoCivil estadoCivil,
                         String idEmpleado, String usuario, String contraseñaHash, 
                         Date fechaInicioContrato, double salario, Turno turno) {
        
        // Llamamos al constructor padre pasando explícitamente el Rol.RECEPCIONISTA
        super(dni, nombres, apellido1, apellido2, numero, fechaNacimiento, 
              grupoSanguineo, correo, genero, direccion, nacionalidad, estadoCivil, 
              idEmpleado, usuario, contraseñaHash, fechaInicioContrato, salario, 
              Rol.RECEPCIONISTA, turno);
    }

    // --- IMPLEMENTACIÓN DEL MÉTODO ABSTRACTO DE EMPLEADO ---
    @Override
    public void realizarTareaPrincipal() {
        System.out.println("RECEPCIONISTA: Atendiendo solicitudes en front-desk, realizando check-in/out y gestionando reservas.");
    }

    // --- MÉTODOS ESPECÍFICOS DE RECEPCIONISTA ---

    public void modificarHuesped(Huesped huesped) {
        // Lógica para actualizar datos en base de datos
        System.out.println("Datos del huésped " + huesped.obtenerNombreCompleto() + " actualizados.");
    }

    public Huesped buscarHuesped(String dni) {
        // Aquí iría la lógica de búsqueda en la lista de huéspedes del Hotel
        System.out.println("Buscando huésped con DNI: " + dni);
        return null; // Retorno simulado hasta tener la clase Hotel/Base de datos
    }

    public List<Habitacion> buscarHabitacionesDisponibles(TipoHabitacion tipo, Date fechaInicio, Date fechaFin) {
        System.out.println("Buscando habitaciones " + tipo + " disponibles entre " + fechaInicio + " y " + fechaFin);
        // Retornamos una lista vacía para que el código compile
        return new ArrayList<>(); 
    }

    public void cancelarReserva(Reserva reserva) {
        // reserva.setEstado(EstadoReserva.CANCELADA);
        System.out.println("Reserva cancelada exitosamente.");
    }

    public void registrarConsumo(Estadia estadia, ServicioAdicional servicio, int cantidad) {
        // estadia.agregarConsumo(...);
        System.out.println("Registrado consumo de " + cantidad + " unidades de " + servicio + " en la estadía.");
    }

    public double generarCuentaTotal(Estadia estadia) {
        System.out.println("Calculando cuenta total...");
        // return estadia.calcularTotal();
        return 0.0; // Retorno dummy
    }

    @Override
    public void registrarHuesped(Huesped nuevoHuesped) {
        System.out.println("Recepcionista registrando nuevo huésped: " + nuevoHuesped.obtenerNombreCompleto());
    }

    @Override
    public void crearReserva(Huesped huesped, Habitacion habitacion, Date[] rangoFechas) {
        System.out.println("Recepcionista creando reserva para la habitación.");
    }

    @Override
    public void registrarCheckIn(Reserva reserva) {
        System.out.println("Recepcionista ejecutando Check-In. Entregando llaves.");
        // Aquí se cambiaría el estado de la reserva y se crearía la Estadía
    }

    @Override
    public void registrarCheckOut(Estadia estadia) {
        System.out.println("Recepcionista ejecutando Check-Out. Verificando habitación.");
    }

    @Override
    public ComprobantePago procesarPago(Estadia estadia, MetodoPago metodo) {
        System.out.println("Recepcionista cobrando estadía mediante " + metodo);
        return null; // Retornaría el objeto Factura o Boleta
    }
}