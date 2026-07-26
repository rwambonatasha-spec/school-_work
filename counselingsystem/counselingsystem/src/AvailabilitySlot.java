import java.sql.Timestamp;

public class AvailabilitySlot {

    private int slotId;
    private int counselorId;
    private Timestamp startTime;
    private Timestamp endTime;
    private boolean isBooked;

    // Default constructor
    public AvailabilitySlot() {
    }

    // Constructor with parameters
    public AvailabilitySlot(int slotId, int counselorId, Timestamp startTime,
                            Timestamp endTime, boolean isBooked) {
        this.slotId = slotId;
        this.counselorId = counselorId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isBooked = isBooked;
    }

    // Getters and Setters
    public int getSlotId() {
        return slotId;
    }

    public void setSlotId(int slotId) {
        this.slotId = slotId;
    }

    public int getCounselorId() {
        return counselorId;
    }

    public void setCounselorId(int counselorId) {
        this.counselorId = counselorId;
    }

    public Timestamp getStartTime() {
        return startTime;
    }

    public void setStartTime(Timestamp startTime) {
        this.startTime = startTime;
    }

    public Timestamp getEndTime() {
        return endTime;
    }

    public void setEndTime(Timestamp endTime) {
        this.endTime = endTime;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}
