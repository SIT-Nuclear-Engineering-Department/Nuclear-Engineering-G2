// the beginning of section  the lab energy estimator program
public class Main {

    public static void main(String[] args) {
        // Print title banner at startup
        System.out.println("======================================");
        System.out.println(" COMPUTER LAB ENERGY USAGE ESTIMATOR");
        System.out.println("======================================");

        // Create menu and start the main loop
        Menu appMenu = new Menu();
        appMenu.displayMenu();
    }
}
