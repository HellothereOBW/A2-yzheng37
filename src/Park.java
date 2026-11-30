import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// Park class to manage all the attractions.
// Used HashMap for fast lookup by ID, and HashSet for unique visitors.
public class Park {
    private Map<String, Attraction> attractions = new HashMap<>();

    public void register(Attraction a) {
        attractions.put(a.getId(), a);
        System.out.println("[Park] registered attraction: " + a.getName() + " (id=" + a.getId() + ")");
    }

    public Attraction findById(String id) {
        Attraction a = attractions.get(id);
        System.out.println("[Park] lookup id=" + id + " -> " + (a == null ? "not found" : a.getName()));
        return a;
    }

   // Counnt the times each attraction served someone. 
    // foe example a visitor rides 2 times,then counts as 2 seats.
    public void reportSeatCounts() {
        System.out.println("[Park] seats served per attraction:");
        for (Attraction attr : attractions.values()) { 
            System.out.println("    " + attr.getName() + " : " + attr.historySize());
        }
    }

   // Counnt unique visitors through the whole park.
    public int distinctVisitorCount() {
        Set<Visitor> set = new HashSet<>();
        for (Attraction a : attractions.values()) {
            // put the whole history list into the set by addALL
            set.addAll(a.getVisitHistory());
        }
        System.out.println("[Park] distinct visitors in the park: " + set.size());
        return set.size();
    }

    // save and load 

      // Save everything to a text file.
    public void saveToFile(String path) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            for (Attraction a : attractions.values()) {
            //no operater save "-"
                String opId   = a.getOperator() == null ? "-" : a.getOperator().getId();
                String opName = a.getOperator() == null ? "-" : a.getOperator().getName();
                pw.println("ATTR|" + a.getClass().getSimpleName() + "|" + a.getId()
                        + "|" + a.getName() + "|" + a.getCapacityPerCycle()
                        + "|" + opId + "|" + opName);
                         // save visitors still waiting in line
                for (Visitor v : a.getWaitingLine()) {
                    pw.println("QUEUE|" + a.getId() + "|" + v.getId() + "|" + v.getName()
                            + "|" + v.getAge() + "|" + v.getTicketType());
                }
                // save visitors already finished
                for (Visitor v : a.getVisitHistory()) {
                    pw.println("HIST|" + a.getId() + "|" + v.getId() + "|" + v.getName()
                            + "|" + v.getAge() + "|" + v.getTicketType());
                }
            }
            System.out.println("[Save] wrote " + path + " successfully");
        } catch (IOException e) {
            System.out.println("[Save] failed: " + e.getMessage());
        }
    }

    public void loadFromFile(String path) {
        System.out.println("DEBUG: trying to load " + path);
        
        File f = new File(path);
         // missing file will be skiped
        if (!f.exists()) {
            System.out.println("[Load] file does not exist, skipping: " + path);
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            int lineNo = 0;
            while ((line = br.readLine()) != null) {
                lineNo++;
                try {
                    String[] p = line.split("\\|");
                    if (p[0].equals("ATTR")) {
                        Attraction a;
                        // recreate Ride or Show based on the type saved in the file
                        if (p[1].equals("Ride")) {
                            a = new Ride(p[2], p[3], Integer.parseInt(p[4]));
                        } else {
                            a = new Show(p[2], p[3], Integer.parseInt(p[4]));
                        }
                        // restore operator if there have
                        if (!p[5].equals("-")) {
                            a.assignOperator(new Staff(p[5], p[6], 30, "Operator"));
                        }
                        register(a);
                    } else if (p[0].equals("QUEUE")) {
                        Attraction a = attractions.get(p[1]);
                        if (a != null) {
                            Visitor v = new Visitor(p[2], p[3], Integer.parseInt(p[4]), p[5]);
                            a.getWaitingLine().add(v);
                        }
                    } else if (p[0].equals("HIST")) {
                        Attraction a = attractions.get(p[1]);
                        if (a != null) {
                            Visitor v = new Visitor(p[2], p[3], Integer.parseInt(p[4]), p[5]);
                            a.getVisitHistory().add(v);
                        }
                    }
                } catch (Exception ex) {
                    System.out.println("[Load] line " + lineNo + " is broken, skipping it -> " + line);
                }
            }
            System.out.println("[Load] finished: " + path);
        } catch (IOException e) {
            System.out.println("[Load] read failed: " + e.getMessage());
        }
    }
}