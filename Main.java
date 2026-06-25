import java.util.*;
public class Main{
    public static void main(String[] args){
        BookingSystem system=new BookingSystem();
        system.initializeTaxis(4);
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("\n===== TAXI BOOKING SYSTEM =====");
            System.out.println("1.Book Taxi");
            System.out.println("2.Display Taxi Details");
            System.out.println("3.Exit");
            System.out.print("Enter Choice: ");
            int ch=sc.nextInt();
            switch(ch){
                case 1: system.bookTaxi(); break;
                case 2: system.displayTaxiDetails(); break;
                case 3: System.exit(0);
                default: System.out.println("Invalid Choice");
            }
        }
    }
}
