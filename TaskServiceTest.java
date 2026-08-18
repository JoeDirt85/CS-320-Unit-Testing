import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private TaskService service;

    @BeforeEach
    void setup() {
        service = new TaskService();
    }

    //test to check the add task method
    @Test
    void testAddTask() {
        Task tasks = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(tasks));
    }

    //tests the use of trying to add task with a null value for task id
    @Test
    void testAddTaskNull() {
        assertThrows(IllegalArgumentException.class, () -> service.addTask(null));
    }

    //tests to check if user attempts to add duplicate task
    @Test
    void testAddDuplicateTask() {
        Task task1 = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        Task task2 = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(task1));
        assertThrows(IllegalArgumentException.class, () -> service.addTask(task2));
    }

    //tests the method to delete a task
    @Test
    void testDeleteTask() {
        Task task = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(task));
        assertTrue(service.deleteTask("12345"));
    }

    //tests the delete method error message if the value entered is null
    @Test
    void testDeleteTaskNull() {
        Task task = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(task));
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask(null));
    }

    //tests the delete method error code if no id is found
    @Test
    void testDeleteTaskNotFound() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask("123456"));
    }

    //tests the method to update the task name
    @Test
    void testUpdateTaskName() {
        Task task = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(task));
        assertTrue(service.updateTaskName("12345", "Laundry"));
    }

    //test the update task name method error message if test id is null
    @Test
    void testUpdateTaskNameNull() {
        Task task = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(task));
        assertThrows(IllegalArgumentException.class, () -> service.updateTaskName(null,"Dishes"));
    }

    //tests the update task name error message if the test id cannot be found
    @Test
    void testUpdateTaskNameNotFound() {
        Task task = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(task));
        assertThrows(IllegalArgumentException.class, () -> service.updateTaskName("123","Dishes"));

    }

    //tests the update task description method
    @Test
    void testUpdateTaskDescription() {
        Task task = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(task));
        assertTrue(service.updateTaskDescription("12345", "Hand wash the dishes"));
    }

    //tests the update task description method error message if task id is null
    @Test
    void testUpdateTaskDescriptionNull() {
        Task task = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(task));
        assertThrows(IllegalArgumentException.class, () -> service.updateTaskDescription(null,"Hand wash the dishes"));
    }

    //tests the update task description method error message if task id cannot be found
    @Test
    void testUpdateTaskDescriptionNotFound() {
        Task task = new Task("12345", "Dishes", "Put dishes into the dishwasher");
        assertTrue(service.addTask(task));
        assertThrows(IllegalArgumentException.class, () -> service.updateTaskDescription("123","Hand wash the dishes"));

    }

}