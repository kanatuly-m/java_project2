public class Main {
    public static void main(String[] args) {
        HouseBuilder builder = new DefaultHouseBuilder();
        Director director = new Director(builder);

        House minimalHouse = director.buildMinimalHouse();
        House luxuryHouse = director.buildLuxuryHouse();

        System.out.println(minimalHouse);
        System.out.println(luxuryHouse);
    }
}
