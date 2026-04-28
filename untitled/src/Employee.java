// This class acts as the Model in the MVC pattern.
// It represents the data structure for an Employee.
public class Employee {
    private int id;
    private String name;
    private String email;

    // Constructor to initialize the employee data
    public Employee(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}
