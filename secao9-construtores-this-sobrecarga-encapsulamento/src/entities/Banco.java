package entities;

public class Banco {
	private int numeroConta;
	private String nomeTitular;
	private double saldoConta;

	public Banco() {
	}

	public Banco(int numeroConta, String nomeTitular) {
		this.numeroConta = numeroConta;
		this.nomeTitular = nomeTitular;
		this.saldoConta = 0.0;
	}

	public Banco(int numeroConta, String nomeTitular, double saldoConta) {
		this.numeroConta = numeroConta;
		this.nomeTitular = nomeTitular;
		this.saldoConta = saldoConta;
	}

	public double addSaldo(double deposito) {
		this.saldoConta += deposito;
		return this.saldoConta;
	}

	public double subSaldo(double saque) {
		this.saldoConta -= (saque + 5.0);
		return this.saldoConta;
	}

	public int getNumeroConta() {
		return numeroConta;
	}

	public String getNomeTitular() {
		return nomeTitular;
	}

	public void setNomeTitular(String nomeTitular) {
		this.nomeTitular = nomeTitular;
	}

	public double getSaldoConta() {
		return saldoConta;
	}

	@Override
	public String toString() {
		return "Account " + this.numeroConta + ", Holder: " + this.nomeTitular + ", Balance: $ "
				+ String.format("%.2f", this.saldoConta);
	}
}