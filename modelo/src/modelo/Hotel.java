/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Hotel {
    
    private String nombre;
    private String direccion;
    
    // Listas para almacenar toda la información del sistema (Agregación)
    private List<Habitacion> habitaciones;
    private List<Empleado> empleados;
    private List<Huesped> huespedes;
    private List<ServicioAdicional> servicios;
    private List<Reserva> reservas;
    private List<Estadia> estadias;

    // Constructor
    public Hotel(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        
        // Inicializamos las listas vacías
        this.habitaciones = new ArrayList<>();
        this.empleados = new ArrayList<>();
        this.huespedes = new ArrayList<>();
        this.servicios = new ArrayList<>();
        this.reservas = new ArrayList<>();
        this.estadias = new ArrayList<>();
    }

    // --- MÉTODOS DE REGISTRO (Altas) ---

    public void registrarHuesped(Huesped huesped) {
        this.huespedes.add(huesped);
        System.out.println("Huésped registrado: " + huesped.obtenerNombreCompleto());
    }

    public void registrarEmpleado(Empleado empleado) {
        this.empleados.add(empleado);
        System.out.println("Empleado registrado: " + empleado.obtenerNombreCompleto());
    }

    public void registrarHabitacion(Habitacion habitacion) {
        this.habitaciones.add(habitacion);
        System.out.println("Habitación " + habitacion.getNumero() + " agregada al sistema.");
    }

    public void registrarServicio(ServicioAdicional servicio) {
        this.servicios.add(servicio);
        System.out.println("Servicio '" + servicio.getNombre() + "' disponible.");
    }
    
    // Método para agregar reservas
    public void agregarReserva(Reserva reserva) {
        this.reservas.add(reserva);
    }

    // --- MÉTODOS DE BÚSQUEDA Y LÓGICA DE NEGOCIO ---

    public List<Habitacion> buscarHabitacionesDisponibles(Date fechaInicio, Date fechaFin, TipoHabitacion tipo) {
        List<Habitacion> disponibles = new ArrayList<>();
        
        System.out.println("Buscando habitaciones tipo " + tipo + " libres...");
        
        // 1. Recorremos todas las habitaciones del hotel
        for (Habitacion hab : habitaciones) {
            
            // Filtro básico: debe ser del tipo solicitado y estar activa (no en mantenimiento)
            // Nota: Aquí podrías añadir hab.getTipo() == tipo si tuvieras el getter
            if (hab.getEstado() != EstadoHabitacion.MANTENIMIENTO) {
                
                boolean estaOcupada = false;
                
                // 2. Verificamos si choca con alguna reserva existente
                for (Reserva res : reservas) {
                    if (res.getHabitacion() == hab) {
                        // Aquí iría la lógica de fechas (overlap)
                        // Por ahora simplificado
                    }
                }
                
                // 3. Si no está ocupada, la agregamos a la lista de resultados
                if (!estaOcupada) {
                    disponibles.add(hab);
                }
            }
        }
        return disponibles;
    }

    // --- MÉTODOS DE REPORTES ---

    public void generarReporteIngresos(Date fechaInicio, Date fechaFin) {
        System.out.println("--- Reporte de Ingresos ---");
        System.out.println("Periodo: " + fechaInicio + " - " + fechaFin);
        double total = 0;
        // Simulamos cálculo
        System.out.println("Ingresos Totales (Simulado): S/." + total);
    }

    public void generarReporteOcupacion() {
        System.out.println("--- Reporte de Ocupación Actual ---");
        int ocupadas = 0;
        int total = habitaciones.size();
        
        for (Habitacion h : habitaciones) {
            if (h.getEstado() == EstadoHabitacion.OCUPADA) {
                ocupadas++;
            }
        }
        
        System.out.println("Habitaciones Ocupadas: " + ocupadas + "/" + total);
        if (total > 0) {
            double porcentaje = (double) ocupadas / total * 100;
            System.out.println("Porcentaje de Ocupación: " + String.format("%.2f", porcentaje) + "%");
        }
    }
    
    // --- GETTERS (Acceso a listas) ---
    public List<Habitacion> getHabitaciones() { return habitaciones; }
    public List<Huesped> getHuespedes() { return huespedes; }
    public List<Empleado> getEmpleados() { return empleados; }
    
    // EL GETTER QUE FALTABA:
    public List<Reserva> getReservas() { return reservas; }
}