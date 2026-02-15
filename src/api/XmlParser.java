package api;
import utils.InfoSaver;
import api.handlers.*;
import model.*;

import java.io.StringReader;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.SAXException;
import java.io.IOException;
import org.xml.sax.InputSource;

/**
 * A class for parsing xml data into models.
 *
 * The XMLParser class uses SAX parser to process XML documents. IT provides methods to parse channels,
 * programs and schedules.
 */
public class XmlParser {
    private final ApiClient client;

    public XmlParser() {
        client = new ApiClient();
    }
    /**
     * Parses the given xml stirng into a list of channel objects. Handles paginated XML feeds by
     * recursivly fetching and parsing additional pages using the NextPageHandler.
     *
     * @param infoSaver the infoSaver to save information
     * @return a list of channel objects.
     */
    public List<Channel> parseChannels(InfoSaver infoSaver) throws Exception {
        String channelUrl = "https://api.sr.se/api/v2/channels";
        String xml = client.getXmlResponse(channelUrl);
        if (xml == null) return null;
        ChannelsHandler handler = new ChannelsHandler(infoSaver);
        String nextPageUrl;

        do {
            try {
                SAXParserFactory factory = SAXParserFactory.newInstance();
                factory.setNamespaceAware(true);
                SAXParser parser = factory.newSAXParser();

                parser.parse(new InputSource(new StringReader(xml)), handler);

                nextPageUrl = findNextPageUrl(xml);
                if (nextPageUrl != null) {
                    try {
                        xml = client.getXmlResponse(nextPageUrl);
                    } catch (Exception e) {
                        throw new RuntimeException("Hittade ej nästa sita", e);
                    }
                }
            } catch (ParserConfigurationException | SAXException | IOException pce) {
                return null;
            }
        } while (nextPageUrl != null);
        return handler.getChannels();
    }

    /**
     * Parses the given xml stirng into a single program object.
     *
     * @param ID the ID of the searched program
     * @return a program object.
     */
    public Program parseProgram(int ID) throws Exception {
        String programUrl = "http://api.sr.se/api/v2/programs/";
        String xml = client.getXmlResponse(programUrl + ID);
        if (xml == null) return null;
        ProgramHandler handler = new ProgramHandler();

        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            factory.setNamespaceAware(true);
            SAXParser parser = factory.newSAXParser();

            parser.parse(new InputSource(new StringReader(xml)), handler);
        } catch (ParserConfigurationException | SAXException | IOException e) {
            return null;
        }
        return handler.getProgram();
    }

    /**
     * Parses the given xml stirng into a list of schedule objects. Handles paginated XML feeds by
     * recursivly fetching and parsing additional pages using the NextPageHandler.
     *
     * @param ID the ID of the searched schedule
     * @return a list of schedule objects.
     */
    public List<ChannelSchedule> parseSchedule(int ID) throws Exception {
        String scheduleURL = "https://api.sr.se/api/v2/scheduledepisodes?channelid=";
        String xml = client.getXmlResponse(scheduleURL + ID + "&fromdate=" + getDateRange()[0] + "&todate=" + getDateRange()[1]);
        if (xml == null) return null;
        ScheduleHandler handler = new ScheduleHandler();
        String nextPageUrl;

        do {
            try {
                SAXParserFactory factory = SAXParserFactory.newInstance();
                factory.setNamespaceAware(true);
                SAXParser parser = factory.newSAXParser();
                parser.parse(new InputSource(new StringReader(xml)), handler);

                nextPageUrl = findNextPageUrl(xml);
                if (nextPageUrl != null) {
                    try {
                        xml = client.getXmlResponse(nextPageUrl);
                    } catch (Exception e) {
                        throw new RuntimeException("Hittade ej nästa sita", e);
                    }
                }
            } catch (ParserConfigurationException | SAXException | IOException e) {
                return null;
            }
        } while (nextPageUrl != null);
        return handler.getSchedules();
    }

    /**
     * Extracts the URL for the next page from a provided XML string.
     *
     * Uses NextPageHandler class to parse the nextpage element in the XML string which points
     * to the next page of data.
     *
     * @param xml the XML string to be parsed.
     * @return the next page URL.
     */
    private static String findNextPageUrl(String xml) {
        if (xml == null) return null;
        NextPageHandler handler = new NextPageHandler();
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser parser = factory.newSAXParser();
            parser.parse(new InputSource(new StringReader(xml)), handler);
            return handler.getNextPageUrl();
        } catch (Exception e) {
            throw new RuntimeException("Kunde inte läsa nästa page", e);
        }
    }

    /**
     * Calculates and returns a date range from 12 hours ago to 12 hours from now.
     * Formatted as "yyyy-MM-dd" to fit the API url.
     *
     * @return A string array containing two dates: - [0]: start date, and - [1]: end date
     */
    public String[] getDateRange() {
        ZonedDateTime time = ZonedDateTime.now(ZoneId.of("Europe/Stockholm"));
        ZonedDateTime fromDateTime = time.minusHours(12);
        ZonedDateTime toDateTime = time.plusHours(12);
        DateTimeFormatter dateURLFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        return new String[] {
                fromDateTime.format(dateURLFormatter),
                toDateTime.format(dateURLFormatter)
        };
    }
}
