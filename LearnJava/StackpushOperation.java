public class StackpushOperation {

    public static void main(String[] args) {
        StackGenerics s = new StackGenerics();

        s.pushanElement(10);
        s.pushanElement(20);
        s.pushanElement(30);
        s.pushanElement(40);
        s.pushanElement(50);
        s.pushanElement(60);

        s.printElements();

        s.peek();

        s.popanElement();
        s.popanElement();
        s.popanElement();

    }
}
