import java.util.ArrayList;
import java.util.Scanner;

public class HotelReservationSystem {
    public static void main(String[] args) {
        // Initialize hotel name
        Booking.setHotelName("Grand Royal Hotel");

        // Initialize Rooms
        Room[] rooms = new Room[]{
                new Room("101", "Single", 100, true, 1),
                new Room("102", "Single", 100, true, 1),
                new Room("201", "Double", 150, true, 2),
                new Room("202", "Double", 150, true, 2),
                new Room("301", "Suite", 300, true, 4),
                new Room("302", "Suite", 300, true, 4)
        };

        // Guests list
        ArrayList<Guest> guests = new ArrayList<>();

        // Bookings list
        ArrayList<Booking> bookings = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Welcome to " + Booking.getHotelName() + " ---");
            System.out.println("1. Show Available Rooms");
            System.out.println("2. Make a Reservation");
            System.out.println("3. Cancel a Reservation");
            System.out.println("4. Show Booking History for Guest");
            System.out.println("5. Show Hotel Reports");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {
                case 1:
                    showAvailableRooms(rooms);
                    break;

                case 2:
                    // Make reservation flow
                    System.out.print("Enter guest name: ");
                    String guestName = scanner.nextLine();

                    Guest guest = findGuestByName(guests, guestName);
                    if (guest == null) {
                        // New guest
                        guest = new Guest(generateGuestId(guests.size() + 1), guestName, "", "");
                        guests.add(guest);
                        System.out.println("New guest created with ID: " + guest.getGuestId());
                    }

                    System.out.print("Enter preferred room type (Single/Double/Suite): ");
                    String roomType = scanner.nextLine();

                    Room availableRoom = Booking.checkAvailability(rooms, roomType);
                    if (availableRoom == null) {
                        System.out.println("No available rooms for the requested type.");
                        break;
                    }
                    System.out.println("Available room: " + availableRoom.getRoomNumber() + " at $" + availableRoom.getPricePerNight() + " per night.");

                    System.out.print("Enter check-in date (YYYY-MM-DD): ");
                    String checkIn = scanner.nextLine();

                    System.out.print("Enter check-out date (YYYY-MM-DD): ");
                    String checkOut = scanner.nextLine();

                    Booking newBooking = Booking.makeReservation(guest, availableRoom, checkIn, checkOut);
                    if (newBooking != null) {
                        bookings.add(newBooking);
                        System.out.println("Reservation successful! Booking ID: " + newBooking.getBookingId());
                    } else {
                        System.out.println("Reservation failed.");
                    }
                    break;

                case 3:
                    System.out.print("Enter booking ID to cancel: ");
                    String bookingId = scanner.nextLine();

                    Booking bookingToCancel = findBookingById(bookings, bookingId);
                    if (bookingToCancel == null) {
                        System.out.println("Booking ID not found.");
                    } else {
                        boolean cancelled = Booking.cancelReservation(bookingToCancel, rooms);
                        if (cancelled) {
                            bookings.remove(bookingToCancel);
                            System.out.println("Booking cancelled successfully.");
                        } else {
                            System.out.println("Failed to cancel booking.");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter guest name to view booking history: ");
                    String gName = scanner.nextLine();

                    Guest guestForHistory = findGuestByName(guests, gName);
                    if (guestForHistory == null) {
                        System.out.println("Guest not found.");
                    } else {
                        System.out.println("Booking history for " + guestForHistory.getGuestName() + ":");
                        guestForHistory.displayBookingHistory();
                    }
                    break;

                case 5:
                    System.out.println("\n--- Hotel Reports ---");
                    System.out.printf("Total Bookings: %d\n", Booking.getTotalBookings());
                    System.out.printf("Total Revenue: $%.2f\n", Booking.getHotelRevenue());
                    System.out.printf("Occupancy Rate: %.2f%%\n", Booking.getOccupancyRate(rooms, bookings));
                    System.out.println("Most Popular Room Type: " + Booking.getMostPopularRoomType(bookings));
                    break;

                case 6:
                    exit = true;
                    System.out.println("Thank you for using the Hotel Reservation System!");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    private static void showAvailableRooms(Room[] rooms) {
        System.out.println("\n--- Available Rooms ---");
        boolean anyAvailable = false;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                anyAvailable = true;
                room.displayRoomInfo();
                System.out.println("--------------------");
            }
        }
        if (!anyAvailable) System.out.println("No rooms available currently.");
    }

    private static Guest findGuestByName(ArrayList<Guest> guests, String name) {
        for (Guest guest : guests) {
            if (guest.getGuestName().equalsIgnoreCase(name)) {
                return guest;
            }
        }
        return null;
    }

    private static String generateGuestId(int num) {
        return "GUEST" + String.format("%03d", num);
    }

    private static Booking findBookingById(ArrayList<Booking> bookings, String bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId)) {
                return b;
            }
        }
        return null;
    }
}

// Room Class
class Room {
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private boolean isAvailable;
    private int maxOccupancy;

    public Room(String roomNumber, String roomType, double pricePerNight, boolean isAvailable, int maxOccupancy) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.isAvailable = isAvailable;
        this.maxOccupancy = maxOccupancy;
    }

    public String getRoomNumber() {
        return roomNumber;
    }
    public String getRoomType() {
        return roomType;
    }
    public double getPricePerNight() {
        return pricePerNight;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    public int getMaxOccupancy() {
        return maxOccupancy;
    }

    public void displayRoomInfo() {
        System.out.printf("Room %s | Type: %s | Price/Night: $%.2f | Max Occupancy: %d | Available: %s\n",
                roomNumber, roomType, pricePerNight, maxOccupancy, isAvailable ? "Yes" : "No");
    }
}

