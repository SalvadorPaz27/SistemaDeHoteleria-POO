package modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Huesped extends Persona {
    
    // Atributos propios de Huesped
    private String idHuesped;
    private Date fechaRegistro;
    private TipoHuesped tipoHuesped;
    private MetodoPago metodoPago;
    private List<Estadia> historial;     // Requiere clase Estadia
    private Habitacion habitacionActual; // Requiere clase Habitacion
    private boolean tieneReserva;
    private boolean admitido;
    
    // Atributo auxiliar para la lógica de fidelidad
    private int puntosFidelidad;

    // Constructor: Pide datos de Persona + datos básicos de Huesped
    public Huesped(String dni, String nombres, String apellido1, String apellido2, 
                   String numero, Date fechaNacimiento, GrupoSanguineo grupoSanguineo, 
                   String correo, Genero genero, String direccion, 
                   String nacionalidad, EstadoCivil estadoCivil,
                   String idHuesped, Date fechaRegistro, TipoHuesped tipoHuesped, MetodoPago metodoPago) {
        
        // 1. Enviamos los datos comunes a la clase padre (Persona)
        super(dni, nombres, apellido1, apellido2, numero, fechaNacimiento, 
              grupoSanguineo, correo, genero, direccion, nacionalidad, estadoCivil);
        
        // 2. Inicializamos los datos propios del Huesped
        this.idHuesped = idHuesped;
        this.fechaRegistro = fechaRegistro;
        this.tipoHuesped = tipoHuesped;
        this.metodoPago = metodoPago;
        
        // 3. Inicializamos listas y valores por defecto
        this.historial = new ArrayList<>(); // Lista vacía lista para usarse
        this.tieneReserva = false;
        this.admitido = false;
        this.puntosFidelidad = 0;
        this.habitacionActual = null;
    }

    // --- MÉTODOS DE NEGOCIO ---

    public int calcularPuntosFidelidad() {
        return this.puntosFidelidad;
    }

    public void acumularPuntos(int cantidad) {
        if (cantidad > 0) {
            this.puntosFidelidad += cantidad;
            System.out.println("Se acumularon " + cantidad + " puntos. Total: " + puntosFidelidad);
        }
    }

    public List<Estadia> obtenerHistorialEstadias() {
        return this.historial;
    }

    public boolean tieneReservaActiva() {
        return this.tieneReserva;
    }

    public void cambiarTipoHuesped(TipoHuesped nuevoTipo) {
        this.tipoHuesped = nuevoTipo;
        System.out.println("El tipo de huésped ha sido actualizado a: " + nuevoTipo);
    }

    public void actualizarMetodoPago(MetodoPago nuevoMetodo) {
        this.metodoPago = nuevoMetodo;
    }

    // Requiere que la clase Reserva exista
    public void cancelarReserva(Reserva reserva) {
        if (reserva != null) {
            // Lógica simulada: marcar reserva como cancelada
            // reserva.setEstado(EstadoReserva.CANCELADA); 
            this.tieneReserva = false;
            System.out.println("Reserva cancelada para el huésped " + this.obtenerNombreCompleto());
        }
    }

    public void mostrarDatosHuesped() {
        // Reutilizamos el mostrarDatos() de la clase padre Persona
        super.mostrarDatos(); 
        System.out.println("--- Información de Huésped ---");
        System.out.println("ID Huésped: " + idHuesped);
        System.out.println("Fecha Registro: " + fechaRegistro);
        System.out.println("Tipo: " + tipoHuesped);
        System.out.println("Método Pago Preferido: " + metodoPago);
        System.out.println("Puntos Fidelidad: " + puntosFidelidad);
        System.out.println("Tiene Reserva Activa: " + (tieneReserva ? "Sí" : "No"));
    }

    // --- GETTERS Y SETTERS NECESARIOS ---
    
    public String getIdHuesped() { return idHuesped; }
    public void setIdHuesped(String idHuesped) { this.idHuesped = idHuesped; }

    public Habitacion getHabitacionActual() { return habitacionActual; }
    public void setHabitacionActual(Habitacion habitacionActual) { this.habitacionActual = habitacionActual; }

    public boolean isAdmitido() { return admitido; }
    public void setAdmitido(boolean admitido) { this.admitido = admitido; }
}