import java.util.Scanner;

public class average {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Input First Number: ");
        int x = input.nextInt();

        System.out.println("Input Second Number:");
        int y = input.nextInt();

        System.out.println("Input Third Number: ");
        int z = input.nextInt();

        int Average = (x + y + z) / 3;
        System.out.println("Average is:" + Average);

        input.close();

    }
}
