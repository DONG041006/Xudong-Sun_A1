public class GeneralPractitioner extends HealthProfessional {
    // Unique instance variable of subclass: general clinic location
    private String generalPracticeLocation;

    // 1. Default constructor
    public GeneralPractitioner() {
        super(); // Call the default constructor of the base class
        this.generalPracticeLocation = "Unknown Location";
    }

    // 2. Constructor with parameters (initialize base class + subclass attributes)
    public GeneralPractitioner(int id, String name, String specializationField, String generalPracticeLocation) {
        super(id, name, specializationField); // Call the base class constructor with parameters
        this.generalPracticeLocation = generalPracticeLocation;
    }

    // 3. Printing method (including doctor type)
    @Override
    public void printDetails() {
        System.out.println("=== Health Professional Type: General Practitioner ===");
        super.printDetails(); // Call the base class printing method to avoid code duplication
        System.out.println("General Practice Location: " + generalPracticeLocation);
        System.out.println(); // Blank line, optimize output format
    }

    // Getter（The follow-up appointment system may require access, which is optional but recommended）
    public String getGeneralPracticeLocation() {
        return generalPracticeLocation;
    }
}
