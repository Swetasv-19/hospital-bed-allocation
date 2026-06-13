import java.util.HashMap;
import java.util.Map;

public class Hospital {
    private final Map<String, Ward> wards;

    public Hospital() {
        wards = new HashMap<>();
    }

    public void addWard(String type, int capacity) {
        wards.put(type.toUpperCase(), new Ward(type, capacity));
    }

    public Ward getWard(String type) {
        return wards.get(type.toUpperCase());
    }

    public boolean hasWard(String type) {
        return wards.containsKey(type.toUpperCase());
    }

    public Map<String, Ward> getWards() {
        return wards;
    }

    public String findPatientWard(int patientId) {
        for (Ward ward : wards.values()) {
            for (Bed bed : ward.getBeds()) {
                if (bed.isOccupied() && bed.getAssignedPatient().getId() == patientId) {
                    return ward.getType();
                }
            }
        }
        return null;
    }

    public void printAllWards() {
        if (wards.isEmpty()) {
            System.out.println("No wards configured.");
            return;
        }
        for (Ward ward : wards.values()) {
            ward.printStatus();
            System.out.println();
        }
    }
}