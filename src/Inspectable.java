// Interface for anything that can be inspected by staff.
// Ride and Toilet don't share a parent class, so interface is the only way to group them.
public interface Inspectable {
    // close the object, no one can use it during inspection
    void startInspection();
    // save the inspection result
    void recordInspectionResult(String r);
    // reopen the object after inspection is done
    void endInspection(); 
    // just return the status text to print in logs
    String getInspectionStatus();
    // used for logging
    String getInspectionName(); 
}