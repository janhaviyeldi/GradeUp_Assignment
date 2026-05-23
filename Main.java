import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Formula1ChampionshipManager manager =
                new Formula1ChampionshipManager();

        manager.loadData();

        while (true) {

            System.out.println("\n===== FORMULA 1 MENU =====");

            System.out.println("1. Add Driver");
            System.out.println("2. Delete Driver");
            System.out.println("3. Change Driver");
            System.out.println("4. Display Statistics");
            System.out.println("5. Display Table");
            System.out.println("6. Add Race");
            System.out.println("7. Save Data");
            System.out.println("8. Open GUI");
            System.out.println("9. Exit");

            System.out.print("Select Option: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    manager.createDriver();
                    break;

                case 2:
                    manager.deleteDriver();
                    break;

                case 3:
                    manager.changeDriver();
                    break;

                case 4:
                    manager.displayStatistics();
                    break;

                case 5:
                    manager.displayTable();
                    break;

                case 6:
                    manager.addRace();
                    break;

                case 7:
                    manager.saveData();
                    break;

                case 8:
                    manager.openGUI();
                    break;

                case 9:
                    manager.saveData();
                    System.exit(0);
            }
        }
    }
}