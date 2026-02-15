package gui;

import utils.InfoSaver;
import api.XmlParser;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * ChannelPanel is a part of the GUI dedicated to show channel schedules. It gives
 * the GUI a list of valid programs within the time span of 12+/- hours.
 */
public class ChannelPanel extends JPanel {
    public JTable table;
    private DefaultTableModel tableModel;
    private JLabel channelNameLabel;
    private JLabel channelSloganLabel;
    public Channel currentChannel;
    private final InfoSaver infoSaver;

    public ChannelPanel(InfoSaver infoSaver) {
        this.infoSaver = infoSaver;
        setLayout(new BorderLayout());
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout (new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        channelNameLabel = new JLabel("Channel: ");
        channelSloganLabel = new JLabel("Slogan");
        infoPanel.add(channelNameLabel);
        infoPanel.add(channelSloganLabel);

        String[] columns = {"Program", "Start Time", "End Time"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    /**
     * Shows information about a channel the user has chosen.
     *
     * @param channel is the channel the user chose.
     */
    public void showChannel(Channel channel) {
        if (channel != null) {
            currentChannel = channel;
            channelNameLabel.setText("Channel: " + channel.getName());
            channelSloganLabel.setText(channel.getSlogan());

            List<ChannelSchedule> schedules = channel.getSchedule();

            tableModel.setRowCount(0);
            for (ChannelSchedule schedule : schedules) {
                tableModel.addRow(new Object[] {
                        schedule.getTitle(),
                        schedule.getStartTimeUTC(),
                        schedule.getEndTimeUTC(),
                });
            }
        }
    }
    /**
     * Loads information about a specific channel, parses it with SAX, and gets the schedules for
     * the specific channel. Uses SwingWorker to run in the background.
     *
     * @param channel is the channel to load schedules from.
     */
    public void loadScheduleForChannel(Channel channel, ImagePanel imagePanel) {
        SwingWorker<Channel, Void> worker = new SwingWorker<>() {
            private Exception error;

            @Override
            protected Channel doInBackground() {
                try {
                    if (infoSaver.isChannelLoaded(channel.getID())) {
                        return infoSaver.getLoadedChannel(channel.getID());
                    }
                    XmlParser parser = new XmlParser();
                    List<ChannelSchedule> schedules = parser.parseSchedule(channel.getID());
                    if (schedules == null) {
                        return null;
                    }
                    channel.setSchedule(schedules);

                    try {
                        ImageIcon imageIcon = new ImageIcon(new java.net.URL(channel.getImage()));
                        channel.setImageIcon(imageIcon);
                    } catch (Exception e) {
                        channel.setImageIcon(null);
                    }

                    infoSaver.saveChannel(channel);

                    return channel;
                } catch (Exception e) {
                    error = e;
                    return null;
                }
            }

            @Override
            protected void done() {
                if (error != null) {
                    JOptionPane.showMessageDialog(null, "Could not find a schedule for the selected channel.");
                    return;
                }
                try {
                    Channel loadedChannel = get();
                    if(loadedChannel == null) {
                        JOptionPane.showMessageDialog(null, "Could not find channel.");
                    } else {
                        if (loadedChannel.getImageIcon() != null) {
                            imagePanel.showImage(loadedChannel);
                        }
                        showChannel(loadedChannel);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "An unexpected error occurred.");
                }
            }
        };
        worker.execute();
    }
}
