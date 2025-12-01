/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Date;
import java.util.Calendar;

public class Persona {
    // Atributos protegidos para permitir herencia a Huesped y Empleado
    protected String dni;
    protected String nombres;       // Cambiado de 'nombre' a 'nombres'
    protected String apellido1;     // Cambiado de 'apellido' a 'apellido1'
    protected String apellido2;
    protected String numero;
    protected Date fechaNacimiento;
    protected GrupoSanguineo grupoSanguineo;
    protected String correo;
    protected Genero genero;
    protected String direccion;
    protected String nacionalidad;
    protected EstadoCivil estadoCivil;

    // Constructor completo
    public Persona(String dni, String nombres, String apellido1, String apellido2, 
                   String numero, Date fechaNacimiento, GrupoSanguineo grupoSanguineo, 
                   String correo, Genero genero, String direccion, 
                   String nacionalidad, EstadoCivil estadoCivil) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.numero = numero;
        this.fechaNacimiento = fechaNacimiento;
        this.grupoSanguineo = grupoSanguineo;
        this.correo = correo;
        this.genero = genero;
        this.direccion = direccion;
        this.nacionalidad = nacionalidad;
        this.estadoCivil = estadoCivil;
    }

    // --- MÉTODOS DE LÓGICA ---

    public int calcularEdad() {
        if (this.fechaNacimiento == null) return 0;
        
        Calendar fechaNac = Calendar.getInstance();
        fechaNac.setTime(this.fechaNacimiento);
        
        Calendar fechaActual = Calendar.getInstance();
        
        int edad = fechaActual.get(Calendar.YEAR) - fechaNac.get(Calendar.YEAR);
        
        // Ajuste si aún no ha pasado el cumpleaños este año
        if (fechaActual.get(Calendar.DAY_OF_YEAR) < fechaNac.get(Calendar.DAY_OF_YEAR)) {
            edad--;
        }
        return edad;
    }

    public boolean determinarMayoriaEdad() {
        return calcularEdad() >= 18;
    }

    public String obtenerNombreCompleto() {
        return nombres + " " + apellido1 + " " + apellido2;
    }

    public void mostrarDatos() {
        System.out.println("=== Datos de la Persona ===");
        System.out.println("DNI: " + dni);
        System.out.println("Nombre Completo: " + obtenerNombreCompleto());
        System.out.println("Edad: " + calcularEdad() + " años");
        System.out.println("Género: " + genero);
        System.out.println("Nacionalidad: " + nacionalidad);
        System.out.println("Correo: " + correo);
        System.out.println("Teléfono: " + numero);
        System.out.println("Dirección: " + direccion);
        System.out.println("Estado Civil: " + estadoCivil);
        System.out.println("Grupo Sanguíneo: " + grupoSanguineo);
    }

    // --- MÉTODOS 'ACTUALIZAR' (SETTERS) ---

    public void actualizarDNI(String dni) {
        this.dni = dni;
    }

    public void actualizarNombres(String nombres) {
        this.nombres = nombres;
    }

    public void actualizarApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    public void actualizarApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public void actualizarNumero(String numero) {
        this.numero = numero;
    }

    public void actualizarFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void actualizarGrupoSanguineo(GrupoSanguineo grupoSanguineo) {
        this.grupoSanguineo = grupoSanguineo;
    }

    public void actualizarCorreo(String correo) {
        this.correo = correo;
    }

    public void actualizarGenero(Genero genero) {
        this.genero = genero;
    }

    public void actualizarNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public void actualizarDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    // Getters básicos (opcionales pero recomendados para acceder a los datos)
    public String getDni() { return dni; }
    public String getNombres() { return nombres; }
    public String getApellido1() { return apellido1; }
    // ... puedes añadir el resto de getters si los necesitas
}