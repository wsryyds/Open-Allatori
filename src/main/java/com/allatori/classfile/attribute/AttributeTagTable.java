package com.allatori.classfile.attribute;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.html.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.FieldrefConstant;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.InterfaceMethodrefConstant;
import com.allatori.classfile.constpool.MethodrefConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.html.ClassFileHtmlExporter;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.util.BytecodeFormatUtil;
import java.io.FileNotFoundException;


public final class AttributeTagTable implements BytecodeConstants {
    public String string;
    public ParsedMethod[] parsedMethods;
    public ConstantPoolEntry[] referenceBases;
    public ParsedConstantPool parsedConstantPool;
    public String stringValue;
    public PrintWriter printWriter;
    public String[] stringsStringArray;

    public String convertValueToString(int index) {
        return this.stringsStringArray[index];
    }

    public AttributeTagTable(String text, String secondaryStringValue, String secondaryString, ParsedMethod[] c003Arr, ParsedConstantPool secondaryParsedConstantPool) throws java.io.FileNotFoundException {
        AttributeTagTable outputAttributeTagTable;
        this.stringValue = secondaryStringValue;
        this.string = secondaryString;
        this.parsedConstantPool = secondaryParsedConstantPool;
        this.parsedMethods = c003Arr;
        this.referenceBases = secondaryParsedConstantPool.getReferenceBases();
        this.printWriter = new PrintWriter(new FileOutputStream("" + text + secondaryStringValue + "_cp.html"));
        this.stringsStringArray = new String[this.referenceBases.length];
        int index = 1;
        this.stringsStringArray[0] = "&lt;unknown&gt;";
        this.printWriter.println("<HTML><BODY BGCOLOR=\"#C0C0C0\"><TABLE BORDER=0>");
        int secondaryIndex = 1;
        while (index < this.referenceBases.length) {
            if (secondaryIndex % 2 == 0) {
                outputAttributeTagTable = this;
                outputAttributeTagTable.printWriter.print("<TR BGCOLOR=\"#C0C0C0\"><TD>");
            } else {
                outputAttributeTagTable = this;
                outputAttributeTagTable.printWriter.print("<TR BGCOLOR=\"#A0A0A0\"><TD>");
            }
            if (outputAttributeTagTable.referenceBases[secondaryIndex] != null) {
                processValue(secondaryIndex);
            }
            secondaryIndex++;
            this.printWriter.print("</TD></TR>\n");
            index = secondaryIndex;
        }
        this.printWriter.println("</TABLE></BODY></HTML>");
        this.printWriter.close();
    }

