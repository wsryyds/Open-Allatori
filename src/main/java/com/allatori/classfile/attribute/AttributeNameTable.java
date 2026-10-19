package com.allatori.classfile.attribute;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.html.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.BitSet;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.FieldrefConstant;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.InterfaceMethodrefConstant;
import com.allatori.classfile.constpool.MethodrefConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.html.ClassFileHtmlExporter;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.util.BytecodeFormatUtil;
import java.io.FileNotFoundException;
import java.io.IOException;


public final class AttributeNameTable implements BytecodeConstants {
    public AttributeTagTable attributeTagTable;
    public static boolean enabled = false;
    public BitSet bitSet;
    public PrintWriter printWriter;
    public String string;
    public ParsedMethod[] parsedMethods;
    public ParsedConstantPool parsedConstantPool;

    public void processParsedMethod(ParsedMethod secondaryParsedMethod, int index) throws java.io.IOException {
        String text = secondaryParsedMethod.getStringValue();
        String[] parameterTypes = BytecodeFormatUtil.getParameterTypes(text, false);
        String secondaryText = BytecodeFormatUtil.getReturnType(text, false);
        String alternateText = ClassFileHtmlExporter.convertStringToString(secondaryParsedMethod.getString());
        String auxiliaryText = BytecodeFormatUtil.replaceText(BytecodeFormatUtil.accessFlagsToString(secondaryParsedMethod.getAccessFlags()), " ", "&nbsp;");
        ClassFileAttribute[] classFileAttributeArray = secondaryParsedMethod.getAttributes();
        int outputIndex = 0;
        this.printWriter.print("<P><B><FONT COLOR=\"#FF0000\">" + auxiliaryText + "</FONT>&nbsp;" + "<A NAME=method" + index + ">" + ClassFileHtmlExporter.convertStringToStringValue(secondaryText) + "</A>&nbsp<A HREF=\"" + this.string + "_methods.html#method" + index + "\" TARGET=Methods>" + alternateText + "</A>(");
        int secondaryIndex = 0;
        while (outputIndex < parameterTypes.length) {
            int alternateIndex = secondaryIndex;
            this.printWriter.print(ClassFileHtmlExporter.convertStringToStringValue(parameterTypes[alternateIndex]));
            if (alternateIndex < parameterTypes.length - 1) {
                this.printWriter.print(",&nbsp;");
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        this.printWriter.println(")</B></P>");
        CodeAttribute secondaryLineNumberTableAttribute = null;
        byte[] bArrM = null;
        if (classFileAttributeArray.length > 0) {
            int auxiliaryIndex = 0;
            this.printWriter.print("<H4>Attributes</H4><UL>\n");
            int additionalIndex = 0;
            while (auxiliaryIndex < classFileAttributeArray.length) {
                byte workingIndex = classFileAttributeArray[additionalIndex].getKindTag();
                if (workingIndex != -1) {
                    this.printWriter.print("<LI><A HREF=\"" + this.string + "_attributes.html#method" + index + "@" + additionalIndex + "\" TARGET=Attributes>" + stringsMap[workingIndex] + "</A></LI>\n");
                } else {
                    this.printWriter.print("<LI>" + classFileAttributeArray[additionalIndex] + "</LI>");
                }
                if (workingIndex == 2) {
                    CodeAttribute alternateLineNumberTableAttribute = (CodeAttribute) classFileAttributeArray[additionalIndex];
                    secondaryLineNumberTableAttribute = alternateLineNumberTableAttribute;
                    ClassFileAttribute[] secondaryClassFileAttributeArray = alternateLineNumberTableAttribute.getClassFileAttributes();
                    bArrM = alternateLineNumberTableAttribute.getBytes();
                    int temporaryIndex = 0;
                    this.printWriter.print("<UL>");
                    int candidateIndex = 0;
                    while (temporaryIndex < secondaryClassFileAttributeArray.length) {
                        byte sourceIndex = secondaryClassFileAttributeArray[candidateIndex].getKindTag();
                        PrintWriter printWriter = this.printWriter;
                        StringBuilder sbAppend = new StringBuilder("<LI><A HREF=\"").append(this.string).append("_attributes.html#").append("method").append(index).append("@").append(additionalIndex).append("@").append(candidateIndex).append("\" TARGET=Attributes>").append(stringsMap[sourceIndex]);
                        candidateIndex++;
                        printWriter.print(sbAppend.append("</A></LI>\n").toString());
                        temporaryIndex = candidateIndex;
                    }
                    this.printWriter.print("</UL>");
                }
                additionalIndex++;
                auxiliaryIndex = additionalIndex;
            }
            this.printWriter.println("</UL>");
        }
        if (bArrM != null) {
            ClassFileDataReader classFileDataReader = new ClassFileDataReader(bArrM);
            classFileDataReader.mark(classFileDataReader.available());
            setBitSet(classFileDataReader, secondaryParsedMethod, secondaryLineNumberTableAttribute);
            classFileDataReader.reset();
            this.printWriter.println("<TABLE BORDER=0><TR><TH ALIGN=LEFT>Byte<BR>offset</TH><TH ALIGN=LEFT>Instruction</TH><TH ALIGN=LEFT>Argument</TH>");
            int targetIndex = 0;
            for (ClassFileDataReader loopClassFileDataReader = classFileDataReader; loopClassFileDataReader.available() > 0; loopClassFileDataReader = classFileDataReader) {
                int resultIndex = classFileDataReader.getPosition();
                targetIndex++;
                this.printWriter.println("<TR VALIGN=TOP><TD>" + (classFileDataReader.getPosition() == bArrM.length ? "<A NAME=code" + index + "@" + bArrM.length + ">" + resultIndex + "</A>" : "" + resultIndex) + "</TD><TD>" + (this.bitSet.get(resultIndex) ? "<A NAME=code" + index + "@" + resultIndex + "></A>" : "") + setEnabled(classFileDataReader, index) + "</TR>");
            }
            this.printWriter.println("<TR><TD> </A></TD></TR>");
            this.printWriter.println("</TABLE>");
        }
    }

    public final String setEnabled(ClassFileDataReader classFileDataReader, int index) throws java.io.IOException {
        StringBuffer stringBuffer;
        StringBuffer secondaryStringBuffer;
        int unsignedByte;
        short shortValue;
        int secondaryIndex;
        int alternateIndex;
        int secondaryUnsignedByte;
        short readIndex = (short) classFileDataReader.readUnsignedByte();
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        StringBuffer alternateStringBuffer = new StringBuffer(256);
        alternateStringBuffer.append("<TT>").append(stringsList[readIndex]).append("</TT></TD><TD>");
        if (readIndex == 170 || readIndex == 171) {
            int additionalIndex = classFileDataReader.getPosition() % 4;
            auxiliaryIndex = additionalIndex == 0 ? 0 : 4 - additionalIndex;
            int workingIndex = 0;
            int temporaryIndex = 0;
            while (workingIndex < auxiliaryIndex) {
                temporaryIndex++;
                classFileDataReader.readByte();
                workingIndex = temporaryIndex;
            }
            outputIndex = classFileDataReader.readInt();
        }
        switch (readIndex) {
            case 18:
                
                int readUnsignedByte = classFileDataReader.readUnsignedByte();
                stringBuffer = alternateStringBuffer;
                stringBuffer.append("<A HREF=\"").append(this.string).append("_cp.html#cp").append(readUnsignedByte).append("\" TARGET=\"ConstantPool\">").append(ClassFileHtmlExporter.convertStringToString(this.parsedConstantPool.computeString(readUnsignedByte, this.parsedConstantPool.convertValueToReferenceBase(readUnsignedByte).getValue()))).append("</a>");
                break;
            case 19:
            case 20:
                short readShortValue = classFileDataReader.readShort();
                stringBuffer = alternateStringBuffer;
                stringBuffer.append("<A HREF=\"").append(this.string).append("_cp.html#cp").append((int) readShortValue).append("\" TARGET=\"ConstantPool\">").append(ClassFileHtmlExporter.convertStringToString(this.parsedConstantPool.computeString(readShortValue, this.parsedConstantPool.convertValueToReferenceBase(readShortValue).getValue()))).append("</a>");
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 169:
                if (enabled) {
                    secondaryUnsignedByte = classFileDataReader.readShort();
                    enabled = false;
                } else {
                    secondaryUnsignedByte = classFileDataReader.readUnsignedByte();
                }
                alternateStringBuffer.append("%").append(secondaryUnsignedByte);
                stringBuffer = alternateStringBuffer;
                break;
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 133:
            case 134:
            case 135:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 144:
            case 145:
            case 146:
            case 147:
            case 148:
            case 149:
            case 150:
            case 151:
            case 152:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 186:
            case 190:
            case 191:
            case 194:
            case 195:
            default:
                if (shorts[readIndex] > 0) {
                    int candidateIndex = 0;
                    int sourceIndex = 0;
                    while (candidateIndex < shortsValue[readIndex].length) {
                        switch (shortsValue[readIndex][sourceIndex]) {
                            case 8:
                                secondaryStringBuffer = alternateStringBuffer;
                                
                                secondaryStringBuffer.append(classFileDataReader.readUnsignedByte());
                                break;
                            case 9:
                                secondaryStringBuffer = alternateStringBuffer;
                                secondaryStringBuffer.append((int) classFileDataReader.readShort());
                                break;
                            case 10:
                                secondaryStringBuffer = alternateStringBuffer;
                                secondaryStringBuffer.append(classFileDataReader.readInt());
                                break;
                            default:
                                secondaryStringBuffer = alternateStringBuffer;
                                System.err.println("Unreachable default case reached!");
                                System.exit(-1);
                        }
                        sourceIndex++;
                        secondaryStringBuffer.append("&nbsp;");
                        candidateIndex = sourceIndex;
                    }
                }
                stringBuffer = alternateStringBuffer;
                break;
            case 132:
                if (enabled) {
                    unsignedByte = classFileDataReader.readShort();
                    shortValue = classFileDataReader.readShort();
                    enabled = false;
                } else {
                    unsignedByte = classFileDataReader.readUnsignedByte();
                    shortValue = classFileDataReader.readByte();
                }
                alternateStringBuffer.append("%").append(unsignedByte).append(" ").append((int) shortValue);
                stringBuffer = alternateStringBuffer;
                break;
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 167:
            case 168:
            case 198:
            case 199:
                int targetIndex = (classFileDataReader.getPosition() + classFileDataReader.readShort()) - 1;
                stringBuffer = alternateStringBuffer;
                stringBuffer.append("<A HREF=\"#code").append(index).append("@").append(targetIndex).append("\">").append(targetIndex).append("</A>");
                break;
            case 170:
                int resultIndex = classFileDataReader.readInt();
                int pendingIndex = classFileDataReader.readInt();
                int processedIndex = ((classFileDataReader.getPosition() - 12) - auxiliaryIndex) - 1;
                int resolvedIndex = outputIndex + processedIndex;
                alternateStringBuffer.append("<TABLE BORDER=1><TR>");
                int[] valueArray = new int[(pendingIndex - resultIndex) + 1];
                int fallbackIndex = 0;
                while (fallbackIndex < valueArray.length) {
                    valueArray[fallbackIndex] = processedIndex + classFileDataReader.readInt();
                    StringBuffer stringBufferAppend = alternateStringBuffer.append("<TH>").append(resultIndex + fallbackIndex);
                    fallbackIndex++;
                    stringBufferAppend.append("</TH>");
                }
                alternateStringBuffer.append("<TH>default</TH></TR>\n<TR>");
                int backupIndex = 0;
                while (backupIndex < valueArray.length) {
                    StringBuffer secondaryStringBufferAppend = alternateStringBuffer.append("<TD><A HREF=\"#code").append(index).append("@").append(valueArray[backupIndex]).append("\">").append(valueArray[backupIndex]);
                    backupIndex++;
                    secondaryStringBufferAppend.append("</A></TD>");
                }
                stringBuffer = alternateStringBuffer;
                stringBuffer.append("<TD><A HREF=\"#code").append(index).append("@").append(resolvedIndex).append("\">").append(resolvedIndex).append("</A></TD></TR>\n</TABLE>\n");
                break;
            case 171:
                int spareIndex = classFileDataReader.readInt();
                int finalIndex = ((classFileDataReader.getPosition() - 8) - auxiliaryIndex) - 1;
                int[] secondaryValueArray = new int[spareIndex];
                int outerIndex = outputIndex + finalIndex;
                alternateStringBuffer.append("<TABLE BORDER=1><TR>");
                int innerIndex = 0;
                while (innerIndex < spareIndex) {
                    int parentIndex = classFileDataReader.readInt();
                    secondaryValueArray[innerIndex] = finalIndex + classFileDataReader.readInt();
                    innerIndex++;
                    alternateStringBuffer.append("<TH>").append(parentIndex).append("</TH>");
                }
                alternateStringBuffer.append("<TH>default</TH></TR>\n<TR>");
                int childIndex = 0;
                while (childIndex < spareIndex) {
                    StringBuffer alternateStringBufferAppend = alternateStringBuffer.append("<TD><A HREF=\"#code").append(index).append("@").append(secondaryValueArray[childIndex]).append("\">").append(secondaryValueArray[childIndex]);
                    childIndex++;
                    alternateStringBufferAppend.append("</A></TD>");
                }
                stringBuffer = alternateStringBuffer;
                stringBuffer.append("<TD><A HREF=\"#code").append(index).append("@").append(outerIndex).append("\">").append(outerIndex).append("</A></TD></TR>\n</TABLE>\n");
                break;
            case 178:
            case 179:
            case 180:
            case 181:
                FieldrefConstant fieldRefConstantPoolEntry = (FieldrefConstant) this.parsedConstantPool.computeReferenceBase(classFileDataReader.readShort(), ConstantPoolTags.FIELD_REF);
                int originalIndex = fieldRefConstantPoolEntry.getClassIndex();
                String text = BytecodeFormatUtil.formatClassName(this.parsedConstantPool.computeStringValue(originalIndex, ConstantPoolTags.CLASS), false);
                String computedText = this.parsedConstantPool.computeString(fieldRefConstantPoolEntry.getNameAndTypeIndex(), ConstantPoolTags.NAME_AND_TYPE);
                if (text.equals(this.string)) {
                    alternateStringBuffer.append("<A HREF=\"").append(this.string).append("_methods.html#field").append(computedText).append("\" TARGET=Methods>").append(computedText).append("</A>\n");
                    stringBuffer = alternateStringBuffer;
                } else {
                    alternateStringBuffer.append(this.attributeTagTable.convertValueToString(originalIndex)).append(".").append(computedText);
                    stringBuffer = alternateStringBuffer;
                }
                break;
            case 182:
            case 183:
            case 184:
            case 185:
                short secondaryShortValue = classFileDataReader.readShort();
                if (readIndex == 185) {
                    classFileDataReader.readUnsignedByte();
                    classFileDataReader.readUnsignedByte();
                    InterfaceMethodrefConstant methodrefConstant = (InterfaceMethodrefConstant) this.parsedConstantPool.computeReferenceBase(secondaryShortValue, ConstantPoolTags.INTERFACE_METHOD_REF);
                    int replacementIndex = methodrefConstant.getClassIndex();
                    this.parsedConstantPool.convertReferenceBaseToString(methodrefConstant);
                    secondaryIndex = methodrefConstant.getNameAndTypeIndex();
                    alternateIndex = replacementIndex;
                } else {
                    MethodrefConstant nameAndTypeConstant = (MethodrefConstant) this.parsedConstantPool.computeReferenceBase(secondaryShortValue, ConstantPoolTags.METHOD_REF);
                    int primaryIndex = nameAndTypeConstant.getClassIndex();
                    this.parsedConstantPool.convertReferenceBaseToString(nameAndTypeConstant);
                    secondaryIndex = nameAndTypeConstant.getNameAndTypeIndex();
                    alternateIndex = primaryIndex;
                }
                String secondaryText = ClassFileHtmlExporter.convertValueToString(alternateIndex);
                String alternateText = ClassFileHtmlExporter.convertStringToString(this.parsedConstantPool.convertReferenceBaseToString(this.parsedConstantPool.computeReferenceBase(secondaryIndex, ConstantPoolTags.NAME_AND_TYPE)));
                String auxiliaryText = this.parsedConstantPool.computeString(((NameAndTypeConstant) this.parsedConstantPool.computeReferenceBase(secondaryIndex, ConstantPoolTags.NAME_AND_TYPE)).getValueFieldReference(), ConstantPoolTags.UTF8);
                String[] parameterTypes = BytecodeFormatUtil.getParameterTypes(auxiliaryText, false);
                String additionalText = BytecodeFormatUtil.getReturnType(auxiliaryText, false);
                alternateStringBuffer.append(secondaryText).append(".<A HREF=\"").append(this.string).append("_cp.html#cp").append((int) secondaryShortValue).append("\" TARGET=ConstantPool>").append(alternateText).append("</A>").append("(");
                for (int loopIndex = 0; loopIndex < parameterTypes.length; loopIndex++) {
                    int supportingIndex = loopIndex;
                    alternateStringBuffer.append(ClassFileHtmlExporter.convertStringToStringValue(parameterTypes[supportingIndex]));
                    if (supportingIndex < parameterTypes.length - 1) {
                        alternateStringBuffer.append(", ");
                    }
                }
                stringBuffer = alternateStringBuffer;
                stringBuffer.append("):").append(ClassFileHtmlExporter.convertStringToStringValue(additionalText));
                break;
            case 187:
            case 192:
            case 193:
                stringBuffer = alternateStringBuffer;
                stringBuffer.append(this.attributeTagTable.convertValueToString(classFileDataReader.readShort()));
                break;
            case 188:
                stringBuffer = alternateStringBuffer;
                stringBuffer.append("<FONT COLOR=\"#00FF00\">").append(stringsNode[classFileDataReader.readByte()]).append("</FONT>");
                break;
            case 189:
                stringBuffer = alternateStringBuffer;
                stringBuffer.append(this.attributeTagTable.convertValueToString(classFileDataReader.readShort()));
                break;
            case 196:
                enabled = true;
                stringBuffer = alternateStringBuffer;
                stringBuffer.append("(wide)");
                break;
            case 197:
                stringBuffer = alternateStringBuffer;
                stringBuffer.append(this.attributeTagTable.convertValueToString(classFileDataReader.readShort())).append(":").append((int) classFileDataReader.readByte()).append("-dimensional");
                break;
            case 200:
            case 201:
                int deferredIndex = (classFileDataReader.getPosition() + classFileDataReader.readInt()) - 1;
                stringBuffer = alternateStringBuffer;
                stringBuffer.append("<A HREF=\"#code").append(index).append("@").append(deferredIndex).append("\">").append(deferredIndex).append("</A>");
                break;
        }
        stringBuffer.append("</TD>");
        return alternateStringBuffer.toString();
    }

    public AttributeNameTable(String text, String secondaryString, ParsedMethod[] c003Arr, ParsedConstantPool secondaryParsedConstantPool, AttributeTagTable secondaryAttributeTagTable) throws java.io.FileNotFoundException, java.io.IOException {
        int index = 0;
        this.string = secondaryString;
        this.parsedMethods = c003Arr;
        this.parsedConstantPool = secondaryParsedConstantPool;
        this.attributeTagTable = secondaryAttributeTagTable;
        this.printWriter = new PrintWriter(new FileOutputStream("" + text + secondaryString + "_code.html"));
        this.printWriter.println("<HTML><BODY BGCOLOR=\"#C0C0C0\">");
        int secondaryIndex = 0;
        while (index < c003Arr.length) {
            ParsedMethod secondaryParsedMethod = c003Arr[secondaryIndex];
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            processParsedMethod(secondaryParsedMethod, alternateIndex);
            index = secondaryIndex;
        }
        this.printWriter.println("</BODY></HTML>");
        this.printWriter.close();
    }

    public final void setBitSet(ClassFileDataReader classFileDataReader, ParsedMethod secondaryParsedMethod, CodeAttribute secondaryLineNumberTableAttribute) throws java.io.IOException {
        this.bitSet = new BitSet(classFileDataReader.available());
        if (secondaryLineNumberTableAttribute != null) {
            ExceptionTableEntry[] exceptionTableEntryArray = secondaryLineNumberTableAttribute.getExceptionTableEntries();
            int length = exceptionTableEntryArray.length;
            int index = 0;
            int secondaryIndex = 0;
            while (index < length) {
                this.bitSet.set(exceptionTableEntryArray[secondaryIndex].getValueEntry());
                this.bitSet.set(exceptionTableEntryArray[secondaryIndex].getValue());
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                this.bitSet.set(exceptionTableEntryArray[alternateIndex].getValueNode());
                index = secondaryIndex;
            }
            ClassFileAttribute[] classFileAttributeArray = secondaryLineNumberTableAttribute.getClassFileAttributes();
            int outputIndex = 0;
            int auxiliaryIndex = 0;
            while (outputIndex < classFileAttributeArray.length) {
                if (classFileAttributeArray[auxiliaryIndex].getKindTag() == 5) {
                    RawLocalVariableEntry[] annotationElementValueArray = ((LocalVariableTableAttribute) classFileAttributeArray[auxiliaryIndex]).getAnnotationElementValues();
                    int additionalIndex = 0;
                    int workingIndex = 0;
                    while (additionalIndex < annotationElementValueArray.length) {
                        int temporaryIndex = annotationElementValueArray[workingIndex].getValueValue();
                        int candidateIndex = temporaryIndex + annotationElementValueArray[workingIndex].getValueEntry();
                        this.bitSet.set(temporaryIndex);
                        workingIndex++;
                        this.bitSet.set(candidateIndex);
                        additionalIndex = workingIndex;
                    }
                    break;
                }
                auxiliaryIndex++;
                outputIndex = auxiliaryIndex;
            }
        }
        int sourceIndex = 0;
        while (classFileDataReader.available() > 0) {
            int unsignedByte = classFileDataReader.readUnsignedByte();
            switch (unsignedByte) {
                case 153:
                case 154:
                case 155:
                case 156:
                case 157:
                case 158:
                case 159:
                case 160:
                case 161:
                case 162:
                case 163:
                case 164:
                case 165:
                case 166:
                case 167:
                case 168:
                case 198:
                case 199:
                    
                    this.bitSet.set((classFileDataReader.getPosition() + classFileDataReader.readShort()) - 1);
                    break;
                case 169:
                case 172:
                case 173:
                case 174:
                case 175:
                case 176:
                case 177:
                case 178:
                case 179:
                case 180:
                case 181:
                case 182:
                case 183:
                case 184:
                case 185:
                case 186:
                case 187:
                case 188:
                case 189:
                case 190:
                case 191:
                case 192:
                case 193:
                case 194:
                case 195:
                case 196:
                case 197:
                default:
                    classFileDataReader.rewindOneByte();
                    setEnabled(classFileDataReader, 0);
                    break;
                case 170:
                case 171:
                    int targetIndex = classFileDataReader.getPosition() % 4;
                    int resultIndex = targetIndex == 0 ? 0 : 4 - targetIndex;
                    int pendingIndex = 0;
                    int processedIndex = 0;
                    while (pendingIndex < resultIndex) {
                        processedIndex++;
                        classFileDataReader.readByte();
                        pendingIndex = processedIndex;
                    }
                    int readIndex = classFileDataReader.readInt();
                    if (unsignedByte != 170) {
                        int resolvedIndex = classFileDataReader.readInt();
                        int fallbackIndex = ((classFileDataReader.getPosition() - 8) - resultIndex) - 1;
                        int backupIndex = readIndex + fallbackIndex;
                        int spareIndex = 0;
                        this.bitSet.set(backupIndex);
                        int finalIndex = 0;
                        while (spareIndex < resolvedIndex) {
                            classFileDataReader.readInt();
                            finalIndex++;
                            this.bitSet.set(fallbackIndex + classFileDataReader.readInt());
                            spareIndex = finalIndex;
                        }
                    } else {
                        int outerIndex = classFileDataReader.readInt();
                        int innerIndex = classFileDataReader.readInt();
                        int parentIndex = ((classFileDataReader.getPosition() - 12) - resultIndex) - 1;
                        this.bitSet.set(readIndex + parentIndex);
                        int childIndex = 0;
                        int originalIndex = 0;
                        while (childIndex < (innerIndex - outerIndex) + 1) {
                            originalIndex++;
                            this.bitSet.set(parentIndex + classFileDataReader.readInt());
                            childIndex = originalIndex;
                        }
                    }
                    break;
                case 200:
                case 201:
                    this.bitSet.set((classFileDataReader.getPosition() + classFileDataReader.readInt()) - 1);
                    break;
            }
            sourceIndex++;
        }
    }
}
