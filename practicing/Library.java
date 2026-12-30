import java.util.Scanner;

public class Library {
    public static void main(String[] args) {
        String[] nameofBooks = { "Java", "Python", "HTML", "C", "C++", "JavaScript" };
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Book Name :");
        String bookname = sc.next();

        for (int name = 0; name < nameofBooks.length; name++) {
            if (bookname.equalsIgnoreCase(nameofBooks[name])) {
                System.out.println("Book Found.");
                break;
            }

        }
    }
}
