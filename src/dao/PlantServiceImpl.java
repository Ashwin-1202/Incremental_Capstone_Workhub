package dao;

import entity.Plant;
import exception.DatabaseOperationException;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlantServiceImpl implements IPlantService {

    private static Connection connection;

    public PlantServiceImpl() {
        connection = DBConnection.getConnection();
    }

    @Override
    public Plant getPlantById(int plantId) throws DatabaseOperationException {
        String sql = "SELECT PlantID, PlantName, City FROM Plant WHERE PlantID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, plantId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to load plant " + plantId, e);
        }
    }

    @Override
    public List<Plant> getAllPlants() throws DatabaseOperationException {
        List<Plant> list = new ArrayList<>();
        String sql = "SELECT PlantID, PlantName, City FROM Plant";
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
            return list;
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to load plants", e);
        }
    }

    @Override
    public void addPlant(Plant p) throws DatabaseOperationException {
        String sql = "INSERT INTO Plant (PlantName, City) VALUES (?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, p.getPlantName());
            ps.setString(2, p.getCity());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to add plant", e);
        }
    }

    @Override
    public void updatePlant(Plant p) throws DatabaseOperationException {
        String sql = "UPDATE Plant SET PlantName=?, City=? WHERE PlantID=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, p.getPlantName());
            ps.setString(2, p.getCity());
            ps.setInt(3, p.getPlantID());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to update plant", e);
        }
    }

    @Override
    public void deletePlant(int plantId) throws DatabaseOperationException {
        String sql = "DELETE FROM Plant WHERE PlantID=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, plantId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Failed to delete plant", e);
        }
    }

    private Plant mapRow(ResultSet rs) throws SQLException {
        Plant p = new Plant();
        p.setPlantID(rs.getInt("PlantID"));
        p.setPlantName(rs.getString("PlantName"));
        p.setCity(rs.getString("City"));
        return p;
    }
}