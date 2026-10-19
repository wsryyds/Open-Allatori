package com.allatori.naming;

import com.allatori.util.*;
import java.io.IOException;
import java.io.Reader;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import com.allatori.util.StackTraceXmlHandler;
import javax.xml.parsers.ParserConfigurationException;


public class StackTraceXmlReader {
    public static StackTraceLineTable convertReaderToStackTraceNameTable2(Reader reader) throws SAXException, IOException, javax.xml.parsers.ParserConfigurationException {
        XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
        StackTraceLineTable stackTraceNameTable = new StackTraceLineTable();
        xMLReader.setContentHandler(new StackTraceXmlHandler(stackTraceNameTable));
        xMLReader.parse(new InputSource(reader));
        return stackTraceNameTable;
    }
}
