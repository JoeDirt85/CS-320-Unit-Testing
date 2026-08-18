public class Task {
    //Declaration of class variables
    private final String taskId;
    private String taskName;
    private String taskDescription;

    //Class constructor
    public Task(String taskId, String taskName, String taskDescription) {

        //checks if taskId is null or length is greater than 10 char
        if (taskId == null || taskId.length() > 10) {
            throw new IllegalArgumentException("Invalid task ID, please enter a valid Id.");
        }
        //checks if taskName is null or length is greater than 20 char
        if (taskName == null || taskName.length() > 20) {
            throw new IllegalArgumentException("Invalid task name, please enter a valid Name.");
        }
        //checks if taskDescription is null or length is greater than 50 char
        if (taskDescription == null || taskDescription.length() > 50) {
            throw new IllegalArgumentException("Invalid task description, please enter a valid description.");
        }
        //sets the fields with their parameter values
        this.taskId = taskId;
        this.taskName = taskName;
        this.taskDescription = taskDescription;
    }

    //getter and setters methods for class variables
    //taskId is a constant variable so no setter is needed
    public String getTaskId () {
        return taskId;
    }

    //getter method for taskName
    public String getTaskName() {
        return taskName;
    }

    //setter method for taskName
    public void setTaskName(String taskName) {
        if (taskName == null || taskName.length() > 10) {
            throw new IllegalArgumentException("Invalid task name, please enter a valid name.");
        }
        this.taskName = taskName;
    }

    //getter method for taskDescription
    public String getTaskDescription() {
        return taskDescription;
    }

    //setter method for taskDescription
    public void setTaskDescription(String taskDescription) {
        if (taskDescription == null || taskDescription.length() > 50) {
            throw new IllegalArgumentException("Invalid task description, please enter a valid description.");
        }
        this.taskDescription = taskDescription;
    }
}
