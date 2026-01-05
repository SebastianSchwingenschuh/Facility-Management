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
        return 0;
    }
}
