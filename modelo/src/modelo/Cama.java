package modelo;

public class Cama {
    
    // Atributos definidos en tu especificación
    private TipoCama tipo;
    private boolean litera;
    private Frazada frazada;
    private Colchon colchon;

    // Constructor para inicializar todo
    public Cama(TipoCama tipo, boolean litera, Frazada frazada, Colchon colchon) {
        this.tipo = tipo;
        this.litera = litera;
        this.frazada = frazada;
        this.colchon = colchon;
    }

    // --- MÉTODOS SOLICITADOS ---

    public void cambiarTipo(TipoCama nuevoTipo) {
        this.tipo = nuevoTipo;
        System.out.println("Tipo de cama actualizado a: " + nuevoTipo);
    }

    public void establecerLitera(boolean valor) {
        this.litera = valor;
    }

    public void cambiarFrazada(Frazada nuevaFrazada) {
        this.frazada = nuevaFrazada;
        System.out.println("Frazada cambiada a: " + nuevaFrazada);
    }

    public void cambiarColchon(Colchon nuevoColchon) {
        this.colchon = nuevoColchon;
        System.out.println("Colchón cambiado a: " + nuevoColchon);
    }

    public void mostrarDatos() {
        System.out.println("--- Detalles de la Cama ---");
        System.out.println("Tipo: " + tipo);
        System.out.println("Es litera: " + (litera ? "Sí" : "No"));
        System.out.println("Material Frazada: " + frazada);
        System.out.println("Tipo Colchón: " + colchon);
    }

    // --- MÉTODO AUXILIAR (Necesario para la clase Habitacion) ---
    public int getCapacidad() {
        switch (tipo) {
            case UNA_PLAZA:
            case PLAZA_Y_MEDIA:
                return 1;
            case MATRIMONIAL:
            case QUEEN:
            case KING:
                return 2;
            default:
                return 1;
        }
    }
    
    // Getter para descripción (usado en el toString de Habitacion)
    public String getDescripcion() {
        return tipo.toString();
    }
}