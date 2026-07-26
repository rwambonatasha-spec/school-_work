public class SessionNote {

    private int noteId;
    private int appointmentId;
    private String encryptedContent;

    // Default constructor
    public SessionNote() {
    }

    // Constructor with parameters
    public SessionNote(int noteId, int appointmentId, String encryptedContent) {
        this.noteId = noteId;
        this.appointmentId = appointmentId;
        this.encryptedContent = encryptedContent;
    }

    // Getters and Setters
    public int getNoteId() {
        return noteId;
    }

    public void setNoteId(int noteId) {
        this.noteId = noteId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getEncryptedContent() {
        return encryptedContent;
    }

    public void setEncryptedContent(String encryptedContent) {
        this.encryptedContent = encryptedContent;
    }
}
