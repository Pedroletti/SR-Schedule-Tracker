package gui;

import utils.InfoSaver;
import api.XmlParser;
import model.*;
import javax.swing.*;
import java.awt.*;

/**
 * ProgramPanel is a part of the GUI dedicated to show a specific program.
 */
public class ProgramPanel extends JPanel{
    private JLabel programNameLabel;
    private JTextArea programDescription;
    private JLabel programImageLabel;
    private final InfoSaver infoSaver;



    public ProgramPanel(InfoSaver infoSaver) {
        this.infoSaver = infoSaver;
        setLayout(new BorderLayout());
        programNameLabel = new JLabel();
        programNameLabel.setPreferredSize(new Dimension(300, 30));
        programNameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(programNameLabel, BorderLayout.NORTH);

        JPanel contentPanel = new JPanel(new BorderLayout());

        programDescription = new JTextArea();
        programDescription.setEditable(false);
        programDescription.setLineWrap(true);
        programDescription.setWrapStyleWord(true);
        programDescription.setPreferredSize(new Dimension(300, 100));
        contentPanel.add(programDescription, BorderLayout.SOUTH);

        programImageLabel = new JLabel();
        programImageLabel.setPreferredSize(new Dimension(300, 300));
        programImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        contentPanel.add(programImageLabel, BorderLayout.CENTER);

        add(contentPanel, BorderLayout.CENTER);

    }

    /**
     * Shows information about the program the user wants to see.
     * @param program is the program the user has chosen.
     */
    public void showProgram(Program program) {
        if (program != null) {
            programNameLabel.setText(program.getName());
            programDescription.setText(
                    "URL: " + program.getProgramUrl() + "\n" +
                    "Beskrivning: " + program.getDescription());
            if(program.getImageIcon() != null) {
                Image scaledImage = program.getImageIcon().getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
                programImageLabel.setIcon(new ImageIcon(scaledImage));
            }
        }
    }

    /**
     * Loads information about a specific program based on its URL + ID, parses it with SAX,
     * and creates a program object that will be presented. Uses SwingWorker to run in the background.
     *
     * @param ID is the ID of a program we want to show information about
     */
    public void loadProgramInfo(int ID) {
        SwingWorker<Program, Void> worker = new SwingWorker<>() {
            private Exception error;

            @Override
            protected Program doInBackground() {
                try {
                    if (infoSaver.isProgramLoaded(ID)) {
                        return infoSaver.getLoadedProgram(ID);
                    }
                    XmlParser parser = new XmlParser();
                    Program newProgram = parser.parseProgram(ID);
                    if(newProgram == null) {
                        return null;
                    }
                    infoSaver.saveProgram(newProgram);

                    try {
                        ImageIcon imageIcon = new ImageIcon(new java.net.URL(newProgram.getImageUrl()));
                        newProgram.setImageIcon(imageIcon);
                    } catch (Exception e) {
                        newProgram.setImageIcon(null);
                    }

                    return newProgram;
                } catch (Exception e) {
                    error = e;
                    return null;
                }

            }

            @Override
            protected void done() {
                if (error != null) {
                    JOptionPane.showMessageDialog(null, "Tekniskt problem uppståd: " + error.getMessage());
                    return;
                }
                try {
                    Program loadedProgram = get();
                    if(loadedProgram == null) {
                        JOptionPane.showMessageDialog(null, "Kunde ej hitta valt program");
                    } else {
                        showProgram(loadedProgram);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Ett oväntat fel inträffade");
                }
            }
        };
        worker.execute();
    }
}
