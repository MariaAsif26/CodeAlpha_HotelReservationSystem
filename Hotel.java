import java.util.ArrayList;
public class Hotel{
	private ArrayList<Room> rooms;
	private ArrayList<Reservation> reservations;

	public Hotel(){
        this.rooms = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }
	public void addRoom(Room room){
		rooms.add(room);
	}
	public void showRooms(){
		for(Room r: rooms){
			System.out.println(r.toString());
		}
	}
	public Room findRoom(int id){
		for(Room r:rooms){
			if(r.getId()==id && r.isAvailable()){
				return r;
			}
		}
		return null;
	}
	public void bookRoom(String customer,int roomId){
		Room room = findRoom(roomId);
		if(room!=null){
			room.setAvailable(false);
			Reservation res = new Reservation(customer,room);
			res.makePayment();
			reservations.add(res);
			System.out.println("\nBooking successful for " + customer);
        }else{
            System.out.println("\nRoom not available.");
        }
	}
	public void cancelReservation(int roomId) {
	    for (int i = 0; i < reservations.size(); i++){
	        Reservation r = reservations.get(i);
	        if (r.getRoom().getId() == roomId){
	            reservations.remove(i); 
	            r.getRoom().setAvailable(true);
	            System.out.println("\nReservation cancelled for room " + roomId);
	            return; 
	        }
	    }
	    System.out.println("\nNo reservation found for room " + roomId);
	}
    public void showReservations(){
	    if (reservations.isEmpty()){
	        System.out.println("\nNo reservations found.");
	    }else{
	        for (Reservation r : reservations) {
	            System.out.println(r);
	        }
	    }
	}


	
}