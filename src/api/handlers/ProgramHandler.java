package api.handlers;
import model.*;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/**
 * Sax handler for pasing program object xml data.
 *
 * Class extends the DefaultHandler from the SAX library to parse a program from
 * an XML document. The parsed program data is stored in a program object.
 */
public class ProgramHandler extends DefaultHandler {
    private Program program;
    private Program currentProgram;
    private StringBuilder currentValue;

    /**
     * Retrieves the parsed program,
     *
     * @return a program object that have been parsed from the xml document.
     */
    public Program getProgram() {
        return program;
    }

    /**
     * Called at the start of the parsing. Initializes necessary resources.
     */
    @Override
    public void startDocument() {
        currentValue = new StringBuilder();
    }


    /**
     * Processess the start of an XML element. Determines when a new program element begins and creates a new program object.
     *
     * @param uri The Namespace URI.
     * @param localName The local name.
     * @param qName The qualified name.
     * @param attributes The attributes.
     */
    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) {
        currentValue.setLength(0);

        if (qName.equalsIgnoreCase("program")) {
            currentProgram = new Program();

            if (attributes.getValue("id") != null) {
                currentProgram.setId(Integer.parseInt(attributes.getValue("id")));
            }
            if (attributes.getValue("name") != null) {
                currentProgram.setName(attributes.getValue("name"));
            }
        }
        if (qName.equalsIgnoreCase("channel")) {
            if(attributes.getValue("name") != null) {
                currentProgram.setChannelName(attributes.getValue("name"));
            }
        }
    }

    /**
     *Processes the end of the xml element. Updates current program object with data.
     *
     * @param uri The Namespace URI.
     * @param localName The local name.
     * @param qName The qualified name.
     */
    @Override
    public void endElement(String uri, String localName, String qName) {
        switch (qName.toLowerCase()) {
            case "program":
                program = currentProgram;
                break;
            case "description":
                currentProgram.setDescription(currentValue.toString());
                break;
            case "broadcastinfo":
                currentProgram.setBroadcastInfo(currentValue.toString());
                break;
            case "programurl":
                currentProgram.setProgramUrl(currentValue.toString());
                break;
            case "programimage":
                currentProgram.setImageUrl(currentValue.toString());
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
