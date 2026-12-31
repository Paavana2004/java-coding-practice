public class increment {
    public static void main(String[] args) {
        int count = 10;
        System.out.println(count++);// count = count+1;

        System.out.println(count);
        System.out.println(count++);
        System.out.println(count++);
        System.out.println(count);

        System.out.println(count--);
        System.out.println(count);
        System.out.println(count--);
        System.out.println(count--);
        System.out.println(count);

        System.out.println(++count);
        System.out.println(count);
        System.out.println(++count);
        System.out.println(count);
        System.out.println(++count);

        System.out.println(--count);
        System.out.println(count);

        int store = count;
        store++;
        System.out.println(store);

        int count1 = 12;
        int count2 = count1++;
        System.out.println(count2);
        System.out.println(count1);

        int a = 13;
        int b = ++a;
        System.out.println(b);
        System.out.println(b);

        // How does these increment and decrement behave in expression
        int c = 10;
        System.out.println(c++ + 5);// 15
        System.out.println(c);// 11
        System.out.println(++c + 5);// 12+5 = 17
        System.out.println(c);// 12

        System.out.println("conf beh in expression");
        int num = 10;
        System.out.println(num++ + ++num);// 10 + 12 = 22

        int num1 = 11;
        System.out.println(num1++ + num1++);

        // sub
        int num2 = 12;
        System.out.println(num2++ - ++num2);// -2

        int num3 = 20;
        System.out.println(++num3 + --num3);// 21 + 20 = 41

        int val1 = 5;
        int val2 = 10;
        System.out.println(val1++ + ++val2);// 5 + 11=16

        int pr1 = 4;
        System.out.println(++pr1 + pr1++);// 5 + 5 = 10
        System.out.println(pr1);

        // give 10 confusing questions

    }
}
