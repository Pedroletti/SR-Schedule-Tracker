package api.handlers;

import org.xml.sax.helpers.DefaultHandler;

/**
 * SAX handler for parsing the nextpage element in a XML document.
 * Class is responsible for locating and extracting the content of nextpage in the api call.
 */
public class NextPageHandler extends DefaultHandler {
    private boolean inNextPage = false;
    private StringBuilder text = new StringBuilder();
    private String nextPageUrl;

    /**
     * Retrieves a URL for the next page.
     * @return a String containing the next page URL.
     */
    public String getNextPageUrl() {
        return nextPageUrl;
    }

    /**
     * Called at the start of the parsing. Actives parsing for the nextpage tag.
     *
     * @param uri The Namespace URI.
     * @param localName The local name.
     * @param qName The qualified name.
     * @param attributes The attributes.
     */
    @Override
    public void startElement(String uri, String localName, String qName, org.xml.sax.Attributes attributes) {
        if ("nextpage".equalsIgnoreCase(qName)) {
            inNextPage = true;
            text.setLength(0);
        }
    }

    /**
     * Called when the end of an xml element is encountered. If the closign tag is nextpage
     * then the caputed data is stored as the next page URL.
     *
     * @param uri The Namespace URI.
     * @param localName The local name.
     * @param qName The qualified name.
     */
    @Override
    public void endElement(String uri, String localName, String qName) {
        if ("nextpage".equalsIgnoreCase(qName)) {
            nextPageUrl = text.toString().trim();
            inNextPage = false;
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
        if (inNextPage) {
            text.append(ch, start, length);
        }
    }

}
