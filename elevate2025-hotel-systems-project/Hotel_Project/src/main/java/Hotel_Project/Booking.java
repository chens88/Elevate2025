package Hotel_Project;

import java.text.CollationElementIterator;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

public class Booking {
    private String roomType;
    private int roomNum;
    private Customer primaryCustomer;
    private double totalPrice;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private ArrayList<String> extraServices;
    private boolean checkedIn = false;
    private boolean checkedOut = false;
    private ArrayList<String> guests;

    public Booking(String type, int roomNum, Customer primaryCustomer, ArrayList<String> guests, double totalPrice, LocalDate checkInDate, LocalDate checkOutDate, ArrayList<String> extraServices) {
        this.roomType = type;
        this.roomNum = roomNum;
        this.primaryCustomer = primaryCustomer;
        this.totalPrice = totalPrice;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.extraServices = extraServices;
        this.guests = guests;

    }

    public int getRoomNum(){
        return roomNum;
    }
    public String getType(){
        return roomType;
    }
    public Customer getPrimaryCustomer() {
        return primaryCustomer;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public boolean isCheckedOut(){
        return checkedOut;
    }
    public ArrayList<String> getExtraServices() {
        return extraServices;
    }

    public ArrayList<String> getGuests() {
        return guests;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setCheckedOut(boolean checkedOut){
        this.checkedOut = checkedOut;
    }
    public void setRoomType(String type){
        this.roomType = type;
    }

    public void addExtraService(String extraService) {
        this.extraServices.add(extraService);
    }

    public boolean isCheckedIn() {
        return checkedIn;
    }

    public void setCheckedIn(boolean checkedIn) {
        this.checkedIn = checkedIn;
    }

    public void setRoomNum(int roomNum){
        this.roomNum =roomNum;
    }

    public void sumOfAdditionalServices(){
        for(String string: extraServices){
            switch(string){
                case "Breakfast":
                    totalPrice += 10;
                    break;
                case "Room Service":
                    totalPrice += 20;
                    break;
                case "Laundry Service":
                    totalPrice += 5;
                    break;
            }
        }
    }

    public int getDays(){
        Period numOfDays = Period.between(getCheckInDate(), getCheckOutDate());
        return numOfDays.getDays();
    }

    public String guestNames(){
        String allNames = "";

        for(String guestName : guests){
            if(guestName == null) continue;
            allNames += guestName + " ";
        }
        return allNames;
    }
    @Override
    public String toString() {
        return "Booking{" +
                "roomType='" + roomType + '\'' +
                ", roomNum=" + roomNum +
                ", primaryCustomer=" + primaryCustomer +
                ", guests=" + guestNames() +
                ", totalPrice=" + totalPrice +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", extraServices=" + extraServices +
                ", checkedIn=" + checkedIn +
                ", checkedOut=" + checkedOut +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return roomNum == booking.roomNum && Double.compare(totalPrice, booking.totalPrice) == 0 && checkedIn == booking.checkedIn && checkedOut == booking.checkedOut && Objects.equals(roomType, booking.roomType) && Objects.equals(primaryCustomer, booking.primaryCustomer) && Objects.equals(checkInDate, booking.checkInDate) && Objects.equals(checkOutDate, booking.checkOutDate) && Objects.equals(extraServices, booking.extraServices) && Objects.equals(guests, booking.guests);
    }
}
