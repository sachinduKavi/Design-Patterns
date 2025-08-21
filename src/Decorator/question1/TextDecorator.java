package Decorator.question1;

public abstract class TextDecorator implements Document {
    protected Document document;

    TextDecorator(Document document) {
        this.document = document;
    }

    @Override
    public String render(String text) {
        return document.render(text);
    }
}
