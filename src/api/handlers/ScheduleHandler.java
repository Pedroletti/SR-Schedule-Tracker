package api.handlers;
import org.xml.sax.helpers.DefaultHandler;
import model.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Sax handler for parsing schedule object xml data.
 *
 * Class extends the DefaultHandler from the SAX library to parse a list of schedules from
 * an XML document. The parsed schedule data is stored in schedule objects.
 */
public class ScheduleHandler extends DefaultHandler {
    private List<ChannelSchedule> schedules = new ArrayList<>();
    private ChannelSchedule currentSchedule;
    private StringBuilder currentValue;
    private String[] dateTimeRange;
    public final DateTimeFormatter dateTimeFormatter;


    public ScheduleHandler() {
        dateTimeFormatter = DateTimeFormatter.ofPattern("MMM d, yy. HH:mm", Locale.ENGLISH);
    }

    /**
     * Retrieves the list of parsed schedules.
     *
     * @return a list of schedule objects that have been parsed from the xml document.
     */
    public List<ChannelSchedule> getSchedules() { return schedules; }

    /**
     * Called at the start of the parsing. Initializes necessary resources.
     */
    @Override
    public void startDocument() {
        currentValue = new StringBuilder();
        dateTimeRange = getDateTimeRange();
    }

    /**
     * Processess the start of an XML element. Determines when a new schedule element begins and creates a new schedule object.
     *
     * @param uri The Namespace URI.
     * @param localName The local name.
     * @param qName The qualified name.
     * @param attributes The attributes.
     */
    @Override
    public void startElement(String uri, String localName, String qName, org.xml.sax.Attributes attributes) {
        currentValue.setLength(0);

        if (qName.equalsIgnoreCase("scheduledepisode")) {
            currentSchedule = new ChannelSchedule();
        }

        if (qName.equalsIgnoreCase("program")) {
            if (attributes.getValue("id") != null) {
                currentSchedule.setProgramID(Integer.parseInt(attributes.getValue("id")));
            }
            if (attributes.getValue("name") != null) {
                currentSchedule.setProgramName(attributes.getValue("name"));
            }
        }

        if (qName.equalsIgnoreCase("channel")) {
            if (attributes.getValue("id") != null) {
                currentSchedule.setChannelID(Integer.parseInt(attributes.getValue("id")));
            }
            if (attributes.getValue("name") != null) {
                currentSchedule.setChannelName(attributes.getValue("name"));
            }
        }
    }

    /**
     *Processes the end of the xml element. Updates current schedule objects with data.
     *
     * @param uri The Namespace URI.
     * @param localName The local name.
     * @param qName The qualified name.
     */
    @Override
    public void endElement(String uri, String localName, String qName) {
        switch (qName.toLowerCase()) {
            case "scheduledepisode":
                if(isInTimeDateRange(currentSchedule)) schedules.add(currentSchedule);
                break;
            case "episodeid":
                currentSchedule.setEpisodeID(Integer.parseInt(currentValue.toString()));
                break;
            case "title":
                currentSchedule.setTitle(currentValue.toString());
                break;
            case "subtitle":
                currentSchedule.setSubtitle(currentValue.toString());
                break;
            case "starttimeutc":
                currentSchedule.setStartTimeUTC(parseDateTime(currentValue.toString()));
                break;
            case "endtimeutc":
                currentSchedule.setEndTimeUTC(parseDateTime(currentValue.toString()));
                break;
            case "imageurl":
                currentSchedule.setImageUrl(currentValue.toString());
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

    /**
     * Checks if the schedule is in the given timerange 12+/- hours and returns a boolean
     *
     * @param schedule the schedule to be checked.
     * @return if the schedule is within the time range.
     */
    public boolean isInTimeDateRange(ChannelSchedule schedule) {
        LocalDateTime start = LocalDateTime.parse(dateTimeRange[0], dateTimeFormatter);
        LocalDateTime end = LocalDateTime.parse(dateTimeRange[1], dateTimeFormatter);
        LocalDateTime checkStart = LocalDateTime.parse(schedule.getStartTimeUTC(), dateTimeFormatter);
        LocalDateTime checkEnd = LocalDateTime.parse(schedule.getEndTimeUTC(), dateTimeFormatter); //ifall end är inom tidsintervallet

        return (checkStart.isAfter(start) && checkStart.isBefore(end) || checkEnd.isAfter(start) && checkEnd.isBefore(end));
    }

    /**
     * Converts a UTC string to a time zone adjusted to Stockholm time.
     *
     * @param dateTimeString The date-time string in UTC to be parsed.
     * @return A string representing the date and time formatted in Stockholm time or null if parsing fail.
     */
    public String parseDateTime(String dateTimeString) {
        try {
            ZonedDateTime utcDateTime = ZonedDateTime.parse(dateTimeString);
            ZonedDateTime swedishDateTime = utcDateTime.withZoneSameInstant(ZoneId.of("Europe/Stockholm"));
            return swedishDateTime.format(dateTimeFormatter);
        } catch (Exception e) {
            System.out.println("Failed to parse time: " + dateTimeString + ". Error:" + e.getMessage());
            return null;
        }
    }

    /**
     * Calculates and returns a date range from 12 hours ago to 12 hours from now.
     * Formatted as "yyyy-MM-dd HH:mm:ss" to fit comparing different time and dates with eachother.
     *
     * @return A string array containing two dates: - [0]: start date, and - [1]: end date
     */
    public String[] getDateTimeRange() {
        ZonedDateTime time = ZonedDateTime.now(ZoneId.of("Europe/Stockholm"));
        ZonedDateTime fromDateTime = time.minusHours(12);
        ZonedDateTime toDateTime = time.plusHours(12);

        return new String[] {
                fromDateTime.format(dateTimeFormatter),
                toDateTime.format(dateTimeFormatter)
        };
    }
}
