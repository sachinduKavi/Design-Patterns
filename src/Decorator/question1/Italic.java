package Decorator.question1;

public class Italic extends TextDecorator{
    Italic(Document document) {
        super(document);
    }

    public String render(String text) {
        return super.render(text) + ", italic";
    }
}
