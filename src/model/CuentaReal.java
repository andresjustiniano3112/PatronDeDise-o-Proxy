package model;

import interfaces.CuentaBancaria;

public class CuentaReal implements CuentaBancaria {

    private double saldo = 10000;

    @Override
    public void consultarSaldo() {
        System.out.println("Saldo: " + saldo);
    }

    @Override
    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Depósito realizado.");
    }

    @Override
    public void retirar(double monto) {
        saldo -= monto;
        System.out.println("Retiro realizado.");
    }
}




