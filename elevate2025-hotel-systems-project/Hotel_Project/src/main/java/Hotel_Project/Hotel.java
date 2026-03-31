package Hotel_Project;

import java.time.*;
import java.util.ArrayList;
import java.util.Collections;

public class Hotel {
    private ArrayList<Room> rooms;
    private ArrayList<RoomType> roomTypes;
    private ArrayList<Customer> customers;
    //Double check if clock month needs to be adjusted for 0 base
    public Clock clock;

    public Hotel(ArrayList<Customer> sharedCustomers, Clock clock) {
        this.rooms = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.roomTypes = new ArrayList<>();
        this.clock = clock;
        this.customers = sharedCustomers;
    }


    public void initRooms2(){
        RoomType doubleStandard = new RoomType("Double Standard", 150, 4, 1);
        RoomType deluxeDouble = new RoomType("Deluxe Double", 200, 4, 1);
        RoomType familyRoom = new RoomType("Family Room", 225, 2, 2);
        RoomType juniorSuite = new RoomType("Junior Suite", 300, 1, 1);
        RoomType grandSuite = new RoomType("Grand Suite", 400, 1, 1);

        roomTypes.add(doubleStandard);
        roomTypes.add(deluxeDouble);
        roomTypes.add(familyRoom);
        roomTypes.add(juniorSuite);
        roomTypes.add(grandSuite);

        int counter = 0;
        for(RoomType roomType : roomTypes){
            for (int i = 0; i < roomType.getNumOfThisType(); i++) {
                rooms.add(new Room(roomType, 99 + ++counter, true, true));
            }
        }

    }
    public void initRooms() {
        RoomType doubleStandard = new RoomType("Double Standard", 150, 2, 1);
        RoomType deluxeDouble = new RoomType("Deluxe Double", 200, 2, 1);
        RoomType juniorSuite = new RoomType("Junior Suite", 300, 1,1);
        RoomType grandSuite = new RoomType("Grand Suite", 400, 1, 1);

        roomTypes.add(doubleStandard);
        roomTypes.add(deluxeDouble);
        roomTypes.add(juniorSuite);
        roomTypes.add(grandSuite);

        int counter = 0;
        for(RoomType roomType : roomTypes){
            for (int i = 0; i < roomType.getNumOfThisType(); i++) {
                rooms.add(new Room(roomType, 99 + ++counter, true, true));
            }
        }
    }

    public ArrayList<Booking> getAllBookings(){
        ArrayList<Booking> allBookings = new ArrayList<>();
        for(RoomType roomType : roomTypes){
            allBookings.addAll(roomType.getBookings());
        }
        return allBookings;
    }

    public void addRoomType(String type, int pricePerNight, int numOfThisType, int maxGuests){
        RoomType newRoomType = new RoomType(type, pricePerNight, numOfThisType, maxGuests);
        roomTypes.add(newRoomType);
        for(int i = 0; i < numOfThisType; ++i){
            Room newRoom = new Room(newRoomType, 100 + rooms.size(),true, true);
            rooms.add(newRoom);
        }
    }

    public void updateRoomTypeName(String oldType, String newType){
        for(RoomType roomType : roomTypes){
            if(roomType.getType().equals(oldType)){
                roomType.setType(newType);
                for(Booking booking : roomType.getBookings()){
                    if(!booking.isCheckedIn() && !booking.isCheckedOut()){
                        booking.setRoomType(newType);
                    }
                }
            }
        }
    }

    public void updateNumOfThisType(String type, int newNum) {
        for (RoomType roomType : roomTypes) {
            if (roomType.getType().equals(type)) {
                if(roomType.getNumOfThisType() < newNum){
                    for (int i = 0; i < newNum - roomType.getNumOfThisType(); i++) {
                        rooms.add(new Room(roomType, rooms.size(), true, true));
                    }
                }
                else if(roomType.getNumOfThisType() > newNum){
                    if(validOverlaps(roomType.getBookings(), newNum)){
                        int counter = 0;
                        for (int i = 0; i < rooms.size(); i++) {
                            if(rooms.get(i).getRoomType().equals(type)){
                               if(counter < newNum){
                                   ++counter;
                               }
                               else if (rooms.get(i).isAvailable()){
                                   rooms.remove(rooms.get(i));
                               }
                            }
                        }
                    }
                }
                roomType.setNumOfThisType(newNum);
            }
        }
    }

