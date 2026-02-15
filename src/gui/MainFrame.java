package gui;

import utils.InfoSaver;
import utils.TimerClock;
import api.XmlParser;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The main application window for the SR Schedule Tracker application.
 *
 * The mainframe class provides a GUI for the application, allowing users to interact with channels,
 * schedules and program information. It uses different class components such as a channel panel,
 * program panel and an image viewer and handles user interactions through mouse click and menu actions.
 */
public class MainFrame extends JFrame {
    private ChannelPanel channelPanel;
    private ProgramPanel programPanel;
    private ImagePanel imagePanel;
    private JLabel statusLabel;
    private Channel selectedChannel;
    private TimerClock timer;
    private final InfoSaver infoSaver;
    private JMenu channelMenu;

    public MainFrame() {
        this.timer = new TimerClock(this::updateChannelPanel);
        this.timer.startClock();

        this.infoSaver = new InfoSaver();
        SwingUtilities.invokeLater(this::initApplication);

        setTitle("SR Schedule Tracker");
        setSize(900, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initMenuBar();
        channelPanel = new ChannelPanel(infoSaver);
        programPanel = new ProgramPanel(infoSaver);
        imagePanel = new ImagePanel();

        statusLabel = new JLabel("Select a channel to view information.");
        channelPanel.setMinimumSize(new Dimension(450, 700));

        JSplitPane splitPaneEast = new JSplitPane(JSplitPane.VERTICAL_SPLIT, imagePanel, programPanel);
        splitPaneEast.setResizeWeight(0.0);
        splitPaneEast.setBorder(null);
        splitPaneEast.setDividerLocation(250);

        JSplitPane splitPaneCenter = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, channelPanel, splitPaneEast);
        splitPaneCenter.setResizeWeight(0.5);
        splitPaneCenter.setDividerLocation(400);
        splitPaneCenter.setBorder(null);

        add(splitPaneCenter, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        channelPanel.table.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int selectedRow = channelPanel.table.getSelectedRow();
                if (selectedRow >= 0 && channelPanel.currentChannel != null) {
                    ChannelSchedule selectedSchedule = channelPanel.currentChannel.getSchedule().get(selectedRow);
                    updateProgramPanel(selectedSchedule.getProgramID());
                }
            }
        });
    }

    /**
     * Initializes a menu bar and adds its menu items.
     *
     * Adds a channel menu containing items from earlier parsed information and a update action.
     */
    private void initMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        channelMenu = new JMenu("Channels");
        channelMenu.add(new JMenuItem("Loading channels"));

        JMenu programMenu = new JMenu("Menu");
        JMenuItem updateItem = new JMenuItem("Update");
        updateItem.addActionListener(new UpdateAction());
        programMenu.add(updateItem);

        menuBar.add(channelMenu);
        menuBar.add(programMenu);

        setJMenuBar(menuBar);
    }

    private void addToChannelMenu() {
        channelMenu.removeAll();
        List<Channel> channels = infoSaver.getChannels();
        for (Channel channel : channels) {
            JMenuItem channelItem = new JMenuItem(channel.getName());
            channelItem.addActionListener(e -> {
                setSelectedChannel(channel);
                SwingUtilities.invokeLater(() -> channelPanel.loadScheduleForChannel(getSelectedChannel(), imagePanel));
                statusLabel.setText("Showing schedule for channel: " + channel.getName());
            });
            channelMenu.add(channelItem);
        }
        channelMenu.revalidate();
        channelMenu.repaint();
    }

    /**
     * Updates the channel panel with a selected channels schedule.
     */
    private void updateChannelPanel() {
        if (getSelectedChannel() != null) {
            SwingUtilities.invokeLater(() -> {
                channelPanel.loadScheduleForChannel(getSelectedChannel(), imagePanel);
                statusLabel.setText("Updated");
            });
        }
    }

    /**
     * Updates the program panel with a selected programs information
     * @param ID id to the program
     */
    private void updateProgramPanel(int ID) {
        if (getSelectedChannel() != null) {
            SwingUtilities.invokeLater(() -> {
                programPanel.loadProgramInfo(ID);
            });
        }
    }

    /**
     * Sets the input channel to be the selected channel.
     * @param channel the channel to set as selected.
     */
    private void setSelectedChannel(Channel channel) {
        this.selectedChannel = channel;
    }

    /**
     * Gets the current selected channel.
     * @return the current selected channel.
     */
    private Channel getSelectedChannel() {
        return this.selectedChannel;
    }

    /**
     * Update performed when the update menu item is clicked. CAlls the updateChannelPanel method
     * to refresh channel schedules.
     */
    private class UpdateAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            initApplication();
        }
    }

    public void initApplication() {
        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                infoSaver.clearChannels();
                infoSaver.clearPrograms();
                XmlParser parser = new XmlParser();
                parser.parseChannels(infoSaver);
                return null;
            }

            @Override
            protected void done() {
                try {
                    addToChannelMenu();
                    updateChannelPanel();
                    statusLabel.setText("Channels loaded.");
                } catch (Exception e) {
                    statusLabel.setText("Failed to load channels.");
                    JOptionPane.showMessageDialog(MainFrame.this, "Failed to load channels at startup: " + e.getMessage());
                }
            }
        };

        worker.execute();
    }

}
