package Homework9.deal;

public class Sale extends Deal{

    protected String name;

    public Sale(String name, String comment, int creditChange, int debitChange) {
        this.name = name;                
        super(comment, creditChange, debitChange);
    }

}
