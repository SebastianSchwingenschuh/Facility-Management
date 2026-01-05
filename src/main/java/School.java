public class School extends Facility {
    private SchoolType schoolType;

    public School(String name, City city, String street, int houseNumber, String schoolType) {
        super(name, city, street, houseNumber);
        this.schoolType = SchoolType.valueOf(schoolType);
    }

    public SchoolType getSchoolType() {
        return schoolType;
    }

    private void setSchoolType(SchoolType schoolType) {
        this.schoolType = schoolType;
    }
}
