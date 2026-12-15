import java.util.*;

class Admin
{
    static final int MAX_BUSES = 10;
    static Bus[] buses = new Bus[MAX_BUSES];
    static int busCount = 0;

    int Admin_ID;
    String Admin_Name;
    String Admin_Email;
    String Admin_Password;

    void AdminDashboard() {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        do {
            try {
                System.out.println("-----------------------------------------");
                System.out.println("          ADMIN DASHBOARD");
                System.out.println("-----------------------------------------");
                System.out.println("1. Add New Bus");
                System.out.println("2. View All Buses");
                System.out.println("3. Delete Bus");
                System.out.println("4. Logout");
                System.out.print("Enter Choice : ");
                choice = sc.nextInt();

                switch(choice) {
                    case 1: addBus(); break;
                    case 2: viewBus(); break;
                    case 3: deleteBus(); break;
                    case 4: break;
                    default: System.out.println("Enter Between 1-4");
                }
            } catch(Exception e) {
                System.out.println("Invalid Input");
                sc.nextLine();
            }
        } while(choice != 4);
    }

    void addBus() {
        if(busCount >= MAX_BUSES) {
            System.out.println("Max bus limit reached");
            return;
        }

        Scanner sc = new Scanner(System.in);
        Bus b = new Bus();

        try {
            b.Bus_ID = busCount + 1;
            System.out.print("Enter Bus Number: ");
            b.Bus_Number = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Bus Type: ");
            b.Bus_Type = sc.nextLine();
            System.out.print("Enter Destination: ");
            b.Bus_Destination = sc.nextLine();
            System.out.print("Enter Departure: ");
            b.Bus_Departure = sc.nextLine();
            System.out.print("Enter Arrival: ");
            b.Bus_Arriver = sc.nextLine();
            System.out.print("Enter Total Seats: ");
            b.Bus_Totalseats = sc.nextInt();

            buses[busCount++] = b;
        } catch(Exception e) {
            System.out.println("Error adding bus");
        }
    }

    void viewBus() {
        if(busCount == 0) {
            System.out.println("No buses available."); 
            return;
        }
        for(int i=0; i<busCount; i++) {
            Bus b = buses[i];
            System.out.println("-----------------------------------------");
            System.out.println("Bus ID: " + b.Bus_ID);
            System.out.println("Bus Number: " + b.Bus_Number);
            System.out.println("Type: " + b.Bus_Type);
            System.out.println("From: " + b.Bus_Departure + " To: " + b.Bus_Destination);
            System.out.println("Arrival: " + b.Bus_Arriver);
            System.out.println("Total Seats: " + b.Bus_Totalseats);
        }
        System.out.println("-----------------------------------------");
    }

    void deleteBus() {
        if(busCount == 0) {
            System.out.println("No buses to delete");
            return;
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bus ID to delete: ");
        int id = sc.nextInt();
        boolean found = false;

        for(int i=0; i<busCount; i++) {
            if(buses[i].Bus_ID == id) {
                for(int j=i; j<busCount-1; j++) 
                    buses[j] = buses[j+1];
                busCount--; 
                found = true; 
                break;
            }
        }
        if(!found) 
            System.out.println("Bus ID not found!");
    }
}


class Payment {
    int Pay_ID;
    double Pay_Amount;
    String Pay_Way;
    String Pay_Date;

    static void makePayment(double amount) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Select Payment Method: ");
        String method = sc.nextLine();

        Payment p = new Payment();
        p.Pay_ID = new Random().nextInt(10000);
        p.Pay_Amount = amount;
        p.Pay_Way = method;
        p.Pay_Date = new Date().toString();

        System.out.println("Payment Successful");
    }
}


class Bus {
    int Bus_ID;
    int Bus_Number;
    String Bus_Type;
    String Bus_Destination;
    String Bus_Departure;
    String Bus_Arriver;
    int Bus_Totalseats;
}


class Ticket {
    static int ticketCounter = 1;
    static final int MAX_TICKETS = 1000;
    static Ticket[] allTickets = new Ticket[MAX_TICKETS];
    static int ticketCount = 0;

