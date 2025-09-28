public class Reservation {
    private String customerName;
    private Room room;
    private boolean paid;

    public Reservation(String customerName, Room room) {
        this.customerName = customerName;
        this.room = room;
        this.paid = false;
    }

    public Room getRoom(){
        return room;
    }
    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }
    public String getCustomerName(){
        return customerName;
    }
    public void makePayment() {
        this.paid = true;
    }

    @Override
    public String toString() {
        return "Reservation -> Room " + room.getId() +
               " [" + room.getType() + "] " +
               "- $" + room.getPrice();
    }
}
