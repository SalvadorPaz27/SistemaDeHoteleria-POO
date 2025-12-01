/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class ServicioAdicional {
    
    // Atributos privados según especificación
    private String id;
    private String nombre;
    private String descripcion;
    private double precioVenta;
    private double costoOperativo;
    private TipoCobro tipoCobro;
    private CategoriaServicio categoria;
    private boolean estado; // true = Activo, false = Inactivo

    // Constructor completo
    public ServicioAdicional(String id, String nombre, String descripcion, double precioVenta, 
                             double costoOperativo, TipoCobro tipoCobro, CategoriaServicio categoria) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
        this.costoOperativo = costoOperativo;
        this.tipoCobro = tipoCobro;
        this.categoria = categoria;
        this.estado = true; // Por defecto activo al crearse
    }

    // --- MÉTODOS DE CÁLCULO Y LÓGICA ---

    public double calcularCostoTotal(double cantidad) {
        // Calcula cuánto le cuesta al huésped usar este servicio 'n' veces
        return this.precioVenta * cantidad;
    }

    public double calcularMargenGananciaUnitario() {
        // Diferencia entre precio de venta y lo que cuesta ofrecerlo
        return this.precioVenta - this.costoOperativo;
    }

    public double determinarRentabilidad() {
        // Retorna el porcentaje de rentabilidad
        if (costoOperativo == 0) return 100.0; // Evitar división por cero
        return ((precioVenta - costoOperativo) / costoOperativo) * 100;
    }

    public void actualizarPrecioVenta(double nuevoPrecio) {
        if (nuevoPrecio >= 0) {
            this.precioVenta = nuevoPrecio;
            System.out.println("Precio actualizado a: S/." + nuevoPrecio);
        } else {
            System.out.println("Error: El precio no puede ser negativo.");
        }
    }

    public void actualizarCostoOperativo(double nuevoCosto) {
        if (nuevoCosto >= 0) {
            this.costoOperativo = nuevoCosto;
        }
    }

    public void cambiarEstado(boolean nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("El servicio ahora está: " + (estado ? "ACTIVO" : "INACTIVO"));
    }

    public String obtenerEtiquetaCobro() {
        // Devuelve un String amigable para la interfaz
        switch (tipoCobro) {
            case POR_UNIDAD: return " / unidad";
            case POR_PERSONA: return " / persona";
            case POR_HORA: return " / hora";
            case POR_DIA: return " / día";
            case COSTO_FIJO: return " (tarifa plana)";
            default: return "";
        }
    }

    public String obtenerDescripcionCompleta() {
        return id + " - " + nombre + " [" + categoria + "]: " + descripcion + 
               " | Precio: S/." + precioVenta + obtenerEtiquetaCobro();
    }

    public void aplicarDescuento(double porcentajeDescuento) {
        // Aplica un descuento al precio de venta actual (ej: 0.10 para 10%)
        if (porcentajeDescuento > 0 && porcentajeDescuento <= 1) {
            double descuento = this.precioVenta * porcentajeDescuento;
            this.precioVenta -= descuento;
            System.out.println("Se aplicó un descuento. Nuevo precio: " + this.precioVenta);
        }
    }

    // Getters básicos necesarios para otras clases (como Facturación)
    public String getNombre() { return nombre; }
    public double getPrecioVenta() { return precioVenta; }
    public boolean isActivo() { return estado; }
}