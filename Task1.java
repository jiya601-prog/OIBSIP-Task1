import java.util.Scanner;

class Reservation {
    String name;
    int trainNo;
    String trainName;
    String from;
    String to;
    String journeyDate;
    int pnr;

    Reservation(String name, int trainNo, String trainName,
                String from, String to, String journeyDate, int pnr) {
        this.name = name;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.from = from;
        this.to = to;
        this.journeyDate = journeyDate;
        this.pnr = pnr;
    }

    void display() {
        System.out.println("\n----- Ticket Details -----");
        System.out.println("PNR Number: " + pnr);
        System.out.println("Passenger Name: " + name);
        System.out.println("Train Number: " + trainNo);
        System.out.println("Train Name: " + trainName);
        System.out.println("From: " + from);
        System.out.println("To: " + to);
        System.out.println("Journey Date: " + journeyDate);
    }
}

public class Task1{
    static Scanner sc = new Scanner(System.in);
    static Reservation reservation = null;

    public static void main(String[] args) {

        String username = "admin";
        String password = "1234";

        System.out.println("===== ONLINE RESERVATION SYSTEM =====");

        System.out.print("Enter Username: ");
        String user = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        if (!user.equals(username) || !pass.equals(password)) {
            System.out.println("Invalid Login!");
            return;
        }

        System.out.println("Login Successful!");

        int choice;

        do {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Reservation");
            System.out.println("2. Cancel Reservation");
            System.out.println("3. View Ticket");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    reserveTicket();
                    break;

                case 2:
                    cancelTicket();
                    break;

                case 3:
                    viewTicket();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }

    static void reserveTicket() {

        sc.nextLine();

        System.out.print("Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Train Number: ");
        int trainNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Train Name: ");
        String trainName = sc.nextLine();

        System.out.print("From Station: ");
        String from = sc.nextLine();

        System.out.print("To Station: ");
        String to = sc.nextLine();

        System.out.print("Journey Date (DD/MM/YYYY): ");
        String date = sc.nextLine();

        int pnr = (int)(Math.random() * 100000);

        reservation = new Reservation(
                name,
                trainNo,
                trainName,
                from,
                to,
                date,
                pnr
        );

        System.out.println("\nReservation Successful!");
        System.out.println("Generated PNR: " + pnr);
    }

    static void cancelTicket() {

        if (reservation == null) {
            System.out.println("No Reservation Found!");
            return;
        }

        System.out.print("Enter PNR Number: ");
        int pnr = sc.nextInt();

        if (pnr == reservation.pnr) {
            reservation.display();

            System.out.print("\nConfirm Cancellation (Y/N): ");
            char ch = sc.next().charAt(0);

            if (ch == 'Y' || ch == 'y') {
                reservation = null;
                System.out.println("Ticket Cancelled Successfully!");
            } else {
                System.out.println("Cancellation Aborted.");
            }
        } else {
            System.out.println("Invalid PNR Number!");
        }
    }

    static void viewTicket() {

        if (reservation == null) {
            System.out.println("No Reservation Available!");
        } else {
            reservation.display();
        }
    }
}