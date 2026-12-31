public class Regex {
    public static void main(String[] args) {
        String text = "a";
        System.out.println(text.matches("."));// any character ge match maduthe except new line

        // [abc] --> matches exactly one character from the given set
        System.out.println(text.matches("[abc]"));

        // [abc][vz] --> first char must be a or b or c and second char must be v or z
        System.out.println(text.matches("[abc][de]"));

        // [^abc] --> not abc
        System.out.println(text.matches("[^abc]"));

        // [a-z1-7] --> matches all lowercase and digit from 1 to 7
        System.out.println(text.matches("[a-z1-7]"));

        // [a/b] --> matches a or b
        System.out.println(text.matches("[a/b]"));

        // xz --> do not match
        System.out.println(text.matches("xz"));
    }
}
