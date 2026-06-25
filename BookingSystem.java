import java.util.*;
public class BookingSystem{
    private List<Taxi> taxis=new ArrayList<>();
    private Scanner sc=new Scanner(System.in);
    private int customerCounter=1;
    public void initializeTaxis(int n){
        for(int i=1;i<=n;i++) taxis.add(new Taxi(i));
    }
    public void bookTaxi(){
        System.out.print("Pickup(A-F): ");
        char pickup=sc.next().toUpperCase().charAt(0);
        System.out.print("Drop(A-F): ");
        char drop=sc.next().toUpperCase().charAt(0);
        System.out.print("Pickup Time: ");
        int pickupTime=sc.nextInt();
        Customer customer=new Customer(customerCounter++,pickup,drop,pickupTime);
        Taxi selected=null;
        for(Taxi t:taxis){
            if(t.isAvailable(pickup,pickupTime)){
                if(selected==null) selected=t;
                else{
                    int d1=Math.abs(t.getCurrentPoint()-pickup);
                    int d2=Math.abs(selected.getCurrentPoint()-pickup);
                    if(d1<d2||(d1==d2&&t.getTotalEarnings()<selected.getTotalEarnings()))
                        selected=t;
                }
            }
        }
        if(selected==null){System.out.println("No Taxi Available");return;}
        int fare=selected.calculateFare(pickup,drop);
        int dropTime=pickupTime+Math.abs(drop-pickup);
        Booking b=new Booking(customer,fare,dropTime);
        selected.addBooking(b);
        System.out.println("Taxi "+selected.getTaxiId()+" allotted. Fare = Rs."+fare);
    }
    public void displayTaxiDetails(){
        for(Taxi t:taxis){
            System.out.println("\nTaxi "+t.getTaxiId());
            System.out.println("Current Point: "+t.getCurrentPoint());
            System.out.println("Free Time: "+t.getFreeTime());
            System.out.println("Total Earnings: "+t.getTotalEarnings());
            for(Booking b:t.getBookings()){
                Customer c=b.getCustomer();
                System.out.println("Booking "+b.getBookingId()+" Customer:"+c.getCustomerId()+
                " "+c.getPickup()+"->"+c.getDrop()+" Time:"+c.getPickupTime()+
                " Fare:"+b.getAmount());
            }
        }
    }
}

