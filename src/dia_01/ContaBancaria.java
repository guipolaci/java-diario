package dia_01;

public class ContaBancaria {

	private final String titular;
	private double saldo;
	
	public ContaBancaria(String titular, double saldoInicial) {
		if (titular == null || titular.isBlank()) {
			throw new IllegalArgumentException("Titular não pode ser vazio");
		}
		
		if (saldoInicial < 0) {
			throw new IllegalArgumentException("Saldo inicial não pode ser negativo");
		}
		this.saldo = saldoInicial;
		this.titular = titular;
	}
	
	public void depositar(double valor) {
		if (valor <= 0) {
			throw new IllegalArgumentException("Deposito deve ser maior que zero");
		}
		
		this.saldo += valor;
	}
	
	public void sacar(double valor) {
		if (valor <= 0) {
			throw new IllegalArgumentException("Saque deve ser maior que zero");
		}
		
		if (valor > this.saldo) {
			throw new IllegalArgumentException("Saldo insuficiente");
		}
		
		this.saldo -= valor;
	}
	
	public double getSaldo() {
		return this.saldo;
	}
	
	public String getTitular() {
		return this.titular;
	}
	
}
