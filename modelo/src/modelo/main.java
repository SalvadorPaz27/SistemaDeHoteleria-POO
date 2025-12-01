/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modelo;

import javax.swing.SwingUtilities;

public class main {

    public static void main(String[] args) {
        // Usamos SwingUtilities para iniciar la interfaz en el hilo gráfico correcto
        SwingUtilities.invokeLater(() -> {
            
            // Ya no necesitamos simular el login aquí ni crear usuarios manuales.
            // La VentanaPrincipal se encarga de todo (inicializar datos y pedir login).
            
            try {
                VentanaPrincipal ventana = new VentanaPrincipal();
                ventana.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}