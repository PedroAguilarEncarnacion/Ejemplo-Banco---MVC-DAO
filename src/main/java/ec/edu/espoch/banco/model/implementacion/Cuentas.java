
package ec.edu.espoch.banco.model.implementacion;

import ec.edu.espoch.banco.model.objetos.Cuenta;

public class Cuentas {
    public boolean consignar(float cantidad, Cuenta cuenta) {        
        //Consignar una cantidad de dinero en la cuenta actualizando su saldo
        float nuevoSaldo=cuenta.getSaldo()+cantidad;
        cuenta.setSaldo(nuevoSaldo);
        return true;
    }

    public boolean retirar(float cantidad) {
        return false;
    }

    public void calcularInteres() {
    }

    public void extractoMensual() {
    }

    public void imprimir() {
    }

    
}
