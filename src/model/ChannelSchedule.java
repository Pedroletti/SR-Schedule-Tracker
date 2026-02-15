package model;

/**
 * Schedule class to represent a schedule object with setters and getters.
 */
public class ChannelSchedule {
    private int episodeID;
    private String title;
    private String subtitle;
    private String startTimeUTC;
    private String endTimeUTC;
    private int programID;
    private String programName;
    private int channelID;
    private String channelName;
    private String imageUrl;

    public void setEpisodeID(int episodeID) { this.episodeID = episodeID; }
    public int getEpisodeID() { return episodeID; }
    public void setTitle(String title) { this.title = title; }
    public String getTitle() { return title; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }
    public String getSubtitle() { return subtitle; }
    public void setStartTimeUTC(String startTimeUTC) { this.startTimeUTC = startTimeUTC; }
    public String getStartTimeUTC() { return startTimeUTC; }
    public void setEndTimeUTC(String endTimeUTC) { this.endTimeUTC = endTimeUTC; }
    public String getEndTimeUTC() { return endTimeUTC; }
    public void setProgramID(int programID) { this.programID = programID; }
    public int getProgramID() { return programID; }
    public void setProgramName(String programName) { this.programName = programName; }
    public String getProgramName() { return programName; }
    public void setChannelID(int channelID) { this.channelID = channelID; }
    public int getChannelID() { return channelID; }
    public void setChannelName(String channelName) { this.channelName = channelName; }
    public String getChannelName() { return channelName; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getImageUrl() { return imageUrl; }

    @Override
    public String toString() {
        return "ChannelSchedule {" +
                "EpisodeID=" + episodeID +
                ", Title='" + title + '\'' +
                ", Subtitle='" + subtitle + '\'' +
                ", StartTimeUTC=" + startTimeUTC +
                ", EndTimeUTC=" + endTimeUTC +
                ", ProgramID=" + programID +
                ", ProgramName=" + programName +
                ", ChannelID=" + channelID +
                ", ChannelName=" + channelName +
                '}';
    }
}
