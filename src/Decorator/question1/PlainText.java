package Decorator.question1;

public class PlainText implements Document{
    @Override
    public String render(String text) {
        return "Plain Text : " + text;
    }
}
