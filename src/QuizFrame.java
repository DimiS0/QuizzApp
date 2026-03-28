import javax.swing.*;
import java.awt.*;

public class QuizFrame implements Observer {

    private QuizHoofdProgramma quizHoofdProgramma;
    private JFrame quizFrame;
    private JPanel quizPanel;
    private JPanel quizSchermPanel;
    private JPanel startPanel;
    private JButton quizButton0;
    private JTextField naam;
    private String naam1;

    private JLabel vraagNaam;
    private JButton quizButton1;
    private JButton quizButton2;
    private JButton quizButton3;
    private JButton quizButton4;
    private JButton RetryButton;
    private JLabel tijdLabel;
    private JButton stoppenButton;

    public QuizFrame(QuizHoofdProgramma quizHoofdProgramma) {
        this.quizHoofdProgramma = quizHoofdProgramma;
        quizFrame = new JFrame("QuizApp");
        quizPanel = new JPanel(new CardLayout());

        quizButton0 = new JButton("Start");
        tijdLabel = new JLabel("0:0", JLabel.CENTER);
        vraagNaam = new JLabel("", JLabel.CENTER);
        quizButton1 = new JButton("A");
        quizButton2 = new JButton("B");
        quizButton3 = new JButton("C");
        quizButton4 = new JButton("D");
        RetryButton = new JButton("Retry");
        stoppenButton = new JButton("Stop");
        naam = new JTextField(12);

        quizFrame.setSize(600, 800);
        quizFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        quizFrame.setResizable(false);
        quizFrame.add(quizPanel);

        // Startscherm
        startPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbcNaam = new GridBagConstraints();
        gbcNaam.gridy = 0;
        gbcNaam.insets = new Insets(10, 5, 10, 5);
        startPanel.add(naam, gbcNaam);

        GridBagConstraints gbcButton = new GridBagConstraints();
        gbcButton.gridy = 1;
        gbcButton.insets = new Insets(10, 0, 10, 0);
        startPanel.add(quizButton0, gbcButton);
        quizButton0.setMargin(new Insets(10, 70, 10, 70));

        // Quizscherm
        quizSchermPanel = new JPanel(new GridBagLayout());
        Dimension knopGrootte = new Dimension(200, 60);
        vraagNaam.setFont(new Font("Arial", Font.BOLD, 20));
        tijdLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        GridBagConstraints gbcVraag = new GridBagConstraints();
        gbcVraag.gridx = 0;
        gbcVraag.gridy = 0;
        gbcVraag.insets = new Insets(0, 0, 5, 0);
        quizSchermPanel.add(vraagNaam, gbcVraag);

        GridBagConstraints gbcTijd = new GridBagConstraints();
        gbcTijd.gridx = 0;
        gbcTijd.gridy = 1;
        gbcTijd.insets = new Insets(0, 0, 20, 0);
        quizSchermPanel.add(tijdLabel, gbcTijd);

        GridBagConstraints gbcK1 = new GridBagConstraints();
        gbcK1.gridx = 0;
        gbcK1.gridy = 2;
        gbcK1.insets = new Insets(5, 0, 5, 0);
        quizSchermPanel.add(quizButton1, gbcK1);
        quizButton1.setPreferredSize(knopGrootte);

        GridBagConstraints gbcK2 = new GridBagConstraints();
        gbcK2.gridx = 0;
        gbcK2.gridy = 3;
        gbcK2.insets = new Insets(5, 0, 5, 0);
        quizSchermPanel.add(quizButton2, gbcK2);
        quizButton2.setPreferredSize(knopGrootte);

        GridBagConstraints gbcK3 = new GridBagConstraints();
        gbcK3.gridx = 0;
        gbcK3.gridy = 4;
        gbcK3.insets = new Insets(5, 0, 5, 0);
        quizSchermPanel.add(quizButton3, gbcK3);
        quizButton3.setPreferredSize(knopGrootte);

        GridBagConstraints gbcK4 = new GridBagConstraints();
        gbcK4.gridx = 0;
        gbcK4.gridy = 5;
        gbcK4.insets = new Insets(5, 0, 5, 0);
        quizSchermPanel.add(quizButton4, gbcK4);
        quizButton4.setPreferredSize(knopGrootte);

        GridBagConstraints gbcRetry = new GridBagConstraints();
        gbcRetry.gridx = 0;
        gbcRetry.gridy = 6;
        gbcRetry.insets = new Insets(5, 0, 5, 0);
        quizSchermPanel.add(RetryButton, gbcRetry);
        RetryButton.setPreferredSize(knopGrootte);
        RetryButton.setVisible(false);

        GridBagConstraints gbcStopButton = new GridBagConstraints();
        gbcStopButton.gridx = 0;
        gbcStopButton.gridy = 7;
        gbcStopButton.insets = new Insets(5, 0, 5, 0);
        quizSchermPanel.add(stoppenButton, gbcStopButton);
        stoppenButton.setPreferredSize(knopGrootte);
        stoppenButton.setVisible(false);

        quizPanel.add(startPanel, "start");
        quizPanel.add(quizSchermPanel, "quiz");

        quizButton0.addActionListener(e -> {
            naam1 = naam.getText();
            if (naam1 == null || naam1.isEmpty()) {
                JOptionPane.showMessageDialog(quizFrame, "Vul een echte naam in");
            } else if (naam1.matches("[a-zA-Z]+]")) {
                JOptionPane.showMessageDialog(quizFrame, "Naam mag alleen leyyers hebben");
            } else {
                quizHoofdProgramma.QuizHoofdProgrammaStart(naam1);
                QuizFrameSpelen();
            }
        });
        quizButton1.addActionListener(e -> {
            boolean goed = quizHoofdProgramma.checkAntwoord(quizButton1.getText());
            quizButton1.setBackground(goed ? Color.GREEN : Color.RED);
            quizButton1.setOpaque(true);
            Timer timer = new Timer(750, ev -> {
                quizHoofdProgramma.volgendeVraag();
            });
            timer.setRepeats(false);
            timer.start();
        });
        quizButton2.addActionListener(e -> {
            boolean goed = quizHoofdProgramma.checkAntwoord(quizButton2.getText());
            quizButton2.setBackground(goed ? Color.GREEN : Color.RED);
            quizButton2.setOpaque(true);
            Timer timer = new Timer(750, ev -> {
                quizHoofdProgramma.volgendeVraag();
            });
            timer.setRepeats(false);
            timer.start();
        });
        quizButton3.addActionListener(e -> {
            boolean goed = quizHoofdProgramma.checkAntwoord(quizButton3.getText());
            quizButton3.setBackground(goed ? Color.GREEN : Color.RED);
            quizButton3.setOpaque(true);
            Timer timer = new Timer(750, ev -> {
                quizHoofdProgramma.volgendeVraag();
            });
            timer.setRepeats(false);
            timer.start();
        });
        quizButton4.addActionListener(e -> {
            boolean goed = quizHoofdProgramma.checkAntwoord(quizButton4.getText());
            quizButton4.setBackground(goed ? Color.GREEN : Color.RED);
            quizButton4.setOpaque(true);
            Timer timer = new Timer(750, ev -> {
                quizHoofdProgramma.volgendeVraag();
            });
            timer.setRepeats(false);
            timer.start();
        });
        RetryButton.addActionListener(e -> {
            quizFrame.dispose();
            new QuizHoofdProgramma();
        });

        stoppenButton.addActionListener(e -> {
        System.exit(0);
        });

        quizFrame.setVisible(true);
    }

