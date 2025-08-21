package Decorator.question1;

public class BoldText extends TextDecorator{
    BoldText(Document document) {
        super(document);
    }

    @Override
    public String render(String text) {
        return super.render(text) + ", Bold";
    }
}
