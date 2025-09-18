public class House {
    private int floors;
    private int rooms;
    private boolean garage;
    private boolean garden;
    private String roofType;
    private String address;

    public void setFloors(int floors) { this.floors = floors; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public void setGarage(boolean garage) { this.garage = garage; }
    public void setGarden(boolean garden) { this.garden = garden; }
    public void setRoofType(String roofType) { this.roofType = roofType; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public String toString() {
        return "House{" +
                "floors=" + floors +
                ", rooms=" + rooms +
                ", garage=" + garage +
                ", garden=" + garden +
                ", roofType='" + roofType + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
