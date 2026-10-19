package com.allatori.classfile.html;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.attribute.RawLocalVariableEntry;
import com.allatori.classfile.attribute.AttributeTagTable;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.ConstantValueAttribute;
import com.allatori.classfile.attribute.ExceptionTableEntry;
import com.allatori.classfile.attribute.InnerClassesAttribute;
import com.allatori.classfile.attribute.CodeAttribute;
import com.allatori.classfile.attribute.LineNumberTableAttribute;
import com.allatori.classfile.attribute.LocalVariableTableAttribute;
import com.allatori.classfile.attribute.ExceptionsAttribute;
import com.allatori.classfile.constpool.InnerClassEntry;
import com.allatori.classfile.constpool.LineNumberTableEntry;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.util.BytecodeFormatUtil;
import java.io.FileNotFoundException;
import com.allatori.classfile.attribute.SourceFileAttribute;



public final class ClassAttributesHtmlWriter implements BytecodeConstants {
    public ParsedConstantPool parsedConstantPool;
    public PrintWriter printWriter;
    public int valueInt = 0;
    public AttributeTagTable attributeTagTable;
    public String string;

    public ClassAttributesHtmlWriter(String text, String secondaryString, ParsedConstantPool secondaryParsedConstantPool, AttributeTagTable secondaryAttributeTagTable) throws java.io.FileNotFoundException {
        this.string = secondaryString;
        this.parsedConstantPool = secondaryParsedConstantPool;
        this.attributeTagTable = secondaryAttributeTagTable;
        this.printWriter = new PrintWriter(new FileOutputStream("" + text + secondaryString + "_attributes.html"));
        this.printWriter.println("<HTML><BODY BGCOLOR=\"#C0C0C0\"><TABLE BORDER=0>");
    }

    public final void execute() {
        this.printWriter.println("</TABLE></BODY></HTML>");
        this.printWriter.close();
    }

    public final void processClassFileAttribute(ClassFileAttribute classFileAttribute, String text) {
        processClassFileAttribute(classFileAttribute, text, 0);
    }

    public final String computeString(int index, int secondaryIndex) {
        return "<A HREF=\"" + this.string + "_code.html#code" + secondaryIndex + "@" + index + "\" TARGET=Code>" + index + "</A>";
    }

