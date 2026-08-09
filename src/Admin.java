import java.time.LocalDate;
import java.util.List;

public class Admin extends User {
    public Admin(String userId, String name, String email) {
        super(userId, name, email, "ADMIN");
    }

    public Task createTaskForCustomer(Customer customer, String title, String description, String priority, LocalDate dueDate) {
        Task task = new Task(title, description, priority, dueDate, this);
        customer.addTask(task);
        return task;
    }

    public void assignTask(Customer customer, Task task) {
        if (customer != null && task != null) {
            customer.addTask(task);
            task.assignTo(customer);
        }
    }

    public void viewAllCustomerTasks(List<Customer> customers) {
        for (Customer customer : customers) {
            customer.viewAssignedTasks();
        }
    }
}
