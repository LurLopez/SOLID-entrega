package dip;

public class VAT implements VATcalculator{
	public float calcVAT(float amount) {
        return amount * 0.21f; // adibidez, 21% BEZ
    }
}
