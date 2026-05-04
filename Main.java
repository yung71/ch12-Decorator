package ch12.A2;

public class Main {
    public static void main(String[] args) {

        MultiStringDisplay md = new MultiStringDisplay();
        md.add("Hello, Java!");
        md.add("Decorator Pattern");
        md.add("is powerful.");

        System.out.println("----- [2-1] -----");
        md.show();

        System.out.println("----- [2-2] -----");
        Display d1 = new NumberedBorder(md);
        d1.show();

        System.out.println("----- [2-3] -----");
        Display d2 = new FullBorder(new NumberedBorder(md));
        d2.show();

        System.out.println("----- [2-4] -----");
        Display d3 = new SideBorder(
        new FullBorder(md),
        '*'
        );
        d3.show();
    }
}