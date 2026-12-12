package booking;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookingDatabase {

    private final Connection connection;

    public BookingDatabase(Connection connection) {
        this.connection = connection;
    }

    public void createTables(String sqlFile) throws IOException, SQLException {
        String text = Files.readString(Path.of(sqlFile));
        String[] commands = text.split(";");
        try (Statement statement = connection.createStatement()) {
            for (String command : commands) {
                if (!command.isBlank()) {
                    statement.execute(command);
                }
            }
        }
    }

    public void insertAccommodation(Accommodation accommodation) throws SQLException {
        String sql = "INSERT INTO accommodation (id, type, bed_type, max_guests, description) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, accommodation.getId());
            statement.setString(2, accommodation.getType());
            statement.setString(3, accommodation.getBedType());
            statement.setInt(4, accommodation.getMaxGuests());
            statement.setString(5, accommodation.getDescription());
            statement.executeUpdate();
        }
    }

    public void insertRoomFair(RoomFair roomFair) throws SQLException {
        String sql = "INSERT INTO room_fair (id, value, season) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, roomFair.getId());
            statement.setDouble(2, roomFair.getValue());
            statement.setString(3, roomFair.getSeason());
            statement.executeUpdate();
        }
    }

    public void insertRelation(int id, int accommodationId, int roomFairId) throws SQLException {
        String sql = "INSERT INTO accommodation_room_fair_relation (id, accommodation_id, room_fair_id) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setInt(2, accommodationId);
            statement.setInt(3, roomFairId);
            statement.executeUpdate();
        }
    }

    public List<String> getPrices() throws SQLException {
        String sql = "SELECT * FROM accommodation "
                + "JOIN accommodation_room_fair_relation ON accommodation.id = accommodation_room_fair_relation.accommodation_id "
                + "JOIN room_fair ON room_fair.id = accommodation_room_fair_relation.room_fair_id "
                + "ORDER BY accommodation.id, room_fair.id";
        List<String> prices = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String type = resultSet.getString("type");
                String bedType = resultSet.getString("bed_type");
                String season = resultSet.getString("season");
                double value = resultSet.getDouble("value");
                String line = type + " (" + bedType + ") - " + season + ": " + value;
                prices.add(line);
            }
        }
        return prices;
    }

    public void printPrices() throws SQLException {
        List<String> prices = getPrices();
        for (String line : prices) {
            System.out.println(line);
        }
    }
}
