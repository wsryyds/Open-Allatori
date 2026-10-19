package com.allatori.util;


import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import java.util.Vector;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import com.allatori.bytecode.model.LabelNode;
import com.allatori.naming.StackTraceLineTable;


public class StackTraceXmlHandler extends DefaultHandler {
    public String string;
    public StackTraceLineTable stackTraceNameTable2;
    public String stringValue;
    public String stringEntry = "\ufffd\ufffd\u0695\ufffd\ufffd6\ufffd\ufffdj\ufffd\u0003y\ufffdh\ufffdwD\ufffd\ufffd+";
    public String stringNode = "new";
    public String stringItem = "\ufffd\ufffd\u0695\ufffd\ufffd6\ufffd\ufffdj\ufffd\u0003y\ufffdh\ufffdwD\ufffd\ufffd+";
    public String stringTable = "method";
    public String stringList = "\ufffd\ufffd\u0695\ufffd\ufffd6\ufffd\ufffdj\ufffd\u0003y\ufffdh\ufffdwD\ufffd\ufffd+";
    public String stringMap = "line";
    public String stringSource = "\ufffd\ufffd\u0695\ufffd\ufffd6\ufffd\ufffdj\ufffd\u0003y\ufffdh\ufffdwD\ufffd\ufffd+";
    public String stringTarget = "<init>";
    public String stringCurrent = "\ufffd\ufffd\u0695\ufffd\ufffd6\ufffd\ufffdj\ufffd\u0003y\ufffdh\ufffdwD\ufffd\ufffd+";
    public String stringNext = "s";
    public String stringDefault = "\ufffd\ufffd\u0695\ufffd\ufffd6\ufffd\ufffdj\ufffd\u0003y\ufffdh\ufffdwD\ufffd\ufffd+";

    public StackTraceXmlHandler(StackTraceLineTable stackTraceNameTable) {
        this.stackTraceNameTable2 = stackTraceNameTable;
        stackTraceNameTable.labelNode = new LabelNode();
        stackTraceNameTable.labelNodeValue = new LabelNode();
        stackTraceNameTable.items = new Vector();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String text, String secondaryText, String alternateText, Attributes attributes) {
        if (this.stringItem.equals(alternateText)) {
            String value = attributes.getValue(this.stringEntry);
            String secondaryValue = attributes.getValue(this.stringNode);
            this.stackTraceNameTable2.labelNode.processString(secondaryValue, value);
            this.string = value + ".";
            this.stringValue = "" + secondaryValue + ".";
            this.stackTraceNameTable2.addNameMapping("" + this.stringValue + this.stringTarget, "" + this.string + this.stringTarget);
            this.stackTraceNameTable2.addNameMapping("" + this.stringValue + this.stringCurrent, "" + this.string + this.stringCurrent);
            return;
        }
        if (!this.stringTable.equals(alternateText)) {
            if (this.stringList.equals(alternateText)) {
                this.stackTraceNameTable2.labelNodeValue.processString(attributes.getValue(this.stringNode), attributes.getValue(this.stringEntry));
                return;
            } else {
                if (this.stringMap.equals(alternateText)) {
                    this.stackTraceNameTable2.items.add(Integer.valueOf(attributes.getValue(this.stringSource)));
                    return;
                }
                return;
            }
        }
        String alternateValue = attributes.getValue(this.stringEntry);
        String auxiliaryValue = attributes.getValue(this.stringNode);
        String substring = alternateValue.substring(0, alternateValue.indexOf(40));
        if (attributes.getValue(this.stringNext) == null || attributes.getValue(this.stringDefault) == null) {
            this.stackTraceNameTable2.addNameMapping("" + this.stringValue + auxiliaryValue, "" + this.string + substring);
            return;
        }
        this.stackTraceNameTable2.processString("" + this.stringValue + auxiliaryValue, "" + this.string + substring, Integer.valueOf(attributes.getValue(this.stringNext)).intValue(), Integer.valueOf(attributes.getValue(this.stringDefault)).intValue());
    }
}
