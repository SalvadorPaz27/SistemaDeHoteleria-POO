/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;

public abstract class Empleado extends Persona {
    
    // Atributos protegidos según la matriz de clases 
    protected String idEmpleado;
    protected String usuario;
    protected String contraseñaHash;
    protected Date fechaInicioContrato;
    protected double salario;
    protected Rol rol;
    protected Turno turno;
    protected boolean estadoActivo;

    // Constructor gigante: Datos de Persona + Datos de Empleado
    public Empleado(String dni, String nombres, String apellido1, String apellido2, 
                    String numero, Date fechaNacimiento, GrupoSanguineo grupoSanguineo, 
                    String correo, Genero genero, String direccion, 
                    String nacionalidad, EstadoCivil estadoCivil,
                    String idEmpleado, String usuario, String contraseñaHash, 
                    Date fechaInicioContrato, double salario, Rol rol, Turno turno) {
        
        // 1. Enviamos los datos a la clase padre Persona
        super(dni, nombres, apellido1, apellido2, numero, fechaNacimiento, 
              grupoSanguineo, correo, genero, direccion, nacionalidad, estadoCivil);
        
        // 2. Inicializamos datos del Empleado
        this.idEmpleado = idEmpleado;
        this.usuario = usuario;
        this.contraseñaHash = contraseñaHash;
        this.fechaInicioContrato = fechaInicioContrato;
        this.salario = salario;
        this.rol = rol;
        this.turno = turno;
        this.estadoActivo = true; // Por defecto activo al crearse
    }

    // --- MÉTODOS DE LÓGICA DE NEGOCIO  ---

    public boolean verificarCredenciales(String usuario, String contraseña) {
        // En un sistema real aquí se compararía el HASH, no el texto plano.
        // Para este nivel académico comparamos strings directos.
        return this.usuario.equals(usuario) && this.contraseñaHash.equals(contraseña);
    }

    public void cambiarContraseña(String nuevaContraseña) {
        this.contraseñaHash = nuevaContraseña;
        System.out.println("Contraseña actualizada correctamente.");
    }

    public void activarEmpleado() {
        this.estadoActivo = true;
        System.out.println("Empleado " + this.nombres + " activado.");
    }

    public void desactivarEmpleado() {
        this.estadoActivo = false;
        System.out.println("Empleado " + this.nombres + " desactivado.");
    }
    
    public void establecerTurno(Turno nuevoTurno) {
        this.turno = nuevoTurno;
    }

    // Este método usa 'super.mostrarDatos()' para no reescribir código
    public void mostrarDatosEmpleado() {
        super.mostrarDatos(); // Muestra DNI, Nombre, Edad, etc.
        System.out.println("--- Datos Laborales ---");
        System.out.println("ID Empleado: " + idEmpleado);
        System.out.println("Usuario: " + usuario);
        System.out.println("Fecha Contrato: " + fechaInicioContrato);
        System.out.println("Salario: S/." + salario);
        System.out.println("Rol: " + rol);
        System.out.println("Turno: " + turno);
        System.out.println("Estado: " + (estadoActivo ? "Activo" : "Inactivo"));
    }

    // --- MÉTODO ABSTRACTO ---
    // Obliga a las clases hijas (Admin, Recep, Servicio) a implementar su propia versión 
    public abstract void realizarTareaPrincipal();

    // --- GETTERS (Necesarios para otras partes del sistema) ---
    public String getIdEmpleado() { return idEmpleado; }
    public String getUsuario() { return usuario; }
    public Rol getRol() { return rol; }
    public boolean isEstadoActivo() { return estadoActivo; }
}