/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class ProcesosSaldo {
    
    
    public void consignar(Cuenta cuenta, int monto) {
        if (monto > 0) {
            int saldoAnterior = cuenta.getSaldo();
            cuenta.setSaldo(saldoAnterior + monto);
        } else {
            System.out.println("Error: El monto debe ser positivo");
        }
    }
    
    public void consignar(Cuenta cuenta, int monto, String mensaje) {
        if (monto > 0) {
            int saldoAnterior = cuenta.getSaldo();
            cuenta.setSaldo(saldoAnterior + monto);
            System.out.println("Consignación: " + mensaje);
        } else {
            System.out.println("Error: El monto debe ser positivo");
        }
    }
    
    public void consignar(Cuenta cuenta, int[] montos) {
        int total = 0;
        for (int monto : montos) {
            if (monto > 0) {
                total += monto;
            }
        }
        if (total > 0) {
            int saldoAnterior = cuenta.getSaldo();
            cuenta.setSaldo(saldoAnterior + total);
        }
    }
    
    public boolean retirar(Cuenta cuenta, int monto) {
        if (cuenta.validarOperacion(monto)) {
            int saldoAnterior = cuenta.getSaldo();
            cuenta.setSaldo(saldoAnterior - monto);
            return true;
        } else {
            System.out.println("Error: Saldo insuficiente o monto inválido");
            return false;
        }
    }
    
    public boolean retirar(Cuenta cuenta, int monto, String mensaje) {
        if (cuenta.validarOperacion(monto)) {
            int saldoAnterior = cuenta.getSaldo();
            cuenta.setSaldo(saldoAnterior - monto);
            System.out.println("Retiro: " + mensaje);
            return true;
        } else {
            System.out.println("Error: Saldo insuficiente o monto inválido");
            return false;
        }
    }
    
    public boolean retirar(Cuenta cuenta, int monto, double comision) {
        int montoTotal = (int) (monto + (monto * comision));
        if (cuenta.getSaldo() >= montoTotal && montoTotal > 0) {
            int saldoAnterior = cuenta.getSaldo();
            cuenta.setSaldo(saldoAnterior - montoTotal);
            return true;
        } else {
            System.out.println("Error: Saldo insuficiente para cubrir retiro + comisión");
            return false;
        }
    }
    
    
    public void reembolsar(Cuenta cuenta, int monto) {
        if (monto > 0) {
            int saldoAnterior = cuenta.getSaldo();
            cuenta.setSaldo(saldoAnterior + monto);
        } else {
            System.out.println("Error: El monto debe ser positivo");
        }
    }
    
    public void reembolsar(Cuenta cuenta, int monto, String motivo) {
        if (monto > 0) {
            int saldoAnterior = cuenta.getSaldo();
            cuenta.setSaldo(saldoAnterior + monto);
            System.out.println("Reembolso por: " + motivo);
        } else {
            System.out.println("Error: El monto debe ser positivo");
        }
    }
    
    public void reembolsar(Cuenta cuenta, int monto, double interes) {
        if (monto > 0) {
            int montoTotal = (int) (monto + (monto * interes));
            int saldoAnterior = cuenta.getSaldo();
            cuenta.setSaldo(saldoAnterior + montoTotal);
        } else {
            System.out.println("Error: El monto debe ser positivo");
        }
    }
}
