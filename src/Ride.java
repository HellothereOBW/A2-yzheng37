// Ride class. 
public class Ride extends Attraction implements Inspectable {
    //check if the ride is currently being inspected
    private boolean closedForInspection = false;
    private String inspectionStatus = "not inspected";

    public Ride(String id, String name, int capacityPerCycle) {
        super(id, name, capacityPerCycle);
    }

    @Override
    public void runCycle() {
        // conditions for system refuse running the ride:
        if (getOperator() == null) {
            System.out.println("[Run] " + getName() + " refused: no operator");
            return;
        }
        if (closedForInspection) {
            System.out.println("[Run] " + getName() + " refused: closed for inspection");
            return;
        }
        if (getWaitingLine().isEmpty()) {
            System.out.println("[Run] " + getName() + " refused: queue is empty");
            return;
        }
// run the ride
        System.out.println("[Run] " + getName() + " starts a cycle");
        int served = 0;
        //  people away from the queue when it hits capacity
        while (served < getCapacityPerCycle() && !getWaitingLine().isEmpty()) {
            Visitor v = getWaitingLine().poll();
            recordVisit(v); // Changed from moveToHistory
            System.out.println("    " + v.getName() + " took the ride");
            served++;
        }
        incrementCycleCount();
        System.out.println("[Run] " + getName() + " served " + served
                + " this cycle, total cycles = " + getCycleCount());
    }

    // --- Inspectable methods ---

    @Override
    public void startInspection() {
        closedForInspection = true;
        System.out.println("[Inspection] " + getName() + " is closed for inspection");
    }

    @Override
    public void recordInspectionResult(String r) {
        inspectionStatus = r;
    }

    @Override
    public void endInspection() {
        closedForInspection = false;
        System.out.println("[Inspection] " + getName() + " reopened");
    }

    @Override
    public String getInspectionStatus() {
        return "result=" + inspectionStatus + ", closed=" + closedForInspection;
    }

    @Override
    public String getInspectionName() {
        return "Ride(" + getName() + ")";
    }
}