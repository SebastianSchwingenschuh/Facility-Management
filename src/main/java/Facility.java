public class Facility implements Comparable<Facility>{
    private City city;
    private String name;
    private String street;
    private int houseNumber;

    public Facility(String name, City city, String street, int houseNumber) {
        this.city = city;
        this.name = name;
        this.street = street;
        this.houseNumber = houseNumber;
    }

    public City getCity() {
        return city;
    }

    private void setCity(City city) {
        this.city = city;
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }

    public String getStreet() {
        return street;
    }

    private void setStreet(String street) {
        this.street = street;
    }

    public int getHouseNumber() {
        return houseNumber;
    }

    private void setHouseNumber(int houseNumber) {
        this.houseNumber = houseNumber;
    }

    @Override
    public int compareTo(Facility o) {
        return 0;
    }
}
