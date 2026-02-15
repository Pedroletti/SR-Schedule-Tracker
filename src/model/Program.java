package model;

import javax.swing.*;

/**
 * Program class to represent a program object with setters and getters.
 */
public class Program {
    private int id;
    private String name;
    private String description;
    private String broadcastInfo;
    private String channelName;
    private String programURL;
    private String imageUrl;
    private ImageIcon imageIcon = null;

    public void setId(int id) { this.id = id; }
    public int getId() { return id; }
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    public void setDescription(String description) { this.description = description; }
    public String getDescription() { return description; }
    public void setBroadcastInfo(String broadcastInfo) { this.broadcastInfo = broadcastInfo; }
    public String getBroadcastInfo() { return broadcastInfo; }
    public void setChannelName(String name) { this.channelName = name; }
    public String getChannelName() { return channelName; }
    public void setProgramUrl(String programURL) { this.programURL = programURL; }
    public String getProgramUrl() { return programURL; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getImageUrl() { return imageUrl; }
    public void setImageIcon(ImageIcon imageIcon) { this.imageIcon = imageIcon; }
    public ImageIcon getImageIcon() { return imageIcon; }

    @Override
    public String toString() {
        return "Program {" +
                "Id=" + id +
                ", Name='" + name + '\'' +
                ", Broadcast Info=" + broadcastInfo +
                ", Channel Name='" + channelName + '\'' +
                (description != null && description.length() > 50
                        ? ", description='" + description.substring(0, 50) + "...'"
                        : ", description='" + description + '\'') +
                ", Program URL=" + programURL +
                '}';
    }

}
