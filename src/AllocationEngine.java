import java.util.PriorityQueue;

public class AllocationEngine {
    private final Hospital hospital;
    private final PriorityQueue<Patient> waitlist;

    public AllocationEngine(Hospital hospital) {
        this.hospital = hospital;
        this.waitlist = new PriorityQueue<>();
    }

    public String admitPatient(Patient patient) {
        Ward ward = hospital.getWard(patient.getWardType());

        if (ward == null) {
            return "REJECTED: Ward type '" + patient.getWardType() + "' does not exist in this hospital.";
        }

        Bed freeBed = ward.getFreeBed();
        if (freeBed != null) {
            freeBed.assign(patient);
            return "ALLOCATED: " + patient + " -> Bed #" + freeBed.getId() + " in " + ward.getType();
        } else {
            waitlist.add(patient);
            return "WAITLISTED: " + patient + " (no free bed in " + ward.getType() + " ward right now)";
        }
    }

    public String dischargePatient(int patientId) {
        String wardType = hospital.findPatientWard(patientId);
        if (wardType == null) {
            return "ERROR: No occupied bed found for patient ID " + patientId + ".";
        }

        Ward ward = hospital.getWard(wardType);
        ward.dischargePatient(patientId);

        StringBuilder result = new StringBuilder();
        result.append("DISCHARGED: Patient ID ").append(patientId)
              .append(" from ").append(wardType).append(" ward.\n");

        result.append(reallocateFromWaitlist(ward));
        return result.toString();
    }

    private String reallocateFromWaitlist(Ward ward) {
        if (waitlist.isEmpty() || !ward.hasFreeBed()) {
            return "No waitlisted patients allocated.";
        }

        PriorityQueue<Patient> temp = new PriorityQueue<>();
        Patient allocated = null;

        while (!waitlist.isEmpty()) {
            Patient candidate = waitlist.poll();
            if (allocated == null && candidate.getWardType().equals(ward.getType()) && ward.hasFreeBed()) {
                Bed bed = ward.getFreeBed();
                bed.assign(candidate);
                allocated = candidate;
            } else {
                temp.add(candidate);
            }
        }

        waitlist.addAll(temp);

        if (allocated != null) {
            return "FROM WAITLIST: " + allocated + " -> Bed #"
                    + findBedId(ward, allocated) + " in " + ward.getType();
        }
        return "No waitlisted patients allocated (none match ward type or compatible).";
    }

    private int findBedId(Ward ward, Patient patient) {
        for (Bed bed : ward.getBeds()) {
            if (bed.isOccupied() && bed.getAssignedPatient().getId() == patient.getId()) {
                return bed.getId();
            }
        }
        return -1;
    }

    public PriorityQueue<Patient> getWaitlist() {
        return waitlist;
    }

    public void printWaitlist() {
        if (waitlist.isEmpty()) {
            System.out.println("Waitlist is empty.");
            return;
        }
        System.out.println("Waitlist (in priority order):");
        PriorityQueue<Patient> copy = new PriorityQueue<>(waitlist);
        int rank = 1;
        while (!copy.isEmpty()) {
            System.out.println("  " + rank + ". " + copy.poll());
            rank++;
        }
    }
}