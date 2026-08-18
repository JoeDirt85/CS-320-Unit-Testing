import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TaskTest {

    private Task task;

        //Creates a valid Task object before each test case runs
    @BeforeEach
    public void setUp() {
        task = new Task("12345", "Dishes", "Take dishes and put them in the dishwasher");
    }

    //Test the validation for the task ID
    @Test
    void testTaskIdValidation() {
        //tests if the ID is null
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Task(null, "Dishes", "Take dishes and put them in the dishwasher"));
        //tests if the ID is longer than 10 chars
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Task("12345678901", "Dishes", "Take dishes and put them in the dishwasher"));
    }

    //Tests the validation for the task name
    @Test
    void testTaskNameValidation() {
        //tests against task name being null
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Task("12345", null, "Take dishes and put them in the dishwasher"));
        //tests against the task name being greater than 20 chars
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Task("12345", "Dishes and doing laundry", "Take dishes and put them in the dishwasher"));
    }

    //Tests the validation for the task description
    @Test
    void testTaskDescriptionValidation() {
        //tests against the task description being null
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Task("12345", "Dishes", null));
        //tests against the task description being greater than 50 chars
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Task("12345", "Dishes", "Take the dishes rinse them off and them put them into the dishwasher"));
    }

    //Tests for the getters and setters
    //Test for getting the task ID
    @Test
    void testTaskIdSuccess() {
        assertEquals("12345", task.getTaskId());
    }

    //tests for the setting and getting the task name
    @Test
    void testTaskNameSuccess() {
        task.setTaskName("Dishes");
        assertEquals("Dishes", task.getTaskName());
    }

    //tests for the setting and getting the task description
    @Test
    void testTaskDescriptionSuccess() {
        task.setTaskDescription("Take dishes and put them in the dishwasher");
        assertEquals("Take dishes and put them in the dishwasher", task.getTaskDescription());
    }

    //Tests the set task name validation
    @Test
    void testSetTaskNameValidation() {
        //tests against null value
        assertThrows(IllegalArgumentException.class, () -> task.setTaskName(null));
        //tests against value over 20 chars
        assertThrows(IllegalArgumentException.class, () -> task.setTaskName("Dishes and doing laundry"));
    }

    @Test
    void testSetTaskDescriptionValidation() {
        //tests against null value
        assertThrows(IllegalArgumentException.class, () -> task.setTaskDescription(null));
        //tests against value over 50 chars
        assertThrows(IllegalArgumentException.class, () -> task.setTaskDescription("Take the dishes rinse them off and them put them into the dishwasher"));
    }

}