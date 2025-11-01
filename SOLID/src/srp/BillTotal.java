package srp;

public class BillTotal {
	
	public float totala(float billAmount, float billDeduction, float VAT) {
		return (billAmount - billDeduction) + VAT;
	}
}