    public void processValue(int index) {
        StringBuilder sb;
        String string;
        int secondaryIndex;
        int alternateIndex;
        StringBuilder secondaryStringBuilder;
        String secondaryString;
        byte auxiliaryIndex = this.referenceBases[index].getValue();
        this.printWriter.println("<H4> <A NAME=cp" + index + ">" + index + "</A> " + stringsValue[auxiliaryIndex] + "</H4>");
        switch (auxiliaryIndex) {
            case 7:
                
                int additionalIndex = ((ClassConstant) this.parsedConstantPool.computeReferenceBase(index, ConstantPoolTags.CLASS)).getValueClassConstantPoolEntry();
                String text = this.parsedConstantPool.computeString(index, auxiliaryIndex);
                String secondaryText = BytecodeFormatUtil.stripPackagePrefix(BytecodeFormatUtil.escapeHtml(text), "" + this.string + ".", true);
                String alternateString = "<A HREF=\"" + text + ".html\" TARGET=_top>" + secondaryText + "</A>";
                this.stringsStringArray[index] = "<A HREF=\"" + this.stringValue + "_cp.html#cp" + index + "\" TARGET=ConstantPool>" + secondaryText + "</A>";
                this.printWriter.println("<P><TT>" + alternateString + "</TT><UL>" + "<LI><A HREF=\"#cp" + additionalIndex + "\">Name index(" + additionalIndex + ")</A></UL>\n");
                break;
            case 8:
                int workingIndex = ((StringConstant) this.parsedConstantPool.computeReferenceBase(index, ConstantPoolTags.STRING)).getValueConstantPoolStringEntry2();
                this.printWriter.println("<P><TT>" + ClassFileHtmlExporter.convertStringToString(this.parsedConstantPool.computeString(index, auxiliaryIndex)) + "</TT><UL>" + "<LI><A HREF=\"#cp" + workingIndex + "\">Name index(" + workingIndex + ")</A></UL>\n");
                break;
            case 9:
                FieldrefConstant fieldRefConstantPoolEntry = (FieldrefConstant) this.parsedConstantPool.computeReferenceBase(index, ConstantPoolTags.FIELD_REF);
                int temporaryIndex = fieldRefConstantPoolEntry.getClassIndex();
                int candidateIndex = fieldRefConstantPoolEntry.getNameAndTypeIndex();
                String computedText = this.parsedConstantPool.computeString(temporaryIndex, ConstantPoolTags.CLASS);
                String alternateText = BytecodeFormatUtil.stripPackagePrefix(BytecodeFormatUtil.escapeHtml(computedText), "" + this.string + ".", true);
                String auxiliaryText = this.parsedConstantPool.computeString(candidateIndex, ConstantPoolTags.NAME_AND_TYPE);
                if (computedText.equals(this.stringValue)) {
                    sb = new StringBuilder();
                    string = sb.insert(0, "<A HREF=\"").append(computedText).append("_methods.html#field").append(auxiliaryText).append("\" TARGET=Methods>").append(auxiliaryText).append("</A>").toString();
                } else {
                    sb = new StringBuilder();
                    string = sb.insert(0, "<A HREF=\"").append(computedText).append(".html\" TARGET=_top>").append(alternateText).append("</A>.").append(auxiliaryText).append("\n").toString();
                }
                this.stringsStringArray[index] = "<A HREF=\"" + this.stringValue + "_cp.html#cp" + temporaryIndex + "\" TARGET=Constants>" + alternateText + "</A>.<A HREF=\"" + this.stringValue + "_cp.html#cp" + index + "\" TARGET=ConstantPool>" + auxiliaryText + "</A>";
                this.printWriter.println("<P><TT>" + string + "</TT><BR>\n" + "<UL>" + "<LI><A HREF=\"#cp" + temporaryIndex + "\">Class(" + temporaryIndex + ")</A><BR>\n" + "<LI><A HREF=\"#cp" + candidateIndex + "\">NameAndType(" + candidateIndex + ")</A></UL>");
                break;
            case 10:
            case 11:
                if (auxiliaryIndex == 10) {
                    MethodrefConstant nameAndTypeConstant = (MethodrefConstant) this.parsedConstantPool.computeReferenceBase(index, ConstantPoolTags.METHOD_REF);
                    secondaryIndex = nameAndTypeConstant.getClassIndex();
                    alternateIndex = nameAndTypeConstant.getNameAndTypeIndex();
                } else {
                    InterfaceMethodrefConstant methodrefConstant = (InterfaceMethodrefConstant) this.parsedConstantPool.computeReferenceBase(index, ConstantPoolTags.INTERFACE_METHOD_REF);
                    secondaryIndex = methodrefConstant.getClassIndex();
                    alternateIndex = methodrefConstant.getNameAndTypeIndex();
                }
                String additionalText = this.parsedConstantPool.computeString(alternateIndex, ConstantPoolTags.NAME_AND_TYPE);
                String workingText = ClassFileHtmlExporter.convertStringToString(additionalText);
                String temporaryText = this.parsedConstantPool.computeString(secondaryIndex, ConstantPoolTags.CLASS);
                BytecodeFormatUtil.escapeHtml(temporaryText);
                String candidateText = BytecodeFormatUtil.stripPackagePrefix(BytecodeFormatUtil.escapeHtml(temporaryText), this.string + ".", true);
                String sourceText = this.parsedConstantPool.computeString(((NameAndTypeConstant) this.parsedConstantPool.computeReferenceBase(alternateIndex, ConstantPoolTags.NAME_AND_TYPE)).getValueFieldReference(), ConstantPoolTags.UTF8);
                String[] parameterTypes = BytecodeFormatUtil.getParameterTypes(sourceText, false);
                String targetText = ClassFileHtmlExporter.convertStringToStringValue(BytecodeFormatUtil.getReturnType(sourceText, false));
                StringBuffer stringBuffer = new StringBuffer("(");
                int outputIndex = 0;
                int sourceIndex = 0;
                while (outputIndex < parameterTypes.length) {
                    int targetIndex = sourceIndex;
                    stringBuffer.append(ClassFileHtmlExporter.convertStringToStringValue(parameterTypes[targetIndex]));
                    if (targetIndex < parameterTypes.length - 1) {
                        stringBuffer.append(",&nbsp;");
                    }
                    sourceIndex++;
                    outputIndex = sourceIndex;
                }
                stringBuffer.append(")");
                String auxiliaryString = stringBuffer.toString();
                if (temporaryText.equals(this.stringValue)) {
                    secondaryStringBuilder = new StringBuilder();
                    secondaryString = secondaryStringBuilder.insert(0, "<A HREF=\"").append(this.stringValue).append("_code.html#method").append(convertStringToValue("" + additionalText + sourceText)).append("\" TARGET=Code>").append(workingText).append("</A>").toString();
                } else {
                    secondaryStringBuilder = new StringBuilder();
                    secondaryString = secondaryStringBuilder.insert(0, "<A HREF=\"").append(temporaryText).append(".html").append("\" TARGET=_top>").append(candidateText).append("</A>.").append(workingText).toString();
                }
                this.stringsStringArray[index] = "" + targetText + "&nbsp;<A HREF=\"" + this.stringValue + "_cp.html#cp" + secondaryIndex + "\" TARGET=Constants>" + candidateText + "</A>.<A HREF=\"" + this.stringValue + "_cp.html#cp" + index + "\" TARGET=ConstantPool>" + workingText + "</A>&nbsp;" + auxiliaryString;
                this.printWriter.println("<P><TT>" + targetText + "&nbsp;" + secondaryString + auxiliaryString + "&nbsp;</TT>\n<UL>" + "<LI><A HREF=\"#cp" + secondaryIndex + "\">Class index(" + secondaryIndex + ")</A>\n" + "<LI><A HREF=\"#cp" + alternateIndex + "\">NameAndType index(" + alternateIndex + ")</A></UL>");
                break;
            case 12:
                NameAndTypeConstant fieldReference = (NameAndTypeConstant) this.parsedConstantPool.computeReferenceBase(index, ConstantPoolTags.NAME_AND_TYPE);
                int resultIndex = fieldReference.getValueValue();
                int pendingIndex = fieldReference.getValueFieldReference();
                this.printWriter.println("<P><TT>" + ClassFileHtmlExporter.convertStringToString(this.parsedConstantPool.computeString(index, auxiliaryIndex)) + "</TT><UL>" + "<LI><A HREF=\"#cp" + resultIndex + "\">Name index(" + resultIndex + ")</A>\n" + "<LI><A HREF=\"#cp" + pendingIndex + "\">Signature index(" + pendingIndex + ")</A></UL>\n");
                break;
            default:
                this.printWriter.println("<P><TT>" + ClassFileHtmlExporter.convertStringToString(this.parsedConstantPool.computeString(index, auxiliaryIndex)) + "</TT>\n");
                break;
        }
    }

    public final int convertStringToValue(String text) {
        int index = 0;
        int resultIndex = index;
        while (index < this.parsedMethods.length) {
            if (("" + this.parsedMethods[resultIndex].getString() + this.parsedMethods[resultIndex].getStringValue()).equals(text)) {
                return resultIndex;
            }
            resultIndex++;
            index = resultIndex;
        }
        return -1;
    }
}
