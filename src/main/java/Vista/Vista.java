/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Vista;

import javax.swing.*;
import java.awt.*;

public class Vista extends javax.swing.JFrame {

    private JPanel panelPrincipal;
    private JTextArea areaTexto;
    private JScrollPane scrollPane;

    public Vista() {
        initComponents();
    }

    private void initComponents() {

        setTitle("Sistema de Cuentas de Ahorro");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaTexto.setMargin(new Insets(10, 10, 10, 10));
        
        scrollPane = new JScrollPane(areaTexto);
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);
        
 
        add(panelPrincipal);
    }
    

    public void mostrarTexto(String texto) {
        areaTexto.setText(texto);
    }
    

    public void agregarTexto(String texto) {
        areaTexto.append(texto + "\n");
    }
    

    public void limpiarPantalla() {
        areaTexto.setText("");
    }
    

    public String solicitarTexto(String mensaje) {
        return JOptionPane.showInputDialog(this, mensaje);
    }

    public int solicitarEntero(String mensaje) {
        String input = JOptionPane.showInputDialog(this, mensaje);
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            mostrarMensaje("Entrada inválida. Se usará 0 como valor.");
            return 0;
        }
    }
    

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
    
    public boolean solicitarConfirmacion(String mensaje) {
        int respuesta = JOptionPane.showConfirmDialog(this, mensaje, 
                "Confirmación", JOptionPane.YES_NO_OPTION);
        return respuesta == JOptionPane.YES_OPTION;
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            Vista vista = new Vista();
            vista.setVisible(true);
        });
    }
}