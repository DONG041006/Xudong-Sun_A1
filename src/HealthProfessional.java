public class HealthProfessional {
    //instance variable
    private int id; //numbers only
    private String name; // Doctor's name
    private String specializationField; // General attribute: professional field

    // 1.default constructor
    public HealthProfessional() {
        this.id = 0;
        this.name = "Unknown";
        this.specializationField = "General Health";
    }

    // 2. Constructor with parameters (initializing all instance variables)
    public HealthProfessional(int id, String name, String specializationField) {
        this.id = id;
        this.name = name;
        this.specializationField = specializationField;
    }

    // 3. Method for printing all instance variables
    public void printDetails() {
        System.out.println("Health Professional ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Specialization Field: " + specializationField);
    }

    // Getter and Setter (used when a subclass needs to access properties of the superclass, optional but recommended)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecializationField() {
        return specializationField;
    }
}