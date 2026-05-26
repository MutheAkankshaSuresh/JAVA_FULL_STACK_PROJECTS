package dao;

import java.sql.*;
import model.Train;
import util.DBConnection;
import exception.RailwayException;

// DAO class → handles all Train related database operations
public class TrainDAO {

    // Insert a new train record into database
    public void addTrain(Train t) throws Exception {

        // Get database connection
        Connection con = DBConnection.getConnection();

        // SQL query to insert train data
        PreparedStatement ps =
                con.prepareStatement("INSERT INTO train VALUES (?,?,?,?)");

        // Set values from Train object
        ps.setInt(1, t.getTrainId());
        ps.setString(2, t.getTrainName());
        ps.setString(3, t.getSource());
        ps.setString(4, t.getDestination());

        // Execute insert query
        ps.executeUpdate();

        // Close connection
        con.close();
    }

    // Fetch and display all trains from database
    public void viewTrains() throws Exception {

        Connection con = DBConnection.getConnection();
        Statement stmt = con.createStatement();

        // Execute select query
        ResultSet rs = stmt.executeQuery("SELECT * FROM train");

        boolean found = false;
        System.out.println("\nTrainID | TrainName | Source | Destination");

        // Read each record
        while (rs.next()) {
            found = true;
            System.out.println(
                rs.getInt("train_id") + " | " +
                rs.getString("train_name") + " | " +
                rs.getString("source") + " | " +
                rs.getString("destination")
            );
        }

        // If no records present
        if (!found) {
            System.out.println("No trains found.");
        }

        con.close();
    }

    // Fetch and display a single train using Train ID
    public void viewTrainById(int id) throws Exception {

        Connection con = DBConnection.getConnection();

        // SQL query with parameter
        PreparedStatement ps =
                con.prepareStatement("SELECT * FROM train WHERE train_id=?");

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        // If train ID not present
        if (!rs.next()) {
            throw new RailwayException("Train ID " + id + " not found");
        }

        // Display train details
        System.out.println(
            rs.getInt("train_id") + " | " +
            rs.getString("train_name") + " | " +
            rs.getString("source") + " | " +
            rs.getString("destination")
        );

        con.close();
    }

    // Update train details using Train ID
    public void updateTrain(int id, String name, String src, String dest)
            throws Exception {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
            con.prepareStatement(
                "UPDATE train SET train_name=?, source=?, destination=? WHERE train_id=?"
            );

        ps.setString(1, name);
        ps.setString(2, src);
        ps.setString(3, dest);
        ps.setInt(4, id);

        int rows = ps.executeUpdate();

        // If no record updated
        if (rows == 0) {
            throw new RailwayException("Cannot update. Train ID " + id + " not found");
        }

        con.close();
    }

    // Delete train using Train ID
    public void deleteTrain(int id) throws Exception {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement("DELETE FROM train WHERE train_id=?");

        ps.setInt(1, id);
        int rows = ps.executeUpdate();

        // If train ID not found
        if (rows == 0) {
            throw new RailwayException("Cannot delete. Train ID " + id + " not found");
        }

        con.close();
    }
}
