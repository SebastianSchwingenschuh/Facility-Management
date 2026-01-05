import java.util.Objects;

public abstract class Facility implements Comparable<Facility>{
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
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Facility facility = (Facility) o;
        return houseNumber == facility.houseNumber && Objects.equals(street, facility.street);
    }

    @Override
    public int hashCode() {
        return Objects.hash(street, houseNumber);
    }

    @Override
    public int compareTo(Facility o) {
        int result = this.city.compareTo(o.getCity());
        if(result == 0){
            result = this.street.compareTo(o.getStreet());
            if(result == 0){
                result = Integer.compare(this.houseNumber, o.getHouseNumber());
            }
        }
        return result;
    }

    @Override
    public String toString() {

        return String.format("%s (%s %d, %d %s)", this.getName(), this.getStreet(), this.getHouseNumber(), this.getCity().getZipCode(), this.getCity().getName());
    }
}
