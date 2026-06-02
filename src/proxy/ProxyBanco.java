package proxy;

import interfaces.CuentaBancaria;
import model.CuentaReal;

public class ProxyBanco implements CuentaBancaria {

    private CuentaReal cuenta = new CuentaReal();

    @Override
    public void consultarSaldo() {

        cuenta.consultarSaldo();

    }

    @Override
    public void depositar(double monto) {

        if(monto <= 0){

            System.out.println("Monto inválido.");

            return;
        }

        cuenta.depositar(monto);

    }

    @Override
    public void retirar(double monto) {

        if(monto <= 0){

            System.out.println("Monto inválido.");

            return;
        }

        cuenta.retirar(monto);

    }
}


