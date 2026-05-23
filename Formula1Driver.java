import java.io.Serializable;

public class Formula1Driver extends Driver implements Serializable
{
    private int firstPositions;
    private int secondPositions;
    private int thirdPositions;
    private int points;
    private int races;

    public Formula1Driver(String name, String location, String team)
    {
        super(name, location, team);
    }

    public int getFirstPositions()
    {
        return firstPositions;
    }

    public int getSecondPositions()
    {
        return secondPositions;
    }

    public int getThirdPositions()
    {
        return thirdPositions;
    }

    public int getPoints()
    {
        return points;
    }

    public int getRaces()
    {
        return races;
    }

    public void addRaceResult(int position)
    {

        races++;

        switch (position) {
            case 1:
                firstPositions++;
                points += 25;
                break;

            case 2:
                secondPositions++;
                points += 18;
                break;

            case 3:
                thirdPositions++;
                points += 15;
                break;

            case 4:
                points += 12;
                break;

            case 5:
                points += 10;
                break;

            case 6:
                points += 8;
                break;

            case 7:
                points += 6;
                break;

            case 8:
                points += 4;
                break;

            case 9:
                points += 2;
                break;

            case 10:
                points += 1;
                break;
        }
    }

    @Override
    public String toString() {
        return getDriverName() + " | " +
                getTeamName() + " | " +
                points;
    }
}