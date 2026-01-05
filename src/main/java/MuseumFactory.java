public class MuseumFactory implements FacilityFactory{

    @Override
    public Facility createFromString(String facility) {
        //name;street;house_number;zip_code;city;collection_foci
        //Altes Schützenhaus;Schießstättenstraße;17;4470;Enns;Volkskunde, Alltagskultur

        String[] parts = facility.split(";");
        String name = parts[0];
        String street = parts[1];
        int houseNumber = Integer.parseInt(parts[2]);
        int zipCode = Integer.parseInt(parts[3]);
        String cityName = parts[4];
        City city = FacilityRepository.getInstance().createCityIfNotExists(zipCode, cityName);


        Museum newMuseum = new Museum(name, city, street, houseNumber);

        String[] foci = parts[5].split(",");
        for(String focus : foci){
            newMuseum.addCollectionFocus(focus.trim());
        }
        return newMuseum;
    }
}