// Guest Class
class Guest {
    private String guestId;
    private String guestName;
    private String phoneNumber;
    private String email;
    private ArrayList<String> bookingHistory; // store booking IDs

    public Guest(String guestId, String guestName, String phoneNumber, String email) {
        this.guestId = guestId;
        this.guestName = guestName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.bookingHistory = new ArrayList<>();
    }

    public String getGuestId() {
        return guestId;
    }
    public String getGuestName() {
        return guestName;
    }
    public void addBookingToHistory(String bookingId) {
        bookingHistory.add(bookingId);
    }

    public void removeBookingFromHistory(String bookingId) {
        bookingHistory.remove(bookingId);
    }

    public void displayBookingHistory() {
        if (bookingHistory.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (String bId : bookingHistory) {
            System.out.println("Booking ID: " + bId);
        }
    }
}

// Booking Class
class Booking {
    private String bookingId;
    private Guest guest;
    private Room room;
    private String checkInDate;
    private String checkOutDate;
    private double totalAmount;

    private static int totalBookings = 0;
    private static double hotelRevenue = 0;
    private static String hotelName;

    public Booking(String bookingId, Guest guest, Room room, String checkInDate, String checkOutDate, double totalAmount) {
        this.bookingId = bookingId;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalAmount = totalAmount;
    }

    // Getters
    public String getBookingId() {
        return bookingId;
    }
    public Guest getGuest() {
        return guest;
    }
    public Room getRoom() {
        return room;
    }
    public String getCheckInDate() {
        return checkInDate;
    }
    public String getCheckOutDate() {
        return checkOutDate;
    }
    public double getTotalAmount() {
        return totalAmount;
    }

    // Static setters/getters
    public static void setHotelName(String name) {
        hotelName = name;
    }

    public static String getHotelName() {
        return hotelName;
    }

    public static int getTotalBookings() {
        return totalBookings;
    }

    public static double getHotelRevenue() {
        return hotelRevenue;
    }

    // Calculate number of nights between check-in and check-out (simplified as difference in days)
    // NOTE: This simplified version assumes format YYYY-MM-DD and that dates are valid and checkOut > checkIn.
    // For production, use proper date libraries like java.time.LocalDate
    private static int calculateNights(String checkIn, String checkOut) {
        String[] checkInParts = checkIn.split("-");
        String[] checkOutParts = checkOut.split("-");

        int inYear = Integer.parseInt(checkInParts[0]);
        int inMonth = Integer.parseInt(checkInParts[1]);
        int inDay = Integer.parseInt(checkInParts[2]);

        int outYear = Integer.parseInt(checkOutParts[0]);
        int outMonth = Integer.parseInt(checkOutParts[1]);
        int outDay = Integer.parseInt(checkOutParts[2]);

        // For simplicity: convert to days assuming 30 days/month, 365 days/year
        int inTotalDays = inYear * 365 + inMonth * 30 + inDay;
        int outTotalDays = outYear * 365 + outMonth * 30 + outDay;

        return outTotalDays - inTotalDays;
    }

    public static Booking makeReservation(Guest guest, Room room, String checkInDate, String checkOutDate) {
        if (!room.isAvailable()) {
            System.out.println("Room not available.");
            return null;
        }
        int nights = calculateNights(checkInDate, checkOutDate);
        if (nights <= 0) {
            System.out.println("Invalid dates entered.");
            return null;
        }
        double total = nights * room.getPricePerNight();

        totalBookings++;
        hotelRevenue += total;

        room.setAvailable(false);

        String bookingId = "BOOK" + String.format("%04d", totalBookings);

        Booking booking = new Booking(bookingId, guest, room, checkInDate, checkOutDate, total);

        // Add booking to guest history
        guest.addBookingToHistory(bookingId);

        return booking;
    }

    public static boolean cancelReservation(Booking booking, Room[] rooms) {
        if (booking == null) return false;

        // Mark room as available again
        booking.getRoom().setAvailable(true);

        // Deduct from revenue and total bookings
        hotelRevenue -= booking.getTotalAmount();
        totalBookings--;

        // Remove booking from guest history
        booking.getGuest().removeBookingFromHistory(booking.getBookingId());

        return true;
    }

    // Check if room of a certain type is available
    public static Room checkAvailability(Room[] rooms, String roomType) {
        for (Room room : rooms) {
            if (room.getRoomType().equalsIgnoreCase(roomType) && room.isAvailable()) {
                return room;
            }
        }
        return null;
    }

    // Static reports
    public static double getOccupancyRate(Room[] rooms, ArrayList<Booking> bookings) {
        if (rooms.length == 0) return 0.0;

        int occupied = 0;
        for (Room r : rooms) {
            if (!r.isAvailable()) occupied++;
        }
        return (occupied * 100.0) / rooms.length;
    }

    public static String getMostPopularRoomType(ArrayList<Booking> bookings) {
        if (bookings.isEmpty()) return "N/A";

        int singleCount = 0, doubleCount = 0, suiteCount = 0;
        for (Booking b : bookings) {
            switch (b.getRoom().getRoomType().toLowerCase()) {
                case "single":
                    singleCount++;
                    break;
                case "double":
                    doubleCount++;
                    break;
                case "suite":
                    suiteCount++;
                    break;
            }
        }

        if (singleCount >= doubleCount && singleCount >= suiteCount) return "Single";
        else if (doubleCount >= singleCount && doubleCount >= suiteCount) return "Double";
        else return "Suite";
    }
}
