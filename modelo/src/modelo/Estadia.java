/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Estadia {

    private String idEstadia;
    private Reserva reserva; // Relación 1 a 1
    private Date fechaCheckIn;
    private Date fechaCheckOut;
    private List<ConsumoHuesped> consumos; // Composición 1 a muchos
    private EstadoEstadia estado;

    public Estadia(String idEstadia, Reserva reserva, Date fechaCheckIn) {
        this.idEstadia = idEstadia;
        this.reserva = reserva;
        this.fechaCheckIn = fechaCheckIn;
        this.consumos = new ArrayList<>();
        this.estado = EstadoEstadia.EN_CURSO;
    }

    // --- MÉTODOS DE NEGOCIO ---

    public void registrarCheckIn(Date fecha) {
        this.fechaCheckIn = fecha;
        this.estado = EstadoEstadia.EN_CURSO;
        System.out.println("Check-In registrado el: " + fecha);
        
        // Lógica adicional: Marcar la habitación de la reserva como OCUPADA
        // if (reserva.getHabitacion() != null) {
        //     reserva.getHabitacion().cambiarEstado(EstadoHabitacion.OCUPADA);
        // }
    }

    public void registrarCheckOut(Date fecha) {
        this.fechaCheckOut = fecha;
        this.estado = EstadoEstadia.FINALIZADA;
        System.out.println("Check-Out registrado el: " + fecha);
        
        // Lógica adicional: Liberar habitación o marcarla para limpieza
        // if (reserva.getHabitacion() != null) {
        //     reserva.getHabitacion().cambiarEstado(EstadoHabitacion.LIMPIEZA);
        // }
    }

    public void agregarConsumo(ConsumoHuesped consumo) {
        this.consumos.add(consumo);
        System.out.println("Consumo agregado a la estadía " + idEstadia);
    }

    public double calcularTotal() {
        double totalConsumos = 0;
        for (ConsumoHuesped c : consumos) {
            totalConsumos += c.calcularTotal();
        }

        // Calcular costo de alojamiento (días * tarifa habitación)
        // Nota: Esto requiere que Reserva tenga acceso a la Habitación y esta a su tarifa
        double totalAlojamiento = 0;
        
        if (fechaCheckOut != null && fechaCheckIn != null) {
            long diferenciaEnMillies = fechaCheckOut.getTime() - fechaCheckIn.getTime();
            long dias = TimeUnit.DAYS.convert(diferenciaEnMillies, TimeUnit.MILLISECONDS);
            if (dias == 0) dias = 1; // Mínimo se cobra 1 día
            
            // Suponiendo que podemos acceder a la tarifa desde la reserva:
            // totalAlojamiento = reserva.getHabitacion().getTarifaBase() * dias;
            
            // Como no tenemos el código de Reserva visible aquí, dejo el placeholder:
            // System.out.println("Costo alojamiento por " + dias + " noches: " + totalAlojamiento);
        }

        return totalAlojamiento + totalConsumos;
    }

    public void mostrarDatos() {
        System.out.println("=== Detalle de Estadía ===");
        System.out.println("ID: " + idEstadia);
        System.out.println("Estado: " + estado);
        System.out.println("Check-In: " + fechaCheckIn);
        System.out.println("Check-Out: " + (fechaCheckOut != null ? fechaCheckOut : "Pendiente"));
        
        System.out.println("--- Consumos Adicionales ---");
        if (consumos.isEmpty()) {
            System.out.println("No hay consumos registrados.");
        } else {
            for (ConsumoHuesped c : consumos) {
                c.mostrarDatos();
            }
        }
        System.out.println("Total Estimado: S/." + calcularTotal());
    }
    
    // Getters necesarios
    public EstadoEstadia getEstado() { return estado; }
}