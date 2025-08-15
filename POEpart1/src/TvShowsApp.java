import java.util.ArrayList;
import java.util.Scanner;


public class TvShowsApp {

    static Scanner scan = new Scanner(System.in);
    static ArrayList<TvShowsAppModel> seriesList = new ArrayList<>();


    public static void addSeries() {
        System.out.println("\n--- Add a New Series ---");
        System.out.print("Enter series id: ");
        String id = scan.nextLine();

        System.out.print("Enter series name: ");
        String name = scan.nextLine();

        String age;
        while (true) {
            System.out.print("Enter series age (2-18): ");
            age = scan.nextLine();
            if (isValidAge(age)) break;
            System.out.println("Wrong age! Please enter a number between 2 and 18.");
        }

        System.out.print("Enter number of episodes: ");
        String episodes = scan.nextLine();

        seriesList.add(new TvShowsAppModel(id, name, age, episodes));
        System.out.println("Series added successfully!");
    }


    public static boolean isValidAge(String age) {
        try {
            int a = Integer.parseInt(age);
            return a >= 2 && a <= 18;
        } catch (Exception e) {
            return false;
        }
    }


    public static void searchSeries() {
        System.out.print("Enter series id to search: ");
        String id = scan.nextLine();
        boolean found = false;

        for (TvShowsAppModel s : seriesList) {
            if (s.getIdentifier().equals(id)) {
                System.out.println("\n--- Series Found ---");
                System.out.println("ID: " + s.getIdentifier());
                System.out.println("Name: " + s.getName());
                System.out.println("Age: " + s.getAgeLimit());
                System.out.println("Episodes: " + s.getNumberOfEpisodes());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series with id " + id + " not found.");
        }
    }


    public static void updateSeries() {
        System.out.print("Enter series id to update: ");
        String id = scan.nextLine();
        boolean found = false;

        for (TvShowsAppModel s : seriesList) {
            if (s.getIdentifier().equals(id)) {
                System.out.print("Enter new series name: ");
                s.setName(scan.nextLine());

                String age;
                while (true) {
                    System.out.print("Enter new age: ");
                    age = scan.nextLine();
                    if (isValidAge(age)) {
                        s.setAgeLimit(age);
                        break;
                    }
                    System.out.println("Wrong age! Please enter 2-18.");
                }

                System.out.print("Enter new number of episodes: ");
                s.setNumberOfEpisodes(scan.nextLine());

                System.out.println("Series updated!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series with id " + id + " not found.");
        }
    }


    public static void deleteSeries() {
        System.out.print("Enter series id to delete: ");
        String id = scan.nextLine();
        boolean found = false;

        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).getIdentifier().equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + "? yes or no: ");
                String confirm = scan.nextLine();
                if (confirm.equalsIgnoreCase("yes")) {
                    seriesList.remove(i);
                    System.out.println("Series deleted!");
                }
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series with id " + id + " not found.");
        }
    }


    public static void showReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series found.");
            return;
        }

        int count = 1;
        for (TvShowsAppModel s : seriesList) {
            System.out.println("\nSeries " + count);
            System.out.println("ID: " + s.getIdentifier());
            System.out.println("Name: " + s.getName());
            System.out.println("Age: " + s.getAgeLimit());
            System.out.println("Episodes: " + s.getNumberOfEpisodes());
            count++;
        }
    }


    public static void exitApp() {
        System.out.println("GoodBye!");
        System.exit(0);
    }
}
