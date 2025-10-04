/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public abstract class Cuenta {

    protected String nombre;
    protected String numeroCuenta;
    protected int saldo;
    
    public Cuenta(String nombre, String numeroCuenta, int saldo) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }
    

    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    
    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
    
    public int getSaldo() {
        return saldo;
    }
    
    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }
    
    public abstract String obtenerInformacion();
    

    public abstract boolean validarOperacion(int monto);
    
    public String obtenerResumen() {
        return "Cuenta: " + numeroCuenta + " | Titular: " + nombre + " | Saldo: $" + saldo;
    }
}
