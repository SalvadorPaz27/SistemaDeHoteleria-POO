/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;

public class ComprobantePago {
    
    // Atributos protegidos para permitir herencia (Boleta/Factura)
    protected String idComprobante;
    protected Estadia estadia;
    protected double montoBase;
    protected double impuestos;
    protected double montoTotal;
    protected Date fechaEmision;
    protected MetodoPago metodoPago;

    // Constructor
    public ComprobantePago(String idComprobante, Estadia estadia, MetodoPago metodoPago) {
        this.idComprobante = idComprobante;
        this.estadia = estadia;
        this.metodoPago = metodoPago;
        this.fechaEmision = new Date(); // Se emite con la fecha actual
    }

    // --- MÉTODOS DE NEGOCIO ---

    public void generarComprobante() {
        // 1. Obtenemos el total a pagar desde la estadía
        // Asumimos que estadia.calcularTotal() devuelve el valor neto de los servicios + alojamiento
        this.montoBase = estadia.calcularTotal();
        
        // 2. Calculamos impuestos
        this.impuestos = calcularImpuestos();
        
        // 3. Calculamos el total final
        this.montoTotal = this.montoBase + this.impuestos;
        
        System.out.println("Comprobante " + idComprobante + " generado exitosamente.");
    }

    public double calcularImpuestos() {
        // Lógica estándar: 18% de IGV (Perú) sobre la base imponible
        // Si fuera Boleta o Factura, este método podría sobreescribirse
        return this.montoBase * 0.18;
    }

    public void mostrarDatos() {
        System.out.println("=== COMPROBANTE DE PAGO ===");
        System.out.println("ID: " + idComprobante);
        System.out.println("Fecha Emisión: " + fechaEmision);
        System.out.println("Huésped (Titular de Reserva): " + "N/A"); // Requiere acceso a Reserva -> Huésped
        System.out.println("Método de Pago: " + metodoPago);
        System.out.println("---------------------------");
        System.out.println("Subtotal (Base): S/." + String.format("%.2f", montoBase));
        System.out.println("Impuestos (18%): S/." + String.format("%.2f", impuestos));
        System.out.println("TOTAL A PAGAR:   S/." + String.format("%.2f", montoTotal));
        System.out.println("===========================");
    }
    
    // Getters necesarios
    public double getMontoTotal() { return montoTotal; }
    public String getIdComprobante() { return idComprobante; }
}