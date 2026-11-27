package Homework9.taxes;

public class DebitTaxSystem extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int cerdit) {        
        return (debit * 0.06 == 0) ? 0 : (int) (debit * 0.06);
    }
}
