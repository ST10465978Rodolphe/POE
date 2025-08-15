import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println("\nLATEST SERIES - 2025");
            System.out.println("********************************");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String launch = scan.nextLine();
            if (!launch.equals("1")) break;

            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            System.out.print("Choose an option: ");

            String choice = scan.nextLine();
            switch (choice) {
                case "1": TvShowsApp.addSeries(); break;
                case "2": TvShowsApp.searchSeries(); break;
                case "3": TvShowsApp.updateSeries(); break;
                case "4": TvShowsApp.deleteSeries(); break;
                case "5": TvShowsApp.showReport(); break;
                case "6": TvShowsApp.exitApp(); break;
                default: System.out.println("Wrong option, try again!");
            }
        }
    }
}
