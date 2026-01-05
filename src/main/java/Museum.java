import java.util.LinkedHashSet;

public class Museum extends Facility {
    LinkedHashSet<String> collectionFoci;

    public Museum(String name, City city, String street, int houseNumber) {
        super(name, city, street, houseNumber);
    }

    public boolean addCollectionFocus(String focus){
        return false;
    }

    public boolean hasCollectionFocus(String focus){
        return false;
    }
}
