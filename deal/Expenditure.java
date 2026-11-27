package Homework9.deal;

public class Expenditure extends Deal{

    protected String name;

    public Expenditure(String name, String comment, int creditChange, int debitChange) {
        this.name = name;                
        super(comment, creditChange, debitChange);
    }

}
