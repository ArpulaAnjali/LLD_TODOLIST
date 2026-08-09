import java.time.LocalDate;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Admin admin = new Admin("A101", "Alice", "alice@todoapp.com");
        Customer customer = new Customer("C201", "Bob", "bob@todoapp.com");

        Task task1 = admin.createTaskForCustomer(
                customer,
                "Prepare Project Plan",
                "Create the initial release plan and milestones.",
                "HIGH",
                LocalDate.of(2026, 8, 12)
        );

        Task task2 = new Task(
                "Review Requirements",
                "Check all customer requirements and update notes.",
                "MEDIUM",
                LocalDate.of(2026, 8, 14),
                customer
        );

        customer.addTask(task2);
        customer.updateTaskStatus(task1, Task.Status.IN_PROGRESS);
        admin.assignTask(customer, task2);

        System.out.println("=== ADMIN DASHBOARD ===");
        admin.viewAllCustomerTasks(List.of(customer));

        System.out.println("\n=== CUSTOMER TASK REPORT ===");
        customer.viewMyTasks();

        System.out.println("\n=== TASK DETAIL ===");
        System.out.println(task1);
    }
}

