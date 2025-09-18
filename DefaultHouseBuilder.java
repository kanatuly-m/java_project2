public class DefaultHouseBuilder implements HouseBuilder {
    private House house;

    public DefaultHouseBuilder() {
        this.house = new House();
    }

    @Override
    public void setFloors(int floors) {
        house.setFloors(floors);
    }

    @Override
    public void setRooms(int rooms) {
        house.setRooms(rooms);
    }

    @Override
    public void setGarage(boolean garage) {
        house.setGarage(garage);
    }

    @Override
    public void setGarden(boolean garden) {
        house.setGarden(garden);
    }

    @Override
    public void setRoofType(String roofType) {
        house.setRoofType(roofType);
    }

    @Override
    public void setAddress(String address) {
        house.setAddress(address);
    }

    @Override
    public House build() {
        House finished = this.house;   
        this.house = new House();      
        return finished;               
    }
}
