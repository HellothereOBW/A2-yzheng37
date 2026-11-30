import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// Base class for Ride and Show. 
// Put all shared fields here so I don't have to type them in both subclasses.
public abstract class Attraction {
    private final String id;
    private String name;

    // Queue because waiting line is First-In-First-Out
    private Queue<Visitor> waitingLine = new LinkedList<>();
    /// History can have duplicates such az same person rides twice, so ArrayList is fine   
    private List<Visitor> visitHistory = new ArrayList<>();    
    private Staff operator;

    private int capacityPerCycle;   
    private int cycleCount = 0;     

    public Attraction(String id, String name, int capacityPerCycle) {
        this.id = id;
        this.name = name;
        this.capacityPerCycle = capacityPerCycle;
    }

    // getters
    public String getId()   { return id; }
    public String getName() { return name; }
    public int getCycleCount() { return cycleCount; }
    public int getCapacityPerCycle() { return capacityPerCycle; }
    public Queue<Visitor> getWaitingLine() { return waitingLine; }
    public List<Visitor> getVisitHistory() { return visitHistory; }
    public Staff getOperator() { return operator; }


    public void assignOperator(Staff s) {
        this.operator = s;
        System.out.println("[Attraction] " + name + " operator set to: "
                + (s == null ? "none" : s.getName()));
    }

    public void removeOperator() {
        this.operator = null;
        System.out.println("[Attraction] " + name + " operator removed");
    }

    // --- Waiting Line ---

    public void joinLine(Visitor v) {
        waitingLine.add(v);
        System.out.println("[Queue] " + v.getName() + " joined " + name
                + ", queue size now " + waitingLine.size());
    }

    public Visitor serveNext() {
        Visitor v = waitingLine.poll();
        if (v == null) {
            System.out.println("[Queue] " + name + " queue is empty, nobody to serve");
        } else {
            System.out.println("[Queue] " + name + " serves next visitor: " + v.getName());
        }
        return v;
    }

    public void displayLine() {
        System.out.println("[Queue] " + name + " has " + waitingLine.size() + " waiting:");
        for (Visitor v : waitingLine) {
            System.out.println("    " + v);
        }
    }

    // ---- Visit History ----

    // Uses this method to add to history
    public void recordVisit(Visitor v) {
        visitHistory.add(v);
    }

    public boolean historyContains(Visitor v) {
        return visitHistory.contains(v);
    }

    public int historySize() {
        return visitHistory.size();
    }

    public void displayHistory() {
        System.out.println("[History] " + name + " served " + visitHistory.size() + " visits:");
        for (Visitor v : visitHistory) {
            System.out.println("    " + v);
        }
    }

  // use collections.sort because visitor already implements comparable
    public void displayHistoryByAge() {
        List<Visitor> copy = new ArrayList<>(visitHistory);
        Collections.sort(copy);
        System.out.println("[History] " + name + " sorted by age:");
        for (Visitor v : copy) System.out.println("    " + v);
    }

    // Use Comparator to sort by name first, then age.
    public void displayHistoryByNameThenAge() {
        List<Visitor> copy = new ArrayList<>(visitHistory);
        copy.sort(Comparator.comparing(Visitor::getName)
                .thenComparingInt(Visitor::getAge));
        System.out.println("[History] " + name + " sorted by name, then age:");
        for (Visitor v : copy) System.out.println("    " + v);
    }


    // Ride and Show will implement this differently
    public abstract void runCycle();

   // Use this in child classes so they don't need to access cycleCount directly
    protected void incrementCycleCount() {
        cycleCount++;
    }
}