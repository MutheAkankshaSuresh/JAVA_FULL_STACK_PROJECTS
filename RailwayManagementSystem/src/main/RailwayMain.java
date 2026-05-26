package main;

import java.util.Scanner;
import dao.PassengerDAO;
import dao.TrainDAO;
import model.Passenger;
import model.Train;
import thread.TicketBookingThread;

public class RailwayMain {

    public static void main(String[] args) {

        // Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // DAO objects to handle database operations
        TrainDAO trainDao = new TrainDAO();
        PassengerDAO passengerDao = new PassengerDAO();

        // Infinite loop to keep menu running
        while (true) {

            // Display main menu
            System.out.println("\n===== Railway Management System =====");
            System.out.println("1. Add Train");
            System.out.println("2. View All Trains");
            System.out.println("3. View Train by ID");
            System.out.println("4. Update Train");
            System.out.println("5. Delete Train");
            System.out.println("6. Add Passenger");
            System.out.println("7. View All Passengers");
            System.out.println("8. View Passenger by ID");
            System.out.println("9. Update Passenger");
            System.out.println("10. Delete Passenger");
            System.out.println("11. Book Ticket (Multithreading)");
            System.out.println("12. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume leftover newline

            try {
                switch (choice) {

                    // Add new train
                    case 1:
                        System.out.print("Train ID: ");
                        int tid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Train Name: ");
                        String tname = sc.nextLine();
                        System.out.print("Source: ");
                        String src = sc.nextLine();
                        System.out.print("Destination: ");
                        String dest = sc.nextLine();

                        trainDao.addTrain(new Train(tid, tname, src, dest));
                        System.out.println("Train added successfully");
                        break;

                    // View all trains
                    case 2:
                        trainDao.viewTrains();
                        break;

                    // View train by ID
                    case 3:
                        System.out.print("Train ID: ");
                        trainDao.viewTrainById(sc.nextInt());
                        sc.nextLine();
                        break;

                    // Update train details
                    case 4:
                        System.out.print("Train ID: ");
                        int uid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Name: ");
                        String n = sc.nextLine();
                        System.out.print("New Source: ");
                        String s = sc.nextLine();
                        System.out.print("New Destination: ");
                        String d = sc.nextLine();

                        trainDao.updateTrain(uid, n, s, d);
                        System.out.println("Train updated successfully");
                        break;

                    // Delete train
                    case 5:
                        System.out.print("Train ID: ");
                        trainDao.deleteTrain(sc.nextInt());
                        sc.nextLine();
                        System.out.println("Train deleted successfully");
                        break;

                    // Add passenger
                    case 6:
                        System.out.print("Passenger ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Passenger Name: ");
                        String pname = sc.nextLine();
                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        System.out.print("Train ID: ");
                        int trainId = sc.nextInt();
                        sc.nextLine();

                        passengerDao.addPassenger(new Passenger(pid, pname, age, trainId));
                        System.out.println("Passenger added successfully");
                        break;

                    // View all passengers
                    case 7:
                        passengerDao.viewPassengers();
                        break;

                    // View passenger by ID
                    case 8:
                        System.out.print("Passenger ID: ");
                        passengerDao.viewPassengerById(sc.nextInt());
                        sc.nextLine();
                        break;

                    // Update passenger details
                    case 9:
                        System.out.print("Passenger ID: ");
                        int upid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Name: ");
                        String newName = sc.nextLine();
                        System.out.print("New Age: ");
                        int newAge = sc.nextInt();
                        sc.nextLine();

                        passengerDao.updatePassenger(upid, newName, newAge);
                        System.out.println("Passenger updated successfully");
                        break;

                    // Delete passenger
                    case 10:
                        System.out.print("Passenger ID: ");
                        passengerDao.deletePassenger(sc.nextInt());
                        sc.nextLine();
                        System.out.println("Passenger deleted successfully");
                        break;

                    // Book ticket using multithreading
                    case 11:
                        System.out.print("Passenger Name: ");
                        String name = sc.nextLine();
                        new TicketBookingThread(name).start();
                        break;

                    // Exit application
                    case 12:
                        System.out.println("Thank you!");
                        sc.close();
                        System.exit(0);
                        break;

                    // Invalid choice
                    default:
                        System.out.println("Invalid choice, try again.");
                        break;
                }
            } catch (Exception e) {
                // Handle runtime errors
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

