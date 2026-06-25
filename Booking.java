public class Booking {
    private static int counter=1;
    private int bookingId;
    private Customer customer;
    private int amount,dropTime;
    public Booking(Customer customer,int amount,int dropTime){
        bookingId=counter++;
        this.customer=customer;
        this.amount=amount;
        this.dropTime=dropTime;
    }
    public int getBookingId(){return bookingId;}
    public Customer getCustomer(){return customer;}
    public int getAmount(){return amount;}
    public int getDropTime(){return dropTime;}
}

