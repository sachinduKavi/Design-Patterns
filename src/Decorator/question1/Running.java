package Decorator.question1;

public class Running {
    public static void main(String[] args) {
        Document document = new PlainText();

        document = new Italic(document);
        document = new BoldText(document);

        System.out.println(document.render("Hello World"));


    }
}
