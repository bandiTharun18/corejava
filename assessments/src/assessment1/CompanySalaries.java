package assessment1;

public class CompanySalaries {

	double basicSalary;
	double bonus;
	double deduction;
	int totalWorkingDays;
	int daysWorked;

	CompanySalaries(double basicSalary, double bonus, double deduction,int totalWorkingDays,int daysWorked) 
	{
		
		this.basicSalary=basicSalary;
		this.bonus=bonus;
		this.deduction=deduction;
		this.totalWorkingDays=totalWorkingDays;
		this.daysWorked=daysWorked;

	}

	double calculateGrossSalary() {

		return basicSalary + bonus;
	}

	double calculateNetSalary() {

		return calculateGrossSalary() - deduction;
	}

	double calculatePerDaySalary() {

		return basicSalary / totalWorkingDays;
	}

	double calculateSalaryForDaysWorked() {

		return calculatePerDaySalary() * daysWorked;
	}

	double calculateRemainingLeaveDays() {

		return totalWorkingDays - daysWorked;
	}

	public static void main(String[] args) {

		CompanySalaries cS = new CompanySalaries(12000, 1500, 3500, 25, 20);

		System.out.println("Gross salary           :"+cS.calculateGrossSalary());
		System.out.println("Net salary             :"+cS.calculateNetSalary());
		System.out.println("Per day salary         :"+cS.calculatePerDaySalary());
		System.out.println("For days worked salary :"+cS.calculateSalaryForDaysWorked());
		System.out.println("Remaining days         :"+cS.calculateRemainingLeaveDays());

	}

}
