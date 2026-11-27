import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

//The main method is split into eight commented sections

 
public class AssignmentTwo {


    static AtomicInteger globalServed = new AtomicInteger(0);

    public static void main(String[] args) throws Exception {

        //1.testing people classes
        System.out.println("\n=== Part 1: People ===");
        Staff s1 = new Staff("1001", "Alice", 30, "Ride Operator");
        Staff s2 = new Staff("1002", "Bob", 35, "Inspector");
        Visitor v1 = new Visitor("2001", "Tom", 22, "Adult");
        Visitor v2 = new Visitor("2002", "Jerry", 18, "Student");
        Visitor v3 = new Visitor("2003", "Anna", 25, "Adult");

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v3);

        // Put them in a list and sort to check if compareTo works
        List<Visitor> visitors = new ArrayList<>(Arrays.asList(v1, v2, v3));
        Collections.sort(visitors);

        // 2. attractions & checking if inspection works
        System.out.println("\n=== Part 2: Attractions and Inspection ===");
        Ride ride = new Ride("R1", "Roller Coaster", 2);
        Show show = new Show("S1", "Magic Show", 3);
        Toilet toilet = new Toilet("Gate A");

        ride.assignOperator(s1);
        show.assignOperator(s1);
        s2.performInspection(ride, "passed");
        s2.performInspection(toilet, "passed");

        // removeOperator and assignOperator work
        ride.removeOperator();
        ride.assignOperator(s1);

        //3. testing queue (FIFO)

        System.out.println("\n=== Part 3: Waiting Line ===");
        ride.joinLine(v1);
        ride.joinLine(v2);
        ride.joinLine(v3);
        ride.displayLine();
        ride.serveNext();
        ride.displayLine();

        // 4. visit history & sorting
        System.out.println("\n== Part 4: Visit History ====");
        ride.recordVisit(v1);
        ride.recordVisit(v2);
        ride.recordVisit(v3);
        System.out.println("Is v1 in history? " + ride.historyContains(v1));
        System.out.println("History size: " + ride.historySize());
        ride.displayHistory();
        ride.displayHistoryByAge();
        ride.displayHistoryByNameThenAge();

        //5. run cycle tests
        System.out.println("\n=== Part 5: Running an Attraction ===");
                Ride r2 = new Ride("R2", "Carousel", 2);
        r2.assignOperator(s1);
        r2.runCycle();                // queue empty -> should refuse
        r2.joinLine(v1);
        r2.joinLine(v2);
        r2.runCycle();                // runs ok
        r2.runCycle();                // queue empty again -> refuse
        s2.performInspection(r2, "under repair");
        r2.joinLine(v3);
        r2.runCycle();                // closed for inspection -> refuse!

        Show show2 = new Show("S2", "Parade", 2);
        show2.assignOperator(s1);
        show2.runCycle();             // empty house -> still runs

        // 6. park management (hashmap etc)
        System.out.println("\n===== Part 6: Park Management =====");
        Park park = new Park();
        park.register(ride);
        park.register(show);
        park.register(r2);
        park.register(show2);
        park.findById("R1");
        park.findById("S1");
        park.findById("X9");
        park.reportSeatCounts();
        park.distinctVisitorCount();

        // 7. save & load file
        System.out.println("\n==== Part 7: Save and Load ====");
                // Save the park to a text file
        park.saveToFile("park_data.txt");
        
        // Create a new park and load it back
        Park newPark = new Park();
        newPark.loadFromFile("park_data.txt");
        
        // Test if it handles a missing file without crashing
        newPark.loadFromFile("missing.txt"); 

        newPark.reportSeatCounts();

        // 8. concurrency stuff
        System.out.println("\n=== Part 8: Concurrent Running ====");
        globalServed.set(0);
        ExecutorService pool = Executors.newFixedThreadPool(2);

        Ride cr = new Ride("C1", "Concurrent Ride", 2);
        cr.assignOperator(s1);
        for (int i = 1; i <= 4; i++) {
            cr.joinLine(new Visitor("90" + i, "CV" + i, 20 + i, "Adult"));
        }

        Show cs = new Show("C2", "Concurrent Show", 2);
        cs.assignOperator(s1);
        for (int i = 1; i <= 4; i++) {
            cs.joinLine(new Visitor("80" + i, "SV" + i, 20 + i, "Adult"));
        }

        Runnable task1 = () -> {
            for (int i = 0; i < 3; i++) {
                int before = cr.historySize();
                cr.runCycle();
                globalServed.addAndGet(cr.historySize() - before);
            }
        };
        Runnable task2 = () -> {
            for (int i = 0; i < 3; i++) {
                int before = cs.historySize();
                cs.runCycle();
                globalServed.addAndGet(cs.historySize() - before);
            }
        };

        // Submit the two tasks to the thread pool
        pool.submit(task1);
        pool.submit(task2);
        
        // Tell the pool no more tasks are coming
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Park-wide served total (concurrent): " + globalServed.get());
    }
}