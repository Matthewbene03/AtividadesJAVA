package entities;

import java.util.Objects;

public class Candidato {
	private String nome;
	private Integer votos;
	
	public Candidato(String nome) {
		this.nome = nome;
		this.votos = 0;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getVotos() {
		return votos;
	}
	
	public void somarVotos(Integer votos) {
		if(votos < 0) {
			throw new IllegalArgumentException(votos + " não é valido!");
		}
		this.votos += votos;
	}

	@Override
	public int hashCode() {
		return Objects.hash(votos);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Candidato other = (Candidato) obj;
		return Objects.equals(votos, other.votos);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(this.nome);
		sb.append(": ");
		sb.append(this.votos);
		return sb.toString();
	}
	
	
}
