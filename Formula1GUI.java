import javax.swing.*;
        import javax.swing.table.DefaultTableModel;
import java.awt.*;
        import java.util.*;

public class Formula1GUI extends JFrame
{

    JTable table;
    DefaultTableModel model;

    public Formula1GUI()
    {

        setTitle("Formula 1 Championship");
        setSize(900, 500);
        setLayout(new BorderLayout());

        model = new DefaultTableModel();

        model.addColumn("Driver");
        model.addColumn("Team");
        model.addColumn("Points");
        model.addColumn("1st Positions");

        table = new JTable(model);

        loadTable();

        JScrollPane pane = new JScrollPane(table);

        add(pane, BorderLayout.CENTER);

        JPanel panel = new JPanel();

        JButton sortAsc = new JButton("Sort Points Asc");
        JButton sortFirst = new JButton("Sort First Positions");
        JButton randomRace = new JButton("Generate Random Race");

        panel.add(sortAsc);
        panel.add(sortFirst);
        panel.add(randomRace);

        add(panel, BorderLayout.SOUTH);

        sortAsc.addActionListener(e ->
        {

            Formula1ChampionshipManager.drivers.sort(
                    Comparator.comparingInt(Formula1Driver::getPoints));

            loadTable();
        });

        sortFirst.addActionListener(e ->
        {

            Formula1ChampionshipManager.drivers.sort(
                    (a, b) ->
                            b.getFirstPositions() -
                                    a.getFirstPositions());

            loadTable();
        });

        randomRace.addActionListener(e -> generateRace());

        setVisible(true);
    }

    public void loadTable()
    {

        model.setRowCount(0);

        for (Formula1Driver d :
                Formula1ChampionshipManager.drivers)
        {

            model.addRow(new Object[]{
                    d.getDriverName(),
                    d.getTeamName(),
                    d.getPoints(),
                    d.getFirstPositions()
            });
        }
    }

    public void generateRace()
    {

        ArrayList<Integer> positions = new ArrayList<>();

        for (int i = 1;
             i <= Formula1ChampionshipManager.drivers.size();
             i++)
        {

            positions.add(i);
        }

        Collections.shuffle(positions);

        int i = 0;

        for (Formula1Driver d :
                Formula1ChampionshipManager.drivers)
        {

            d.addRaceResult(positions.get(i));
            i++;
        }

        JOptionPane.showMessageDialog(this,
                "Random Race Generated!");

        loadTable();
    }
}