import java.time.LocalDateTime;

public class Appointment {

    private String appointmentType;
    private LocalDateTime appointmentDateTime; 
    private String notes;

    // Constructor
    public Appointment(String appointmentType, LocalDateTime appointmentDateTime, String notes) {
        this.appointmentType = appointmentType;
        this.appointmentDateTime = appointmentDateTime;
        this.notes = notes;
    }

    // Getters and Setters
    public String getAppointmentType() {
        return appointmentType;
    }

    public void setAppointmentType(String appointmentType) {
        this.appointmentType = appointmentType;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "Type='" + appointmentType + '\'' +
                ", Time=" + appointmentDateTime +
                ", Notes='" + notes + '\'' +
                '}';
    }
}