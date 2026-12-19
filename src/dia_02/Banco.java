package dia_02;

import java.util.List;
import java.util.ArrayList;

public class Banco {

	private final List<ContaBancaria> contas = new ArrayList<>();
	
	public void abrirConta(String numero, String titular, double saldoInicial) {
		
		ContaBancaria novaConta = new ContaBancaria(numero, titular, saldoInicial);
		
		if (contas.contains(novaConta)) {
			throw new IllegalArgumentException("Ja existe conta com o numero: " + numero);
		}
		
		contas.add(novaConta);
	}
	
	public ContaBancaria buscarPorNumero(String numero) {
		for (ContaBancaria conta : contas) {
			if (conta.getNumero().equals(numero)) {
				return conta;
			}
			
		}
		throw new IllegalArgumentException("Conta não encontrada: " + numero);
	}
	
	public List<ContaBancaria> listarContas() {
		return List.copyOf(contas);
	}
	
	public double saldoTotal() {
		double total = 0;
		for (ContaBancaria conta : contas) {
			total += conta.getSaldo();
		}
		
		return total;
	}
}
