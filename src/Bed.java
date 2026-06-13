public class Bed {
    private final int id;
    private final String wardType;
    private boolean occupied;
    private Patient assignedPatient;

    public Bed(int id, String wardType) {
        this.id = id;
        this.wardType = wardType;
        this.occupied = false;
        this.assignedPatient = null;
    }

    public int getId() { return id; }
    public String getWardType() { return wardType; }
    public boolean isOccupied() { return occupied; }
    public Patient getAssignedPatient() { return assignedPatient; }

    public void assign(Patient patient) {
        this.assignedPatient = patient;
        this.occupied = true;
    }

    public void free() {
        this.assignedPatient = null;
        this.occupied = false;
    }

    @Override
    public String toString() {
        if (occupied) {
            return String.format("Bed #%d [%s] - OCCUPIED by %s (%s)",
                    id, wardType, assignedPatient.getName(), assignedPatient.severityLabel());
        }
        return String.format("Bed #%d [%s] - FREE", id, wardType);
    }
}