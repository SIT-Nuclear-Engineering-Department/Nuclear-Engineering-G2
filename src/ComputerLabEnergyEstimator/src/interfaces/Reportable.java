package interfaces;

/**
 * Contract for classes that can build and display reports.
 */
public interface Reportable {

    // Builds or prepares the report data
    void generateReport();

    // Outputs or displays the report to the console or user
    void displayReport();
}

