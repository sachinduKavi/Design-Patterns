package Decorator.EX02;

public class Milk extends CoffeeDecorator{
    Milk(Coffee coffee) {
        super(coffee);
    }

    public double getPrice() {
        System.out.print("+ Milk ");
        return super.getPrice() + 50;
    }
}
