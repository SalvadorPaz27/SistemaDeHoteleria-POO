/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;

public class PersonalDeServicio extends Empleado {

    private AreaServicio areaAsignada;

    // Constructor que coincide con la estructura completa de Empleado y Persona
    public PersonalDeServicio(String dni, String nombres, String apellido1, String apellido2, 
                              String numero, Date fechaNacimiento, GrupoSanguineo grupoSanguineo, 
                              String correo, Genero genero, String direccion, 
                              String nacionalidad, EstadoCivil estadoCivil,
                              String idEmpleado, String usuario, String contraseñaHash, 
                              Date fechaInicioContrato, double salario, Turno turno,
                              AreaServicio areaAsignada) {
        
        // Llamamos al constructor padre pasando explícitamente el Rol.SERVICIO
        super(dni, nombres, apellido1, apellido2, numero, fechaNacimiento, 
              grupoSanguineo, correo, genero, direccion, nacionalidad, estadoCivil, 
              idEmpleado, usuario, contraseñaHash, fechaInicioContrato, salario, 
              Rol.SERVICIO, turno);
        
        this.areaAsignada = areaAsignada;
    }

    // --- IMPLEMENTACIÓN DEL MÉTODO ABSTRACTO DE EMPLEADO ---
    @Override
    public void realizarTareaPrincipal() {
        System.out.println("PERSONAL DE SERVICIO: Realizando labores de " + areaAsignada + " y mantenimiento.");
    }

    // --- MÉTODOS ESPECÍFICOS ---

    public void cambiarEstadoHabitacion(Habitacion habitacion, EstadoHabitacion nuevoEstado) {
        habitacion.cambiarEstado(nuevoEstado);
        System.out.println("El personal " + this.nombres + " cambió la habitación " + 
                           habitacion.getNumero() + " al estado: " + nuevoEstado);
    }

    public void reportarAveria(Habitacion habitacion, String descripcion) {
        // En un sistema real, esto guardaría un registro en una tabla de incidencias
        System.out.println("AVERÍA REPORTADA en Habitación " + habitacion.getNumero() + ": " + descripcion);
        habitacion.cambiarEstado(EstadoHabitacion.MANTENIMIENTO);
    }

    public void atenderSolicitud(Habitacion habitacion, ServicioAdicional servicio) {
        System.out.println("Atendiendo solicitud de: " + servicio.getNombre() + 
                           " para la habitación " + habitacion.getNumero());
    }

    // Getter y Setter para el área
    public AreaServicio getAreaAsignada() {
        return areaAsignada;
    }

    public void setAreaAsignada(AreaServicio areaAsignada) {
        this.areaAsignada = areaAsignada;
    }
}