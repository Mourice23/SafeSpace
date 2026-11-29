package reporter;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

// holds all the reports in an ArrayList and can add, search, delete,
// save and load them implements Saveable
// Aauthor MouriceOffor
public class ReportManager implements Saveable {

    private ArrayList<Report> reports = new ArrayList<>();
    private ActivityLog log = new ActivityLog();
    private int nextId = 1;

    // When a manager is created it loads any saved reports and the saved log
    public ReportManager() {
        loadFromFile();
        log.loadFromFile();
    }

    public ArrayList<Report> getReports() {
        return reports;
    }

    public ActivityLog getLog() {
        return log;
    }

    // Gives the report its ID, adds it to the list and saves everything
    public void addReport(Report report) {
        report.setReportId(nextId);
        nextId++;

        // The file uses | between fields and one line per report,
        // so swap those characters out of the text the user typed
        report.setLocation(clean(report.getLocation()));
        report.setDate(clean(report.getDate()));
        report.setDescription(clean(report.getDescription()));

        reports.add(report);
        log.addEntry("Report " + report.getReportId() + " submitted");
        saveToFile();
        log.saveToFile();
    }

    // Returns every report that contains the keyword (ignores capitals)
    public ArrayList<Report> search(String keyword) {
        ArrayList<Report> results = new ArrayList<>();
        String word = keyword.toLowerCase();
        for (Report report : reports) {
            String text = (report.getType() + " " + report.getLocation() + " "
                    + report.getDate() + " " + report.getDescription()).toLowerCase();
            if (text.contains(word)) {
                results.add(report);
            }
        }
        return results;
    }

    // Deletes the report with this ID. Returns true if it was found
    public boolean deleteReport(int reportId) {
        for (int i = 0; i < reports.size(); i++) {
            if (reports.get(i).getReportId() == reportId) {
                reports.remove(i);
                log.addEntry("Report " + reportId + " deleted");
                saveToFile();
                log.saveToFile();
                return true;
            }
        }
        return false;
    }

    // writes every report to reports.txt in one line each
    @Override
    public void saveToFile() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("reports.txt"));
            for (Report report : reports) {
                writer.println(report.toFileString());
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Could not save the reports: " + e.getMessage());
        }
    }

    // reads the reports back from reports.txt (if the file exists)
    @Override
    public void loadFromFile() {
        File file = new File("reports.txt");
        if (!file.exists()) {
            return;
        }
        try {
            reports.clear();
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                // A line looks like: id|type|location|date|description|extra1|extra2
                String[] parts = line.split("\\|", -1);
                if (parts.length < 7) {
                    continue; // skip a damaged line
                }
                int id = Integer.parseInt(parts[0]);
                Report report;
                if (parts[1].equals("Workplace")) {
                    report = new WorkplaceReport(id, parts[2], parts[3], parts[4], parts[5], parts[6]);
                } else {
                    report = new SchoolReport(id, parts[2], parts[3], parts[4], parts[5], parts[6]);
                }
                reports.add(report);
                if (id >= nextId) {
                    nextId = id + 1;
                }
            }
            scanner.close();
        } catch (Exception e) {
            System.out.println("Could not load the reports: " + e.getMessage());
        }
    }

    // removes and new lines from text so the file stays readable
    private String clean(String text) {
        return text.replace("|", "/").replace("\n", " ").replace("\r", " ");
    }
}