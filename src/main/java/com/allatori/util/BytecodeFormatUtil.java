package com.allatori.util;
import com.allatori.classfile.type.TypeTags;



import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.attribute.RawLocalVariableEntry;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.LocalVariableTableAttribute;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.InvokeDynamicConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.attribute.annotation.RuntimeInvisibleAnnotationsAttribute;
import com.allatori.classfile.attribute.annotation.RuntimeInvisibleParameterAnnotationsAttribute;
import com.allatori.classfile.attribute.annotation.RuntimeVisibleAnnotationsAttribute;
import com.allatori.classfile.attribute.annotation.RuntimeVisibleParameterAnnotationsAttribute;



public abstract class BytecodeFormatUtil {
    public static final char value = '$';
    public static ThreadLocal threadLocal = new ThreadLocalContext();
    public static boolean enabled = false;
    public static int[] ints = new int[48];
    public static int[] intsValue = new int[256];

    public static final short convertValueToValue(byte byteValue) {
        return byteValue < 0 ? (short) (256 + byteValue) : byteValue;
    }

    public static final String computeString(String text, String secondaryText, String alternateText, boolean condition) {
        return computeString(text, secondaryText, alternateText, condition, null);
    }

    public static int convertThreadLocalToValue(ThreadLocal threadLocal) {
        return ((Integer) threadLocal.get()).intValue();
    }

    public static final String[] getQualifiedParameterTypes(String text) {
        return getParameterTypes(text, true);
    }

    public static final String computeString(byte[] secondaryBArr, ParsedConstantPool secondaryParsedConstantPool, int index, int secondaryIndex) throws java.io.IOException {
        return disassembleBytecode(secondaryBArr, secondaryParsedConstantPool, index, secondaryIndex, true);
    }

    public static final void processPrintWriter(PrintWriter printWriter, Object[] objArr) {
        printWriter.println(computeString(objArr, true));
    }

    public static final String convertObjectsToString(Object[] objArr) {
        return computeString(objArr, true);
    }

    public static void processThreadLocal(ThreadLocal threadLocal, int index) {
        threadLocal.set(new Integer(index));
    }

    public static final void processPrintStream(PrintStream printStream, Object[] objArr) {
        printStream.println(computeString(objArr, true));
    }

    public static final String computeString(String text, String secondaryText, String alternateText) {
        return computeString(text, secondaryText, alternateText, true);
    }

    public static boolean isValidIdentifierChar(char character) {
        if (character >= 'a' && character <= 'z') {
            return true;
        }
        if (character < 'A' || character > 'Z') {
            return (character >= '0' && character <= '9') || character == '_';
        }
        return true;
    }

    public static final String formatFullyQualifiedType(String text) {
        return formatTypeName(text, true);
    }

    public static final String getClassKind(int index) {
        return (index & 512) != 0 ? "interface" : "class";
    }

    public static final String computeString(Object[] objArr, boolean condition) {
        return formatClassNameList(objArr, condition, false);
    }

    public static final int computeValue(int index, int secondaryIndex) {
        return index | computeBitMask(secondaryIndex);
    }

    public static final String formatClassName(String text, boolean condition) {
        return stripPackagePrefix(text, "java.lang.", condition);
    }

    public static final boolean checkValue(int index, int secondaryIndex) {
        return (index & computeBitMask(secondaryIndex)) != 0;
    }

    public static final String computeString(int alternateIndex, int auxiliaryIndex, boolean secondaryCondition, char character) {
        return computeString(Integer.toString(alternateIndex), auxiliaryIndex, secondaryCondition, character);
    }

    public static final String escapeHtml(String text) {
        return formatClassName(text, true);
    }

    public static final String computeString(ClassFileDataReader classFileDataReader, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        return disassembleInstruction(classFileDataReader, secondaryParsedConstantPool, true);
    }

    public static final int computeValueValue(int index, int secondaryIndex) {
        int computedIndex = computeBitMask(secondaryIndex);
        return (index & computedIndex) == 0 ? index : index ^ computedIndex;
    }

    public static final String accessFlagsToString(int index) {
        return accessFlagsToStringDetailed(index, false);
    }

    public static final int computeBitMask(int index) {
        return (1) << index;
    }

