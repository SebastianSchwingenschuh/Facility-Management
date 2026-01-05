import java.util.LinkedHashSet;

public class Museum extends Facility {
    LinkedHashSet<String> collectionFoci = new LinkedHashSet<>();

    public Museum(String name, City city, String street, int houseNumber) {
        super(name, city, street, houseNumber);
    }

    public boolean addCollectionFocus(String focus) {
        if (!collectionFoci.contains(focus)) {
            collectionFoci.add(focus);
            return true;
        }
        return false;
    }

    public boolean hasCollectionFocus(String focus) {
        return collectionFoci.contains(focus);
    }

    @Override
    public String toString() {
        //"Biologiezentrum Linz (J.-W.-Klein-Straße 73, 4040 Linz) - Sammlungsschwerpunkte: Naturwissenschaft", biologiezentrum.toString()
        return String.format("%s - Sammlungsschwerpunkte: %s", super.toString(), this.collectionFoci.toString().substring(1, this.collectionFoci.toString().length() - 1));
    }
}
