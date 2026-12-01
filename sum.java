
import java.util.Scanner;

public class sum {

    public static void main(String args[]) {
        Scanner a = new Scanner(System.in);
        Scanner b = new Scanner(System.in);
        int first = a.nextInt();
        int second = b.nextInt();
        if (first > second) {
            System.out.println("First Num is big");
        } else {
            System.out.println("Second num is big");
        }
    }
}