    int Ticket_ID;
    int Seat_Number;
    int User_ID;
    int Bus_ID;

    static void bookTicket(User u) {
        if(Admin.busCount == 0) {
            System.out.println("No buses available");
            return;
        }
        Scanner sc = new Scanner(System.in);
        new Admin().viewBus();

        System.out.print("Enter Bus ID: ");
        int bid = sc.nextInt();

        Bus selectedBus = null;
        for(int i=0; i<Admin.busCount; i++) {
            if(Admin.buses[i].Bus_ID == bid) { 
                selectedBus = Admin.buses[i]; 
                break; 
            }
        }

        if(selectedBus == null) {
            System.out.println("Invalid Bus ID");
            return;
        }

        System.out.print("Enter Seat Number: ");
        int seat = sc.nextInt();

        if(ticketCount >= MAX_TICKETS) {
            System.out.println("Ticket limit reached");
            return;
        }

        Ticket t = new Ticket();
        t.Ticket_ID = ticketCounter++;
        t.Bus_ID = bid;
        t.Seat_Number = seat;
        t.User_ID = u.User_ID;

        allTickets[ticketCount++] = t;

        Payment.makePayment(500.0);
        System.out.println("Ticket Booked Successfully");
    }

    static void viewUserTickets(User u) {
        boolean found = false;
        for(int i=0; i<ticketCount; i++) {
            Ticket t = allTickets[i];
            if(t.User_ID == u.User_ID) {
                found = true;
                System.out.println("Ticket ID: " + t.Ticket_ID + 
                                   " | Bus ID: " + t.Bus_ID + 
                                   " | Seat " + t.Seat_Number);
            }
        }
        if(!found) 
            System.out.println("No tickets found");
    }

    static void cancelTicket(User u) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Ticket ID: ");
        int id = sc.nextInt();
        boolean found = false;

        for(int i=0; i<ticketCount; i++) {
            if(allTickets[i].Ticket_ID == id && allTickets[i].User_ID == u.User_ID) {
                for(int j=i; j<ticketCount-1; j++) 
                    allTickets[j] = allTickets[j+1];

                ticketCount--; 
                found = true; 
                System.out.println("Ticket Cancelled");
                break;
            }
        }
        if(!found) 
            System.out.println("Ticket not found");
    }
}


class Route extends Admin {
    int Route_ID;
    String Route_Source;
    String Route_Destination;
    String Route_Duration;
}


class User {
    static int userCounter = 1;
    int User_ID;
    String User_Name;
    String User_Email;
    String User_Password;
    int User_Phone;
    String User_Address;

    User() {
        this.User_ID = userCounter++;
    }

    void selectBusType() {
        System.out.println("AC / Non-AC / Sleeper etc.");
    }

    void UserPanel() {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("-----------------------------------------");
            System.out.println("          PASSENGER MENU");
            System.out.println("-----------------------------------------");
            System.out.println("1. View Buses");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. View My Bookings");
            System.out.println("5. Select Bus Type");
            System.out.println("6. Back");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: new Admin().viewBus(); break;
                case 2: Ticket.bookTicket(this); break;
                case 3: Ticket.cancelTicket(this); break;
                case 4: Ticket.viewUserTickets(this); break;
                case 5: selectBusType(); break;
                case 6: break;
                default: System.out.println("Enter between 1–6");
            }
        } while(choice != 6);
    }
}

class Project {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Admin admin = new Admin();
        User user = new User();

        int choice;
        do {
            System.out.println("-----------------------------------------");
            System.out.println("        BUS RESERVATION SYSTEM");
            System.out.println("-----------------------------------------");
            System.out.println("1. Admin Login");
            System.out.println("2. Passenger");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: admin.AdminDashboard(); break;
                case 2: user.UserPanel(); break;
                case 3: System.out.println("Exiting..."); break;
                default: System.out.println("Enter between 1–3");
            }
        } while(choice != 3);
    }
}