import java.io.*;
        import java.util.*;

public class Formula1ChampionshipManager implements ChampionshipManager
{

    public static ArrayList<Formula1Driver> drivers = new ArrayList<>();
    public static ArrayList<Race> races = new ArrayList<>();

    Scanner input = new Scanner(System.in);

    @Override
    public void createDriver()
    {

        System.out.print("Driver Name: ");
        String name = input.nextLine();

        System.out.print("Location: ");
        String location = input.nextLine();

        System.out.print("Team Name: ");
        String team = input.nextLine();

        for (Formula1Driver d : drivers)
        {
            if (d.getTeamName().equalsIgnoreCase(team))
            {
                System.out.println("Team already exists!");
                return;
            }
        }

        drivers.add(new Formula1Driver(name, location, team));

        System.out.println("Driver Added!");
    }

    @Override
    public void deleteDriver()
    {

        System.out.print("Enter Team Name: ");
        String team = input.nextLine();

        drivers.removeIf(driver ->
                driver.getTeamName().equalsIgnoreCase(team));

        System.out.println("Driver Deleted!");
    }

    @Override
    public void changeDriver()
    {

        System.out.print("Enter Team Name: ");
        String team = input.nextLine();

        for (Formula1Driver d : drivers)
        {

            if (d.getTeamName().equalsIgnoreCase(team))
            {

                System.out.print("New Driver Name: ");
                String newName = input.nextLine();

                d.setDriverName(newName);

                System.out.println("Driver Changed!");
                return;
            }
        }

        System.out.println("Team not found!");
    }

    @Override
    public void displayStatistics()
    {

        System.out.print("Enter Driver Name: ");
        String name = input.nextLine();

        for (Formula1Driver d : drivers)
        {

            if (d.getDriverName().equalsIgnoreCase(name))
            {

                System.out.println("Driver: " + d.getDriverName());
                System.out.println("Team: " + d.getTeamName());
                System.out.println("Points: " + d.getPoints());
                System.out.println("1st Positions: " + d.getFirstPositions());
                System.out.println("2nd Positions: " + d.getSecondPositions());
                System.out.println("3rd Positions: " + d.getThirdPositions());
                System.out.println("Races: " + d.getRaces());

                return;
            }
        }

        System.out.println("Driver not found!");
    }

    @Override
    public void displayTable()
    {

        drivers.sort((a, b) ->
        {

            if (b.getPoints() == a.getPoints())
            {
                return b.getFirstPositions() - a.getFirstPositions();
            }

            return b.getPoints() - a.getPoints();
        });

        System.out.println("\n===== DRIVER TABLE =====");

        for (Formula1Driver d : drivers)
        {

            System.out.println(
                    d.getDriverName() + " | " +
                            d.getTeamName() + " | " +
                            d.getPoints() + " Points"
            );
        }
    }

    @Override
    public void addRace()
    {

        HashMap<String, Integer> result = new HashMap<>();

        System.out.print("Enter Race Date: ");
        String date = input.nextLine();

        for (Formula1Driver d : drivers)
        {

            System.out.print("Position for " + d.getDriverName() + ": ");

            int position = input.nextInt();
            input.nextLine();

            d.addRaceResult(position);

            result.put(d.getDriverName(), position);
        }

        races.add(new Race(date, result));

        System.out.println("Race Added!");
    }

    @Override
    public void saveData()
    {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream("Formula1Data.ser"));

            out.writeObject(drivers);
            out.writeObject(races);

            out.close();

            System.out.println("Data Saved!");

        } catch (Exception e)
        {

            System.out.println("Error Saving!");
        }
    }

    @Override
    public void loadData()
    {

        try
        {

            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream("Formula1Data.ser"));

            drivers = (ArrayList<Formula1Driver>) in.readObject();
            races = (ArrayList<Race>) in.readObject();

            in.close();

            System.out.println("Data Loaded!");

        }
        catch (Exception e)
        {

            System.out.println("No Previous Data Found!");
        }
    }

    public void openGUI()
    {
        new Formula1GUI();
    }
}