import java.util.ArrayList;
import java.util.List;

public class User {
    protected String userId;
    protected String name;
    protected String email;
    protected String role;
    protected List<Task> assignedTasks;

    public User(String userId, String name, String email, String role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.assignedTasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        if (task != null && !assignedTasks.contains(task)) {
            task.assignTo(this);
            assignedTasks.add(task);
        }
    }

    public void removeTask(Task task) {
        if (task != null) {
            assignedTasks.remove(task);
        }
    }

    public void viewAssignedTasks() {
        if (assignedTasks.isEmpty()) {
            System.out.println(name + " has no assigned tasks.");
            return;
        }

        System.out.println("\nTasks for " + name + ":");
        for (Task task : assignedTasks) {
            System.out.println(task);
        }
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public List<Task> getAssignedTasks() {
        return assignedTasks;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
