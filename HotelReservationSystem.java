import java.util.Scanner;
public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        hotel.addRoom(new Room(101, "Standard", 100));
        hotel.addRoom(new Room(102, "Deluxe", 150));
        hotel.addRoom(new Room(201, "Suite", 250));

        while (true) {
            System.out.println("\n--- Hotel Reservation Menu ---");
            System.out.println("1. Show Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Show Reservations");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if(choice==1){
                hotel.showRooms();

            }else if(choice==2){
                sc.nextLine();
                System.out.print("Enter customer name: ");
                String name = sc.nextLine();

                System.out.print("Enter room ID to book: ");
                int id = sc.nextInt();

                hotel.bookRoom(name,id);
            }else if(choice==3){
                System.out.print("Enter room ID to cancel: ");
                int cancelId = sc.nextInt();

                hotel.cancelReservation(cancelId);
            }else if(choice==4){

                hotel.showReservations();

            }else if(choice==5){
                System.out.println("Exiting....");
                break;
            }else{
                System.out.println("Invalid option.please try again.");
                continue;
            }
        }//while    
    }//main
}//class     