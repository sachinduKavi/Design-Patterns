package Decorator.EX02;

public class Sugar extends CoffeeDecorator{
    Sugar(Coffee coffee) {
        super(coffee);
    }


    public double getPrice() {
        System.out.print(" + Sugar ");
        return super.getPrice() + 20;
    }
}
