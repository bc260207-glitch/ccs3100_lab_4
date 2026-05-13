import java.util.Scanner;

public class ccs3100_lab_4_program1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // input
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        System.out.print("Enter park type by number(1=ThemePark, 2=WaterPark, 3=Both Park): ");
        int ticketType = input.nextInt();

        // processing
        int price = 0;
        if (age > 55) {
            if (ticketType == 1) {
                price = 10;
            } else if (ticketType == 2) {
                price = 15;
            } else if (ticketType == 3) {
                price = 20;
            }
        } else if (age >= 18 && age <= 55) {
            if (ticketType == 1) {
                price = 25;
            } else if (ticketType == 2) {
                price = 30;
            } else if (ticketType == 3) {
                price = 45;
            }
        } else if (age >= 3 && age <= 17) {
            if (ticketType == 1) {
                price = 10;
            } else if (ticketType == 2) {
                price = 15;
            } else if (ticketType == 3) {
                price = 20;
            }
        } else  {
            if (ticketType == 1) {
                price = 0; 
            } else if (ticketType == 2) {
                price = 7;
            } else if (ticketType == 3) {
                price = 5;
            }
        }

        // output
        System.out.print("\n-Ticket Charge-");
        System.out.printf("\nTotal Pay:RM %d", price);
    }
}