package model;

import javax.swing.*;
import java.util.List;

/**
 * Channel class to represent a channel object with setters and getters.
 */
public class Channel {
    private int id;
    private String name;
    private String image;
    private String color;
    private String slogan;
    private String siteUrl;
    private String scheduleUrl;
    private String liveAudioUrl;
    private String channelType;
    private List<ChannelSchedule> schedule;
    private ImageIcon imageIcon = null;

    public void setId(int id) { this.id = id; }
    public int getID() { return id; }
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    public void setImage(String image) { this.image = image; }
    public String getImage() { return image; }
    public void setColor(String color) { this.color = color; }
    public String getColor() { return color; }
    public void setSlogan(String slogan) { this.slogan = slogan; }
    public String getSlogan() { return slogan; }
    public void setSiteUrl(String siteUrl) { this.siteUrl = siteUrl; }
    public String getSiteUrl() { return siteUrl; }
    public void setScheduleUrl(String scheduleUrl) { this.scheduleUrl = scheduleUrl; }
    public String getScheduleUrl() { return scheduleUrl; }
    public void setLiveAudioUrl(String liveAudioUrl) { this.liveAudioUrl = liveAudioUrl; }
    public String getLiveAudioUrl() { return liveAudioUrl; }
    public void setChannelType(String channelType) { this.channelType = channelType; }
    public String getChannelType() { return channelType; }
    public void setSchedule(List<ChannelSchedule> schedule) { this.schedule = schedule; }
    public List<ChannelSchedule> getSchedule() { return schedule; }
    public void setImageIcon(ImageIcon imageIcon) { this.imageIcon = imageIcon; }
    public ImageIcon getImageIcon() { return imageIcon; }

    @Override
    public String toString() {
        return "Channel {" +
                "Id=" + id +
                ", Name='" + name + "\'" +
                ", Slogan='" + slogan + "\'" +
                ", ChannelType='" + channelType + "\'" +
                '}';
    }

}
