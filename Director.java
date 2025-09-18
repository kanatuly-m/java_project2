public class Director {
    private HouseBuilder builder;

    public Director(HouseBuilder builder) {
        this.builder = builder;
    }

    public House buildMinimalHouse() {
        builder.setFloors(1);
        builder.setRooms(2);
        builder.setGarage(false);
        builder.setGarden(false);
        builder.setRoofType("Standard");
        builder.setAddress("Unspecified");
        return builder.build();
    }

    public House buildLuxuryHouse() {
        builder.setFloors(2);
        builder.setRooms(6);
        builder.setGarage(true);
        builder.setGarden(true);
        builder.setRoofType("Gable Roof");
        builder.setAddress("Astana, Main Street 25");
        return builder.build();
    }
}
