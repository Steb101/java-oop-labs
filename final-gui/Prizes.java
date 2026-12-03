package labs.Final;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.ThreadLocalRandom;

public class Prizes {
    private JFrame app;
    private JLabel[] prizes = new JLabel[4];
    private JButton button;
    private JPanel Panel;

    public Prizes() {
        String[] awards = {"First Prize", "Second Prize", "Third Prize", "Thank you"};
        int total = awards.length;

        app = new JFrame("Prize Wheel");
        app.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        app.setSize(new Dimension(800, 600));
        Panel = new JPanel(new GridLayout(2, 2));

        for (int num = 0; num < total; num++) {
            JLabel winner = new JLabel(awards[num], SwingConstants.CENTER);
            winner.setPreferredSize(new Dimension(200, 200));
            winner.setBorder(BorderFactory.createStrokeBorder(new BasicStroke()));
            prizes[num] = winner;
            Panel.add(winner);
        }

        app.getContentPane().add(Panel, BorderLayout.CENTER);
        JButton start = new JButton("Start");
        button = start;
        app.add(button, BorderLayout.NORTH);
        app.setVisible(true);


        start.addActionListener(e -> {
            ThreadLocalRandom randomizer = ThreadLocalRandom.current();
            int prizenum = randomizer.nextInt(prizes.length);

            for (JLabel box : prizes) {
                box.setFont(box.getFont().deriveFont(Font.PLAIN, 12f));
            }

            prizes[prizenum].setFont(prizes[prizenum].getFont().deriveFont(Font.BOLD, 50f));
        });

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Prizes::new);
    }
}