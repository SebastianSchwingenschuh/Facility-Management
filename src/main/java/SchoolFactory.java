public class SchoolFactory implements FacilityFactory {
    @Override
    public Facility createFromString(String facility) {
        //school_id;school_type;name;street;house_number;zip_code;city;administration
        //410021;Volksschule;Volksschule Allhaming;Allhaming;38;4511;Allhaming;VL Anita Kretschmer (prov. Leiterin)

        String[] parts = facility.split(";");
        String name = parts[2];
        String street = parts[3];
        int houseNumber = Integer.parseInt(parts[4]);
        int zipCode = Integer.parseInt(parts[5]);
        String cityName = parts[6];
        City city = FacilityRepository.getInstance().createCityIfNotExists(zipCode, cityName);
        String schoolType = parts[1];

        return new School(name, city, street, houseNumber, schoolType);
    }
}
