import java.util.*;
public class Taxi{
    private int taxiId;
    private char currentPoint='A';
    private int freeTime=0,totalEarnings=0;
    private List<Booking> bookings=new ArrayList<>();
    public Taxi(int id){taxiId=id;}
    public boolean isAvailable(char pickup,int pickupTime){
        int distance=Math.abs(currentPoint-pickup);
        return freeTime<=pickupTime && distance<=pickupTime-freeTime;
    }
    public int calculateFare(char pickup,char drop){
        int km=Math.abs(drop-pickup)*15;
        if(km<=5) return 100;
        return 100+(km-5)*10;
    }
    public void addBooking(Booking b){
        bookings.add(b);
        totalEarnings+=b.getAmount();
        currentPoint=b.getCustomer().getDrop();
        freeTime=b.getDropTime();
    }
    public int getTaxiId(){return taxiId;}
    public char getCurrentPoint(){return currentPoint;}
    public int getFreeTime(){return freeTime;}
    public int getTotalEarnings(){return totalEarnings;}
    public List<Booking> getBookings(){return bookings;}
}
