import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.next();
        String s2 = sc.next();
        char separator = sc.next().charAt(0);

        // code here
        System.out.println(s1 + separator + s2);
    }
}