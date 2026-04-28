// This class acts as the View in the MVC pattern.
// It is responsible for displaying the data to the user.
public class EmployeeView {
    public void printEmployeeDetails(Employee employee) {
        System.out.println("Employee Details:");
        System.out.println("ID: " + employee.getId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Email: " + employee.getEmail());
    }
}
