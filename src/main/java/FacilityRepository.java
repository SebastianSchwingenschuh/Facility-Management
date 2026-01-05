import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Predicate;

public class FacilityRepository {
    private static FacilityRepository instance;
    TreeMap<Integer, City> cities = new TreeMap<>();
    private TreeSet<Facility> facilities = new TreeSet<>();

    private FacilityRepository() {}

    public static FacilityRepository getInstance(){
        if(instance == null){
            instance = new FacilityRepository();
        }
        return instance;
    }

    public boolean addFacility(Facility facility){
        return false;
    }

    public City createCityIfNotExists(int zipCode, String cityName){
        return null;
    }

    public City getCityByZipCode(int zipCode){
        return null;
    }

    public List<Facility> getFacilitiesByPredicate(Predicate<Facility> predicate){
        return null;
    }

    public List<Facility> getFacilitiesByZipCode(int zipCode){
        return null;
    }

    public int readFromFile(String filePath, FacilityFactory facilityFactory){
        return -1;
    }
}
