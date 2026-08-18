import java.util.ArrayList;

public class TaskService {

    //declaration of task array
    ArrayList<Task> tasks = new ArrayList<Task>();

    //method for adding task
    public boolean addTask(Task taskId) {
        //checks if user entered task ID is null and throws invalid argument exception
        if (taskId == null) {
            throw new IllegalArgumentException("Invalid Input, task ID cannot be null.");
        } else { //if value isn't null, loops through list and compares tasks with user entered taskId
            for (Task t : tasks) {
                if (t.getTaskId().equals(taskId.getTaskId())) {
                    //if found throws error saying task ID already exists
                    throw new IllegalArgumentException("Task ID already exists, enter a new task ID.");
                }
            }
            //if no matching task ID can be found, adds taskID to list and returns true
            tasks.add(taskId);
            return true;
        }
    }

    //method to delete task by task ID
    public boolean deleteTask(String taskId) {
        //checks if user entered task ID is null and throws error if so
        if (taskId == null) {
            throw new IllegalArgumentException("Invalid input, task ID cannot be null.");
        } else {//branch if task ID is not null, loops through until index is found
            for (int i = 0; i < tasks.size(); ++i) {
                //if statement that when match is found, removes task and returns true
                if (tasks.get(i).getTaskId().equals(taskId)) {
                    tasks.remove(i);
                    return true;
                }
            }
        }
        //throw error code if Id is not found
        throw new IllegalArgumentException("Task ID cannot be found.");
    }

    //method to update the task name
    public boolean updateTaskName(String taskId, String taskName) {
        //checks if the user entered data is null
        if (taskId == null) {
            throw new IllegalArgumentException("Invalid input, task ID cannot be null.");
        } else {
            //loops through until task id is found, then sets the task name
            for (Task t : tasks) {
                if (t.getTaskId().equals(taskId)) {
                    t.setTaskName(taskName);
                    return true;
                }
            }
        }
        //throws error message if no id is found
        throw new IllegalArgumentException("Task ID cannot be found.");
    }

    //method to update the task description
    public boolean updateTaskDescription(String taskId, String taskDescription) {
        //checks if the entered value is null
        if (taskId == null) {
            throw new IllegalArgumentException("Invalid input, task ID cannot be null.");
        } else { //runs through the list searching for matching task id, adds description and returns true if found
            for (Task t : tasks) {
                if (t.getTaskId().equals(taskId)) {
                    t.setTaskDescription(taskDescription);
                    return true;
                }
            }
        }
        //error message if task id is not found
        throw new IllegalArgumentException("Task ID cannot be found.");
    }


}