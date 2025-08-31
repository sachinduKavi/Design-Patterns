package Decorator.EX02;

public class Runnable {
    public static void main(String[] args) {
        Coffee coffee = new PlainCoffee();
        coffee = new Milk(coffee);
        coffee = new Sugar(coffee);
        System.out.println(coffee.getPrice());
    }
}