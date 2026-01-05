import java.util.Objects;

public class School extends Facility {
    private SchoolType schoolType;

    public School(String name, City city, String street, int houseNumber, String schoolType) {
        super(name, city, street, houseNumber);
        this.schoolType = getSchoolTypeFromString(schoolType);
    }

    public SchoolType getSchoolType() {
        return schoolType;
    }

    private void setSchoolType(SchoolType schoolType) {
        this.schoolType = schoolType;
    }

    private SchoolType getSchoolTypeFromString(String schoolType) {
        switch (schoolType) {
            case ("Technische Lehranstalt"):
                return SchoolType.HTL;
            case ("AHS-Langform"):
                return SchoolType.AHS;
            case ("Kaufmännische Schule"):
                return SchoolType.HAK;
            case ("Kolleg"):
                return SchoolType.KOLLEG;
            case ("Mittelschule"), ("Neue Mittelschule"):
                return SchoolType.MS;
            case ("Volksschule"):
                return SchoolType.VS;
            default:
                return SchoolType.SONSTIGE;
        }
    }

    @Override
    public String toString() {
        //"Höhere Technische Bundeslehranstalt Leonding (Limesstraße 14, 4060 Leonding) - HTL", htlLeonding.toString());

        return String.format("%s - %s", super.toString(), this.getSchoolType().toString());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        School school = (School) o;
        return schoolType == school.schoolType;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), schoolType);
    }
}
