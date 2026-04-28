// This class acts as the Controller in the MVC pattern.
// It coordinates between the Model and the View.
public class EmployeeController {
    private Employee e;
    private EmployeeView ev;

    public EmployeeController(Employee model, EmployeeView view) {
        this.e = model;
        this.ev = view;
    }

    // Methods to update the Model
    public void setEmployeeName(String name) { e.setName(name); }
    public void setEmployeeEmail(String email) { e.setEmail(email); }
    public void setEmployeeId(int id) { e.setId(id); }

    // Methods to get data from the Model
    public String getEmployeeName() { return e.getName(); }
    public String getEmployeeEmail() { return e.getEmail(); }
    public int getEmployeeId() { return e.getId(); }

    // Updates the View
    public void view() {
        ev.printEmployeeDetails(e);
    }
}
