package booking;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = System.getenv("DB_PASSWORD");

        if (password == null) {
            System.out.println("Please set the DB_PASSWORD environment variable with your PostgreSQL password.");
            return;
        }

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            BookingDatabase database = new BookingDatabase(connection);
            database.createTables("booking.sql");

            database.insertAccommodation(new Accommodation(1, "Single room", "single", 1, "Small room with a view to the garden"));
            database.insertAccommodation(new Accommodation(2, "Double room", "queen", 2, "Room with a balcony"));
            database.insertAccommodation(new Accommodation(3, "Apartment", "king", 4, "Big apartment with a kitchen"));

            database.insertRoomFair(new RoomFair(1, 80.0, "summer"));
            database.insertRoomFair(new RoomFair(2, 60.0, "winter"));
            database.insertRoomFair(new RoomFair(3, 120.0, "summer"));
            database.insertRoomFair(new RoomFair(4, 100.0, "winter"));
            database.insertRoomFair(new RoomFair(5, 250.0, "summer"));

            database.insertRelation(1, 1, 1);
            database.insertRelation(2, 1, 2);
            database.insertRelation(3, 2, 3);
            database.insertRelation(4, 2, 4);
            database.insertRelation(5, 3, 5);

            System.out.println("Prices for each room:");
            database.printPrices();
        } catch (SQLException e) {
            System.out.println("Problem with the database: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Could not read the file booking.sql: " + e.getMessage());
        }
    }
}
