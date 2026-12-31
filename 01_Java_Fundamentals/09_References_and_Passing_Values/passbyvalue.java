public class passbyvalue {
    public static void main(String[] args) {

        Data newData = new Data();
        newData.number = 100;

        makeItHalf(newData);
        System.out.println(newData.number);
    }

    public static void makeItHalf(Data value) {
        value.number = value.number / 2;
    }
}