import java.util.*;

public class MaxFinder {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a > b)
            System.out.println("Greater number: " + a);
        else if (b > a)
            System.out.println("Greater number: " + b);
        else
            System.out.println("Both numbers are equal.");
    }
}