    public Booking bookRoom(String type, Customer primaryCustomer, ArrayList<String> guestList, LocalDate checkIn, LocalDate checkOut) {
        for(RoomType roomType : roomTypes){
            if(roomType.getType().equals(type)){
                ArrayList<Booking> roomTypeBookings = roomType.getBookings();
                Period stay = Period.between(checkIn, checkOut);
                Booking newBooking = new Booking(type,0, primaryCustomer, guestList, stay.getDays() * roomType.getPrice() * seasonalPricing(checkIn) * (1 - primaryCustomer.getDiscount()), checkIn, checkOut, new ArrayList<String>());
                roomTypeBookings.add(newBooking);
                if(!validOverlaps(roomTypeBookings, roomType.getNumOfThisType())){
                    roomTypeBookings.remove(newBooking);
                    return null;
                }
                else{
                    System.out.println("Successfully made booking: " + newBooking);
                    return newBooking;
                }
            }
        }
        return null;
    }

    public Booking findBooking(Customer primaryCustomer, LocalDate checkIn, LocalDate checkOut){
        ArrayList<Booking> allBookings = getAllBookings();
        Booking toBeCancelled;
        for (int i = 0; i < allBookings.size(); i++) {
            toBeCancelled = allBookings.get(i);
            if(toBeCancelled.getPrimaryCustomer().equals(primaryCustomer) && toBeCancelled.getCheckInDate().equals(checkIn) && toBeCancelled.getCheckOutDate().equals(checkOut)){
                allBookings.remove(toBeCancelled);
                return toBeCancelled;
            }
        }
        return null;
    }

    public void cancelBooking(Booking booking){
        for(RoomType roomType : roomTypes){
            if(roomType.getType().equals(booking.getType())){
                for (int i = 0; i < roomType.getBookings().size(); i++) {
                    if(roomType.getBookings().get(i).equals(booking)){
                        roomType.getBookings().remove(booking);
                    }
                }
            }
        }
    }
    public void cleanRooms(){
        if(clock.getHour() >= 12 && clock.getHour() < 15){
            for(Room room : rooms){
                if(!room.isClean() && room.isAvailable()){
                    room.setClean(true);
                }
            }
        }
    }

    public void updateRoomPrice(String type, double newPrice){
        getRoomType(type).setPrice(newPrice);
    }

    public boolean checkIn(Customer primaryCustomer){
        ArrayList<Booking> allBookings = getAllBookings();
        Booking customerBooking = null;
        LocalDate dateNow = LocalDate.of(clock.getYear(), clock.getMonth(), clock.getDate());
        LocalTime timeNow = LocalTime.of(clock.getHour(), clock.getMinute());

        for(Booking booking : allBookings) {
            if (booking.getPrimaryCustomer().equals(primaryCustomer) && booking.getCheckInDate().equals(dateNow)) {
                customerBooking = booking;
                break;
            }
        }
        if(customerBooking.getCheckInDate().equals(dateNow)){
            if(timeNow.isBefore(LocalTime.of(23, 59)) && timeNow.isAfter(LocalTime.of(14, 59))) {
                for(Room room : rooms){
                    if(room.getRoomType().equals(customerBooking.getType()) && room.isClean() && room.isAvailable()){
                        customerBooking.setRoomNum(room.getRoomNum());
                        room.setAvailable(false);
                        break;
                    }
                }
                customerBooking.setCheckedIn(true);
                System.out.println(customerBooking);
                return true;
            } else if (timeNow.isBefore(LocalTime.of(15, 0))) {
                System.out.println("Too early. Check in at 3! ");
                return false;
            }else if(timeNow.isAfter(LocalTime.of(23, 59))){
                //cancel booking function
                getRoomType(customerBooking.getType()).removeBooking(customerBooking);
                System.out.println("Too late, your room is cancelled! ");
                return false;
            }
        }
        return false;
    }


    public boolean checkOut(Customer primaryCustomer){
        ArrayList<Booking> allBookings = getAllBookings();
        Booking customerBooking = null;
        LocalDate dateNow = LocalDate.of(clock.getYear(), clock.getMonth(), clock.getDate());
        LocalTime timeNow = LocalTime.of(clock.getHour(), clock.getMinute());
        for(Booking booking : allBookings){
            if(booking.getPrimaryCustomer().equals(primaryCustomer) && booking.getCheckOutDate().equals(dateNow)){
                customerBooking = booking;
            }
        }
        if(customerBooking.getCheckOutDate().equals(dateNow)){
            if(timeNow.isBefore(LocalTime.of(12, 0))) {
                customerBooking.setCheckedIn(false);
                customerBooking.setCheckedOut(true);
                Room room = getRoomNum(customerBooking.getType(), customerBooking.getRoomNum());
                room.setClean(false);
                room.setAvailable(true);

                //set disc after success checkout
                Period stay = Period.between(customerBooking.getCheckInDate(), customerBooking.getCheckOutDate());
                primaryCustomer.setDiscount(stay.getDays());
                customerBooking.sumOfAdditionalServices();
                System.out.println("Your total for your stay was: " + customerBooking.getTotalPrice());
                System.out.println("Thank you for staying, enjoy " + primaryCustomer.getDiscount() * 100 + "% off of your next stay!");

                System.out.println(customerBooking);
                return true;
            }
            else{
                return false;
            }
        }

        return false;
    }
 public RoomType getRoomType(String type){
        for(RoomType roomType : roomTypes){
            if(roomType.getType().equals(type)){
                return roomType;
            }
        }
        return null;
    }