    public void QuizFrameSpelen() {
        CardLayout cl = (CardLayout) quizPanel.getLayout();
        cl.show(quizPanel, "quiz");
        quizPanel.revalidate();
        quizPanel.repaint();
    }

    public void toonVraag(MultipleChoiceVraag vraag, int vraagNummer) {
        vraagNaam.setText("Vraag " + vraagNummer + ": " + vraag.getVraagNaam());
        String[] keuzes = vraag.getKeuzes();
        quizButton1.setText(keuzes[0]);
        quizButton2.setText(keuzes[1]);
        quizButton3.setText(keuzes[2]);
        quizButton4.setText(keuzes[3]);
        quizButton1.setBackground(null);
        quizButton2.setBackground(null);
        quizButton3.setBackground(null);
        quizButton4.setBackground(null);
        quizPanel.revalidate();
        quizPanel.repaint();
    }

    public void QuizEindScherm(String bericht) {
        vraagNaam.setText(bericht);
        quizButton1.setVisible(false);
        quizButton2.setVisible(false);
        quizButton3.setVisible(false);
        quizButton4.setVisible(false);
        RetryButton.setVisible(true);
        stoppenButton.setVisible(true);
        quizPanel.revalidate();
        quizPanel.repaint();
    }

    @Override
    public void update(Observable o, Object arg) {
        if (o instanceof QuizTimer) {
            tijdLabel.setText((String) arg);
        } else {
            QuizEindScherm((String) arg);
        }
    }
}