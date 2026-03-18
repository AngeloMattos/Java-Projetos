package Projeto;

public class Conta {
    private double saldo;
    private double limiteSaque;

    public Conta(double saldo, double limiteSaque) {
        this.saldo = saldo;
        this.limiteSaque = limiteSaque;
    }

    public double getSaldo() {
        return saldo;
    }

    public void sacar(double valor) throws Exception {
        if (valor > limiteSaque) {
            throw new Exception("Erro: valor excede o limite de saque.");
        }

        if (valor > saldo) {
            throw new Exception("Erro: saldo insuficiente.");
        }

        saldo -= valor;
    }
}