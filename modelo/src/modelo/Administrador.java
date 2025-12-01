package modelo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class Administrador extends Empleado implements IGestionRecepcion {

    // Atributo propio: Colección de permisos únicos (no duplicados)
    private Set<PermisoAdministrador> permisosEspeciales;

    // Constructor Maestro: Recibe TODO lo de Persona + Empleado + Inicializa permisos
    public Administrador(String dni, String nombres, String apellido1, String apellido2, 
                         String numero, Date fechaNacimiento, GrupoSanguineo grupoSanguineo, 
                         String correo, Genero genero, String direccion, 
                         String nacionalidad, EstadoCivil estadoCivil,
                         String idEmpleado, String usuario, String contraseñaHash, 
                         Date fechaInicioContrato, double salario, Turno turno) {
        
        // 1. Llamar al constructor padre (Empleado)
        // Nota: El Rol se fija automáticamente como ADMINISTRADOR
        super(dni, nombres, apellido1, apellido2, numero, fechaNacimiento, 
              grupoSanguineo, correo, genero, direccion, nacionalidad, estadoCivil, 
              idEmpleado, usuario, contraseñaHash, fechaInicioContrato, salario, 
              Rol.ADMINISTRADOR, turno);
        
        // 2. Inicializar la lista de permisos
        this.permisosEspeciales = new HashSet<>();
    }

    // --- IMPLEMENTACIÓN DEL MÉTODO ABSTRACTO DE EMPLEADO ---
    @Override
    public void realizarTareaPrincipal() {
        System.out.println("ADMINISTRADOR: Supervisando operaciones generales y configurando el sistema.");
    }

    // --- MÉTODOS DE GESTIÓN (Propios del Administrador) ---

    public void registrarEmpleado(Empleado nuevoEmpleado) {
        // Lógica simulada de base de datos
        System.out.println("Nuevo empleado registrado: " + nuevoEmpleado.obtenerNombreCompleto());
    }

    public void modificarEmpleado(Empleado empleado) {
        System.out.println("Datos del empleado " + empleado.getIdEmpleado() + " modificados.");
    }

    public void eliminarEmpleado(String idEmpleado) {
        System.out.println("Empleado con ID " + idEmpleado + " eliminado del sistema.");
    }

    public void registrarHabitacion(Habitacion nuevaHabitacion) {
        System.out.println("Nueva habitación registrada en el sistema.");
    }

    public void modificarHabitacion(Habitacion habitacion) {
        System.out.println("Habitación modificada.");
    }

    public void modificarTarifaHabitacion(Habitacion habitacion, double nuevoPrecio) {
        // Asumiendo que Habitacion tiene un método setTarifaBase
        // habitacion.setTarifaBase(nuevoPrecio); 
        System.out.println("Tarifa actualizada a: " + nuevoPrecio);
    }

    public void registrarServicio(ServicioAdicional nuevoServicio) {
        System.out.println("Nuevo servicio adicional registrado.");
    }

    public void actualizarServicio(ServicioAdicional servicio) {
        System.out.println("Servicio actualizado.");
    }

    public void generarReporteIngresos(Date fechaInicio, Date fechaFin) {
        System.out.println("Generando reporte de ingresos del " + fechaInicio + " al " + fechaFin + "...");
    }

    public void generarReporteOcupacion() {
        System.out.println("Generando reporte de ocupación actual...");
    }

    public void asignarTurnoTrabajo(Empleado empleado, Turno nuevoTurno) {
        empleado.establecerTurno(nuevoTurno);
        System.out.println("Se asignó el turno " + nuevoTurno + " al empleado " + empleado.obtenerNombreCompleto());
    }

    // --- MÉTODOS PARA GESTIONAR PERMISOS ---

    public void asignarPermiso(PermisoAdministrador permiso) {
        this.permisosEspeciales.add(permiso);
    }

    public void revocarPermiso(PermisoAdministrador permiso) {
        this.permisosEspeciales.remove(permiso);
    }

    public boolean verificarPermisos(PermisoAdministrador permiso) {
        return this.permisosEspeciales.contains(permiso);
    }

    // --- IMPLEMENTACIÓN DE LA INTERFAZ IGestionRecepcion ---
    // (Estos métodos son obligatorios porque la clase implementa la interfaz)

    @Override
    public void registrarHuesped(Huesped nuevoHuesped) {
        System.out.println("Admin registrando huésped: " + nuevoHuesped.obtenerNombreCompleto());
    }

    @Override
    public void crearReserva(Huesped huesped, Habitacion habitacion, Date[] rangoFechas) {
        System.out.println("Admin creando reserva para: " + huesped.obtenerNombreCompleto());
    }

    @Override
    public void registrarCheckIn(Reserva reserva) {
        System.out.println("Admin procesando Check-In.");
    }

    @Override
    public void registrarCheckOut(Estadia estadia) {
        System.out.println("Admin procesando Check-Out.");
    }

    @Override
    public ComprobantePago procesarPago(Estadia estadia, MetodoPago metodo) {
        System.out.println("Admin procesando pago con método: " + metodo);
        return null; // Retornaría un objeto ComprobantePago real
    }
}