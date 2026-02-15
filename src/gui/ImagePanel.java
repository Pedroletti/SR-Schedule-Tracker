package gui;

import model.Channel;

import javax.swing.*;
import java.awt.*;

/**
 * ImagePanel is a part of the GUI decicated to show a channels icon. It retrieves the icon
 * ProgramPanel is a part of the GUI dedicated to show channel schedules. It gives
 * the GUI a list of valid programs within the time span of 12+/- hours.
 */
public class ImagePanel extends JPanel {
    private JLabel imageLabel;

    public ImagePanel() {
        setLayout(new BorderLayout());
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(300, 400));
        add(imageLabel, BorderLayout.CENTER);
    }

    /**
     * Shows the channel Icon.
     *
     * @param channel channels icon to be shown.
     */
    public void showImage(Channel channel) {
        if (channel != null) {
            if (channel.getImageIcon() == null) {
                imageLabel.setIcon(null);
                imageLabel.setText("Ingen bild laddads");
            } else if(channel.getImageIcon() != null) {
                Image scaledImage = channel.getImageIcon().getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
                imageLabel.setIcon(new ImageIcon(scaledImage));
                imageLabel.setText("");
            }
        }
    }
}
