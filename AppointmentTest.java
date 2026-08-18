import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class AppointmentTest {

    private Appointment appointment;

    //creates the valid test case for each test
    @BeforeEach
    public void setUp() {appointment = new Appointment("1234", LocalDate.of(2026, 8, 15), "Routine check-up");}


    //tests the validation for appointmentId
    @Test
    void testAppointmentIdValidation() {
        //tests if ID is null
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Appointment(null, LocalDate.of(2026, 8, 15), "Routine check-up"));
        //tests if ID value is greater than 10
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Appointment("12345678901", LocalDate.of(2026, 8, 15), "Routine check-up"));
    }

    //tests the validation for appointment date
    @Test
    void testAppointmentDateValidation() {
        //tests if the date value is null
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Appointment("1234", null, "Routine check-up"));
        //tests if the date value is in the past
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Appointment("1234", LocalDate.of(2026, 5, 20), "Routine check-up"));
    }

    //tests the validation for the appointment description
    @Test
    void testAppointmentDescriptionValidation() {
        //tests if the description value is null
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Appointment("1234", LocalDate.of(2026, 8, 15), null));
        //tests if the description value is longer than 50 characters
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Appointment("1234", LocalDate.of(2026, 8, 15), "Routine check-up, then we will attempt to schedule the patient if there is any abnormalities."));
    }

    //tests for the getter and setters
    //tests the method for getting appointment ID
    @Test
    void testAppointmentIdSuccess() {
        assertEquals( "1234",appointment.getAppointmentId());
    }

    //tests the method for getting and setting the appointment Date
    @Test
    void testAppointmentDateSuccess() {
        appointment.setAppointmentDate(LocalDate.of(2026, 8, 15));
        assertEquals(LocalDate.of(2026, 8, 15), appointment.getAppointmentDate());
    }

    //tests the methods for getting and setting appointment description
    @Test
    void testAppointmentDescriptionSuccess() {
        appointment.setAppointmentDescription("Routine check-up");
        assertEquals("Routine check-up", appointment.getAppointmentDescription());
    }

    //Tests the validation for setting appointmentDate
    @Test
    void testSetAppointmentDateValidation() {
        assertThrows(IllegalArgumentException.class, () -> appointment.setAppointmentDate(null));
        assertThrows(IllegalArgumentException.class, () -> appointment.setAppointmentDate(LocalDate.of(2025, 8, 15)));
    }

    //tests the validation for setting the appointment description
    @Test
    void testSetAppointmentDescriptionValidation() {
        assertThrows(IllegalArgumentException.class, () -> appointment.setAppointmentDescription(null));
        assertThrows(IllegalArgumentException.class, () -> appointment.setAppointmentDescription("Routine check-up and then take the patient for an x-ray to make sure no broen bones."));
    }

}