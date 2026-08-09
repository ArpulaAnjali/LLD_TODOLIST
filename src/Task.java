import java.time.LocalDate;

public class Task {
    public enum Status {
        TODO,
        IN_PROGRESS,
        COMPLETED
    }

    private static int taskCounter = 1;

    private final String taskId;
    private final String title;
    private final String description;
    private Status status;
    private final String priority;
    private final LocalDate dueDate;
    private final User createdBy;
    private User assignedTo;

    public Task(String title, String description, String priority, LocalDate dueDate, User createdBy) {
        this.taskId = "T" + taskCounter++;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.createdBy = createdBy;
        this.status = Status.TODO;
        this.assignedTo = createdBy;
    }

    public void updateStatus(Status status) {
        this.status = status;
    }

    public void assignTo(User user) {
        this.assignedTo = user;
    }

    public String getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Status getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public User getAssignedTo() {
        return assignedTo;
    }

    @Override
    public String toString() {
        return "Task{" +
                "taskId='" + taskId + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", priority='" + priority + '\'' +
                ", dueDate=" + dueDate +
                ", assignedTo=" + (assignedTo != null ? assignedTo.getName() : "Unassigned") +
                '}';
    }
}
