package dip;

import java.util.Date;

public class Bill {
    public String code;
    public Date billDate;
    public float billAmount;
    public float VATAmount;
    public float billDeduction;
    public float billTotal;
    public int deductionPercentage;
    

    private DeductionCalculator deductionCalculator;
    private VATcalculator vatCalculator;

    
    public Bill(DeductionCalculator deductionCalculator, VATcalculator vatCalculator) {
        this.deductionCalculator = deductionCalculator;
        this.vatCalculator = vatCalculator;
    }

    
    public void totalCalc() {
        billDeduction = deductionCalculator.calcDeduction(billAmount, deductionPercentage);
        VATAmount = vatCalculator.calcVAT(billAmount);
        billTotal = (billAmount - billDeduction) + VATAmount;
    }
}
