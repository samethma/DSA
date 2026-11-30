
import java.util.Scanner;

public class RabbitProblem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of months: ");
        int months = input.nextInt();

        if (months <= 0) {
            System.out.println("Please enter a positive number.");
        } else {
            long first = 1;
            long second = 1;
            long rabbits = 0;

            if (months == 1 || months == 2) {
                rabbits = 1;
            } else {
                for (int i = 3; i <= months; i++) {
                    rabbits = first + second;
                    first = second;
                    second = rabbits;
                }
            }

            System.out.println("Number of rabbit pairs after "
                    + months + " months: " + rabbits);
        }

        input.close();
    }
}
