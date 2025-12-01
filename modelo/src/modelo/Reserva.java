/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class Reserva {

    private String idReserva;
    private Huesped huesped;
    private Habitacion habitacion;
    private Date fechaInicio;
    private Date fechaFin;
    private EstadoReserva estado;

    // Constructor solicitado (Genera ID automático)
    public Reserva(Huesped huesped, Habitacion habitacion, Date fechaInicio, Date fechaFin) {
        // Generamos un ID aleatorio corto para simular el sistema
        this.idReserva = "RES-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        this.huesped = huesped;
        this.habitacion = habitacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = EstadoReserva.CONFIRMADA; // Asumimos confirmada al crearla, o PENDIENTE
    }

    // --- MÉTODOS DE NEGOCIO ---

    public void cancelarReserva() {
        if (this.estado != EstadoReserva.FINALIZADA) {
            this.estado = EstadoReserva.CANCELADA;
            System.out.println("La reserva " + idReserva + " ha sido CANCELADA.");
            
            // Lógica opcional: Liberar la habitación si estaba marcada como reservada
            // if (habitacion != null) habitacion.cambiarEstado(EstadoHabitacion.DISPONIBLE);
        } else {
            System.out.println("No se puede cancelar una reserva que ya finalizó.");
        }
    }

    public void modificarFechas(Date nuevaFechaInicio, Date nuevaFechaFin) {
        // Validar que la fecha de fin sea posterior a la de inicio
        if (nuevaFechaFin.after(nuevaFechaInicio)) {
            this.fechaInicio = nuevaFechaInicio;
            this.fechaFin = nuevaFechaFin;
            System.out.println("Fechas de reserva actualizadas correctamente.");
        } else {
            System.out.println("Error: La fecha de fin debe ser posterior a la de inicio.");
        }
    }

    public int obtenerDuracion() {
        if (fechaInicio == null || fechaFin == null) return 0;
        
        long diferenciaEnMillies = fechaFin.getTime() - fechaInicio.getTime();
        long dias = TimeUnit.DAYS.convert(diferenciaEnMillies, TimeUnit.MILLISECONDS);
        
        return (int) dias;
    }

    public void mostrarDatos() {
        System.out.println("=== Detalle de Reserva ===");
        System.out.println("ID: " + idReserva);
        System.out.println("Huésped: " + (huesped != null ? huesped.obtenerNombreCompleto() : "No asignado"));
        System.out.println("Habitación: " + (habitacion != null ? habitacion.getNumero() : "No asignada"));
        System.out.println("Fechas: Del " + fechaInicio + " al " + fechaFin);
        System.out.println("Duración: " + obtenerDuracion() + " noches");
        System.out.println("Estado: " + estado);
    }
    
    // --- GETTERS NECESARIOS PARA OTRAS CLASES (Como Estadia) ---
    public Habitacion getHabitacion() { return habitacion; }
    public String getIdReserva() { return idReserva; }
    public Huesped getHuesped() { return huesped; }
}