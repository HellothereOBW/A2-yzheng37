// Show class. 
public class Show extends Attraction {

    public Show(String id, String name, int capacityPerCycle) {
        super(id, name, capacityPerCycle);
    }

    @Override
    public void runCycle() {
        if (getOperator() == null) {
            System.out.println("[Run] " + getName() + " refused: no operator");
            return;
        }

        System.out.println("[Run] " + getName() + " starts a cycle");
        int served = 0;
        //  people quit the queue when it hits capacity
        while (served < getCapacityPerCycle() && !getWaitingLine().isEmpty()) {
            Visitor v = getWaitingLine().poll();
            recordVisit(v); // Changed from moveToHistory
            System.out.println("    " + v.getName() + " watched the show");
            served++;
        }
        incrementCycleCount();
        // check if anyone actually watched. 
        // Empty house counts as a cycle.
        if (served == 0) {
            System.out.println("[Run] " + getName() + " performed to an empty house, total cycles = " + getCycleCount());
        } else {
            System.out.println("[Run] " + getName() + " served " + served
                    + " this cycle, total cycles = " + getCycleCount());
        }
    }
}