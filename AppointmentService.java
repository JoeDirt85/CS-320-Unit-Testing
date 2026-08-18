import java.util.ArrayList;


public class AppointmentService {

    //creation of list for appointments
    ArrayList<Appointment> appointments = new ArrayList<Appointment>();

    //method to add new appointment
    public boolean addAppointment(Appointment appointmentId) {
        //checks if the appointment id is null and throws error if so
        if (appointmentId == null) {
            throw new IllegalArgumentException("Invalid input, please enter a valid input.");
        }
        else {
            //loops through the list to look for matching id, if so, throws error
            for (Appointment a : appointments) {
                if (a.getAppointmentId().equals(appointmentId.getAppointmentId())) {
                    throw new IllegalArgumentException("Appointment ID already exists, please enter a new ID.");
                }
            }
        }
        //sets the appointment id, date and description and returns true
        appointments.add(appointmentId);

        return true;
    }

    //method to delete appointment
    public boolean deleteAppointment(String appointmentId) {
        //checks if ID is null, if so, throws error message
        if (appointmentId == null) {
            throw new IllegalArgumentException("Invalid input, please enter a valid input.");
        }
        else {
            //loops through list and looks for matching id and then removes it from the list
            for (int i = 0; i < appointments.size(); ++i) {
                if (appointments.get(i).getAppointmentId().equals(appointmentId)) {
                    appointments.remove(i);
                    return true;
                }
            }
        }
        //if no id is found throws error message
        throw new IllegalArgumentException("Appointment ID does not exist, enter another ID.");
    }


}
