public interface HouseBuilder {
    void setFloors(int floors);
    void setRooms(int rooms);
    void setGarage(boolean garage);
    void setGarden(boolean garden);
    void setRoofType(String roofType);
    void setAddress(String address);
    House build();
}
