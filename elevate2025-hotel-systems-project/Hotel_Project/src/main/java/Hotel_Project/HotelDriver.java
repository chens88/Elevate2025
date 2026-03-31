package Hotel_Project;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class HotelDriver {

    public static Customer activeCustomer(Hotel hotel){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter customer's first name: ");
        String inputFirstName = scanner.nextLine();
        System.out.println("Enter customer's last name: ");
        String inputLastName = scanner.nextLine();
        System.out.println("Enter customer's id: ");
        int inputId = Integer.parseInt(scanner.nextLine());
        return hotel.findCustomer(inputFirstName, inputLastName, inputId);
    }

    public static void main(String[] args) {
        ArrayList<Customer> sharedCustomers = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        Clock sharedClock = new Clock();
        Hotel firstHotel = new Hotel(sharedCustomers, sharedClock);
        firstHotel.initRooms();
        Hotel otherHotel = new Hotel(sharedCustomers, sharedClock);
        otherHotel.initRooms2();
        boolean active = true;
        int input;


        String PURPLE_BOLD = "\033[1;35m";
        String CYAN = "\033[0;36m";
        String BLUE = "\033[0;34m";
        String RESET = "\033[0m";

        System.out.println("Hello, which hotel would you like to access?");
        System.out.println("1. Hotel One");
        System.out.println("2. Hotel Two");

        Hotel hotel;
        if(Integer.parseInt(scanner.nextLine()) == 1) hotel = firstHotel;
        else hotel = otherHotel;
        System.out.println(PURPLE_BOLD + "Welcome to the Hotel!" + RESET);

        //every 30 seconds, hotel "clock" advances an hour
        while(active){
            if(hotel == firstHotel) System.out.println("You are currently in Hotel ONE");
            else System.out.println("You are currently in Hotel TWO");

            firstHotel.cancelNoShows();
            otherHotel.cancelNoShows();
            firstHotel.cleanRooms();
            otherHotel.cleanRooms();

            System.out.println(CYAN + hotel.clock.formatDate() + RESET);
            System.out.println(CYAN + hotel.clock.formatTime() + RESET);

            System.out.println(BLUE + "What would you like to do? " + RESET);
            System.out.println("1. Book a room [1]");
            System.out.println("2. Check in [2]");
            System.out.println("3. Check out [3]");
            System.out.println("4. Print status of rooms [4]");
            System.out.println("5. Add additional services [5]");
            System.out.println("6. Hotel Management Options [6]");
            System.out.println("7. Switch hotels [7]");
            System.out.println("8. Move booking to other hotel [8]");
            System.out.println("9. Advance Hour [9]");
            System.out.println("10. Advance Day [10]");

            input = Integer.parseInt(scanner.nextLine());
            switch(input){
                case 1:
                    System.out.println("What kind of room would you like to book?");
                    for(RoomType roomType : hotel.getAllRoomTypes()){
                        System.out.println(roomType.getType());
                    }
                    String roomTypeInput = scanner.nextLine();
                    System.out.println("Enter customer's first name: ");
                    String firstNameInput = scanner.nextLine();
                    System.out.println("Enter customer's last name: ");
                    String lastNameInput = scanner.nextLine();
                    System.out.println("Are you a returning customer? [Y/N]");
                    String response1 = scanner.nextLine();
                    int customerIdInput = 0;
                    if (response1.equalsIgnoreCase("Y")){
                        System.out.println("Enter customer's id: ");
                        customerIdInput = Integer.parseInt(scanner.nextLine());
                    }
                    Customer foundCustomer = hotel.findCustomer(firstNameInput, lastNameInput, customerIdInput);
                    int maxGuests = hotel.getRoomType(roomTypeInput).getMaxGuests();
                    System.out.println("Welcome " + foundCustomer.getFirstName() + "! You can have up to " + maxGuests + ((maxGuests == 1) ? " guest." : " guests."));
                    System.out.println("Enter all of your guests' full names, separated by commas: ");
                    String response2 = scanner.nextLine();
                    String[] guests = response2.split(",");
                    if(guests.length > hotel.getRoomType(roomTypeInput).getMaxGuests()){
                        System.out.println("Too many guests");
                        continue;
                    }
                    ArrayList<String> guestList = new ArrayList<>();
                    for(String guest : guests){
                        guestList.add(guest);
                    }
                    System.out.println("Enter check-in date (MM/DD/YYYY): ");
                    String[] split = scanner.nextLine().split("/");
                    LocalDate checkInDate = LocalDate.of(Integer.parseInt(split[2]), Integer.parseInt(split[0]), Integer.parseInt(split[1]));
                    System.out.println("Enter check-out date (MM/DD/YYYY): ");
                    split = scanner.nextLine().split("/");
                    LocalDate checkOutDate = LocalDate.of(Integer.parseInt(split[2]), Integer.parseInt(split[0]), Integer.parseInt(split[1]));

                    if(hotel.bookRoom(roomTypeInput, foundCustomer, guestList, checkInDate, checkOutDate) == null) {
                        System.out.println("This room type is unavailable during this time. Please try a different date or room. ");
                    }
                    break;
                case 2:
                    System.out.println("Enter customer's first name: ");
                    String checkInFirstName = scanner.nextLine();
                    System.out.println("Enter customer's last name: ");
                    String checkInLastName = scanner.nextLine();
                    System.out.println("Enter customer's id: ");
                    int checkInId = Integer.parseInt(scanner.nextLine());
                    Customer checkInCustomer = hotel.findCustomer(checkInFirstName, checkInLastName, checkInId);
                    if(hotel.checkIn(checkInCustomer)){
                        System.out.println("Successfully checked in. ");
                    }
                    break;
                case 3:
                    System.out.println("Enter customer's first name: ");
                    String checkOutFirstName = scanner.nextLine();
                    System.out.println("Enter customer's last name: ");
                    String checkOutLastName = scanner.nextLine();
                    System.out.println("Enter customer's id: ");
                    int checkOutId = Integer.parseInt(scanner.nextLine());
                    Customer checkOutCustomer = hotel.findCustomer(checkOutFirstName, checkOutLastName, checkOutId);
                    if(hotel.checkOut(checkOutCustomer)){
                        System.out.println("Successfully checked out. ");
                    }
                    break;
                case 4:
                    hotel.printRoomStatus();
                    break;
                case 5:
                    Customer customer = activeCustomer(hotel);
                    System.out.println("Which service would you like to add? ");
                    System.out.println("Breakfast [1]");
                    System.out.println("Room Service [2]");
                    System.out.println("Laundry [3]");
                    int serviceInput = Integer.parseInt(scanner.nextLine());
                    if(serviceInput == 1){
                        hotel.addBreakfast(customer);
                        System.out.println("Added breakfast. " );
                    } else if (serviceInput == 2) {
                        System.out.println("How many meals would you like to add? ");
                        hotel.addRoomService(customer, Integer.parseInt(scanner.nextLine()));
                    } else if(serviceInput == 3){
                        System.out.println("How many items do you have? ");
                        hotel.addLaundryToken(customer, Integer.parseInt(scanner.nextLine()));
                    }
                    break;
                case 6:
                    System.out.println("1. Create new room [1]");
                    System.out.println("2. Update existing room name [2]");
                    System.out.println("3. Update number of an existing room type [3]");
                    System.out.println("4. Update existing room price [4]");
                    int choice = Integer.parseInt(scanner.nextLine());
                    if(choice == 1){
                        System.out.println("What is the name of the new room type?");
                        String newRoomType = scanner.nextLine();
                        System.out.println("How many people can sleep in this room?");
                        int maxOccupancy = Integer.parseInt(scanner.nextLine());
                        System.out.println("What is the initial price of this room?");
                        int newPrice = Integer.parseInt(scanner.nextLine());
                        System.out.println("How many rooms of this type are being added?");
                        int numOfNewType = Integer.parseInt(scanner.nextLine());
                        hotel.addRoomType(newRoomType, newPrice, numOfNewType, maxOccupancy - 1);
                        System.out.println("Successfully added " + numOfNewType + " " + newRoomType + ((numOfNewType == 1) ? "" : "s"));
                    }
                    else if(choice == 2){
                        System.out.println("Which room type do you want to change the name of?");
                        String oldRoomTypeName = scanner.nextLine();
                        System.out.println("What will the new name be?");
                        hotel.updateRoomTypeName(oldRoomTypeName, scanner.nextLine());
                    }
                    else if(choice == 3){
                        System.out.println("Which room type do you want to update?");
                        String typeToUpdate = scanner.nextLine();
                        System.out.println("How many rooms of this type do you want there to be?");
                        hotel.updateNumOfThisType(typeToUpdate, Integer.parseInt(scanner.nextLine()));
                    }
                    else if(choice == 4){
                        System.out.println("Which room type do you want to change the price of?");
                        String roomPriceChange = scanner.nextLine();
                        System.out.println("What will be the new price?");
                        hotel.updateRoomPrice(roomPriceChange, Double.parseDouble(scanner.nextLine()));
                    }
                    else{
                        System.out.println("Invalid choice.");
                    }
                    break;
                case 7:
                    if(hotel == firstHotel) hotel = otherHotel;
                    else hotel = firstHotel;
                    break;
                case 8:
                    Customer cancellingCustomer = activeCustomer(hotel);
                    System.out.println("Enter check-in date (MM/DD/YYYY): ");
                    String[] date = scanner.nextLine().split("/");
                    LocalDate cancelCheckIn = LocalDate.of(Integer.parseInt(date[2]), Integer.parseInt(date[0]), Integer.parseInt(date[1]));
                    System.out.println("Enter check-out date (MM/DD/YYYY): ");
                    date = scanner.nextLine().split("/");
                    LocalDate cancelCheckOut = LocalDate.of(Integer.parseInt(date[2]), Integer.parseInt(date[0]), Integer.parseInt(date[1]));
                    Booking found = hotel.findBooking(cancellingCustomer, cancelCheckIn, cancelCheckOut);
                    Hotel original = hotel;
                    if(hotel == firstHotel) hotel = otherHotel;
                    else hotel = firstHotel;

                    if(hotel.bookRoom(found.getType(), found.getPrimaryCustomer(), found.getGuests(), found.getCheckInDate(), found.getCheckOutDate()) == null){
                        System.out.println("Sorry that hotel cannot accommodate your booking right now. Do you still want to cancel your current booking? [Y/N]");
                        if(scanner.nextLine().equalsIgnoreCase("Y")) {
                            original.cancelBooking(found);
                        }
                    }
                    else{
                        System.out.println("Your booking has been switched!");
                        original.cancelBooking(found);
                    }

                    hotel = original;
                    break;
                case 9:
                    hotel.clock.tick(1);
                    break;
                case 10:
                    hotel.clock.advanceDay();
                    break;
                default:
                    System.out.println("Sorry, invalid option!");
            }
        }
    }
}
