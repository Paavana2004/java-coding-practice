public class reference2 {
    public static void main(String[] args) {
        Data newData = new Data();
        newData.number = 100;

        change(newData);
        System.out.println(newData.number);
    }

    static void change(Data d) {
        d.number = 50;
    }
}
