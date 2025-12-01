/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class ConsumoHuesped {
    
    private String idConsumo;
    private ServicioAdicional servicio;
    private int cantidad;
    private double precioUnitario;

    // Constructor
    public ConsumoHuesped(String idConsumo, ServicioAdicional servicio, int cantidad) {
        this.idConsumo = idConsumo;
        this.servicio = servicio;
        this.cantidad = cantidad;
        
        // Lógica de negocio importante:
        // Capturamos el precio actual del servicio para "congelarlo".
        // Si mañana sube el precio del servicio, este consumo histórico no debe cambiar.
        this.precioUnitario = servicio.getPrecioVenta();
    }

    // --- MÉTODOS SOLICITADOS ---

    public double calcularTotal() {
        return this.cantidad * this.precioUnitario;
    }

    public void mostrarDatos() {
        System.out.println("--- Detalle de Consumo ---");
        System.out.println("ID Consumo: " + idConsumo);
        System.out.println("Servicio: " + servicio.getNombre()); // Asumiendo que ServicioAdicional tiene getNombre()
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio Unitario: S/." + precioUnitario);
        System.out.println("Total Línea: S/." + calcularTotal());
    }
    
    // Getters necesarios para que la clase Estadia pueda sumar los totales
    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public ServicioAdicional getServicio() {
        return servicio;
    }
}