import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int totalChildren = 0;
        int totalTeens = 0;
        int totalAdults = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter age for person " + i + ": ");
            int age = input.nextInt();

            if (age < 13) {
                System.out.println("Child Ticket");
                totalChildren++;
            } else if (age >= 13 && age <= 17) {
                System.out.println("Teen Ticket");
                totalTeens++;
            } else {
                System.out.println("Adult Ticket");
                totalAdults++;
            }
            System.out.println(); // Adds a blank line for formatting
        }

        System.out.println("Total Children: " + totalChildren);
        System.out.println("Total Teens: " + totalTeens);
        System.out.println("Total Adults: " + totalAdults);
        
        input.close();
    }
}
