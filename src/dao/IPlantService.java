package dao;

import entity.Plant;
import exception.DatabaseOperationException;
import java.util.List;

public interface IPlantService {
    Plant getPlantById(int plantId) throws DatabaseOperationException;
    List<Plant> getAllPlants() throws DatabaseOperationException;
    void addPlant(Plant plantData) throws DatabaseOperationException;
    void updatePlant(Plant plantData) throws DatabaseOperationException;
    void deletePlant(int plantId) throws DatabaseOperationException;
}