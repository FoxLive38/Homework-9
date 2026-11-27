package Homework9.taxes;

public class DebitMinusCreditsTaxSystem extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int cerdit) {
        return ((debit - cerdit) * 0.15 == 0) ? 0 : (int) ((debit - cerdit) * 0.15);
    }
}
