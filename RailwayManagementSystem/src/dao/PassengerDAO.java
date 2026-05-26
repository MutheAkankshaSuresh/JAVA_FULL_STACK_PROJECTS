package dao;

import java.sql.*;
import model.Passenger;
import util.DBConnection;
import exception.RailwayException;

public class PassengerDAO {

    // Insert new passenger record into database
    public void addPassenger(Passenger p) throws Exception {
        Connection con = DBConnection.getConnection();

        // SQL query to insert passenger data
        PreparedStatement ps =
            con.prepareStatement("INSERT INTO passenger VALUES (?,?,?,?)");

        ps.setInt(1, p.getPassengerId());
        ps.setString(2, p.getPassengerName());
        ps.setInt(3, p.getAge());
        ps.setInt(4, p.getTrainId());

        ps.executeUpdate(); // execute insert
        con.close();        // close connection
    }

    // Display all passengers from passenger table
    public void viewPassengers() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement stmt = con.createStatement();

        ResultSet rs = stmt.executeQuery("SELECT * FROM passenger");

        boolean found = false;
        System.out.println("\nPassengerID | Name | Age | TrainID");

        // Fetch and display all passenger records
        while (rs.next()) {
            found = true;
            System.out.println(
                rs.getInt("passenger_id") + " | " +
                rs.getString("passenger_name") + " | " +
                rs.getInt("age") + " | " +
                rs.getInt("train_id")
            );
        }

        if (!found) {
            System.out.println("No passengers found.");
        }

        con.close();
    }

    // View passenger details using passenger ID
    public void viewPassengerById(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
            con.prepareStatement("SELECT * FROM passenger WHERE passenger_id=?");

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        // If passenger ID does not exist
        if (!rs.next()) {
            throw new RailwayException("Passenger ID " + id + " not found");
        }

        // Display passenger details
        System.out.println(
            rs.getInt("passenger_id") + " | " +
            rs.getString("passenger_name") + " | " +
            rs.getInt("age") + " | " +
            rs.getInt("train_id")
        );

        con.close();
    }

    // Update passenger name and age using passenger ID
    public void updatePassenger(int id, String name, int age) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
            con.prepareStatement(
                "UPDATE passenger SET passenger_name=?, age=? WHERE passenger_id=?"
            );

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        // If no record updated
        if (rows == 0) {
            throw new RailwayException("Passenger ID " + id + " not found");
        }

        con.close();
    }

    // Delete passenger record using passenger ID
    public void deletePassenger(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
            con.prepareStatement("DELETE FROM passenger WHERE passenger_id=?");

        ps.setInt(1, id);
        int rows = ps.executeUpdate();

        // If no record deleted
        if (rows == 0) {
            throw new RailwayException("Passenger ID " + id + " not found");
        }

        con.close();
    }
}
