package simplexity.basicWarps.saving;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import simplexity.basicWarps.BasicWarps;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SqlHandler {

    private static final Logger logger = BasicWarps.getInstance().getSLF4JLogger();
    private static final HikariConfig hikariConfig = new HikariConfig();
    private static HikariDataSource dataSource;


    public static void init() {
        setupConfig();
        try (Connection connection = getConnection()){
            PreparedStatement statement = connection.prepareStatement("""
                    CREATE TABLE IF NOT EXISTS warps (
                    warp_name TEXT PRIMARY KEY,
                    world_uuid TEXT NOT NULL,
                    x_loc DOUBLE NOT NULL,
                    y_loc DOUBLE NOT NULL,
                    z_loc DOUBLE NOT NULL,
                    yaw FLOAT NOT NULL,
                    pitch FLOAT NOT NULL
                    );""");
            statement.executeUpdate();
        } catch (SQLException e) {
            logger.warn("Unable to connect to database, error: {}", e.getMessage(), e);
        }
    }

    @NotNull
    public static Map<String, Location> loadWarps(){
        Map<String, Location> warps = new HashMap<>();
        try (Connection connection = getConnection()) {
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM warps");
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String warpName = resultSet.getString("warp_name");
                UUID worldUuid = UUID.fromString(resultSet.getString("world_uuid"));
                World world = Bukkit.getWorld(worldUuid);
                if (world == null) continue;
                Location location = new Location(
                        world,
                        resultSet.getDouble("x_loc"),
                        resultSet.getDouble("y_loc"),
                        resultSet.getDouble("z_loc"),
                        resultSet.getFloat("yaw"),
                        resultSet.getFloat("pitch")
                );
                warps.put(warpName, location);
            }
        } catch (SQLException e) {
            logger.warn("Unable to load warps from database. Error: {}", e.getMessage(), e);
        }
        return warps;
    }

    public static boolean saveWarp(String name, Location location) {
        try (Connection connection = getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT OR REPLACE INTO warps " +
                    "(warp_name, world_uuid, x_loc, y_loc, z_loc, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?)");
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, String.valueOf(location.getWorld().getUID()));
            preparedStatement.setDouble(3, location.getX());
            preparedStatement.setDouble(4, location.getY());
            preparedStatement.setDouble(5, location.getZ());
            preparedStatement.setFloat(6, location.getYaw());
            preparedStatement.setFloat(7, location.getPitch());
            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException e) {
            logger.warn("Unable to save warp '{}' to database. Error: {}", name, e.getMessage(), e);
            return false;
        }
    }

    public static boolean deleteWarp(String name){
        try (Connection connection = getConnection()) {
            PreparedStatement statement = connection.prepareStatement("DELETE FROM warps WHERE warp_name=?");
            statement.setString(1, name);
            statement.executeUpdate();
            return true;
        } catch (SQLException e) {
            logger.warn("Unable to delete warp '{}' from database. Error: {}", name, e.getMessage(), e);
            return false;
        }
    }


    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public static void setupConfig() {
        hikariConfig.setJdbcUrl("jdbc:sqlite:" + BasicWarps.getInstance().getDataFolder() + "/warps.db");
        hikariConfig.setConnectionTestQuery("PRAGMA journal_mode = WAL;");
        dataSource = new HikariDataSource(hikariConfig);
    }

    public static void closeConnection(){
        if (dataSource != null && !dataSource.isClosed()) dataSource.close();
    }


}
