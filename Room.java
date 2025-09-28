public class Room{
	private int id;
    private String type;
    private double price;
    private boolean available;

    public Room(int id, String type, double price) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.available = true;
    }

    public void setId(int id){
    	this.id = id;
    }
    public void setType(String type){
    	this.type = type;
    }
    public void setPrice(double price){
    	this.price = price;
    }
     public void setAvailable(boolean available){ 
    	this.available = available; 
    }
    
    public int getId(){ 
    	return id;
    }
    public String getType(){ 
    	return type;
    }
    public double getPrice(){
    	return price;
    }
    public boolean isAvailable(){ 
    	return available; 
    }
  

    @Override
    public String toString() {
        return "Room " + id + " [" + type + "] - $" + price + " - " + (available ? "Available" : "Booked");
    }
}