package entities;

import entities.enums.WorkerLevel;

import java.util.ArrayList;
import java.util.List;

public class Worker {
	private String name;
	private WorkerLevel level;
	private Double baseSalary;
	
	private Department department;
	private List<HourContract> listHourContract;

	public Worker() {
		this.listHourContract = new ArrayList<>();
	}

	public Worker(String name, WorkerLevel level, Double baseSalary, Department department) {
		this.name = name;
		this.level = level;
		this.baseSalary = baseSalary;
		this.department = department;
		this.listHourContract = new ArrayList<>();
	}
	
	public void addContract(HourContract contract){
		if(this.listHourContract.indexOf(contract) != -1) {
			return;
		}
		
		listHourContract.add(contract);
	}
	
	public void removeContract(HourContract contract) {
		if(this.listHourContract.indexOf(contract) == -1) {
			return;
		}
		
		listHourContract.remove(contract);
	}
	
	public Double income(Integer year, Integer month) {
		double sum = baseSalary;
		for (HourContract c : listHourContract) {
			if (year == c.getDate().getYear() && month == c.getDate().getMonthValue()) {
				sum += c.totalValue();
			}
		}
		return sum;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public WorkerLevel getLevel() {
		return level;
	}

	public void setLevel(WorkerLevel level) {
		this.level = level;
	}

	public Double getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(Double baseSalary) {
		this.baseSalary = baseSalary;
	}

	public Department getDepartment() {
		return department;
	}

	public List<HourContract> getListHourContract() {
		return listHourContract;
	}
}
