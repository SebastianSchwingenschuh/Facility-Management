import java.util.Objects;

public class City implements Comparable<City>{
    private String name;
    private int zipCode;

    public City(int zipCode, String name) {
        setZipCode(zipCode);
        setName(name);
    }

    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }

    public int getZipCode() {
        return zipCode;
    }

    private void setZipCode(int zipCode) {
        this.zipCode = zipCode;
    }

    @Override
    public int compareTo(City o) {
        return Integer.compare(this.getZipCode(), o.getZipCode());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        City city = (City) o;
        return zipCode == city.zipCode;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(zipCode);
    }

    @Override
    public String toString() {
        //"4020 Linz", linz.toString()
        return String.format("%d %s", zipCode, name);
    }
}
