package com.allatori.config;

import com.allatori.util.*;
import java.io.FileReader;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import com.allatori.util.ConfigurationException;
import com.allatori.util.EmptyMarkerInterface;


public class ConfigXmlFileLoader implements EmptyMarkerInterface {
    public String string;

    public ConfigXmlFileLoader(String text) {
        this.string = text;
    }

    public static String getString(ConfigXmlFileLoader secondaryConfigXmlFileLoader) {
        return secondaryConfigXmlFileLoader.string;
    }

    @Override // com.allatori.util.EmptyMarkerInterface
    public void execute() {
        try {
            FileReader fileReader = new FileReader(this.string);
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            xMLReader.setContentHandler(new ObfuscationConfigXmlParser(this, null));
            xMLReader.parse(new InputSource(fileReader));
        } catch (ConfigParseException configParseException) {
            throw ConfigXmlFileLoader.<RuntimeException>sneakyThrow(new ConfigurationException(configParseException.getMessage()));
        } catch (Exception exception) {
            throw ConfigXmlFileLoader.<RuntimeException>sneakyThrow(new ConfigurationException(exception));
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }
}
