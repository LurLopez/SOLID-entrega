package dip;

public class Deduction implements DeductionCalculator {
	public float calcDeduction(float amount, int percentage) {
        return amount * percentage / 100;
	}
}
