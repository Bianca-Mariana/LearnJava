package booking;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookingDatabaseTest {

    private Connection connection;
    private BookingDatabase database;

    @BeforeEach
    void setUp() throws SQLException, IOException {
        connection = DriverManager.getConnection("jdbc:h2:mem:booking;MODE=PostgreSQL;NON_KEYWORDS=VALUE");
        database = new BookingDatabase(connection);
        database.createTables("booking.sql");
    }

    @AfterEach
    void tearDown() throws SQLException {
        connection.close();
    }

    private int countRows(String table) throws SQLException {
        int count = 0;
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM " + table)) {
            while (resultSet.next()) {
                count = count + 1;
            }
        }
        return count;
    }

    @Test
    void insertAccommodationAddsOneRow() throws SQLException {
        database.insertAccommodation(new Accommodation(1, "Double room", "queen", 2, "Room with a balcony"));

        assertEquals(1, countRows("accommodation"));
    }

    @Test
    void insertAccommodationSavesAllColumns() throws SQLException {
        database.insertAccommodation(new Accommodation(1, "Double room", "queen", 2, "Room with a balcony"));

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM accommodation")) {
            resultSet.next();
            assertEquals(1, resultSet.getInt("id"));
            assertEquals("Double room", resultSet.getString("type"));
            assertEquals("queen", resultSet.getString("bed_type"));
            assertEquals(2, resultSet.getInt("max_guests"));
            assertEquals("Room with a balcony", resultSet.getString("description"));
        }
    }

    @Test
    void insertRelationAddsOneRow() throws SQLException {
        database.insertAccommodation(new Accommodation(1, "Double room", "queen", 2, "Room with a balcony"));
        database.insertRoomFair(new RoomFair(1, 120.0, "summer"));

        database.insertRelation(1, 1, 1);

        assertEquals(1, countRows("accommodation_room_fair_relation"));
    }

    @Test
    void insertRelationWithMissingRoomThrowsException() throws SQLException {
        database.insertRoomFair(new RoomFair(1, 120.0, "summer"));

        assertThrows(SQLException.class, () -> database.insertRelation(1, 99, 1));
    }

    @Test
    void getPricesIsEmptyWhenThereAreNoRelations() throws SQLException {
        database.insertAccommodation(new Accommodation(1, "Double room", "queen", 2, "Room with a balcony"));
        database.insertRoomFair(new RoomFair(1, 120.0, "summer"));

        List<String> prices = database.getPrices();

        assertTrue(prices.isEmpty());
    }

    @Test
    void getPricesReturnsEveryPriceOfEveryRoom() throws SQLException {
        database.insertAccommodation(new Accommodation(1, "Single room", "single", 1, "Small room"));
        database.insertAccommodation(new Accommodation(2, "Double room", "queen", 2, "Room with a balcony"));
        database.insertRoomFair(new RoomFair(1, 80.0, "summer"));
        database.insertRoomFair(new RoomFair(2, 60.0, "winter"));
        database.insertRoomFair(new RoomFair(3, 120.0, "summer"));
        database.insertRelation(1, 1, 1);
        database.insertRelation(2, 1, 2);
        database.insertRelation(3, 2, 3);

        List<String> prices = database.getPrices();

        assertEquals(List.of(
                "Single room (single) - summer: 80.0",
                "Single room (single) - winter: 60.0",
                "Double room (queen) - summer: 120.0"), prices);
    }
}
