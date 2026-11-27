// Toilet class
public class Toilet implements Inspectable {
    private String location;
    // track if it's closed now during inspection
    private boolean closedForInspection = false;
    private String inspectionStatus = "not inspected";

    public Toilet(String location) {
        this.location = location;
    }

    @Override
    public void startInspection() {
        closedForInspection = true;
        System.out.println("[Inspection] Toilet at " + location + " is closed");
    }

    @Override
    public void recordInspectionResult(String r) {
        inspectionStatus = r;
    }

    @Override
    public void endInspection() {
        closedForInspection = false;
        System.out.println("[Inspection] Toilet at " + location + " reopened");
    }

    @Override
    public String getInspectionStatus() {
        return "result=" + inspectionStatus + ", closed=" + closedForInspection;
    }

    @Override
    public String getInspectionName() {
        return "Toilet(" + location + ")";
    }
}