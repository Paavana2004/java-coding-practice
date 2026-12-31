public class methodoverloading {
    int max(int x, int y) {
        if (x > y) {
            return x;
        } else {
            return y;
        }
    }

    float max(float x, float y) {// when int is not called jvm goes to float this will be caled wideneing
        if (x > y) {
            return x;
        } else {
            return y;
        }
    }

    // function can have same name but parameters cannot be same

    // max of three numbers
    int max(int x, int y, int z) {
        if ((x > y) && (x > z)) {
            return x;
        } else if (y > x && y > z) {
            return y;
        } else {
            return z;
        }
    }

    public static void main(String[] args) {
        methodoverloading s = new methodoverloading();
        int result = s.max(20, 25);
        System.out.println(result);

        float answer = s.max(20, 30);
        System.out.println(answer);

        System.out.println(s.max(34, 5, 12));
    }
}
