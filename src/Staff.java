// Staff class.
public class Staff extends Person {
    // Ride Operator or Inspector
    private String role;   
    public Staff(String id, String name, int age, String role) {
        super(id, name, age);
        this.role = role;
    }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    //the method works for inspectable implemented class
    public void performInspection(Inspectable target, String result) {
        System.out.println("[Inspection] " + getName() + " starts inspecting " + target.getInspectionName());
        target.startInspection();
        target.recordInspectionResult(result);// save "passed" or "failed"
        target.endInspection();// reopen it when finished
        System.out.println("[Inspection] Done: " + target.getInspectionStatus());
    }

    @Override
    public String toString() {
        return "Staff{id=" + getId() + ", name=" + getName()
                + ", age=" + getAge() + ", role=" + role + "}";
    }
}