    public final void processClassFileAttribute(ClassFileAttribute classFileAttribute, String text, int index) {
        ClassAttributesHtmlWriter classAttributesHtmlWriter;
        ClassAttributesHtmlWriter outputClassAttributesHtmlWriter;
        byte secondaryIndex = classFileAttribute.getKindTag();
        if (secondaryIndex == -1) {
            return;
        }
        this.valueInt++;
        if (this.valueInt % 2 == 0) {
            classAttributesHtmlWriter = this;
            classAttributesHtmlWriter.printWriter.print("<TR BGCOLOR=\"#C0C0C0\"><TD>");
        } else {
            classAttributesHtmlWriter = this;
            classAttributesHtmlWriter.printWriter.print("<TR BGCOLOR=\"#A0A0A0\"><TD>");
        }
        classAttributesHtmlWriter.printWriter.println("<H4><A NAME=\"" + text + "\">" + this.valueInt + " " + stringsMap[secondaryIndex] + "</A></H4>");
        switch (secondaryIndex) {
            case 0:
                
                int alternateIndex = ((SourceFileAttribute) classFileAttribute).getValue();
                outputClassAttributesHtmlWriter = this;
                this.printWriter.print("<UL><LI><A HREF=\"" + this.string + "_cp.html#cp" + alternateIndex + "\" TARGET=\"ConstantPool\">Source file index(" + alternateIndex + ")</A></UL>\n");
                break;
            case 1:
                int auxiliaryIndex = ((ConstantValueAttribute) classFileAttribute).getConstantValueIndex();
                outputClassAttributesHtmlWriter = this;
                this.printWriter.print("<UL><LI><A HREF=\"" + this.string + "_cp.html#cp" + auxiliaryIndex + "\" TARGET=\"ConstantPool\">Constant value index(" + auxiliaryIndex + ")</A></UL>\n");
                break;
            case 2:
                CodeAttribute secondaryLineNumberTableAttribute = (CodeAttribute) classFileAttribute;
                this.printWriter.print("<UL><LI>Maximum stack size = " + secondaryLineNumberTableAttribute.getValueNode() + "</LI>\n<LI>Number of local variables = " + secondaryLineNumberTableAttribute.getValueValue() + "</LI>\n<LI><A HREF=\"" + this.string + "_code.html#method" + index + "\" TARGET=Code>Byte code</A></LI></UL>\n");
                ExceptionTableEntry[] exceptionTableEntryArray = secondaryLineNumberTableAttribute.getExceptionTableEntries();
                int length = exceptionTableEntryArray.length;
                if (length <= 0) {
                    outputClassAttributesHtmlWriter = this;
                } else {
                    int outputIndex = 0;
                    this.printWriter.print("<P><B>Exceptions handled</B><UL>");
                    int additionalIndex = 0;
                    while (outputIndex < length) {
                        int workingIndex = exceptionTableEntryArray[additionalIndex].getValueValue();
                        this.printWriter.print("<LI>");
                        if (workingIndex != 0) {
                            this.printWriter.print(this.attributeTagTable.convertValueToString(workingIndex));
                        } else {
                            this.printWriter.print("Any Exception");
                        }
                        PrintWriter printWriter = this.printWriter;
                        StringBuilder sbAppend = new StringBuilder("<BR>(Ranging from lines ").append(computeString(exceptionTableEntryArray[additionalIndex].getValueEntry(), index)).append(" to ").append(computeString(exceptionTableEntryArray[additionalIndex].getValue(), index)).append(", handled at line ").append(computeString(exceptionTableEntryArray[additionalIndex].getValueNode(), index));
                        additionalIndex++;
                        printWriter.print(sbAppend.append(")</LI>").toString());
                        outputIndex = additionalIndex;
                    }
                    outputClassAttributesHtmlWriter = this;
                    outputClassAttributesHtmlWriter.printWriter.print("</UL>");
                }
                break;
            case 3:
                int[] valueArray = ((ExceptionsAttribute) classFileAttribute).getInts();
                int temporaryIndex = 0;
                this.printWriter.print("<UL>");
                int candidateIndex = 0;
                while (temporaryIndex < valueArray.length) {
                    PrintWriter secondaryPrintWriter = this.printWriter;
                    StringBuilder secondarySbAppend = new StringBuilder("<LI><A HREF=\"").append(this.string).append("_cp.html#cp").append(valueArray[candidateIndex]).append("\" TARGET=\"ConstantPool\">Exception class index(").append(valueArray[candidateIndex]);
                    candidateIndex++;
                    secondaryPrintWriter.print(secondarySbAppend.append(")</A>\n").toString());
                    temporaryIndex = candidateIndex;
                }
                outputClassAttributesHtmlWriter = this;
                outputClassAttributesHtmlWriter.printWriter.print("</UL>\n");
                break;
            case 4:
                LineNumberTableEntry[] methodReferenceArray = ((LineNumberTableAttribute) classFileAttribute).getMethodReferences();
                int sourceIndex = 0;
                this.printWriter.print("<P>");
                int targetIndex = 0;
                while (sourceIndex < methodReferenceArray.length) {
                    int resultIndex = targetIndex;
                    this.printWriter.print("(" + methodReferenceArray[targetIndex].getValue() + ",&nbsp;" + methodReferenceArray[targetIndex].getValueValue() + ")");
                    if (resultIndex < methodReferenceArray.length - 1) {
                        this.printWriter.print(", ");
                    }
                    targetIndex++;
                    sourceIndex = targetIndex;
                }
                outputClassAttributesHtmlWriter = this;
                break;
            case 5:
                RawLocalVariableEntry[] annotationElementValueArray = ((LocalVariableTableAttribute) classFileAttribute).getAnnotationElementValues();
                int pendingIndex = 0;
                this.printWriter.print("<UL>");
                int processedIndex = 0;
                while (pendingIndex < annotationElementValueArray.length) {
                    String secondaryText = BytecodeFormatUtil.formatTypeName(((Utf8Constant) this.parsedConstantPool.computeReferenceBase(annotationElementValueArray[processedIndex].getValueNode(), ConstantPoolTags.UTF8)).getUtf8Value(), false);
                    int resolvedIndex = annotationElementValueArray[processedIndex].getValueValue();
                    int fallbackIndex = resolvedIndex + annotationElementValueArray[processedIndex].getValueEntry();
                    PrintWriter alternatePrintWriter = this.printWriter;
                    StringBuilder alternateSbAppend = new StringBuilder("<LI>").append(ClassFileHtmlExporter.convertStringToStringValue(secondaryText)).append("&nbsp;<B>").append(annotationElementValueArray[processedIndex].getStringValue()).append("</B> in slot %").append(annotationElementValueArray[processedIndex].getValue()).append("<BR>Valid from lines ").append("<A HREF=\"").append(this.string).append("_code.html#code").append(index).append("@").append(resolvedIndex).append("\" TARGET=Code>").append(resolvedIndex).append("</A> to ").append("<A HREF=\"").append(this.string).append("_code.html#code").append(index).append("@").append(fallbackIndex).append("\" TARGET=Code>").append(fallbackIndex);
                    processedIndex++;
                    alternatePrintWriter.println(alternateSbAppend.append("</A></LI>").toString());
                    pendingIndex = processedIndex;
                }
                outputClassAttributesHtmlWriter = this;
                outputClassAttributesHtmlWriter.printWriter.print("</UL>\n");
                break;
            case 6:
                InnerClassEntry[] innerClassEntryArray = ((InnerClassesAttribute) classFileAttribute).getInnerClasses();
                int backupIndex = 0;
                this.printWriter.print("<UL>");
                int spareIndex = 0;
                while (backupIndex < innerClassEntryArray.length) {
                    int finalIndex = innerClassEntryArray[spareIndex].getInnerNameIndex();
                    String alternateText = finalIndex > 0 ? ((Utf8Constant) this.parsedConstantPool.computeReferenceBase(finalIndex, ConstantPoolTags.UTF8)).getUtf8Value() : "&lt;anonymous&gt;";
                    String auxiliaryText = BytecodeFormatUtil.accessFlagsToString(innerClassEntryArray[spareIndex].getAccessFlags());
                    PrintWriter auxiliaryPrintWriter = this.printWriter;
                    StringBuilder auxiliarySbAppend = new StringBuilder("<LI><FONT COLOR=\"#FF0000\">").append(auxiliaryText).append("</FONT> ").append(this.attributeTagTable.convertValueToString(innerClassEntryArray[spareIndex].getInnerClassIndex())).append(" in&nbsp;class ").append(this.attributeTagTable.convertValueToString(innerClassEntryArray[spareIndex].getOuterClassIndex())).append(" named ").append(alternateText);
                    spareIndex++;
                    auxiliaryPrintWriter.print(auxiliarySbAppend.append("</LI>\n").toString());
                    backupIndex = spareIndex;
                }
                outputClassAttributesHtmlWriter = this;
                outputClassAttributesHtmlWriter.printWriter.print("</UL>\n");
                break;
            default:
                this.printWriter.print("<P>" + classFileAttribute.toString());
                outputClassAttributesHtmlWriter = this;
                break;
        }
        outputClassAttributesHtmlWriter.printWriter.println("</TD></TR>");
        this.printWriter.flush();
    }
}