    public static final String disassembleBytecode(byte[] secondaryBArr, ParsedConstantPool secondaryParsedConstantPool, int index, int secondaryIndex, boolean condition) throws java.io.IOException {
        StringBuffer stringBuffer = new StringBuffer(secondaryBArr.length * 20);
        ClassFileDataReader classFileDataReader = new ClassFileDataReader(secondaryBArr);
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < index) {
            try {
                alternateIndex++;
                disassembleInstruction(classFileDataReader, secondaryParsedConstantPool, condition);
                outputIndex = alternateIndex;
            } catch (IOException iOException) {
                System.out.println(stringBuffer.toString());
                iOException.printStackTrace();
                throw new IOExceptionWithCause("Byte code error: " + iOException);
            }
        }
        int auxiliaryIndex = 0;
        while (classFileDataReader.available() > 0) {
            if (secondaryIndex < 0 || auxiliaryIndex < secondaryIndex) {
                stringBuffer.append(computeString(classFileDataReader.getPosition() + ":", 6, true, ' ')).append(disassembleInstruction(classFileDataReader, secondaryParsedConstantPool, condition)).append('\n');
            }
            auxiliaryIndex++;
        }
        return stringBuffer.toString();
    }

    public static final String disassembleInstruction(ClassFileDataReader classFileDataReader, ParsedConstantPool secondaryParsedConstantPool, boolean condition) throws java.io.IOException {
        int unsignedByte;
        short shortValue;
        StringBuffer stringBuffer;
        int unsignedShort;
        String string;
        int secondaryUnsignedByte;
        short readIndex = (short) classFileDataReader.readUnsignedByte();
        int index = 0;
        int outputIndex = 0;
        StringBuffer secondaryStringBuffer = new StringBuffer(BytecodeConstants.stringsList[readIndex]);
        if (readIndex == 170 || readIndex == 171) {
            int secondaryIndex = classFileDataReader.getPosition() % 4;
            outputIndex = secondaryIndex == 0 ? 0 : 4 - secondaryIndex;
            int alternateIndex = 0;
            int auxiliaryIndex = 0;
            while (alternateIndex < outputIndex) {
                byte byteValue = classFileDataReader.readByte();
                if (byteValue != 0) {
                    System.err.println("Warning: Padding byte != 0 in " + BytecodeConstants.stringsList[readIndex] + ":" + ((int) byteValue));
                }
                auxiliaryIndex++;
                alternateIndex = auxiliaryIndex;
            }
            index = classFileDataReader.readInt();
        }
        switch (readIndex) {
            case 18:
                
                int readUnsignedByte = classFileDataReader.readUnsignedByte();
                secondaryStringBuffer.append("\t\t").append(secondaryParsedConstantPool.computeString(readUnsignedByte, secondaryParsedConstantPool.convertValueToReferenceBase(readUnsignedByte).getValue())).append(condition ? " (" + readUnsignedByte + ")" : "");
                stringBuffer = secondaryStringBuffer;
                break;
            case 19:
            case 20:
                int readUnsignedShort = classFileDataReader.readUnsignedShort();
                secondaryStringBuffer.append("\t\t").append(secondaryParsedConstantPool.computeString(readUnsignedShort, secondaryParsedConstantPool.convertValueToReferenceBase(readUnsignedShort).getValue())).append(condition ? " (" + readUnsignedShort + ")" : "");
                stringBuffer = secondaryStringBuffer;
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
                    secondaryUnsignedByte = classFileDataReader.readUnsignedShort();
                    enabled = false;
                } else {
                    secondaryUnsignedByte = classFileDataReader.readUnsignedByte();
                }
                secondaryStringBuffer.append("\t\t%").append(secondaryUnsignedByte);
                stringBuffer = secondaryStringBuffer;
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
            case 190:
            case 191:
            case 194:
            case 195:
            default:
                if (BytecodeConstants.shorts[readIndex] > 0) {
                    int additionalIndex = 0;
                    int workingIndex = 0;
                    while (additionalIndex < BytecodeConstants.shortsValue[readIndex].length) {
                        secondaryStringBuffer.append("\t\t");
                        switch (BytecodeConstants.shortsValue[readIndex][workingIndex]) {
                            case 8:
                                
                                secondaryStringBuffer.append((int) classFileDataReader.readByte());
                                break;
                            case 9:
                                secondaryStringBuffer.append((int) classFileDataReader.readShort());
                                break;
                            case 10:
                                secondaryStringBuffer.append(classFileDataReader.readInt());
                                break;
                            default:
                                System.err.println("Unreachable default case reached!");
                                System.exit(-1);
                        }
                        workingIndex++;
                        additionalIndex = workingIndex;
                    }
                }
                stringBuffer = secondaryStringBuffer;
                break;
            case 132:
                if (enabled) {
                    unsignedByte = classFileDataReader.readUnsignedShort();
                    shortValue = classFileDataReader.readShort();
                    enabled = false;
                } else {
                    unsignedByte = classFileDataReader.readUnsignedByte();
                    shortValue = classFileDataReader.readByte();
                }
                secondaryStringBuffer.append("\t\t%").append(unsignedByte).append("\t").append((int) shortValue);
                stringBuffer = secondaryStringBuffer;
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
                stringBuffer = secondaryStringBuffer;
                stringBuffer.append("\t\t#").append((classFileDataReader.getPosition() - 1) + classFileDataReader.readShort());
                break;
            case 170:
                int temporaryIndex = classFileDataReader.readInt();
                int candidateIndex = classFileDataReader.readInt();
                int sourceIndex = ((classFileDataReader.getPosition() - 12) - outputIndex) - 1;
                secondaryStringBuffer.append("\tdefault = ").append(index + sourceIndex).append(", low = ").append(temporaryIndex).append(", high = ").append(candidateIndex).append("(");
                int[] valueArray = new int[(candidateIndex - temporaryIndex) + 1];
                for (int loopIndex = 0; loopIndex < valueArray.length; loopIndex++) {
                    valueArray[loopIndex] = sourceIndex + classFileDataReader.readInt();
                    int targetIndex = loopIndex;
                    secondaryStringBuffer.append(valueArray[targetIndex]);
                    if (targetIndex < valueArray.length - 1) {
                        secondaryStringBuffer.append(", ");
                    }
                }
                stringBuffer = secondaryStringBuffer;
                stringBuffer.append(")");
                break;
            case 171:
                int resultIndex = classFileDataReader.readInt();
                int pendingIndex = ((classFileDataReader.getPosition() - 8) - outputIndex) - 1;
                int[] secondaryValueArray = new int[resultIndex];
                int[] alternateValueArray = new int[resultIndex];
                secondaryStringBuffer.append("\tdefault = ").append(index + pendingIndex).append(", npairs = ").append(resultIndex).append(" (");
                for (int processedIndex = 0; processedIndex < resultIndex; processedIndex++) {
                    int resolvedIndex = processedIndex;
                    secondaryValueArray[resolvedIndex] = classFileDataReader.readInt();
                    alternateValueArray[resolvedIndex] = pendingIndex + classFileDataReader.readInt();
                    int fallbackIndex = processedIndex;
                    secondaryStringBuffer.append("(").append(secondaryValueArray[fallbackIndex]).append(", ").append(alternateValueArray[processedIndex]).append(")");
                    if (fallbackIndex < resultIndex - 1) {
                        secondaryStringBuffer.append(", ");
                    }
                }
                stringBuffer = secondaryStringBuffer;
                stringBuffer.append(")");
                break;
            case 178:
            case 179:
            case 180:
            case 181:
                int secondaryUnsignedShort = classFileDataReader.readUnsignedShort();
                secondaryStringBuffer.append("\t\t").append(secondaryParsedConstantPool.computeString(secondaryUnsignedShort, ConstantPoolTags.FIELD_REF)).append(condition ? " (" + secondaryUnsignedShort + ")" : "");
                stringBuffer = secondaryStringBuffer;
                break;
            case 182:
            case 183:
            case 184:
                int alternateUnsignedShort = classFileDataReader.readUnsignedShort();
                secondaryStringBuffer.append("\t").append(secondaryParsedConstantPool.computeString(alternateUnsignedShort, ConstantPoolTags.METHOD_REF)).append(condition ? " (" + alternateUnsignedShort + ")" : "");
                stringBuffer = secondaryStringBuffer;
                break;
            case 185:
                int auxiliaryUnsignedShort = classFileDataReader.readUnsignedShort();
                secondaryStringBuffer.append("\t").append(secondaryParsedConstantPool.computeString(auxiliaryUnsignedShort, ConstantPoolTags.INTERFACE_METHOD_REF)).append(condition ? " (" + auxiliaryUnsignedShort + ")\t" : "").append(classFileDataReader.readUnsignedByte()).append("\t").append(classFileDataReader.readUnsignedByte());
                stringBuffer = secondaryStringBuffer;
                break;
            case 186:
                int additionalUnsignedShort = classFileDataReader.readUnsignedShort();
                classFileDataReader.readUnsignedShort();
                InvokeDynamicConstant interfaceMethodref = (InvokeDynamicConstant) secondaryParsedConstantPool.computeReferenceBase(additionalUnsignedShort, ConstantPoolTags.INVOKE_DYNAMIC);
                secondaryStringBuffer.append("\t").append("<dyn>.").append(secondaryParsedConstantPool.computeString(interfaceMethodref.getValueInterfaceMethodref2(), ConstantPoolTags.NAME_AND_TYPE));
                if (condition) {
                    stringBuffer = secondaryStringBuffer;
                    secondaryStringBuffer.append(" (" + additionalUnsignedShort + "/" + interfaceMethodref.getValueInterfaceMethodref2() + ")");
                } else {
                    stringBuffer = secondaryStringBuffer;
                }
                break;
            case 187:
            case 192:
                secondaryStringBuffer.append("\t");
                unsignedShort = classFileDataReader.readUnsignedShort();
                StringBuffer stringBufferAppend = secondaryStringBuffer.append("\t<").append(secondaryParsedConstantPool.computeString(unsignedShort, ConstantPoolTags.CLASS)).append(">");
                if (condition) {
                    string = " (" + unsignedShort + ")";
                } else {
                    string = "";
                }
                stringBufferAppend.append(string);
                stringBuffer = secondaryStringBuffer;
                break;
            case 188:
                stringBuffer = secondaryStringBuffer;
                stringBuffer.append("\t\t<").append(BytecodeConstants.stringsNode[classFileDataReader.readByte()]).append(">");
                break;
            case 189:
                int workingUnsignedShort = classFileDataReader.readUnsignedShort();
                secondaryStringBuffer.append("\t\t<").append(formatClassName(secondaryParsedConstantPool.computeStringValue(workingUnsignedShort, ConstantPoolTags.CLASS), false)).append(">").append(condition ? " (" + workingUnsignedShort + ")" : "");
                stringBuffer = secondaryStringBuffer;
                break;
            case 193:
                unsignedShort = classFileDataReader.readUnsignedShort();
                StringBuffer secondaryStringBufferAppend = secondaryStringBuffer.append("\t<").append(secondaryParsedConstantPool.computeString(unsignedShort, ConstantPoolTags.CLASS)).append(">");
                if (condition) {
                    string = " (" + unsignedShort + ")";
                } else {
                    string = "";
                }
                secondaryStringBufferAppend.append(string);
                stringBuffer = secondaryStringBuffer;
                break;
            case 196:
                enabled = true;
                stringBuffer = secondaryStringBuffer;
                stringBuffer.append("\t(wide)");
                break;
            case 197:
                int temporaryUnsignedShort = classFileDataReader.readUnsignedShort();
                secondaryStringBuffer.append("\t<").append(formatClassName(secondaryParsedConstantPool.computeStringValue(temporaryUnsignedShort, ConstantPoolTags.CLASS), false)).append(">\t").append(classFileDataReader.readUnsignedByte()).append(condition ? " (" + temporaryUnsignedShort + ")" : "");
                stringBuffer = secondaryStringBuffer;
                break;
            case 200:
            case 201:
                stringBuffer = secondaryStringBuffer;
                stringBuffer.append("\t\t#").append((classFileDataReader.getPosition() - 1) + classFileDataReader.readInt());
                break;
        }
        return stringBuffer.toString();
    }

    public static final String stripPackagePrefix(String text, String lengthText, boolean condition) {
        int length = lengthText.length();
        String replace = text.replace('/', '.');
        if (condition && replace.startsWith(lengthText) && replace.substring(length).indexOf(46) == -1) {
            replace = replace.substring(length);
        }
        return replace;
    }

    public static final String[] getParameterTypes(String text, boolean condition) {
        ArrayList arrayList = new ArrayList();
        try {
            if (text.charAt(0) != '(') {
                throw new IOExceptionWithCause("Invalid method signature: " + text);
            }
            for (int loopIndex = 1; text.charAt(loopIndex) != ')'; loopIndex += convertThreadLocalToValue(threadLocal)) {
                arrayList.add(formatTypeName(text.substring(loopIndex), condition));
            }
            return (String[]) arrayList.toArray(new String[arrayList.size()]);
        } catch (StringIndexOutOfBoundsException unused) {
            throw new IOExceptionWithCause("Invalid method signature: " + text);
        }
    }

    public static final String accessFlagsToStringDetailed(int index, boolean condition) {
        StringBuffer stringBuffer = new StringBuffer();
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < 16384) {
            outputIndex = computeBitMask(secondaryIndex);
            if ((index & outputIndex) != 0 && (!condition || (outputIndex != 32 && outputIndex != 512))) {
                stringBuffer.append(BytecodeConstants.strings[secondaryIndex]).append(" ");
            }
            secondaryIndex++;
        }
        return stringBuffer.toString().trim();
    }

    public static final String computeString(String text, String[] types) {
        StringBuffer stringBuffer = new StringBuffer("(");
        if (types != null) {
            int index = 0;
            int secondaryIndex = 0;
            while (index < types.length) {
                String secondaryText = convertStringToStringValue(types[secondaryIndex]);
                if (secondaryText.endsWith("V")) {
                    throw new IOExceptionWithCause("Invalid type: " + types[secondaryIndex]);
                }
                secondaryIndex++;
                stringBuffer.append(secondaryText);
                index = secondaryIndex;
            }
        }
        stringBuffer.append(")").append(convertStringToStringValue(text));
        return stringBuffer.toString();
    }

    public static String convertStringToStringValue(String text) {
        int outputIndex;
        String string;
        int index;
        int secondaryIndex;
        boolean condition;
        int alternateIndex;
        int auxiliaryIndex;
        StringBuffer stringBuffer = new StringBuffer();
        char[] charArray = text.toCharArray();
        boolean secondaryCondition = false;
        boolean outputCondition = false;
        int additionalIndex = -1;
        int workingIndex = 0;
        loop:
        while (workingIndex < charArray.length) {
            switch (charArray[workingIndex]) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                    if (secondaryCondition) {
                        outputCondition = true;
                    }
                    break;
                case '[':
                    if (!secondaryCondition) {
                        throw new RuntimeException("Illegal type: " + text);
                    }
                    additionalIndex = workingIndex;
                    break loop;
                default:
                    secondaryCondition = true;
                    if (!outputCondition) {
                        stringBuffer.append(charArray[workingIndex]);
                    }
                    break;
            }
            workingIndex++;
        }
        outputIndex = 0;
        if (additionalIndex > 0) {
            outputIndex = convertStringToValue(text.substring(additionalIndex));
        }
        string = stringBuffer.toString();
        stringBuffer.setLength(0);
        index = 0;
        secondaryIndex = 0;
        while (secondaryIndex < outputIndex) {
            secondaryIndex++;
            stringBuffer.append('[');
            index = secondaryIndex;
        }
        condition = false;
        alternateIndex = 4;
        auxiliaryIndex = 4;
        while (alternateIndex <= 12 && !condition) {
            if (BytecodeConstants.stringsNode[auxiliaryIndex].equals(string)) {
                condition = true;
                stringBuffer.append(BytecodeConstants.stringsTable[auxiliaryIndex]);
            }
            auxiliaryIndex++;
            alternateIndex = auxiliaryIndex;
        }
        if (!condition) {
            stringBuffer.append('L').append(string.replace('.', '/')).append(';');
        }
        return stringBuffer.toString();
    }

    public static final String computeString(String text, String secondaryText, String lengthText, boolean condition, LocalVariableTableAttribute signatureAttribute) {
        StringBuffer stringBuffer = new StringBuffer("(");
        int index = lengthText.indexOf("static") >= 0 ? 0 : 1;
        try {
            if (text.charAt(0) != '(') {
                throw new IOExceptionWithCause("Invalid method signature: " + text);
            }
            int secondaryIndex = 1;
            while (text.charAt(secondaryIndex) != ')') {
                String alternateText = formatTypeName(text.substring(secondaryIndex), condition);
                stringBuffer.append(alternateText);
                if (signatureAttribute != null) {
                    RawLocalVariableEntry annotationElementValue = signatureAttribute.convertValueToAnnotationElementValue(index);
                    if (annotationElementValue != null) {
                        stringBuffer.append(" ").append(annotationElementValue.getStringValue());
                    }
                } else {
                    stringBuffer.append(" arg").append(index);
                }
                if (!"double".equals(alternateText) && !"long".equals(alternateText)) {
                    index++;
                } else {
                    index += 2;
                }
                stringBuffer.append(", ");
                secondaryIndex += convertThreadLocalToValue(threadLocal);
            }
            String auxiliaryText = formatTypeName(text.substring(secondaryIndex + 1), condition);
            if (stringBuffer.length() > 1) {
                stringBuffer.setLength(stringBuffer.length() - 2);
            }
            stringBuffer.append(")");
            return "" + lengthText + (lengthText.length() > 0 ? " " : "") + auxiliaryText + " " + secondaryText + stringBuffer.toString();
        } catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
            throw new IOExceptionWithCause("Invalid method signature: " + text);
        }
    }

    public static final byte getPrimitiveTypeCode(String text) {
        try {
            switch (text.charAt(0)) {
                case 'B':
                    
                    return TypeTags.BYTE;
                case 'C':
                    return TypeTags.CHAR;
                case 'D':
                    return TypeTags.DOUBLE;
                case 'E':
                case 'G':
                case 'H':
                case 'K':
                case 'M':
                case 'N':
                case 'O':
                case 'P':
                case 'Q':
                case 'R':
                case 'U':
                case 'W':
                case 'X':
                case 'Y':
                default:
                    throw new IOExceptionWithCause("Invalid method signature: " + text);
                case 'F':
                    return TypeTags.FLOAT;
                case 'I':
                    return TypeTags.INT;
                case 'J':
                    return TypeTags.LONG;
                case 'L':
                case 'T':
                    return TypeTags.OBJECT;
                case 'S':
                    return TypeTags.SHORT;
                case 'V':
                    return TypeTags.VOID;
                case 'Z':
                    return TypeTags.BOOLEAN;
                case '[':
                    return TypeTags.ARRAY;
            }
        } catch (StringIndexOutOfBoundsException unused) {
            throw new IOExceptionWithCause("Invalid method signature: " + text);
        }
    }

    public static int convertStringToValue(String text) {
        char[] charArray = text.toCharArray();
        int index = 0;
        boolean condition = false;
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < charArray.length) {
            switch (charArray[secondaryIndex]) {
                case '[':
                    boolean secondaryCondition = condition;
                    
                    if (secondaryCondition) {
                        throw new RuntimeException("Illegally nested brackets:" + text);
                    }
                    condition = true;
                    break;
                case ']':
                    if (!condition) {
                        throw new RuntimeException("Illegally nested brackets:" + text);
                    }
                    index++;
                    condition = false;
                    break;
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        if (condition) {
            throw new RuntimeException("Illegally nested brackets:" + text);
        }
        return index;
    }

    public static final String replaceText(String text, String lengthText, String secondaryText) {
        String string = text;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            if (string.indexOf(lengthText) != -1) {
                int length = 0;
                String alternateText = string;
                while (true) {
                    int indexOf = alternateText.indexOf(lengthText, length);
                    if (indexOf == -1) {
                        stringBuffer.append(string.substring(length));
                        string = stringBuffer.toString();
                        return string;
                    }
                    alternateText = string;
                    stringBuffer.append(string.substring(length, indexOf));
                    stringBuffer.append(secondaryText);
                    length = indexOf + lengthText.length();
                }
            }
        } catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
            System.err.println(stringIndexOutOfBoundsException);
        }
        return string;
    }

    public static final String formatTypeName(String text, boolean condition) {
        processThreadLocal(threadLocal, 1);
        try {
            switch (text.charAt(0)) {
                case 'B':
                    
                    return "byte";
                case 'C':
                    return "char";
                case 'D':
                    return "double";
                case 'E':
                case 'G':
                case 'H':
                case 'K':
                case 'M':
                case 'N':
                case 'O':
                case 'P':
                case 'Q':
                case 'R':
                case 'T':
                case 'U':
                case 'W':
                case 'X':
                case 'Y':
                default:
                    throw new IOExceptionWithCause("Invalid signature: `" + text + "'");
                case 'F':
                    return "float";
                case 'I':
                    return "int";
                case 'J':
                    return "long";
                case 'L':
                    int indexOf = text.indexOf(59);
                    if (indexOf < 0) {
                        throw new IOExceptionWithCause("Invalid signature: " + text);
                    }
                    processThreadLocal(threadLocal, indexOf + 1);
                    return formatClassName(text.substring(1, indexOf), condition);
                case 'S':
                    return "short";
                case 'V':
                    return "void";
                case 'Z':
                    return "boolean";
                case '[':
                    StringBuffer stringBuffer = new StringBuffer();
                    int index = 0;
                    while (text.charAt(index) == '[') {
                        index++;
                        stringBuffer.append("[]");
                    }
                    String secondaryText = formatTypeName(text.substring(index), condition);
                    processThreadLocal(threadLocal, convertThreadLocalToValue(threadLocal) + index);
                    return "" + secondaryText + stringBuffer.toString();
            }
        } catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
            throw new IOExceptionWithCause("Invalid signature: " + stringIndexOutOfBoundsException + ":" + text);
        }
    }

    public static final byte getReturnTypeCode(String text) {
        try {
            if (text.charAt(0) != '(') {
                throw new IOExceptionWithCause("Invalid method signature: " + text);
            }
            return getPrimitiveTypeCode(text.substring(text.lastIndexOf(41) + 1));
        } catch (StringIndexOutOfBoundsException unused) {
            throw new IOExceptionWithCause("Invalid method signature: " + text);
        }
    }

    public static final String getReturnType(String text, boolean condition) {
        try {
            return formatTypeName(text.substring(text.lastIndexOf(41) + 1), condition);
        } catch (StringIndexOutOfBoundsException unused) {
            throw new IOExceptionWithCause("Invalid method signature: " + text);
        }
    }

    public static String computeString(byte[] secondaryBArr, boolean secondaryCondition) throws IOException {
        if (secondaryCondition) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(secondaryBArr, 0, secondaryBArr.length);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            secondaryBArr = byteArrayOutputStream.toByteArray();
        }
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        UnicodeEscapingWriter unicodeEscapingWriter = new UnicodeEscapingWriter(charArrayWriter);
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < secondaryBArr.length) {
            byte byteValue = secondaryBArr[alternateIndex];
            alternateIndex++;
            unicodeEscapingWriter.write(byteValue & 255);
            outputIndex = alternateIndex;
        }
        return charArrayWriter.toString();
    }

    public static final String formatClassNameList(Object[] objArr, boolean condition, boolean secondaryCondition) {
        if (objArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (condition) {
            stringBuffer.append('{');
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < objArr.length) {
            if (objArr[secondaryIndex] != null) {
                stringBuffer.append(secondaryCondition ? "\"" : "").append(objArr[secondaryIndex].toString()).append(secondaryCondition ? "\"" : "");
            } else {
                stringBuffer.append("null");
            }
            if (secondaryIndex < objArr.length - 1) {
                stringBuffer.append(", ");
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        if (condition) {
            stringBuffer.append('}');
        }
        return stringBuffer.toString();
    }

    static {
        int index = 0;
        int outputIndex = 65;
        int secondaryIndex = 65;
        while (outputIndex <= 90) {
            ints[index] = secondaryIndex;
            int alternateIndex = index;
            index++;
            intsValue[secondaryIndex] = alternateIndex;
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        int auxiliaryIndex = 103;
        int additionalIndex = 103;
        while (auxiliaryIndex <= 122) {
            ints[index] = additionalIndex;
            int workingIndex = index;
            index++;
            intsValue[additionalIndex] = workingIndex;
            additionalIndex++;
            auxiliaryIndex = additionalIndex;
        }
        ints[index] = 36;
        int temporaryIndex = index;
        int candidateIndex = index + 1;
        intsValue[36] = temporaryIndex;
        ints[candidateIndex] = 95;
        intsValue[95] = candidateIndex;
    }

    public static final String convertBytesToString(byte[] secondaryBArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int index = 0;
        int secondaryIndex = 0;
        while (index < secondaryBArr.length) {
            short alternateIndex = convertValueToValue(secondaryBArr[secondaryIndex]);
            String string = Integer.toString(alternateIndex, 16);
            if (alternateIndex < 16) {
                stringBuffer.append('0');
            }
            stringBuffer.append(string);
            if (secondaryIndex < secondaryBArr.length - 1) {
                stringBuffer.append(' ');
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return stringBuffer.toString();
    }

    public static byte[] computeBytes(String text, boolean condition) throws IOException {
        CharArrayReader charArrayReader = new CharArrayReader(text.toCharArray());
        UnicodeReader unicodeReader = new UnicodeReader(charArrayReader);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int index = unicodeReader.read();
            if (index < 0) {
                break;
            }
            byteArrayOutputStream.write(index);
        }
        byteArrayOutputStream.close();
        charArrayReader.close();
        unicodeReader.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (condition) {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(byteArray));
            byte[] secondaryBArr = new byte[byteArray.length * 3];
            int secondaryIndex = 0;
            while (true) {
                int readIndex = gZIPInputStream.read();
                if (readIndex < 0) {
                    break;
                }
                secondaryBArr[secondaryIndex] = (byte) readIndex;
                secondaryIndex++; // jadx 误将 iinc 提前；字节码顺序为先 store 后 iinc，写入用旧下标
            }
            byteArray = new byte[secondaryIndex];
            System.arraycopy(secondaryBArr, 0, byteArray, 0, secondaryIndex);
        }
        return byteArray;
    }

    public static final String computeString(String lengthText, int additionalIndex, boolean alternateCondition, char secondaryCharacter) {
        int length = additionalIndex - lengthText.length();
        char[] characterArray = new char[length < 0 ? 0 : length];
        int outputIndex = 0;
        int workingIndex = 0;
        while (outputIndex < characterArray.length) {
            int temporaryIndex = workingIndex;
            workingIndex++;
            characterArray[temporaryIndex] = secondaryCharacter;
            outputIndex = workingIndex;
        }
        return alternateCondition ? "" + lengthText + new String(characterArray) : "" + new String(characterArray) + lengthText;
    }

    public static final String escapeJavaLiteral(String text) {
        char[] charArray = text.toCharArray();
        StringBuffer stringBuffer = new StringBuffer();
        int index = 0;
        int secondaryIndex = 0;
        while (index < charArray.length) {
            switch (charArray[secondaryIndex]) {
                case '\n':
                    
                    stringBuffer.append("\\n");
                    break;
                case '\r':
                    stringBuffer.append("\\r");
                    break;
                case '\"':
                    stringBuffer.append("\\\"");
                    break;
                case '\'':
                    stringBuffer.append("\\'");
                    break;
                case '\\':
                    stringBuffer.append("\\\\");
                    break;
                default:
                    stringBuffer.append(charArray[secondaryIndex]);
                    break;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return stringBuffer.toString();
    }

    public static ClassFileAttribute[] buildAttributeArray(ConstantPoolGen secondaryConstantPoolGen, List list) throws java.io.IOException {
        if (list.size() == 0) {
            return null;
        }
        try {
            int index = 0;
            int secondaryIndex = 0;
            int outputIndex = 0;
            int alternateIndex = 0;
            while (outputIndex < list.size()) {
                if (((MemberReference) list.get(alternateIndex)).isEnabled()) {
                    index++;
                } else {
                    secondaryIndex++;
                }
                alternateIndex++;
                outputIndex = alternateIndex;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ByteArrayOutputStream secondaryByteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            DataOutputStream secondaryDataOutputStream = new DataOutputStream(secondaryByteArrayOutputStream);
            int auxiliaryIndex = 0;
            dataOutputStream.writeShort(index);
            secondaryDataOutputStream.writeShort(secondaryIndex);
            int additionalIndex = 0;
            while (auxiliaryIndex < list.size()) {
                MemberReference secondaryMemberReference = (MemberReference) list.get(additionalIndex);
                if (secondaryMemberReference.isEnabled()) {
                    secondaryMemberReference.processDataOutputStream(dataOutputStream);
                } else {
                    secondaryMemberReference.processDataOutputStream(secondaryDataOutputStream);
                }
                additionalIndex++;
                auxiliaryIndex = additionalIndex;
            }
            dataOutputStream.close();
            secondaryDataOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] secondaryByteArray = secondaryByteArrayOutputStream.toByteArray();
            int workingIndex = -1;
            int temporaryIndex = -1;
            if (byteArray.length > 2) {
                workingIndex = secondaryConstantPoolGen.addUtf8("RuntimeVisibleAnnotations");
            }
            if (secondaryByteArray.length > 2) {
                temporaryIndex = secondaryConstantPoolGen.addUtf8("RuntimeInvisibleAnnotations");
            }
            ArrayList arrayList = new ArrayList();
            if (byteArray.length > 2) {
                arrayList.add(new RuntimeVisibleAnnotationsAttribute(workingIndex, byteArray.length, new DataInputStream(new ByteArrayInputStream(byteArray)), secondaryConstantPoolGen.getConstantPool()));
            }
            if (secondaryByteArray.length > 2) {
                arrayList.add(new RuntimeInvisibleAnnotationsAttribute(temporaryIndex, secondaryByteArray.length, new DataInputStream(new ByteArrayInputStream(secondaryByteArray)), secondaryConstantPoolGen.getConstantPool()));
            }
            return (ClassFileAttribute[]) arrayList.toArray(new ClassFileAttribute[arrayList.size()]);
        } catch (IOException iOException) {
            System.err.println("IOException whilst processing annotations");
            iOException.printStackTrace();
            return null;
        }
    }

    public static ClassFileAttribute[] buildAttributeArrays(ConstantPoolGen secondaryConstantPoolGen, List[] listArr) throws java.io.IOException {
        int[] valueArray = new int[listArr.length];
        int index = 0;
        int[] secondaryValueArray = new int[listArr.length];
        int outputIndex = 0;
        try {
            int secondaryIndex = 0;
            int alternateIndex = 0;
            while (secondaryIndex < listArr.length) {
                List list = listArr[alternateIndex];
                if (list != null) {
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        if (((MemberReference) iterator.next()).isEnabled()) {
                            int auxiliaryIndex = alternateIndex;
                            index++;
                            valueArray[auxiliaryIndex] = valueArray[auxiliaryIndex] + 1;
                        } else {
                            int additionalIndex = alternateIndex;
                            outputIndex++;
                            secondaryValueArray[additionalIndex] = secondaryValueArray[additionalIndex] + 1;
                        }
                    }
                }
                alternateIndex++;
                secondaryIndex = alternateIndex;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(listArr.length);
            int workingIndex = 0;
            int temporaryIndex = 0;
            while (workingIndex < listArr.length) {
                dataOutputStream.writeShort(valueArray[temporaryIndex]);
                if (valueArray[temporaryIndex] > 0) {
                    for (MemberReference loopMemberReference : (List<MemberReference>) listArr[temporaryIndex]) {
                        if (loopMemberReference.isEnabled()) {
                            loopMemberReference.processDataOutputStream(dataOutputStream);
                        }
                    }
                }
                temporaryIndex++;
                workingIndex = temporaryIndex;
            }
            dataOutputStream.close();
            ByteArrayOutputStream secondaryByteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream secondaryDataOutputStream = new DataOutputStream(secondaryByteArrayOutputStream);
            secondaryDataOutputStream.writeByte(listArr.length);
            int candidateIndex = 0;
            int sourceIndex = 0;
            while (candidateIndex < listArr.length) {
                secondaryDataOutputStream.writeShort(secondaryValueArray[sourceIndex]);
                if (secondaryValueArray[sourceIndex] > 0) {
                    for (MemberReference secondaryMemberReference : (List<MemberReference>) listArr[sourceIndex]) {
                        if (!secondaryMemberReference.isEnabled()) {
                            secondaryMemberReference.processDataOutputStream(secondaryDataOutputStream);
                        }
                    }
                }
                sourceIndex++;
                candidateIndex = sourceIndex;
            }
            secondaryDataOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byte[] secondaryByteArray = secondaryByteArrayOutputStream.toByteArray();
            int targetIndex = index > 0 ? secondaryConstantPoolGen.addUtf8("RuntimeVisibleParameterAnnotations") : -1;
            int resultIndex = outputIndex > 0 ? secondaryConstantPoolGen.addUtf8("RuntimeInvisibleParameterAnnotations") : -1;
            ArrayList arrayList = new ArrayList();
            if (index > 0) {
                arrayList.add(new RuntimeVisibleParameterAnnotationsAttribute(targetIndex, byteArray.length, new DataInputStream(new ByteArrayInputStream(byteArray)), secondaryConstantPoolGen.getConstantPool()));
            }
            if (outputIndex > 0) {
                arrayList.add(new RuntimeInvisibleParameterAnnotationsAttribute(resultIndex, secondaryByteArray.length, new DataInputStream(new ByteArrayInputStream(secondaryByteArray)), secondaryConstantPoolGen.getConstantPool()));
            }
            return (ClassFileAttribute[]) arrayList.toArray(new ClassFileAttribute[arrayList.size()]);
        } catch (IOException iOException) {
            System.err.println("IOException whilst processing parameter annotations");
            iOException.printStackTrace();
            return null;
        }
    }

    public static final boolean checkBytes(byte[] secondaryBArr, byte[] alternateBArr) {
        int length = secondaryBArr.length;
        if (length != alternateBArr.length) {
            return false;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            if (secondaryBArr[secondaryIndex] != alternateBArr[secondaryIndex]) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return true;
    }

    public static short convertStringToValueValue(String text) {
        String lowerCase = text.toLowerCase(Locale.ENGLISH);
        short shortValue = 0;
        while (true) {
            short resultIndex = shortValue;
            if (shortValue >= BytecodeConstants.stringsList.length) {
                return (short) -1;
            }
            if (BytecodeConstants.stringsList[resultIndex].equals(lowerCase)) {
                return resultIndex;
            }
            shortValue = (short) (resultIndex + 1);
        }
    }
}
