package srp;

import java.util.Date;

public class Bill {
	public String code;
	public Date billDate;
	public float billAmount;
	public float VAT;
	public float billDeduction;
	public float billTotal;
	public int deductionPercentage;
	public float zenbatekoPortzentaiaAplikatu = (float) 0.16;
	public BillDeductor kalkulatzaile = new BillDeductor();
	public VAT vatkalk = new VAT();
	public BillTotal totala = new BillTotal();
	
	// Fakturaren totala kalkulatzen duen metodoa.
	public void totalCalc() {
		// Dedukzioa kalkulatu
		billDeduction = kalkulatzaile.billDeduction(billAmount, deductionPercentage);
		// VAT kalkulatzen dugu
		VAT = vatkalk.vatAplikatu(billAmount, zenbatekoPortzentaiaAplikatu,code);
		// Totala kalkulatzen dugu
		billTotal = totala.totala(billAmount, billDeduction, VAT);
	}
}