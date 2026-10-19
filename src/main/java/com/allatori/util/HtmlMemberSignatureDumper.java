package com.allatori.util;


import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.html.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.attribute.AttributeTagTable;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.ConstantValueAttribute;
import com.allatori.classfile.attribute.CodeAttribute;
import com.allatori.classfile.attribute.ExceptionsAttribute;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.html.ClassAttributesHtmlWriter;
import com.allatori.classfile.html.ClassFileHtmlExporter;
import com.allatori.classfile.model.ParsedMethod;
import java.io.FileNotFoundException;


public final class HtmlMemberSignatureDumper implements BytecodeConstants {
    public AttributeTagTable constantPool;
    public PrintWriter htmlWriter;
    public ClassAttributesHtmlWriter attributeLinkWriter;
    public String outputBaseName;

    public HtmlMemberSignatureDumper(String text, String secondaryOutputBaseName, ParsedMethod[] c003Arr, ConstantPoolNameAndType[] c099Arr, AttributeTagTable secondaryConstantPool, ClassAttributesHtmlWriter secondaryAttributeLinkWriter) throws java.io.FileNotFoundException {
        int index = 0;
        this.outputBaseName = secondaryOutputBaseName;
        this.attributeLinkWriter = secondaryAttributeLinkWriter;
        this.constantPool = secondaryConstantPool;
        this.htmlWriter = new PrintWriter(new FileOutputStream("" + text + secondaryOutputBaseName + "_methods.html"));
        this.htmlWriter.println("<HTML><BODY BGCOLOR=\"#C0C0C0\"><TABLE BORDER=0>");
        this.htmlWriter.println("<TR><TH ALIGN=LEFT>Access&nbsp;flags</TH><TH ALIGN=LEFT>Type</TH><TH ALIGN=LEFT>Field&nbsp;name</TH></TR>");
        int secondaryIndex = 0;
        while (index < c099Arr.length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            writeFieldRow(c099Arr[alternateIndex]);
            index = secondaryIndex;
        }
        this.htmlWriter.println("</TABLE>");
        this.htmlWriter.println("<TABLE BORDER=0><TR><TH ALIGN=LEFT>Access&nbsp;flags</TH><TH ALIGN=LEFT>Return&nbsp;type</TH><TH ALIGN=LEFT>Method&nbsp;name</TH><TH ALIGN=LEFT>Arguments</TH></TR>");
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < c003Arr.length) {
            ParsedMethod secondaryParsedMethod = c003Arr[auxiliaryIndex];
            int additionalIndex = auxiliaryIndex;
            auxiliaryIndex++;
            writeMethodRow(secondaryParsedMethod, additionalIndex);
            outputIndex = auxiliaryIndex;
        }
        this.htmlWriter.println("</TABLE></BODY></HTML>");
        this.htmlWriter.close();
    }

    public void writeFieldRow(ConstantPoolNameAndType constantPoolNameAndType) {
        HtmlMemberSignatureDumper htmlMemberSignatureDumper;
        String text = BytecodeFormatUtil.formatFullyQualifiedType(constantPoolNameAndType.getStringValue());
        String secondaryText = constantPoolNameAndType.getString();
        this.htmlWriter.print("<TR><TD><FONT COLOR=\"#FF0000\">" + BytecodeFormatUtil.replaceText(BytecodeFormatUtil.accessFlagsToString(constantPoolNameAndType.getAccessFlags()), " ", "&nbsp;") + "</FONT></TD>\n<TD>" + ClassFileHtmlExporter.convertStringToStringValue(text) + "</TD><TD><A NAME=\"field" + secondaryText + "\">" + secondaryText + "</A></TD>");
        ClassFileAttribute[] classFileAttributeArray = constantPoolNameAndType.getAttributes();
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAttributeArray.length) {
            ClassAttributesHtmlWriter classAttributesHtmlWriter = this.attributeLinkWriter;
            ClassFileAttribute classFileAttribute = classFileAttributeArray[secondaryIndex];
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            classAttributesHtmlWriter.processClassFileAttribute(classFileAttribute, "" + secondaryText + "@" + alternateIndex);
            index = secondaryIndex;
        }
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < classFileAttributeArray.length) {
            if (classFileAttributeArray[auxiliaryIndex].getKindTag() == 1) {
                String string = ((ConstantValueAttribute) classFileAttributeArray[auxiliaryIndex]).toString();
                htmlMemberSignatureDumper = this;
                this.htmlWriter.print("<TD>= <A HREF=\"" + this.outputBaseName + "_attributes.html#" + secondaryText + "@" + auxiliaryIndex + "\" TARGET=\"Attributes\">" + string + "</TD>\n");
                htmlMemberSignatureDumper.htmlWriter.println("</TR>");
            }
            auxiliaryIndex++;
            outputIndex = auxiliaryIndex;
        }
        htmlMemberSignatureDumper = this;
        htmlMemberSignatureDumper.htmlWriter.println("</TR>");
    }

    public final void writeMethodRow(ParsedMethod secondaryParsedMethod, int index) {
        String text = secondaryParsedMethod.getStringValue();
        String[] parameterTypes = BytecodeFormatUtil.getParameterTypes(text, false);
        String secondaryText = BytecodeFormatUtil.getReturnType(text, false);
        String alternateText = secondaryParsedMethod.getString();
        String auxiliaryText = BytecodeFormatUtil.accessFlagsToString(secondaryParsedMethod.getAccessFlags());
        ClassFileAttribute[] classFileAttributeArray = secondaryParsedMethod.getAttributes();
        String additionalText = BytecodeFormatUtil.replaceText(auxiliaryText, " ", "&nbsp;");
        String workingText = ClassFileHtmlExporter.convertStringToString(alternateText);
        this.htmlWriter.print("<TR VALIGN=TOP><TD><FONT COLOR=\"#FF0000\"><A NAME=method" + index + ">" + additionalText + "</A></FONT></TD>");
        int outputIndex = 0;
        this.htmlWriter.print("<TD>" + ClassFileHtmlExporter.convertStringToStringValue(secondaryText) + "</TD><TD>" + "<A HREF=" + this.outputBaseName + "_code.html#method" + index + " TARGET=Code>" + workingText + "</A></TD>\n<TD>(");
        int secondaryIndex = 0;
        while (outputIndex < parameterTypes.length) {
            int alternateIndex = secondaryIndex;
            this.htmlWriter.print(ClassFileHtmlExporter.convertStringToStringValue(parameterTypes[alternateIndex]));
            if (alternateIndex < parameterTypes.length - 1) {
                this.htmlWriter.print(", ");
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        this.htmlWriter.print(")</TD></TR>");
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < classFileAttributeArray.length) {
            this.attributeLinkWriter.processClassFileAttribute(classFileAttributeArray[additionalIndex], "method" + index + "@" + additionalIndex, index);
            byte workingIndex = classFileAttributeArray[additionalIndex].getKindTag();
            if (workingIndex == 3) {
                this.htmlWriter.print("<TR VALIGN=TOP><TD COLSPAN=2></TD><TH ALIGN=LEFT>throws</TH><TD>");
                int[] valueArray = ((ExceptionsAttribute) classFileAttributeArray[additionalIndex]).getInts();
                int temporaryIndex = 0;
                int candidateIndex = 0;
                while (temporaryIndex < valueArray.length) {
                    int sourceIndex = candidateIndex;
                    this.htmlWriter.print(this.constantPool.convertValueToString(valueArray[candidateIndex]));
                    if (sourceIndex < valueArray.length - 1) {
                        this.htmlWriter.print(", ");
                    }
                    candidateIndex++;
                    temporaryIndex = candidateIndex;
                }
                this.htmlWriter.println("</TD></TR>");
            } else if (workingIndex == 2) {
                ClassFileAttribute[] secondaryClassFileAttributeArray = ((CodeAttribute) classFileAttributeArray[additionalIndex]).getClassFileAttributes();
                int targetIndex = 0;
                int resultIndex = 0;
                while (targetIndex < secondaryClassFileAttributeArray.length) {
                    ClassAttributesHtmlWriter classAttributesHtmlWriter = this.attributeLinkWriter;
                    ClassFileAttribute classFileAttribute = secondaryClassFileAttributeArray[resultIndex];
                    StringBuilder sbAppend = new StringBuilder("method").append(index).append("@").append(additionalIndex).append("@").append(resultIndex);
                    resultIndex++;
                    classAttributesHtmlWriter.processClassFileAttribute(classFileAttribute, sbAppend.toString(), index);
                    targetIndex = resultIndex;
                }
            }
            additionalIndex++;
            auxiliaryIndex = additionalIndex;
        }
    }
}
