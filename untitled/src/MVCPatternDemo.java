// This is the entry point of the application.
public class MVCPatternDemo {
    public static void main(String[] args) {
        // 1. Create a Model (Initial data)
        Employee model = new Employee(20240628, "Nada Shams Eldin", "nada@example.com");

        // 2. Create a View
        EmployeeView view = new EmployeeView();

        // 3. Create a Controller and link it with Model and View
        EmployeeController controller = new EmployeeController(model, view);

        // 4. Show initial data
        System.out.println("--- Initial State ---");
        controller.view();

        // 5. Update data through the controller
        controller.setEmployeeName("Nada Ramadan");
        controller.setEmployeeEmail("nada.ramadan@fcai.cu.edu.eg");

        // 6. Show updated data
        System.out.println("\n--- Updated State ---");
        controller.view();
    }
}