# 🏥 Hospital Bed Allocation Optimizer

A console-based Java application that allocates hospital beds to patients
based on **severity priority** using a **PriorityQueue (greedy allocation)**.
When no bed is available, patients are placed on a priority-ordered waitlist
and automatically allocated when a bed frees up via discharge.

## Features

- Configure multiple wards (ICU, GENERAL, EMERGENCY, etc.) with custom bed capacities
- Admit patients with name, severity (1=Critical, 2=Urgent, 3=Stable), and required ward
- Greedy immediate allocation if a bed is free
- Priority-based waitlist (PriorityQueue) ordered by severity, then arrival time (FCFS)
- Discharge patients, automatically reallocating freed beds to waitlisted patients
- View live bed status across all wards
- View current waitlist in priority order

## Project Structure

hospital-bed-allocation/

└── src/

├── Patient.java

├── Bed.java

├── Ward.java

├── Hospital.java

├── AllocationEngine.java

└── Main.java

## How to Run

```bash
cd hospital-bed-allocation
javac -d out src/*.java
java -cp out Main
```

## Inputs Required From the User

### 1. Initial setup (once, at startup)
- Number of wards to configure (e.g. `3`)
- For each ward: ward type/name (e.g. `ICU`, `GENERAL`, `EMERGENCY`) and number of beds (e.g. `5`)

### 2. Main menu (repeats until exit)
Enter a number `1`-`5`:

| Choice | Action | Additional inputs |
|--------|--------|--------------------|
| 1 | Admit new patient | Patient name; Severity `1`/`2`/`3`; Required ward type (must match a configured ward) |
| 2 | Discharge patient | Patient ID |
| 3 | View bed status | none |
| 4 | View waitlist | none |
| 5 | Exit | none |

## Algorithm Notes

- **PriorityQueue** ordering: lower severity number = higher priority (1=CRITICAL first); ties broken by earliest arrival time (FCFS).
- **Greedy allocation**: on admission, the first free bed in the matching ward is assigned immediately; otherwise the patient joins the waitlist.
- **Reallocation on discharge**: when a bed frees up, the waitlist is scanned for the highest-priority patient whose required ward matches, and that patient is allocated.

## Future Improvements

- Ward fallback/upgrade logic (e.g. ICU full → allocate to GENERAL if severity allows)
- Persist hospital/patient state to file or database
- Timed/simulated discharges
- GUI (Java Swing) interface

## License

MIT
