// Vistior class
public class Visitor extends Person implements Comparable<Visitor> {
    private String ticketType;   //  "Adult" or "Child"

    public Visitor(String id, String name, int age, String ticketType) {
        super(id, name, age);
        this.ticketType = ticketType;
    }

    public String getTicketType() { return ticketType; }
    public void setTicketType(String ticketType) { this.ticketType = ticketType; }

    // used by Collections.sort() later in Attraction class.
    //  compare the age numbers.
    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(this.getAge(), other.getAge());
    }
    //check if it's the same visitor.
    // two visitors are the same person if their ids are same. 
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Visitor)) return false;
        Visitor v = (Visitor) o;
        return this.getId().equals(v.getId());
    }
    // gotta override hashCode if the system overrides equals, otherwise HashSet breaks.
    // use ID 's hashCode.
    @Override
    public int hashCode() {
        return getId().hashCode();
    }

    @Override
    public String toString() {
        return "Visitor{id=" + getId() + ", name=" + getName()
                + ", age=" + getAge() + ", ticket=" + ticketType + "}";
    }
}