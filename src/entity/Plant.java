package entity;

public class Plant {

    private int plantID;
    private String plantName;
    private String city;

    public Plant() { }

    public Plant(int plantID, String plantName, String city) {
        this.plantID = plantID;
        setPlantName(plantName);
        setCity(city);
    }

    public int getPlantID() { return plantID; }
    public void setPlantID(int plantID) { this.plantID = plantID; }

    public String getPlantName() { return plantName; }
    public void setPlantName(String plantName) {
        if (plantName == null || plantName.isBlank())
            throw new IllegalArgumentException("Plant name cannot be empty");
        this.plantName = plantName;
    }

    public String getCity() { return city; }
    public void setCity(String city) {
        if (city == null || city.isBlank())
            throw new IllegalArgumentException("City cannot be empty");
        this.city = city;
    }

    @Override
    public String toString() {
        return "Plant{id=" + plantID + ", name='" + plantName + "', city='" + city + "'}";
    }
}