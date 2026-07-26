public class Appointment {

    private int appointmentId;
    private int studentId;
    private int counselorId;
    private int slotId;
    private String status;

    // Default constructor
    public Appointment() {
    }

    // Constructor with parameters
    public Appointment(int appointmentId, int studentId, int counselorId,
                       int slotId, String status) {
        this.appointmentId = appointmentId;
        this.studentId = studentId;
        this.counselorId = counselorId;
        this.slotId = slotId;
        this.status = status;
    }

    // Getters and Setters
    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCounselorId() {
        return counselorId;
    }

    public void setCounselorId(int counselorId) {
        this.counselorId = counselorId;
    }

    public int getSlotId() {
        return slotId;
    }

    public void setSlotId(int slotId) {
        this.slotId = slotId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}