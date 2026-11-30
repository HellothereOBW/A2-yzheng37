// Parent class for Staff and Visitor.
public abstract class Person {
    private final String id;   // numeric-only id, final so it cannot change
    private String name;
    private int age;

    public Person(String id, String name, int age) {
        // Check if ID has only numbers. If not, throw an error
        if (id == null || !id.matches("\\d+")) {
            throw new IllegalArgumentException("ID must contain digits only");
        }
                if (age <= 0 || age >= 100) {
            throw new IllegalArgumentException("Age must be between 0 and 100");
        }
        this.id = id;
        this.name = name;
        this.age = age;
    }
//standard getters
    public String getId()   { return id; }
    public String getName() { return name; }
    public int getAge()     { return age; }

    public void setName(String name) { this.name = name; }
    //check again see if there' s a negative age 
     public void setAge(int age) {
        if (age <= 0 || age >= 100) throw new IllegalArgumentException("Age must be between 0 and 100");
        this.age = age;
    }

    //subclassess write their own toString to show all details
    @Override
    public abstract String toString();
}