import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Predicate;

public class FacilityRepository {
    private static FacilityRepository instance;
    TreeMap<Integer, City> cities = new TreeMap<>();
    private TreeSet<Facility> facilities = new TreeSet<>();

    private FacilityRepository() {
    }

    public static FacilityRepository getInstance() {
        if (instance == null) {
            instance = new FacilityRepository();
        }
        return instance;
    }

    public boolean addFacility(Facility facility) {
        return facilities.add(facility);
    }

    public City createCityIfNotExists(int zipCode, String cityName) {
        if (cities.containsKey(zipCode)) {
            return cities.get(zipCode);
        }
        cities.put(zipCode, new City(zipCode, cityName));
        return cities.get(zipCode);
    }

    public City getCityByZipCode(int zipCode) {
        City city = cities.get(zipCode);
        if (city == null) {
            throw new FacilityManagementException(FacilityManagementException.ZIP_CODE_NOT_FOUND_MESSAGE);
        }
        return city;
    }

    public List<Facility> getFacilitiesByPredicate(Predicate<Facility> predicate) {
        return this.facilities.stream().filter(predicate).toList();
    }

    public List<Facility> getFacilitiesByZipCode(int zipCode) {
        if (!cities.containsKey(zipCode)) {
            throw new FacilityManagementException(FacilityManagementException.ZIP_CODE_NOT_FOUND_MESSAGE);
        }
        List<Facility> facilitiesList = new ArrayList<>();
        for (Facility f : facilities) {
            if (f.getCity().getZipCode() == zipCode) {
                facilitiesList.add(f);
            }
        }

        return facilitiesList;
    }

    public int readFromFile(String filePath, FacilityFactory facilityFactory) {
        int errorCount = 0;
        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            lines.removeFirst();
            for (String line : lines) {
//                if(line == null || line.trim().isEmpty()){
//                    continue;
//                }
                try {
                    addFacility(facilityFactory.createFromString(line));
                } catch (Exception e) {
                    errorCount++;
                }
            }
        } catch (IOException e) {
            throw new FacilityManagementException(FacilityManagementException.IO_EXCEPTION_MESSAGE, e);
        }
        return errorCount;
    }
}
