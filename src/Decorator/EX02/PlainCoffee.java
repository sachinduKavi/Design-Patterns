package Decorator.EX02;

public class PlainCoffee implements Coffee {


    @Override
    public double getPrice() {
        System.out.print("Plain Coffee, ");
        return 100;
    }
}
