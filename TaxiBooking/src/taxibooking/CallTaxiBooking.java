package taxibooking;

import java.util.Scanner;

public class CallTaxiBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int taxi1Earning = 0;
        int taxi2Earning = 0;
        int taxi3Earning = 0;
        int taxi4Earning = 0;

        while(true)
        {
            System.out.println("1. Book Taxi");
            System.out.println("2. Display Taxi Details");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            if(choice == 1)
            {
                System.out.print("Customer ID: ");
                int id = sc.nextInt();

                System.out.print("Pickup Point (A-F): ");
                char pickup = sc.next().charAt(0);

                System.out.print("Drop Point (A-F): ");
                char drop = sc.next().charAt(0);

                System.out.print("Pickup Time (hour): ");
                int time = sc.nextInt();

                int distance = Math.abs(drop - pickup) * 15;

                int amount;

                if(distance <= 5)
                    amount = 100;
                else
                    amount = 100 + (distance - 5) * 10;

                taxi1Earning = taxi1Earning + amount;

                System.out.println("Taxi can be allotted. Taxi-1 is allotted");
            }

            else if(choice == 2)
            {
                System.out.println("Taxi-1 Total Earnings: " + taxi1Earning);
                System.out.println("Taxi-2 Total Earnings: " + taxi2Earning);
                System.out.println("Taxi-3 Total Earnings: " + taxi3Earning);
                System.out.println("Taxi-4 Total Earnings: " + taxi4Earning);
            }

            else if(choice == 3)
            {
                System.out.println("Program Ended");
                break;
            }
        }
    }
}