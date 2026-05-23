import java.io.Serializable;
import java.util.HashMap;

public class Race implements Serializable
{

    private String date;
    private HashMap<String, Integer> positions;

    public Race(String date, HashMap<String, Integer> positions)
    {
        this.date = date;
        this.positions = positions;
    }

    public String getDate()
    {
        return date;
    }

    public HashMap<String, Integer> getPositions()
    {
        return positions;
    }
}