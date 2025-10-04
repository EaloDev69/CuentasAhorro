/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Modelo;
import Vista.Vista;
/**
 *
 * @author USUARIO
 */


public class CuentasAhorro extends Cuenta {
    
    private double tasaInteres;

    public CuentasAhorro(String nombre, String numeroCuenta, int saldo) {
        super(nombre, numeroCuenta, saldo); 
    }
    
    
    @Override
    public String obtenerInformacion() {
        StringBuilder info = new StringBuilder();
        info.append("===================================\n");
        info.append("   INFORMACIÓN DE CUENTA DE AHORRO\n");
        info.append("===================================\n");
        info.append("Titular: ").append(nombre).append("\n");
        info.append("Número de Cuenta: ").append(numeroCuenta).append("\n");
        info.append("Saldo Actual: $").append(saldo).append("\n");
        info.append("Tasa de Interés: ").append(tasaInteres * 100).append("%\n");
        info.append("===================================\n");
        return info.toString();
    }
    
    @Override
    public boolean validarOperacion(int monto) {
        return monto > 0 && monto <= saldo;
    }
    

    public static void main(String[] args) {
        
        Vista vista = new Vista();
        vista.setVisible(true);
        
      
        ProcesosSaldo procesosSaldo = new ProcesosSaldo();
        
 
        boolean continuar = true;
        CuentasAhorro cuentaActual = null;
        
        vista.mostrarTexto("========================================\n" +
                          "  BIENVENIDO AL SISTEMA DE CUENTAS DE AHORRO\n" +
                          "========================================\n");
        
        while (continuar) {
       
            boolean crearCuenta = vista.solicitarConfirmacion(
                "¿Desea crear una nueva cuenta de ahorro?"
            );
            
            if (crearCuenta) {
    
                String nombre = vista.solicitarTexto("Ingrese el nombre del titular:");
                String numeroCuenta = vista.solicitarTexto("Ingrese el número de cuenta:");
                int saldoInicial = vista.solicitarEntero("Ingrese el saldo inicial:");
                
   
                if (nombre != null && !nombre.trim().isEmpty() && 
                    numeroCuenta != null && !numeroCuenta.trim().isEmpty()) {
                    
                 
                    cuentaActual = new CuentasAhorro(nombre, numeroCuenta, saldoInicial);
                    
                    vista.limpiarPantalla();
                    vista.mostrarTexto("✓ Cuenta creada exitosamente\n\n");
                    vista.agregarTexto(cuentaActual.obtenerInformacion());
                    
             
                    boolean continuarOperaciones = true;
                    
                    while (continuarOperaciones) {
                        
                        String mensaje = "Seleccione una operación:\n" +
                                       "1. Consignación (depósito)\n" +
                                       "2. Retiro\n" +
                                       "3. Reembolso\n" +
                                       "4. Ver información\n" +
                                       "5. Volver al menú principal";
                        
                        String opcion = vista.solicitarTexto(mensaje);
                        
                        if (opcion == null) {
                            continuarOperaciones = false;
                            continue;
                        }
                        
                        switch (opcion.trim()) {
                            case "1": 
                                int montoConsignar = vista.solicitarEntero(
                                    "Ingrese el monto a consignar:"
                                );
                                procesosSaldo.consignar(cuentaActual, montoConsignar);
                                vista.limpiarPantalla();
                                vista.mostrarTexto("✓ Consignación realizada\n\n");
                                vista.agregarTexto(cuentaActual.obtenerInformacion());
                                break;
                                
                            case "2": 
                                int montoRetirar = vista.solicitarEntero(
                                    "Ingrese el monto a retirar:"
                                );
                                boolean retiroExitoso = procesosSaldo.retirar(cuentaActual, montoRetirar);
                                vista.limpiarPantalla();
                                if (retiroExitoso) {
                                    vista.mostrarTexto("✓ Retiro realizado exitosamente\n\n");
                                } else {
                                    vista.mostrarTexto("✗ Retiro fallido (saldo insuficiente)\n\n");
                                }
                                vista.agregarTexto(cuentaActual.obtenerInformacion());
                                break;
                                
                            case "3": 
                                int montoReembolso = vista.solicitarEntero(
                                    "Ingrese el monto a reembolsar:"
                                );
                                procesosSaldo.reembolsar(cuentaActual, montoReembolso);
                                vista.limpiarPantalla();
                                vista.mostrarTexto("✓ Reembolso procesado\n\n");
                                vista.agregarTexto(cuentaActual.obtenerInformacion());
                                break;
                                
                            case "4": 
                                vista.limpiarPantalla();
                                vista.mostrarTexto(cuentaActual.obtenerInformacion());
                                break;
                                
                            case "5": 
                                continuarOperaciones = false;
                                break;
                                
                            default:
                                vista.mostrarMensaje("Opción no válida");
                                break;
                        }
                    }
                    
                } else {
                    vista.mostrarMensaje("Datos inválidos. No se creó la cuenta.");
                }
                
            } else {
                continuar = vista.solicitarConfirmacion(
                    "¿Desea finalizar el programa?"
                );
                continuar = !continuar; 
            }
        }
        
        vista.mostrarTexto("""
                           
                           ========================================
                             GRACIAS POR USAR EL SISTEMA
                           ========================================""");
    }
}
