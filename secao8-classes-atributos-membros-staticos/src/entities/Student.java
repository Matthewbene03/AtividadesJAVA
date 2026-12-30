package entities;

public class Student {
	public String nome;
	public double notaPrimeiroSemestre;
	public double notaSegundaSemestre;
	public double notaTerceiroSemestre;
	public double notaTotal;
	public String status;
	
	public void historicoAnual() {
		this.notaTotal = notaPrimeiroSemestre + notaSegundaSemestre + notaTerceiroSemestre;
		if(notaTotal < 60) {
			status = "FAILED";
		} else {
			status = "PASS";
		}
	}
	
	public double missingPoints() {
		return 60 - notaTotal;
	}
	
	public String toString() {
		this.historicoAnual();
		
		if(status.equals("PASS")) {
			return "Final grade = " + this.notaTotal + "\n" + status;
		} else {
			return "Final grade = " + this.notaTotal
					+ "\n" + status
					+ "\nMISSING " + missingPoints() + " POINTS";
		} 
	}
	
}
