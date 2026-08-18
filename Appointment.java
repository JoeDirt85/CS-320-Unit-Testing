import java.time.LocalDate;

public class Appointment {

    //declaration of class variables
    private final String appointmentId;
    private LocalDate appointmentDate;
    private String appointDescription;

    //class constructor
    public Appointment(String appointmentId, LocalDate appointmentDate, String appointDescription) {

        //checks if appointment ID is null and not longer than 10 characters
        if (appointmentId == null || appointmentId.length() > 10) {
            throw new IllegalArgumentException("Invalid input, Please enter a valid input.");
        }

        //checks if appointment date is null and in the past
        if (appointmentDate == null || appointmentDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Invalid input, please enter a valid input.");
        }

        //checks if the appointment description is null and is less than 50 characters
        if (appointDescription == null || appointDescription.length() > 50) {
            throw new IllegalArgumentException("Invalid input, please enter a valid input.");
        }

        //used to set the constructor fields with the parameter values
        this.appointmentId = appointmentId;
        this.appointmentDate = appointmentDate;
        this.appointDescription = appointDescription;
    }

    //the getter and setters for the class
    //appointmentId is a constant value, so getter is only needed

    public String getAppointmentId() {
        return appointmentId;
    }

    //getter for appointmentDate
    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    //setter for appointmentDate
    public void setAppointmentDate(LocalDate appointmentDate) {
        //checks if appointment date is null and in the past
        if (appointmentDate == null || appointmentDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Invalid input, please enter a valid input.");
        }
        this.appointmentDate = appointmentDate;
    }

    //getter for appointmentDescription
    public String getAppointmentDescription() {
        return appointDescription;
    }

    //setter for appointmentDescription
    public void setAppointmentDescription(String appointDescription) {
        //checks if the appointment description is null and is less than 50 characters
        if (appointDescription == null || appointDescription.length() > 50) {
            throw new IllegalArgumentException("Invalid input, please enter a valid input.");
        }
        this.appointDescription = appointDescription;
    }
}
