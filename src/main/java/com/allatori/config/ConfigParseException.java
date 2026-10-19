package com.allatori.config;
import org.xml.sax.SAXException;

public class ConfigParseException extends SAXException {
    public final ConfigXmlFileLoader configXmlFileLoader;

    public ConfigParseException(ConfigXmlFileLoader secondaryConfigXmlFileLoader, String text) {
        super(text);
        this.configXmlFileLoader = secondaryConfigXmlFileLoader;
    }
}
