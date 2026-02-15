package api.handlers;
import utils.InfoSaver;
import model.Channel;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.Attributes;

import java.util.List;
import java.util.ArrayList;

/**
 * Sax handler for parsing channel object xml data.
 *
 * Class extends the DefaultHandler from the SAX library to parse a list of channels from
 * an XML document. The parsed channel data is stored in channel objects.
 */
public class ChannelsHandler extends DefaultHandler {
    private List<Channel> channels;
    private Channel currentChannel;
    private StringBuilder currentValue;
    private final InfoSaver infoSaver;

    public ChannelsHandler(InfoSaver infoSaver) {
        this.infoSaver = infoSaver;
    }
    /**
     * Retrieves the list of parsed channels.
     *
     * @return a list of channel objects that have been parsed from the xml document.
     */
    public List<Channel> getChannels() { return channels; }

    /**
     * Called at the start of the parsing. Initializes necessary resources.
     */
    @Override
    public void startDocument() {
        channels = new ArrayList<>();
        currentValue = new StringBuilder();
    }

    /**
     * Called at the end of the parsing. Saves channels into the infosaver.
     */
    @Override
    public void endDocument() {
        for (Channel channel : channels) {
            infoSaver.addChannel(channel);
        }
    }

    /**
     * Processess the start of an XML element. Determines when a new channel element begins and creates a new channel object.
     *
     * @param uri The Namespace URI.
     * @param localName The local name.
     * @param qName The qualified name.
     * @param attributes The attributes.
     */
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        currentValue.setLength(0);

        if(qName.equalsIgnoreCase("channel")) {
            currentChannel = new Channel();
            currentChannel.setId(Integer.parseInt(attributes.getValue("id")));
            currentChannel.setName(attributes.getValue("name"));
        }
    }

    /**
     *Processes the end of the xml element. Updates current channel objects with data.
     *
     * @param uri The Namespace URI.
     * @param localName The local name.
     * @param qName The qualified name.
     */
    public void endElement(String uri, String localName, String qName) {
        switch(qName.toLowerCase()) {
            case "channel":
                channels.add(currentChannel);
                break;
            case "image":
                currentChannel.setImage(currentValue.toString());
                break;
            case "color":
                currentChannel.setColor(currentValue.toString());
                break;
            case "tagline":
                currentChannel.setSlogan(currentValue.toString());
                break;
            case "siteurl":
                currentChannel.setSiteUrl(currentValue.toString());
                break;
            case "scheduleurl":
                currentChannel.setScheduleUrl(currentValue.toString());
                break;
            case "url":
                currentChannel.setLiveAudioUrl(currentValue.toString());
                break;
            case "channeltype":
                currentChannel.setChannelType(currentValue.toString());
                break;
        }
    }

    /**
     * Collects character data between start and end of tags.
     *
     * @param ch The characters.
     * @param start The start position in the character array.
     * @param length The number of characters to use from the
     *               character array.
     */
    @Override
    public void characters(char[] ch, int start, int length) {
        currentValue.append(ch, start, length);
    }
}
