package Homework9;

import Homework9.deal.Deal;
import Homework9.deal.Expenditure;
import Homework9.deal.Sale;
import Homework9.taxes.DebitMinusCreditsTaxSystem;
import Homework9.taxes.DebitTaxSystem;

public class Main {
    public static void main(String[] args) {

        Deal[] deals = {
            new Sale("Пелемени", "Продажа Пелемени на 1500 руб.", 0, 1500),
            new Expenditure("Мясо", "Покупка мяса на 1200 руб.", 1200, 0),
        };

        Company comp1 = new Company("Добрый Кола", new DebitTaxSystem());
        comp1.shiftMony(400);
        comp1.shiftMony(-300);
        comp1.payTaxes();
        comp1.setTaxSystem(new DebitMinusCreditsTaxSystem());
        comp1.shiftMony(400);
        comp1.shiftMony(-300);
        comp1.payTaxes();

        Company comp2 = new Company("Золотой Стандарт", new DebitMinusCreditsTaxSystem());
        comp2.shiftMony(-300);
        comp2.shiftMony(200);
        comp2.payTaxes();
        comp2.setTaxSystem(new DebitTaxSystem());
        comp2.shiftMony(-300);
        comp2.shiftMony(200);
        comp2.payTaxes();

        Company comp3 = new Company("Мираторг", new DebitMinusCreditsTaxSystem());
        System.out.print(comp3.applyDeals(deals));
    }
}
