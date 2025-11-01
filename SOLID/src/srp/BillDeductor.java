package srp;

public class BillDeductor {
	
	
	public float billDeduction(float billAmount, int deductionPercentage) {
		
		if (billAmount >50000)
			 return (billAmount * deductionPercentage +5) / 100;
		else return billAmount * deductionPercentage / 100;
		
		
		
	}
}
