public class reference {
    public static void main(String[] args) {
        Data newInfo = new Data();
        newInfo.number = 100;

        change(newInfo);
        System.out.println(newInfo.number);
    }

    static void change(Data value) {
        value.number = 50;
    }
}
