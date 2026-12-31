class Solution {
    public static void main(String[] args) {
        boolean result = isPalindrome(00);
        System.out.println(result);
    }

    static boolean isPalindrome(int x) {
        int digit = 0;
        int originalnumber = x;
        int reverse = 0;
        while (x > 0) {
            digit = x % 10;
            x = x / 10;
            reverse = reverse * 10 + digit;
        }
        if (reverse == originalnumber) {
            return true;
        }
        return false;
    }
}