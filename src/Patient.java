public class Patient implements Comparable<Patient> {
    private static int idCounter = 1;

    private final int id;
    private final String name;
    private final int severity;
    private final String wardType;
    private final long arrivalTime;

    public Patient(String name, int severity, String wardType) {
        this.id = idCounter++;
        this.name = name;
        this.severity = severity;
        this.wardType = wardType.toUpperCase();
        this.arrivalTime = System.nanoTime();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getSeverity() { return severity; }
    public String getWardType() { return wardType; }
    public long getArrivalTime() { return arrivalTime; }

    public String severityLabel() {
        switch (severity) {
            case 1: return "CRITICAL";
            case 2: return "URGENT";
            case 3: return "STABLE";
            default: return "UNKNOWN";
        }
    }

    @Override
    public int compareTo(Patient other) {
        if (this.severity != other.severity) {
            return Integer.compare(this.severity, other.severity);
        }
        return Long.compare(this.arrivalTime, other.arrivalTime);
    }

    @Override
    public String toString() {
        return String.format("Patient[id=%d, name=%s, severity=%s, ward=%s]",
                id, name, severityLabel(), wardType);
    }
}
