package com.allatori.config;
import org.xml.sax.Locator;

public class XmlLocatorBridge implements Locator {
    public final ObfuscationConfigXmlParser obfuscationConfigXmlParser;

    @Override // org.xml.sax.Locator
    public int getColumnNumber() {
        return -1;
    }

    @Override // org.xml.sax.Locator
    public int getLineNumber() {
        return -1;
    }

    public XmlLocatorBridge(ObfuscationConfigXmlParser secondaryObfuscationConfigXmlParser) {
        this.obfuscationConfigXmlParser = secondaryObfuscationConfigXmlParser;
    }

    @Override // org.xml.sax.Locator
    public String getPublicId() {
        return null;
    }

    @Override // org.xml.sax.Locator
    public String getSystemId() {
        return null;
    }
}
