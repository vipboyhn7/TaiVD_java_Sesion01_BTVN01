import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final float pi = 3.1416f;
        System.out.println("Enter the radius of the circle: ");
        float radius = Float.parseFloat(sc.nextLine());
        System.out.printf("The area of the circle is: %.2f", radius * radius * pi);
    }
}