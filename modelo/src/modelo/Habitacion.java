package modelo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Habitacion {
    
    // Atributos según el documento
    private String id;
    private String numero; // Cambiado de int a String
    private int piso;
    private TipoHabitacion tipoHabitacion;
    private List<Cama> camas; // Relación de composición
    private double temperaturaAmbiente;
    private double area;
    private Set<Comodidades> comodidades; // Colección sin duplicados
    private double tarifaBase;
    private boolean accesibilidad;
    private EstadoHabitacion estado;
    private boolean sistAntiIncendio;

    // Constructor Completo
    public Habitacion(String id, String numero, int piso, TipoHabitacion tipoHabitacion, 
                      double temperaturaAmbiente, double area, double tarifaBase, 
                      boolean accesibilidad, boolean sistAntiIncendio) {
        this.id = id;
        this.numero = numero;
        this.piso = piso;
        this.tipoHabitacion = tipoHabitacion;
        this.temperaturaAmbiente = temperaturaAmbiente;
        this.area = area;
        this.tarifaBase = tarifaBase;
        this.accesibilidad = accesibilidad;
        this.sistAntiIncendio = sistAntiIncendio;
        
        // Inicialización de colecciones y estado por defecto
        this.camas = new ArrayList<>();
        this.comodidades = new HashSet<>();
        this.estado = EstadoHabitacion.DISPONIBLE; // Estado inicial lógico
    }

    // --- MÉTODOS DE NEGOCIO ---

    public void cambiarEstado(EstadoHabitacion nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("La habitación " + numero + " ahora está: " + estado);
    }

    public int calcularCapacidadMaxima() {
        int capacidadTotal = 0;
        for (Cama cama : camas) {
            capacidadTotal += cama.getCapacidad();
        }
        return capacidadTotal;
    }

    public double calcularTarifaPorNoche(int noches) {
        return this.tarifaBase * noches;
    }

    public double calcularTarifaMensual() {
        // Asumiendo un mes comercial de 30 días o tarifa especial
        return this.tarifaBase * 30; 
    }

    public void cambiarAccesibilidad(boolean valor) {
        this.accesibilidad = valor;
    }

    public void cambiarTipoHabitacion(TipoHabitacion tipo) {
        this.tipoHabitacion = tipo;
    }

    public void cambiarTarifaBase(double nuevaTarifa) {
        this.tarifaBase = nuevaTarifa;
    }

    public void activarSistAntiIncendio(boolean valor) {
        this.sistAntiIncendio = valor;
        System.out.println("Sistema anti-incendios " + (valor ? "ACTIVADO" : "DESACTIVADO") + " en hab " + numero);
    }

    // Gestión de Camas (Composición)
    public void agregarCama(Cama cama) {
        this.camas.add(cama);
    }

    public void removerCama(Cama cama) {
        this.camas.remove(cama);
    }
    
    // Gestión de Comodidades
    public void agregarComodidad(Comodidades comodidad) {
        this.comodidades.add(comodidad);
    }

    public void mostrarDatos() {
        System.out.println("=== Detalle Habitación " + numero + " ===");
        System.out.println("ID: " + id + " | Piso: " + piso);
        System.out.println("Tipo: " + tipoHabitacion);
        System.out.println("Estado: " + estado);
        System.out.println("Tarifa Base: S/." + tarifaBase);
        System.out.println("Area: " + area + "m2 | Temp: " + temperaturaAmbiente + "°C");
        System.out.println("Capacidad Máxima: " + calcularCapacidadMaxima() + " personas");
        System.out.println("Accesible: " + (accesibilidad ? "Sí" : "No"));
        System.out.println("Sist. Incendios: " + (sistAntiIncendio ? "On" : "Off"));
        
        System.out.println("--- Comodidades ---");
        for (Comodidades c : comodidades) {
            System.out.print(c + " ");
        }
        System.out.println("\n--- Camas ---");
        for (Cama c : camas) {
            System.out.println("- " + c.getDescripcion());
        }
    }
    
    // Getters necesarios para otras clases (Reservas, etc.)
    public String getNumero() { return numero; }
    public double getTarifaBase() { return tarifaBase; }
    public EstadoHabitacion getEstado() { return estado; }
}