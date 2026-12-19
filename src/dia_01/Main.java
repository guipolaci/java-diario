package dia_01;

public class Main {

	public static void main(String[] args) {
		
		ContaBancaria conta = new ContaBancaria("Gui", 100);

		conta.depositar(50);
		conta.sacar(30);
		System.out.println("Saldo após operações válidas: " + conta.getSaldo()); // 120.0

		try {
			conta.depositar(-100);
		} catch (IllegalArgumentException e) {
			System.out.println("Erro: " + e.getMessage());
		}

		try {
			conta.sacar(500);
		} catch (IllegalArgumentException e) {
			System.out.println("Erro: " + e.getMessage());
		}

		try {
			new ContaBancaria("  ", 0);
		} catch (IllegalArgumentException e) {
			System.out.println("Erro: " + e.getMessage());
		}

		System.out.println("Saldo final: " + conta.getSaldo()); // continua 120.0

	}

}
