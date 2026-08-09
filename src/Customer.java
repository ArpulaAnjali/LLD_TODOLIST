public class Customer extends User {
    public Customer(String userId, String name, String email) {
        super(userId, name, email, "CUSTOMER");
    }

    public void updateTaskStatus(Task task, Task.Status status) {
        if (task != null) {
            task.updateStatus(status);
        }
    }

    public void viewMyTasks() {
        viewAssignedTasks();
    }
}
