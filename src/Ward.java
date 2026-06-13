import java.util.ArrayList;
import java.util.List;

public class Ward {
    private final String type;
    private final List<Bed> beds;

    public Ward(String type, int capacity) {
        this.type = type.toUpperCase();
        this.beds = new ArrayList<>();
        for (int i = 1; i <= capacity; i++) {
            beds.add(new Bed(i, this.type));
        }
    }

    public String getType() { return type; }
    public List<Bed> getBeds() { return beds; }
    public int getCapacity() { return beds.size(); }

    public int getFreeBedCount() {
        int count = 0;
        for (Bed bed : beds) {
            if (!bed.isOccupied()) count++;
        }
        return count;
    }

    public int getOccupiedBedCount() {
        return getCapacity() - getFreeBedCount();
    }

    public Bed getFreeBed() {
        for (Bed bed : beds) {
            if (!bed.isOccupied()) return bed;
        }
        return null;
    }

    public boolean hasFreeBed() {
        return getFreeBed() != null;
    }

    public boolean dischargePatient(int patientId) {
        for (Bed bed : beds) {
            if (bed.isOccupied() && bed.getAssignedPatient().getId() == patientId) {
                bed.free();
                return true;
            }
        }
        return false;
    }

    public void printStatus() {
        System.out.printf("%-10s | Capacity: %2d | Occupied: %2d | Free: %2d%n",
                type, getCapacity(), getOccupiedBedCount(), getFreeBedCount());
        for (Bed bed : beds) {
            System.out.println("   " + bed);
        }
    }
}