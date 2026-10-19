package com.allatori.classfile.html;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.attribute.AttributeNameTable;
import com.allatori.classfile.attribute.AttributeTagTable;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.parser.ClassFileReader;
import com.allatori.util.BytecodeFormatUtil;
import com.allatori.util.HtmlMemberSignatureDumper;
import java.io.FileNotFoundException;
import java.io.IOException;


public class ClassFileHtmlExporter implements BytecodeConstants {
    public static ParsedConstantPool parsedConstantPool;
    public static String string;
    public static String stringValue;
    public ParsedClassInfo parsedClassInfo;
    public String stringEntry;

    public static String convertValueToString(int index) {
        return "<A HREF=\"" + stringValue + "_cp.html#cp" + index + "\" TARGET=ConstantPool>" + BytecodeFormatUtil.stripPackagePrefix(BytecodeFormatUtil.escapeHtml(parsedConstantPool.computeStringValue(index, ConstantPoolTags.CLASS)), string + ".", true) + "</A>";
    }

    public static String convertStringToString(String text) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int index = 0; index < text.length(); index++) {
            try {
                char charAt = text.charAt(index);
                switch (charAt) {
                    case '\n':
                        
                        stringBuffer.append("\\n");
                        break;
                    case '\r':
                        stringBuffer.append("\\r");
                        break;
                    case '<':
                        stringBuffer.append("&lt;");
                        break;
                    case '>':
                        stringBuffer.append("&gt;");
                        break;
                    default:
                        stringBuffer.append(charAt);
                        break;
                }
            } catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
            }
        }
        return stringBuffer.toString();
    }

    public static final String convertStringToStringValue(String text) {
        String secondaryText = BytecodeFormatUtil.stripPackagePrefix(BytecodeFormatUtil.escapeHtml(text), string + ".", true);
        int indexOf = text.indexOf(91);
        String substring = text;
        if (indexOf > -1) {
            substring = text.substring(0, indexOf);
        }
        if (!substring.equals("int") && !substring.equals("short") && !substring.equals("boolean") && !substring.equals("void") && !substring.equals("char") && !substring.equals("byte") && !substring.equals("long") && !substring.equals("double") && !substring.equals("float")) {
            return "<A HREF=\"" + substring + ".html\" TARGET=_top>" + secondaryText + "</A>";
        }
        return "<FONT COLOR=\"#00FF00\">" + text + "</FONT>";
    }

    public ClassFileHtmlExporter(ParsedClassInfo secondaryParsedClassInfo, String text) throws java.io.FileNotFoundException, java.io.IOException {
        ParsedMethod[] parsedMethodArray = secondaryParsedClassInfo.getMethods();
        this.parsedClassInfo = secondaryParsedClassInfo;
        this.stringEntry = text;
        stringValue = secondaryParsedClassInfo.getInternalClassName();
        parsedConstantPool = secondaryParsedClassInfo.getConstantPool();
        int lastIndexOf = stringValue.lastIndexOf(46);
        if (lastIndexOf > -1) {
            string = stringValue.substring(0, lastIndexOf);
        } else {
            string = "";
        }
        AttributeTagTable secondaryAttributeTagTable = new AttributeTagTable(text, stringValue, string, parsedMethodArray, parsedConstantPool);
        ClassAttributesHtmlWriter classAttributesHtmlWriter = new ClassAttributesHtmlWriter(text, stringValue, parsedConstantPool, secondaryAttributeTagTable);
        new HtmlMemberSignatureDumper(text, stringValue, parsedMethodArray, secondaryParsedClassInfo.getFields(), secondaryAttributeTagTable, classAttributesHtmlWriter);
        processClassAttributesHtmlWriter(classAttributesHtmlWriter);
        new AttributeNameTable(text, stringValue, parsedMethodArray, parsedConstantPool, secondaryAttributeTagTable);
        classAttributesHtmlWriter.execute();
    }

    public static void main(String[] args) throws java.io.IOException {
        String[] secondaryTextArray = new String[args.length];
        int index = 0;
        String text = null;
        char character = System.getProperty("file.separator").toCharArray()[0];
        String string = "." + character;
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < args.length) {
            try {
                if (args[secondaryIndex].charAt(0) != '-') {
                    int alternateIndex = index;
                    index++;
                    secondaryTextArray[alternateIndex] = args[secondaryIndex];
                } else if (args[secondaryIndex].equals("-d")) {
                    secondaryIndex++;
                    string = args[secondaryIndex];
                    if (!string.endsWith("" + character)) {
                        string = "" + string + character;
                    }
                    new File(string).mkdirs();
                } else if (args[secondaryIndex].equals("-zip")) {
                    secondaryIndex++;
                    text = args[secondaryIndex];
                } else {
                    System.out.println("Unknown option " + args[secondaryIndex]);
                }
                secondaryIndex++;
                outputIndex = secondaryIndex;
            } catch (Exception exception) {
                System.out.println(exception);
                exception.printStackTrace(System.out);
                return;
            }
        }
        if (index == 0) {
            System.err.println("Class2HTML: No input files specified.");
            return;
        }
        int auxiliaryIndex = 0;
        while (auxiliaryIndex < index) {
            System.out.print("Processing " + secondaryTextArray[auxiliaryIndex] + "...");
            new ClassFileHtmlExporter((text == null ? new ClassFileReader(secondaryTextArray[auxiliaryIndex]) : new ClassFileReader(text, secondaryTextArray[auxiliaryIndex])).parseToClassModel(), string);
            auxiliaryIndex++;
            System.out.println("Done.");
        }
    }

    public void processClassAttributesHtmlWriter(ClassAttributesHtmlWriter classAttributesHtmlWriter) throws java.io.FileNotFoundException {
        PrintWriter printWriter = new PrintWriter(new FileOutputStream("" + this.stringEntry + stringValue + ".html"));
        ClassFileAttribute[] classFileAttributeArray = this.parsedClassInfo.getAttributes();
        int index = 0;
        printWriter.println("<HTML>\n<HEAD><TITLE>Documentation for " + stringValue + "</TITLE></HEAD>\n<FRAMESET BORDER=1 cols=\"30%,*\">\n<FRAMESET BORDER=1 rows=\"80%,*\">\n<FRAME NAME=\"ConstantPool\" SRC=\"" + stringValue + "_cp.html\"\n MARGINWIDTH=\"0\" MARGINHEIGHT=\"0\" FRAMEBORDER=\"1\" SCROLLING=\"AUTO\">\n<FRAME NAME=\"Attributes\" SRC=\"" + stringValue + "_attributes.html\"\n MARGINWIDTH=\"0\" MARGINHEIGHT=\"0\" FRAMEBORDER=\"1\" SCROLLING=\"AUTO\">\n</FRAMESET>\n<FRAMESET BORDER=1 rows=\"80%,*\">\n<FRAME NAME=\"Code\" SRC=\"" + stringValue + "_code.html\"\n MARGINWIDTH=0 MARGINHEIGHT=0 FRAMEBORDER=1 SCROLLING=\"AUTO\">\n<FRAME NAME=\"Methods\" SRC=\"" + stringValue + "_methods.html\"\n MARGINWIDTH=0 MARGINHEIGHT=0 FRAMEBORDER=1 SCROLLING=\"AUTO\">\n</FRAMESET></FRAMESET></HTML>");
        printWriter.close();
        int secondaryIndex = 0;
        while (index < classFileAttributeArray.length) {
            ClassFileAttribute classFileAttribute = classFileAttributeArray[secondaryIndex];
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            classAttributesHtmlWriter.processClassFileAttribute(classFileAttribute, "class" + alternateIndex);
            index = secondaryIndex;
        }
    }
}
