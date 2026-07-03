import java.util.ArrayList;
abstract class Person {

    int id;
    String name;
    String phone;

    Person(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public void displayInfo() {
        System.out.println("ID    : " + id);
        System.out.println("Name  : " + name);
        System.out.println("Phone : " + phone);
    }

    abstract void role();
}
class Admin extends Person {

    // Constructor
    Admin(int id, String name, String phone) {
        super(id, name, phone);
    }

    @Override
    void role() {
        System.out.println("Role : Hotel Administrator");
    }
    void addRoom() {
        System.out.println("Room Added Successfully.");
    }

    void updateRoom() {
        System.out.println("Room Updated Successfully.");
    }

    void deleteRoom() {
        System.out.println("Room Deleted Successfully.");
    }

    void viewRevenue() {
        System.out.println("Displaying Hotel Revenue...");
    }
}
class Customer extends Person {

    // Constructor
    Customer(int id, String name, String phone) {
        super(id, name, phone);
    }

    // Override Abstract Method
    @Override
    void role() {
        System.out.println("Role : Hotel Customer");
    }

    // Customer-specific Methods
    void bookRoom() {
        System.out.println("Room booked successfully.");
    }

    void cancelBooking() {
        System.out.println("Booking cancelled successfully.");
    }

    void checkOut() {
        System.out.println("Customer checked out successfully.");
    }
}
class Room{
    int roomNumber;
    String roomType;
    double roomPrice;
    boolean isAvailable;

    //Constructor
    Room( int roomNumber,
    String roomType,
    double roomPrice,
    boolean isAvailable){

        this.roomNumber = roomNumber;
        this. roomType= roomType;
        this.roomPrice=roomPrice;
        this.isAvailable = isAvailable;
    }

   public void displayRoomInfo(){
        System.out.println("RoomNumber     : "+roomNumber);
       System.out.println("RoomType     : "+roomType);
       System.out.println("RoomPrice     : "+roomPrice);
       System.out.println("IsAvailable     : "+isAvailable);
   }
    void bookRoom() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Room booked successfully.");
        } else {
            System.out.println("Room is already occupied.");
        }
    }

    void vacateRoom() {
        isAvailable = true;
        System.out.println("Room is now available.");
    }

}
class Booking {

    int bookingId;
    Customer customer;
    Room room;
    String checkInDate;
    String checkOutDate;
    boolean isConfirmed;

    // Constructor
    Booking(int bookingId,
            Customer customer,
            Room room,
            String checkInDate,
            String checkOutDate) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.isConfirmed = false;
    }

    // Display Booking Details
    public void displayBooking() {

        System.out.println("\n========== BOOKING DETAILS ==========");
        System.out.println("Booking ID     : " + bookingId);
        System.out.println("Customer Name  : " + customer.name);
        System.out.println("Room Number    : " + room.roomNumber);
        System.out.println("Room Type      : " + room.roomType);
        System.out.println("Check-In Date  : " + checkInDate);
        System.out.println("Check-Out Date : " + checkOutDate);
        System.out.println("Confirmed      : " + isConfirmed);
    }

    // Confirm Booking
    public void confirmBooking() {

        if (room.isAvailable) {
            room.bookRoom();
            isConfirmed = true;
            System.out.println("Booking confirmed successfully.");
        } else {
            System.out.println("Booking failed. Room is already occupied.");
        }
    }

    // Cancel Booking
    public void cancelBooking() {

        if (isConfirmed) {
            room.vacateRoom();
            isConfirmed = false;
            System.out.println("Booking cancelled successfully.");
        } else {
            System.out.println("No confirmed booking found.");
        }
    }

    // Check In
    public void checkIn() {

        if (isConfirmed) {
            System.out.println(customer.name + " checked in successfully.");
        } else {
            System.out.println("Booking is not confirmed.");
        }
    }

    // Check Out
    public void checkOut() {

        if (isConfirmed) {
            room.vacateRoom();
            isConfirmed = false;
            System.out.println(customer.name + " checked out successfully.");
        } else {
            System.out.println("No active booking found.");
        }
    }
}
class Bill {

    int billId;
    Booking booking;

    double roomCharges;
    double foodCharges;
    double tax;
    double totalAmount;

    // Constructor
    Bill(int billId, Booking booking,
         double roomCharges,
         double foodCharges,
         double tax) {

        this.billId = billId;
        this.booking = booking;
        this.roomCharges = roomCharges;
        this.foodCharges = foodCharges;
        this.tax = tax;
    }

    // Calculate Total Bill
    public void calculateBill() {

        totalAmount = roomCharges + foodCharges + tax;
    }

    // Display Bill
    public void displayBill() {

        System.out.println("\n========== HOTEL BILL ==========");
        System.out.println("Bill ID        : " + billId);

        System.out.println("Customer Name  : " + booking.customer.name);
        System.out.println("Room Number    : " + booking.room.roomNumber);
        System.out.println("Room Type      : " + booking.room.roomType);

        System.out.println("--------------------------------");
        System.out.println("Room Charges   : " + roomCharges);
        System.out.println("Food Charges   : " + foodCharges);
        System.out.println("Tax            : " + tax);
        System.out.println("--------------------------------");
        System.out.println("Total Amount   : " + totalAmount);
    }
}
class Hotel {

    // Lists to store data
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Customer> customers = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();
    ArrayList<Bill> bills = new ArrayList<>();

    // Add Room
    public void addRoom(Room room) {
        rooms.add(room);
        System.out.println("Room added successfully.");
    }

    // View All Rooms
    public void viewRooms() {
        if (rooms.isEmpty()) {
            System.out.println("No rooms available.");
            return;
        }

        for (Room room : rooms) {
            room.displayRoomInfo();
            System.out.println("---------------------------");
        }
    }

    // Add Customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer added successfully.");
    }

    // View Customers
    public void viewCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer customer : customers) {
            customer.displayInfo();
            customer.role();
            System.out.println("---------------------------");
        }
    }

    // Add Booking
    public void addBooking(Booking booking) {
        bookings.add(booking);
        System.out.println("Booking added successfully.");
    }

    // View Bookings
    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBooking();
            System.out.println("---------------------------");
        }
    }

    // Add Bill
    public void addBill(Bill bill) {
        bills.add(bill);
        System.out.println("Bill generated successfully.");
    }

    // View Bills
    public void viewBills() {
        if (bills.isEmpty()) {
            System.out.println("No bills available.");
            return;
        }

        for (Bill bill : bills) {
            bill.displayBill();
            System.out.println("---------------------------");
        }
    }
}



