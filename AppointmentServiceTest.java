import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class AppointmentServiceTest {

    private AppointmentService service;

    //creates a valid test case for each test
    @BeforeEach
    void setUp() {
        service = new AppointmentService();
    }

    //Tests the add appointment success
    @Test
    void testAddAppointment() {
        Appointment appointment = new Appointment("1234", LocalDate.of(2026, 8, 15), "Routine check-up");
        assertTrue(service.addAppointment(appointment));
    }

    //Tests the add appointment with a null value
    @Test
    void testAddAppointmentNull() {
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(null));
    }

    //tests the add appointment with id longer than 10 characters
    @Test
    void testAddAppointmentDuplicate() {
        Appointment appointment1 = new Appointment("1234", LocalDate.of(2026, 8, 15), "Routine check-up");
        Appointment appointment2 = new Appointment("1234", LocalDate.of(2026, 8, 15), "Routine check-up");
        assertTrue(service.addAppointment(appointment1));
        assertThrows(IllegalArgumentException.class, () -> service.addAppointment(appointment2));
    }

    //tests the delete appointment success
    @Test
    void testDeleteAppointment() {
        Appointment appointment = new Appointment("1234", LocalDate.of(2026, 8, 15), "Routine check-up");
        assertTrue(service.addAppointment(appointment));
        assertTrue(service.deleteAppointment("1234"));
    }

    //tests the delete appointment with null value
    @Test
    void testDeleteAppointmentNull() {
        Appointment appointment = new Appointment("1234", LocalDate.of(2026, 8, 15), "Routine check-up");
        assertTrue(service.addAppointment(appointment));
        assertThrows(IllegalArgumentException.class, () -> service.deleteAppointment(null));
    }

    //tests delete appointment for non-existent id
    @Test
    void testDeleteAppointmentDoesNotExist() {
        Appointment appointment = new Appointment("1234", LocalDate.of(2026, 8, 15), "Routine check-up");
        assertTrue(service.addAppointment(appointment));
        assertThrows(IllegalArgumentException.class, () -> service.deleteAppointment("1"));
    }


}


