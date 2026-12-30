package entities;

public class Quarto {
	private Estudantes estudante;
	private int numeroQuarto;
	
	public Quarto(Estudantes estudante, int numeroQuarto) {
		super();
		this.estudante = estudante;
		this.numeroQuarto = numeroQuarto;
	}

	public Estudantes getEstudante() {
		return estudante;
	}

	public void setEstudante(Estudantes estudante) {
		this.estudante = estudante;
	}

	public int getNumeroQuarto() {
		return numeroQuarto;
	}

	public void setNumeroQuarto(int numeroQuarto) {
		this.numeroQuarto = numeroQuarto;
	}

	@Override
	public String toString() {
		return this.numeroQuarto + ": " + this.estudante;
	}
}
