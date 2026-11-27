package Homework9;

import Homework9.deal.Deal;
import Homework9.taxes.TaxSystem;

public class Company {
    protected String name;
    protected int debit;
    protected int credit;
    protected TaxSystem taxSystem;

    public void setTaxSystem(TaxSystem taxSystem) {
        this.taxSystem = taxSystem;
    }

    public Company(String name, TaxSystem taxSystem){
        this.name = name;
        this.taxSystem = taxSystem;
    }    

    public void shiftMony(int amount){
        if(amount > 0) {
            debit += amount;
        } else if (amount < 0){
            credit += amount;
        }
    }

    public void payTaxes(){
        int summ = taxSystem.calcTaxFor(debit, credit);
        System.out.printf("Компания %s уплатила налог в размере: %d руб.\n", name , summ);
        debit = 0;
        credit = 0;
    }

    public int applyDeals(Deal[] deals){
        for(Deal deal : deals){
            debit += deal.getDebitChange();
            credit += deal.getCreditChange();
        }
        int result = debit - credit;
        payTaxes();
        return result;
    }

}