    public Room getRoomNum(String type, int roomNum){
        for(Room room : rooms){
            if(room.getRoomType().equals(type) && room.getRoomNum() == roomNum){
                return room;
            }
        }
        return null;
    }
    public ArrayList<RoomType> getAllRoomTypes() {
        return roomTypes;
    }

    public Customer findCustomer(String firstName, String lastName, int customerId){
        for (Customer customer : customers){
            if(firstName.equals(customer.getFirstName()) && lastName.equals(customer.getLastName()) && customerId == customer.getCustomerId() ){
                return customer;
            }
        }
        Customer newCustomer = new Customer(firstName, lastName, customers.size() + 1);
        customers.add(newCustomer);
        System.out.println("Created new customer" + newCustomer);
        return newCustomer;
    }

    public void cancelNoShows(){
        for(RoomType roomType : roomTypes){
            for (int i = 0; i < roomType.getBookings().size(); ++i) {
                Booking currBooking = roomType.getBookings().get(i);
                if(!currBooking.isCheckedIn() && !currBooking.isCheckedOut()){
                    LocalDate today = LocalDate.of(clock.getYear(), clock.getMonth(), clock.getDate());
                    if(today.isAfter(currBooking.getCheckInDate())){
                        System.out.println("Cancelled booking: " + currBooking);
                        roomType.getBookings().remove(currBooking);
                    }
                }
            }
        }
    }

    public void printRoomStatus(){
        for(Room room: rooms){
            System.out.println(room);
        }
    }

    public Booking findBooking(Customer primaryCustomer){
        ArrayList<Booking> allBookings = getAllBookings();
        Booking customerBooking = null;
        for(Booking booking : allBookings){
            if(booking.getPrimaryCustomer().equals(primaryCustomer)){
                customerBooking = booking;
            }
        }
        return customerBooking;
    }

    public void addBreakfast(Customer primaryCustomer){
        Booking booking = findBooking(primaryCustomer);
        int numCustomers = 1;
        for (String guest : booking.getGuests()){
            if(!guest.isEmpty()){
                numCustomers += 1;
            }
        }
        for (int i = 0; i < booking.getDays() * numCustomers; ++i) {
            booking.addExtraService("Breakfast");
        }
    }
    public void addRoomService(Customer primaryCustomer, int numOfMeals){
        Booking booking = findBooking(primaryCustomer);
        for (int i = 0; i < numOfMeals; ++i){
            booking.addExtraService("Room Service");
        }
    }

    public void addLaundryToken(Customer primaryCustomer, int numOfItems){
        Booking booking = findBooking(primaryCustomer);
        for (int i = 0; i < numOfItems; ++i){
            booking.addExtraService("Laundry Service");
        }
    }

    public static double seasonalPricing(LocalDate bookingDate){
        Clock newClock = new Clock(bookingDate);
        String season = newClock.getSeason();
        return switch (season) {
            //Winter is base price
            case "Winter" -> 1;
            //Spring is 15% increase
            case "Spring" -> 1.15;
            //Summer is 20% increase
            case "Summer" -> 1.2;
            default -> 1;
        };
    }

    public boolean validOverlaps(ArrayList<Booking> bookings, int max){
        int count = 0;
        ArrayList<DateFlag> dateflags = new ArrayList<>();
        //maybe checking the date matters
        for(Booking booking : bookings){
            dateflags.add(new DateFlag(booking.getCheckInDate(), 0));
            dateflags.add(new DateFlag(booking.getCheckOutDate(), 1));
        }

        Collections.sort(dateflags);

        for(DateFlag dateFlag : dateflags){
            if(count > max){
                return false;
            }
            if(dateFlag.getFlag() == 0){
                ++count;
            }
            else{
                --count;
            }
        }
        return true;
    }

    public void printAllBookings(){
        for(Booking booking : getAllBookings()){
            System.out.println(booking);
        }
    }

    public void printAllCustomers(){
        for(Customer customer : customers){
            System.out.println(customer);
        }
    }

    public void printAllRoomTypes(){
        for(RoomType roomType : roomTypes){
            System.out.println(roomType);
        }
    }
}