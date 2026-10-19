package com.allatori.config;


import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Set;
import java.util.Vector;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import com.allatori.bytecode.analysis.ExceptionHandlerTable;
import com.allatori.bytecode.analysis.ExceptionRange;
import com.allatori.bytecode.model.LabelList;
import com.allatori.bytecode.model.LabelNode;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodContext;
import com.allatori.naming.NameMappingBuilder;
import com.allatori.naming.NameMappingRegistry;
import com.allatori.naming.TypeNameTransformer;
import com.allatori.util.UnusedOverloadToken;
import javax.xml.parsers.ParserConfigurationException;


public class XmlConfigHandler extends DefaultHandler {
    public String string;
    public String stringValue;
    public String stringEntry;
    public String stringNode;
    public final NameMappingBuilder nameMappingBuilder;
    public String stringItem;
    public String stringTable;
    public String stringList;
    public String stringMap;
    public String stringSource;
    public String stringTarget;
    public LabelNode labelNode;
    public String stringCurrent;
    public String stringNext;
    public String stringDefault;
    public String stringData;
    public String string2;

    public XmlConfigHandler(NameMappingBuilder secondaryNameMappingBuilder) {
        this.nameMappingBuilder = secondaryNameMappingBuilder;
        this.labelNode = new LabelNode();
        this.stringItem = "old";
        this.stringEntry = "new";
        this.stringList = "class";
        this.stringMap = "method";
        this.string2 = "field";
        this.stringNode = "source";
        this.stringValue = "line";
        this.stringData = "l";
        this.stringTable = "annotation";
        this.string = "oldClassName";
        this.stringSource = "oldMethodName";
        this.stringCurrent = "newMethodName";
        this.stringDefault = " ";
    }

    public void execute() throws SAXException, IOException, javax.xml.parsers.ParserConfigurationException {
        XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
        xMLReader.setContentHandler(this);
        xMLReader.parse(new InputSource(new InputStreamReader(new FileInputStream(ObfuscationContext.getObfuscationConfig().getIncrementalMapFile()), "UTF-8")));
        executeItem();
        executeValue();
    }

    public XmlConfigHandler(NameMappingBuilder secondaryNameMappingBuilder, UnusedOverloadToken unusedOverloadToken) {
        this(secondaryNameMappingBuilder);
    }

    public static void processXmlConfigHandler(XmlConfigHandler xmlConfigHandler) throws SAXException, IOException, javax.xml.parsers.ParserConfigurationException {
        xmlConfigHandler.execute();
    }

