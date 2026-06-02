package app;

import interfaces.CuentaBancaria;
import proxy.ProxyBanco;

public class Main {

    public static void main(String[] args) {

        CuentaBancaria cuenta = new ProxyBanco();


        cuenta.consultarSaldo();

        cuenta.depositar(5000);

        cuenta.retirar(2000);

        cuenta.consultarSaldo();

    }
}