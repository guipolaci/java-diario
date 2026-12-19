package dia_02;

public class Main {

	public static void main(String[] args) {
		
		Banco banco = new Banco();
		banco.abrirConta("1", "Gui", 100);
		banco.abrirConta("2", "Ceci", 200);
		banco.abrirConta("3", "Ruan", 150);
		
		for (ContaBancaria c : banco.listarContas()) {
			System.out.println(c);
		}

		try {
			banco.abrirConta("1", "Outro", 50);   // número repetido
		} catch (IllegalArgumentException e) {
			System.out.println("Erro: " + e.getMessage());
		}

		System.out.println(banco.buscarPorNumero("2"));

		try {
			banco.buscarPorNumero("99");
		} catch (IllegalArgumentException e) {
			System.out.println("Erro: " + e.getMessage());
		}

		banco.buscarPorNumero("1").depositar(50);
		System.out.println("Saldo total: " + banco.saldoTotal());   // 500.0

		try {
			banco.listarContas().add(new ContaBancaria("9", "Intruso", 0));
		} catch (UnsupportedOperationException e) {
			System.out.println("Lista protegida: não dá pra adicionar por fora");
		}

	}

}
