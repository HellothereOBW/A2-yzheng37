import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

// The main method is split into eight commented sections
public class AssignmentTwo {

    static AtomicInteger globalServed = new AtomicInteger(0);

    public static void main(String[] args) throws Exception {
        runMenu();
    }

    static void runMenu() throws Exception {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n== A2 Test Menu ===");
            System.out.println("1. Part 1: People");
            System.out.println("2. Part 2: Attractions and Inspection");
            System.out.println("3. Part 3: Waiting Line");
            System.out.println("4. Part 4: Visit History");
            System.out.println("5. Part 5: Running an Attraction");
            System.out.println("6. Part 6: Park Management");
            System.out.println("7. Part 7: Save and Load");
            System.out.println("8. Part 8: Concurrent Running");
            System.out.println("9. Run ALL tests");
            System.out.println("0. Exit");
            System.out.print("input 1 to run test1.2 for test2 and so on> ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1": test1(); break;
                case "2": test2(); break;
                case "3": test3(); break;
                case "4": test4(); break;
                case "5": test5(); break;
                case "6": test6(); break;
                case "7": test7(); break;
                case "8": test8(); break;
                case "9":
                    test1(); test2(); test3(); test4();
                    test5(); test6(); test7(); test8();
                    break;
                case "0":
                    running = false;
                    System.out.println("GG.");
                    break;
                default:
                    System.out.println("invalid choice, try again!");
            }
        }
        scanner.close();
    }

    static void test1() {
        // 1. testing people classes
        System.out.println("\n== Part 1: People ===");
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
    }

    static void test2() {
        Staff s1 = new Staff("1001", "Alice", 30, "Ride Operator");
        Staff s2 = new Staff("1002", "Bob", 35, "Inspector");

        // 2. attractions & checking if inspection works
        System.out.println("\n== Part 2: Attractions and Inspection ===");
        Ride ride = new Ride("R1", "Roller Coaster", 2);
        Show show = new Show("S1", "Magic Show", 3);
        Toilet toilet = new Toilet("Gate A");

        ride.assignOperator(s1);
        show.assignOperator(s1);
        s2.performInspection(ride, "passed");
        s2.performInspection(toilet, "passed");

        // removeoperator and assignoperator work
        ride.removeOperator();
        ride.assignOperator(s1);
    }

    static void test3() {
        Visitor v1 = new Visitor("2001", "Tom", 22, "Adult");
        Visitor v2 = new Visitor("2002", "Jerry", 18, "Student");
        Visitor v3 = new Visitor("2003", "Anna", 25, "Adult");
        Ride ride = new Ride("R1", "Roller Coaster", 2);

        // 3. testing queue (FIFO)
        System.out.println("\n=== Part 3: Waiting Line ===");
        ride.joinLine(v1);
        ride.joinLine(v2);
        ride.joinLine(v3);
        ride.displayLine();
        ride.serveNext();
        ride.displayLine();
    }

    static void test4() {
        Visitor v1 = new Visitor("2001", "Tom", 22, "Adult");
        Visitor v2 = new Visitor("2002", "Jerry", 18, "Student");
        Visitor v3 = new Visitor("2003", "Anna", 25, "Adult");
        Ride ride = new Ride("R1", "Roller Coaster", 2);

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
    }

    static void test5() {
        Staff s1 = new Staff("1001", "Alice", 30, "Ride Operator");
        Staff s2 = new Staff("1002", "Bob", 35, "Inspector");
        Visitor v1 = new Visitor("2001", "Tom", 22, "Adult");
        Visitor v2 = new Visitor("2002", "Jerry", 18, "Student");
        Visitor v3 = new Visitor("2003", "Anna", 25, "Adult");

        // 5. run cycle tests
        System.out.println("\n=== Part 5: Running an Attraction ===");
        Ride r2 = new Ride("R2", "Carousel", 2);
        r2.assignOperator(s1);
        r2.runCycle();                // queue empty -> should refuse
        r2.joinLine(v1);
        r2.joinLine(v2);
        r2.runCycle();                  // runs ok
        r2.runCycle();                 // queue empty again -> refuse
        s2.performInspection(r2, "under repair");
        r2.joinLine(v3);
        r2.runCycle();                 // closed for inspection -> refuse!

        Show show2 = new Show("S2", "Parade", 2);
        show2.assignOperator(s1);
        show2.runCycle();               // empty house -> still runs
    }

    static void test6() {
        Ride ride = new Ride("R1", "Roller Coaster", 2);
        Show show = new Show("S1", "Magic Show", 3);
        Ride r2 = new Ride("R2", "Carousel", 2);
        Show show2 = new Show("S2", "Parade", 2);

        // 6. park management hashmap etc
        System.out.println("\n=== Part 6: Park Management =====");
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
    }

    static void test7() {
        Staff s1 = new Staff("1001", "Alice", 30, "Ride Operator");
        Ride ride = new Ride("R1", "Roller Coaster", 2);
        ride.assignOperator(s1); //

        // 7. save & load file
        System.out.println("\n==== Part 7: Save and Load ====");
        Park park = new Park();
        park.register(ride);
        ride.joinLine(new Visitor("2001", "Tom", 22, "Adult")); 
        
        // Save the park to a text file
        park.saveToFile("park_data.txt");

        // Load it back into a fresh park to check if it works
        Park newPark = new Park();
        newPark.loadFromFile("park_data.txt");
        newPark.loadFromFile("missing.txt");
        newPark.reportSeatCounts();
    }

    static void test8() throws Exception {
        Staff s1 = new Staff("1001", "Alice", 30, "Ride Operator");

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

        // submit the two tasks to the thread pool
        pool.submit(task1);
        pool.submit(task2);
        
        // tell the pool no more tasks are coming
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Final total served (using AtomicInteger): " + globalServed.get());
    }
}