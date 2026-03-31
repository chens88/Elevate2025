package Hotel_Project;

import java.util.ArrayList;

public class RoomType {
    private String type;
    private double price;
    private int numOfThisType;
    private int maxGuests;
    private ArrayList<Booking> bookings;

    public RoomType(String type, double price, int numOfThisType, int maxGuests) {
        this.type = type;
        this.price = price;
        this.numOfThisType = numOfThisType;
        this.maxGuests = maxGuests;
        this.bookings = new ArrayList<>();
    }

    public String getType() {
        return type;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public int getNumOfThisType(){
        return numOfThisType;
    }
    public void setType(String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public int getMaxGuests() {
        return maxGuests;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setNumOfThisType(int numOfThisType){
        this.numOfThisType = numOfThisType;
    }
    public void removeBooking(Booking booking){
        bookings.remove(booking);
    }

    @Override
    public String toString() {
        return "Room: " +
                "type='" + type + '\'' +
                ", price=" + price +
                ", numOfThisType=" + numOfThisType +
                ", maxGuests=" + maxGuests +
                ", bookings=" + bookings +
                ", ";
    }
}
