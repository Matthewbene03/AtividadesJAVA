package entities;

public class Individual extends TaxPayer{
	private Double healthExpenditures;

	public Individual() {
		super();
	}

	public Individual(String name, Double anualIncome) {
		super(name, anualIncome);
		this.healthExpenditures = 0.0;
	}

	public Individual(String name, Double anualIncome, Double healthExpenditures) {
		super(name, anualIncome);
		this.healthExpenditures = healthExpenditures;
	}

	public Double getHealthExpenditures() {
		return healthExpenditures;
	}

	public void setHealthExpenditures(Double healthExpenditures) {
		this.healthExpenditures = healthExpenditures;
	}

	@Override
	public Double tax() {
		Double tax = 0.0;
		
		if(this.getAnualIncome() < 20000) {
			tax += this.getAnualIncome()*0.15;
		} else {
			tax += this.getAnualIncome()*0.25;
			if(!this.healthExpenditures.isNaN()) {
				tax -= this.healthExpenditures*0.5; 
			}
		}
		return tax;
	}
}
