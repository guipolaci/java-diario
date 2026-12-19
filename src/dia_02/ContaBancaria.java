package dia_02;

import java.util.Objects;

public class ContaBancaria {

	private final String titular;
	private double saldo;
	private final String numero;
	
	public ContaBancaria(String numero, String titular, double saldoInicial) {
		
		if (numero == null || numero.isBlank()) {
			throw new IllegalArgumentException("Número não pode ser vazio");
		}
		
		if (titular == null || titular.isBlank()) {
			throw new IllegalArgumentException("Titular não pode ser vazio");
		}
		
		if (saldoInicial < 0) {
			throw new IllegalArgumentException("Saldo inicial não pode ser negativo");
		}
		this.saldo = saldoInicial;
		this.titular = titular;
		this.numero = numero;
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
	
	public String getNumero() {
		return this.numero;
	}

	@Override
	public int hashCode() {
		return Objects.hash(numero);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ContaBancaria other = (ContaBancaria) obj;
		return Objects.equals(numero, other.numero);
	}

	@Override
	public String toString() {
		return "ContaBancaria [titular=" + titular + ", saldo=" + saldo + ", numero=" + numero + "]";
	}
	
}