    public void executeValue() {
        try {
            Vector vector = new Vector(this.labelNode.getItems());
            int index = 0;
            int secondaryIndex = 0;
            while (index < vector.size()) {
                String text = (String) vector.get(secondaryIndex);
                ClassFileContext foundClassFileContext = NameMappingBuilder.getRenamedClassRegistry(this.nameMappingBuilder).findClassByName(this.labelNode.convertStringToString(text));
                if (foundClassFileContext != null) {
                    String[] interfaceNames = foundClassFileContext.getInterfaceNames();
                    int outputIndex = 0;
                    int alternateIndex = 0;
                    while (outputIndex < interfaceNames.length) {
                        String secondaryText = interfaceNames[alternateIndex];
                        alternateIndex++;
                        this.labelNode.processString("" + secondaryText + text.substring(text.indexOf("&")), secondaryText);
                        outputIndex = alternateIndex;
                    }
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
            Set<String> setM = this.labelNode.getItems();
            Vector<String> secondaryVector = new Vector(LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).getItems());
            for (String loopText : setM) {
                String alternateText = this.labelNode.convertStringToString(loopText);
                for (String auxiliaryText : secondaryVector) {
                    if (auxiliaryText.startsWith(alternateText)) {
                        if (loopText.substring(loopText.indexOf("&") + 1, loopText.lastIndexOf("&")).equals(LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).convertStringToString(auxiliaryText)) && loopText.substring(loopText.lastIndexOf("&") + 1).equals(TypeNameTransformer.convertStringToString(auxiliaryText.substring(auxiliaryText.lastIndexOf("&") + 1)))) {
                            LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(auxiliaryText);
                            LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(loopText);
                        }
                    }
                }
            }
        } catch (Exception exception) {
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String text, String secondaryText, String alternateText, Attributes attributes) {
        if (this.stringList.equals(alternateText)) {
            this.stringNext = attributes.getValue(this.stringItem);
            this.stringTarget = attributes.getValue(this.stringEntry);
            if (NameMappingBuilder.isEnabled()) {
                String lengthText = TypeNameTransformer.convertStringToStringValue(this.stringTarget);
                if (NameMappingBuilder.getLabelNode().checkString(lengthText)) {
                    this.stringTarget = NameMappingBuilder.getLabelNode().convertStringToString(lengthText) + this.stringTarget.substring(lengthText.length());
                }
            }
            ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(this.stringNext, this.stringTarget);
            ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(this.stringTarget, this.stringNext);
            executeEntry();
            return;
        }
        if (this.stringMap.equals(alternateText)) {
            String value = attributes.getValue(this.stringItem);
            String secondaryValue = attributes.getValue(this.stringEntry);
            String substring = value.substring(0, value.indexOf("("));
            String secondarySubstring = value.substring(value.indexOf("("));
            LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString("" + this.stringNext + "&" + substring + "&" + secondarySubstring, secondaryValue);
            String string = "" + this.stringNext + "&" + secondaryValue + "&" + TypeNameTransformer.convertStringToString(secondarySubstring);
            if (LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).checkString(string)) {
                this.labelNode.processString(string, this.stringNext);
            }
            LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(string, "&");
            if (!ObfuscationContext.getObfuscationConfig().isFlagEntry() || secondaryValue.equals(substring)) {
                return;
            }
            LabelList.getLabelNodeValue(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString("" + substring + "&" + TypeNameTransformer.convertStringToString(secondarySubstring), secondaryValue);
            return;
        }
        if (this.string2.equals(alternateText)) {
            String alternateValue = attributes.getValue(this.stringItem);
            String auxiliaryValue = attributes.getValue(this.stringEntry);
            String alternateSubstring = alternateValue.substring(0, alternateValue.indexOf(this.stringDefault));
            String auxiliarySubstring = alternateValue.substring(alternateValue.indexOf(this.stringDefault) + 1);
            ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString("" + this.stringNext + "&" + alternateSubstring + "&" + auxiliarySubstring, auxiliaryValue);
            ExceptionHandlerTable.getHandlerLabel(NameMappingRegistry.getFieldMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString("" + this.stringNext + "&" + auxiliaryValue + "&" + auxiliarySubstring, "&");
            return;
        }
        if (this.stringNode.equals(alternateText)) {
            NameMappingBuilder.getStackTraceRemapper(this.nameMappingBuilder).registerRename(attributes.getValue(this.stringItem), attributes.getValue(this.stringEntry));
        } else if (this.stringValue.equals(alternateText)) {
            NameMappingBuilder.getStackTraceRemapper(this.nameMappingBuilder).getItemsValue().add(Integer.valueOf(attributes.getValue(this.stringData)));
        } else if (this.stringTable.equals(alternateText)) {
            String additionalValue = attributes.getValue(this.string);
            LabelList.getLabelNodeNode(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString("" + additionalValue + "&" + attributes.getValue(this.stringSource), attributes.getValue(this.stringCurrent));
        }
    }

    public void executeEntry() {
        String lengthText = TypeNameTransformer.convertStringToStringValue(this.stringNext);
        String secondaryText = TypeNameTransformer.convertStringToStringValue(this.stringTarget);
        if (ObfuscationContext.getObfuscationConfig().hasDefaultPackage() && ObfuscationContext.getObfuscationConfig().getDefaultPackage().equals(secondaryText)) {
            return;
        }
        int index = 0;
        int length = lengthText.length() - 1;
        int secondaryIndex = length;
        while (length > 0) {
            if (lengthText.charAt(secondaryIndex) == '.') {
                index++;
            }
            secondaryIndex--;
            length = secondaryIndex;
        }
        int outputLength = secondaryText.length() - 1;
        int alternateIndex = outputLength;
        while (outputLength > 0) {
            if (secondaryText.charAt(alternateIndex) == '.') {
                index--;
            }
            alternateIndex--;
            outputLength = alternateIndex;
        }
        if (index != 0) {
            return;
        }
        MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(lengthText, secondaryText);
        MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(secondaryText, "&");
        String text = lengthText;
        while (text.lastIndexOf(46) > 0) {
            String alternateText = lengthText;
            lengthText = alternateText.substring(0, alternateText.lastIndexOf(46));
            String auxiliaryText = secondaryText;
            secondaryText = auxiliaryText.substring(0, auxiliaryText.lastIndexOf(46));
            text = lengthText;
            MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(lengthText, secondaryText);
            MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(secondaryText, "&");
        }
    }

    public void executeItem() {
        for (String text : (Set<String>) ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).getItems()) {
            String substring = text.substring(text.lastIndexOf("&") + 1);
            String computedText = computeString(substring, ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))));
            if (!substring.equals(computedText)) {
                ExceptionHandlerTable.getLabelNode(NameMappingRegistry.getFieldMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(substring, computedText);
            }
        }
        for (String loopText : (Set<String>) LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).getItems()) {
            String secondarySubstring = loopText.substring(loopText.lastIndexOf("&") + 1);
            String secondaryText = computeString(secondarySubstring, ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))));
            if (!secondarySubstring.equals(secondaryText)) {
                LabelList.getLabelNodeItem(NameMappingRegistry.getMethodMappings(NameMappingBuilder.getNameMappings(this.nameMappingBuilder))).processString(secondarySubstring, secondaryText);
            }
        }
    }

    public String computeString(String text, LabelNode secondaryLabelNode) {
        String string = "";
        while (text.length() > 0) {
            String secondaryText = text;
            int indexOf = secondaryText.indexOf(76);
            int secondaryIndexOf = secondaryText.indexOf(59);
            if (indexOf != -1 && secondaryIndexOf != -1 && indexOf < secondaryIndexOf) {
                String replace = text.substring(indexOf + 1, secondaryIndexOf).replace('/', '.');
                if (secondaryLabelNode.convertStringToString(replace) != null) {
                    replace = secondaryLabelNode.convertStringToString(replace);
                }
                string = "" + string + text.substring(0, indexOf + 1) + replace.replace('.', '/') + ";";
                text = text.substring(secondaryIndexOf + 1);
            } else {
                string = "" + string + text;
                text = "";
            }
        }
        return string;
    }
}
