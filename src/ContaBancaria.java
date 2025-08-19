package src;
public abstract class ContaBancaria implements OperacoesBancarias {
    private String numero;
    private String titular;
    protected double saldo;

    public ContaBancaria(String numero, String titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0.0;
    }

    public String getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    @Override
    public double consultarSaldo() {
        return saldo;
    }

    @Override
    public abstract boolean sacar(double valor);

    @Override
    public String toString() {
        return "Conta: " + numero + " | Titular: " + titular + " | Saldo: R$ " + String.format("%.2f", saldo);
    }
}    