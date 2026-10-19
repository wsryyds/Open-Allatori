package com.allatori.classfile.model;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.writer.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.analysis.verifier.VerificationType;
import com.allatori.bytecode.model.InstructionNode;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.writer.ClassFileConstantPoolBuilder;
import com.allatori.classfile.writer.MethodWriter;

public class VerificationTypeSupport {
    public int[] flagValues;
    public int[] ints;
    public static final int VALUE_8388608 = 8388608;
    public static final int VALUE_4194306 = 4194306;
    public InstructionNode instructionNode;
    public static final int VALUE_12582912 = 12582912;
    public short value;
    public static final int VALUE_1048575 = 1048575;
    public int[] intsValue;
    public static final int VALUE_4194308 = 4194308;
    public static final int VALUE_62914560 = 62914560;
    public short valueValue;
    public int valueEntry;
    public int[] intsEntry;
    public static final int VALUE_4194307 = 4194307;
    public int[] intsNode;
    public static final int VALUE_4194305 = 4194305;
    public static final int VALUE_16777216 = 16777216;
    public static final int VALUE_4194309 = 4194309;

    public static String convertStringToString(String text) {
        return "Invalid descriptor fragment: " + text;
    }

    public static String convertStringToStringValue(String text) {
        return "[" + text;
    }

    public static int computeValue(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, String text) {
        return 8388608 | secondaryClassFileConstantPoolBuilder.getValueNode(text);
    }

    public static String convertStringToStringEntry(String text) {
        return "Invalid descriptor: " + text;
    }

    public final int getValue() {
        return this.ints.length;
    }

    public int convertValueToValue(int index) {
        if (this.intsNode == null || index >= this.intsNode.length) {
            return 20971520 | index;
        }
        int secondaryIndex = this.intsNode[index];
        int resultIndex = secondaryIndex;
        if (secondaryIndex == 0) {
            int alternateIndex = 20971520 | index;
            this.intsNode[index] = alternateIndex;
            resultIndex = alternateIndex;
        }
        return resultIndex;
    }

    public final void setFlagValues(VerificationTypeSupport secondaryAccessFlagConstants) {
        this.intsValue = secondaryAccessFlagConstants.intsValue;
        this.ints = secondaryAccessFlagConstants.ints;
        this.value = (short) 0;
        this.intsNode = secondaryAccessFlagConstants.intsNode;
        this.intsEntry = secondaryAccessFlagConstants.intsEntry;
        this.valueValue = secondaryAccessFlagConstants.valueValue;
        this.valueEntry = secondaryAccessFlagConstants.valueEntry;
        this.flagValues = secondaryAccessFlagConstants.flagValues;
    }

    public VerificationTypeSupport(InstructionNode secondaryInstructionNode) {
        this.instructionNode = secondaryInstructionNode;
    }

    public void setValueValue(int index) {
        if (this.valueValue >= index) {
            this.valueValue = (short) (this.valueValue - index);
        } else {
            this.value = (short) (this.value - (index - this.valueValue));
            this.valueValue = (short) 0;
        }
    }

    public final void setValueEntry(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, int index, Object[] objArr, int secondaryIndex, Object[] secondaryObjArr) {
        int alternateIndex = 0;
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < index) {
            int additionalIndex = alternateIndex;
            alternateIndex++;
            this.intsValue[additionalIndex] = computeValue(secondaryClassFileConstantPoolBuilder, objArr[auxiliaryIndex]);
            if (objArr[auxiliaryIndex] == OpcodeCategoryTable.VALUE_4Table || objArr[auxiliaryIndex] == OpcodeCategoryTable.VALUE_3Node) {
                this.intsValue[alternateIndex] = 4194304;
                alternateIndex++; // fix-loop-order: iinc 6,1 (off 57) precedes iastore (off 60); store uses pre-increment index
            }
            auxiliaryIndex++;
            outputIndex = auxiliaryIndex;
        }
        while (alternateIndex < this.intsValue.length) {
            int workingIndex = alternateIndex;
            alternateIndex++;
            this.intsValue[workingIndex] = 4194304;
        }
        int temporaryIndex = 0;
        int candidateIndex = 0;
        int sourceIndex = 0;
        while (candidateIndex < secondaryIndex) {
            if (secondaryObjArr[sourceIndex] == OpcodeCategoryTable.VALUE_4Table || secondaryObjArr[sourceIndex] == OpcodeCategoryTable.VALUE_3Node) {
                temporaryIndex++;
            }
            sourceIndex++;
            candidateIndex = sourceIndex;
        }
        this.ints = new int[secondaryIndex + temporaryIndex];
        int targetIndex = 0;
        int resultIndex = 0;
        int pendingIndex = 0;
        while (resultIndex < secondaryIndex) {
            int processedIndex = targetIndex;
            targetIndex++;
            this.ints[processedIndex] = computeValue(secondaryClassFileConstantPoolBuilder, secondaryObjArr[pendingIndex]);
            if (secondaryObjArr[pendingIndex] == OpcodeCategoryTable.VALUE_4Table || secondaryObjArr[pendingIndex] == OpcodeCategoryTable.VALUE_3Node) {
                this.ints[targetIndex] = 4194304;
                targetIndex++; // fix-loop-order: iinc 2,1 (off 202) precedes iastore (off 205); store uses pre-increment index
            }
            pendingIndex++;
            resultIndex = pendingIndex;
        }
        this.valueValue = (short) 0;
        this.valueEntry = 0;
    }

    public int setValueValue() {
        if (this.valueValue <= 0) {
            this.value = (short) (this.value - 1);
            return 25165824 | (-this.value);
        }
        int[] valueArray = this.intsEntry;
        short indexValueValue = (short) (this.valueValue - 1);
        this.valueValue = indexValueValue;
        return valueArray[indexValueValue];
    }

    public static int computeValue(ClassFileConstantPoolBuilder alternateClassFileConstantPoolBuilder, Object objectValue) {
        if (objectValue instanceof Integer) {
            return 4194304 | ((Integer) objectValue).intValue();
        }
        if (objectValue instanceof String) {
            return getVALUE_4194308(alternateClassFileConstantPoolBuilder, VerificationType.fromFieldDescriptor((String) objectValue).getDescriptor(), 0);
        }
        InstructionNode secondaryInstructionNode = (InstructionNode) objectValue;
        return (secondaryInstructionNode.valueItem & 4) != 0 ? 12582912 | alternateClassFileConstantPoolBuilder.getValueNode("", secondaryInstructionNode.valueEntry) : 16777216 | alternateClassFileConstantPoolBuilder.getValueNode("", secondaryInstructionNode);
    }

    public static int getVALUE_4194308(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, String text, int index) {
        int outputIndex;
        switch (text.charAt(index)) {
            case 'B':
            case 'C':
            case 'I':
            case 'S':
            case 'Z':
                return VALUE_4194305;
            case 'D':
                return VALUE_4194307;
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
                throw new IllegalArgumentException(convertStringToStringEntry(text.substring(index)));
            case 'F':
                return VALUE_4194306;
            case 'J':
                return VALUE_4194308;
            case 'L':
                return 8388608 | secondaryClassFileConstantPoolBuilder.getValueNode(text.substring(index + 1, text.length() - 1));
            case 'V':
                return 0;
            case '[':
                int secondaryIndex = index + 1;
                while (text.charAt(secondaryIndex) == '[') {
                    secondaryIndex++;
                }
                switch (text.charAt(secondaryIndex)) {
                    case 'B':
                        outputIndex = 4194314;
                        break;
                    case 'C':
                        outputIndex = 4194315;
                        break;
                    case 'D':
                        outputIndex = 4194307;
                        break;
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
                    case 'V':
                    case 'W':
                    case 'X':
                    case 'Y':
                    default:
                        throw new IllegalArgumentException(convertStringToString(text.substring(secondaryIndex)));
                    case 'F':
                        outputIndex = 4194306;
                        break;
                    case 'I':
                        outputIndex = 4194305;
                        break;
                    case 'J':
                        outputIndex = 4194308;
                        break;
                    case 'L':
                        outputIndex = 8388608 | secondaryClassFileConstantPoolBuilder.getValueNode(text.substring(secondaryIndex + 1, text.length() - 1));
                        break;
                    case 'S':
                        outputIndex = 4194316;
                        break;
                    case 'Z':
                        outputIndex = 4194313;
                        break;
                }
                return ((secondaryIndex - index) << 26) | outputIndex;
        }
    }

    public void processClassFileConstantPoolBuilder(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, String text) {
        int secondaryIndex = getVALUE_4194308(secondaryClassFileConstantPoolBuilder, text, text.charAt(0) == '(' ? VerificationType.findParameterListEnd(text) : 0);
        if (secondaryIndex != 0) {
            setValueTable(secondaryIndex);
            if (secondaryIndex != 4194308 && secondaryIndex != 4194307) {
                return;
            }
            setValueTable(4194304);
        }
    }

    public void setIntsNode(int index, int secondaryIndex) {
        if (this.intsNode == null) {
            this.intsNode = new int[10];
        }
        int length = this.intsNode.length;
        if (index >= length) {
            int[] secondaryIntsNode = new int[Math.max(index + 1, 2 * length)];
            System.arraycopy(this.intsNode, 0, secondaryIntsNode, 0, length);
            this.intsNode = secondaryIntsNode;
        }
        this.intsNode[index] = secondaryIndex;
    }

    public final void setInts(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, int index, String text, int secondaryIndex) {
        int alternateIndex = 0;
        this.intsValue = new int[secondaryIndex];
        this.ints = new int[alternateIndex];
        int auxiliaryIndex = alternateIndex;
        if ((index & 8) == 0) {
            if ((index & 262144) == 0) {
                int[] valueArray = this.intsValue;
                valueArray[auxiliaryIndex] = 8388608 | secondaryClassFileConstantPoolBuilder.getValueNode(secondaryClassFileConstantPoolBuilder.getClassName());
                auxiliaryIndex++; // fix-loop-order: iinc 0,1 (off 49) precedes iastore (off 59); store uses pre-increment index
            } else {
                int[] secondaryValueArray = this.intsValue;
                secondaryValueArray[auxiliaryIndex] = 4194310;
                auxiliaryIndex++; // fix-loop-order: iinc 0,1 (off 71) precedes iastore (off 74); store uses pre-increment index
            }
        }
        VerificationType[] verifierErrorCodesArray = VerificationType.parseParameterTypes(text);
        int length = verifierErrorCodesArray.length;
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < length) {
            int workingIndex = getVALUE_4194308(secondaryClassFileConstantPoolBuilder, verifierErrorCodesArray[additionalIndex].getDescriptor(), 0);
            int[] alternateValueArray = this.intsValue;
            int temporaryIndex = auxiliaryIndex;
            auxiliaryIndex++;
            alternateValueArray[temporaryIndex] = workingIndex;
            if (workingIndex == 4194308 || workingIndex == 4194307) {
                int[] auxiliaryValueArray = this.intsValue;
                auxiliaryValueArray[auxiliaryIndex] = 4194304;
                auxiliaryIndex++; // fix-loop-order: iinc 0,1 (off 143) precedes iastore (off 146); store uses pre-increment index
            }
            additionalIndex++;
            outputIndex = additionalIndex;
        }
        while (auxiliaryIndex < secondaryIndex) {
            int[] additionalValueArray = this.intsValue;
            int candidateIndex = auxiliaryIndex;
            auxiliaryIndex++;
            additionalValueArray[candidateIndex] = 4194304;
        }
    }

    public void setValueTable(int index) {
        if (this.intsEntry == null) {
            this.intsEntry = new int[10];
        }
        int length = this.intsEntry.length;
        if (this.valueValue >= length) {
            int[] secondaryIntsEntry = new int[Math.max(this.valueValue + 1, 2 * length)];
            System.arraycopy(this.intsEntry, 0, secondaryIntsEntry, 0, length);
            this.intsEntry = secondaryIntsEntry;
        }
        int[] valueArray = this.intsEntry;
        short secondaryIndex = this.valueValue;
        this.valueValue = (short) (secondaryIndex + 1);
        valueArray[secondaryIndex] = index;
        short secondaryValueTable = (short) (this.value + this.valueValue);
        if (secondaryValueTable > this.instructionNode.valueTable) {
            this.instructionNode.valueTable = secondaryValueTable;
        }
    }

    public void processString(String text) {
        char charAt = text.charAt(0);
        if (charAt == '(') {
            setValueValue((VerificationType.computeParameterSlotSummary(text) >> 2) - 1);
        } else if (charAt != 'J' && charAt != 'D') {
            setValueValue(1);
        } else {
            setValueValue(2);
        }
    }

    public int computeValue(ClassFileConstantPoolBuilder auxiliaryClassFileConstantPoolBuilder, int index) {
        if (index == 4194310 || (index & (-4194304)) == 12582912 || (index & (-4194304)) == 16777216) {
            int outputIndex = 0;
            int secondaryIndex = 0;
            while (outputIndex < this.valueEntry) {
                int alternateIndex = this.flagValues[secondaryIndex];
                int auxiliaryIndex = alternateIndex;
                int additionalIndex = alternateIndex & (-67108864);
                int workingIndex = auxiliaryIndex & VALUE_62914560;
                int temporaryIndex = auxiliaryIndex & VALUE_1048575;
                if (workingIndex == 20971520) {
                    auxiliaryIndex = additionalIndex + this.intsValue[temporaryIndex];
                } else if (workingIndex == 25165824) {
                    auxiliaryIndex = additionalIndex + this.ints[this.ints.length - temporaryIndex];
                }
                if (index == auxiliaryIndex) {
                    return index == 4194310 ? 8388608 | auxiliaryClassFileConstantPoolBuilder.getValueNode(auxiliaryClassFileConstantPoolBuilder.getClassName()) : 8388608 | auxiliaryClassFileConstantPoolBuilder.getValueNode(auxiliaryClassFileConstantPoolBuilder.convertValueToMappingLogEntryValue(index & VALUE_1048575).string);
                }
                secondaryIndex++;
                outputIndex = secondaryIndex;
            }
        }
        return index;
    }

    public void setValueEntry(int index) {
        if (this.flagValues == null) {
            this.flagValues = new int[2];
        }
        int length = this.flagValues.length;
        if (this.valueEntry >= length) {
            int[] secondaryFlagValues = new int[Math.max(this.valueEntry + 1, 2 * length)];
            System.arraycopy(this.flagValues, 0, secondaryFlagValues, 0, length);
            this.flagValues = secondaryFlagValues;
        }
        int[] valueArray = this.flagValues;
        int secondaryIndex = this.valueEntry;
        this.valueEntry = secondaryIndex + 1;
        valueArray[secondaryIndex] = index;
    }

    public void processValue(int index, int secondaryIndex, ConstantPoolCacheEntry mappingLogEntry, ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder) {
        switch (index) {
            case 0:
            case 116:
            case 117:
            case 118:
            case 119:
            case 145:
            case 146:
            case 147:
            case 167:
            case 177:
                return;
            case 1:
                setValueTable(VALUE_4194309);
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16:
            case 17:
            case 21:
                setValueTable(VALUE_4194305);
                return;
            case 9:
            case 10:
            case 22:
                setValueTable(VALUE_4194308);
                setValueTable(4194304);
                return;
            case 11:
            case 12:
            case 13:
            case 23:
                setValueTable(VALUE_4194306);
                return;
            case 14:
            case 15:
            case 24:
                setValueTable(VALUE_4194307);
                setValueTable(4194304);
                return;
            case 18:
                switch (mappingLogEntry.value) {
                    case 3:
                        setValueTable(VALUE_4194305);
                        return;
                    case 4:
                        setValueTable(VALUE_4194306);
                        return;
                    case 5:
                        setValueTable(VALUE_4194308);
                        setValueTable(4194304);
                        return;
                    case 6:
                        setValueTable(VALUE_4194307);
                        setValueTable(4194304);
                        return;
                    case 7:
                        setValueTable(8388608 | secondaryClassFileConstantPoolBuilder.getValueNode("java/lang/Class"));
                        return;
                    case 8:
                        setValueTable(8388608 | secondaryClassFileConstantPoolBuilder.getValueNode("java/lang/String"));
                        return;
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    default:
                        throw new AssertionError();
                    case 15:
                        setValueTable(8388608 | secondaryClassFileConstantPoolBuilder.getValueNode("java/lang/invoke/MethodHandle"));
                        return;
                    case 16:
                        setValueTable(8388608 | secondaryClassFileConstantPoolBuilder.getValueNode("java/lang/invoke/MethodType"));
                        return;
                    case 17:
                        processClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, mappingLogEntry.string);
                        return;
                }
            case 19:
            case 20:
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
            case 196:
            default:
                throw new IllegalArgumentException();
            case 25:
                setValueTable(convertValueToValue(secondaryIndex));
                return;
            case 46:
            case 51:
            case 52:
            case 53:
            case 96:
            case 100:
            case 104:
            case 108:
            case 112:
            case 120:
            case 122:
            case 124:
            case 126:
            case 128:
            case 130:
            case 136:
            case 142:
            case 149:
            case 150:
                setValueValue(2);
                setValueTable(VALUE_4194305);
                return;
            case 47:
            case 143:
                setValueValue(2);
                setValueTable(VALUE_4194308);
                setValueTable(4194304);
                return;
            case 48:
            case 98:
            case 102:
            case 106:
            case 110:
            case 114:
            case 137:
            case 144:
                setValueValue(2);
                setValueTable(VALUE_4194306);
                return;
            case 49:
            case 138:
                setValueValue(2);
                setValueTable(VALUE_4194307);
                setValueTable(4194304);
                return;
            case 50:
                setValueValue(1);
                int alternateIndex = setValueValue();
                setValueTable(alternateIndex == 4194309 ? alternateIndex : (-67108864) + alternateIndex);
                return;
            case 54:
            case 56:
            case 58:
                setIntsNode(secondaryIndex, setValueValue());
                if (secondaryIndex > 0) {
                    int auxiliaryIndex = convertValueToValue(secondaryIndex - 1);
                    if (auxiliaryIndex == 4194308 || auxiliaryIndex == 4194307) {
                        setIntsNode(secondaryIndex - 1, 4194304);
                        return;
                    } else {
                        if ((auxiliaryIndex & VALUE_62914560) == 20971520 || (auxiliaryIndex & VALUE_62914560) == 25165824) {
                            setIntsNode(secondaryIndex - 1, auxiliaryIndex | 1048576);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 55:
            case 57:
                setValueValue(1);
                setIntsNode(secondaryIndex, setValueValue());
                setIntsNode(secondaryIndex + 1, 4194304);
                if (secondaryIndex > 0) {
                    int additionalIndex = convertValueToValue(secondaryIndex - 1);
                    if (additionalIndex == 4194308 || additionalIndex == 4194307) {
                        setIntsNode(secondaryIndex - 1, 4194304);
                        return;
                    } else {
                        if ((additionalIndex & VALUE_62914560) == 20971520 || (additionalIndex & VALUE_62914560) == 25165824) {
                            setIntsNode(secondaryIndex - 1, additionalIndex | 1048576);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 79:
            case 81:
            case 83:
            case 84:
            case 85:
            case 86:
                setValueValue(3);
                return;
            case 80:
            case 82:
                setValueValue(4);
                return;
            case 87:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 170:
            case 171:
            case 172:
            case 174:
            case 176:
            case 191:
            case 194:
            case 195:
            case 198:
            case 199:
                setValueValue(1);
                return;
            case 88:
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 173:
            case 175:
                setValueValue(2);
                return;
            case 89:
                int workingIndex = setValueValue();
                setValueTable(workingIndex);
                setValueTable(workingIndex);
                return;
            case 90:
                int temporaryIndex = setValueValue();
                int candidateIndex = setValueValue();
                setValueTable(temporaryIndex);
                setValueTable(candidateIndex);
                setValueTable(temporaryIndex);
                return;
            case 91:
                int sourceIndex = setValueValue();
                int targetIndex = setValueValue();
                int resultIndex = setValueValue();
                setValueTable(sourceIndex);
                setValueTable(resultIndex);
                setValueTable(targetIndex);
                setValueTable(sourceIndex);
                return;
            case 92:
                int pendingIndex = setValueValue();
                int processedIndex = setValueValue();
                setValueTable(processedIndex);
                setValueTable(pendingIndex);
                setValueTable(processedIndex);
                setValueTable(pendingIndex);
                return;
            case 93:
                int resolvedIndex = setValueValue();
                int fallbackIndex = setValueValue();
                int backupIndex = setValueValue();
                setValueTable(fallbackIndex);
                setValueTable(resolvedIndex);
                setValueTable(backupIndex);
                setValueTable(fallbackIndex);
                setValueTable(resolvedIndex);
                return;
            case 94:
                int spareIndex = setValueValue();
                int finalIndex = setValueValue();
                int outerIndex = setValueValue();
                int innerIndex = setValueValue();
                setValueTable(finalIndex);
                setValueTable(spareIndex);
                setValueTable(innerIndex);
                setValueTable(outerIndex);
                setValueTable(finalIndex);
                setValueTable(spareIndex);
                return;
            case 95:
                int parentIndex = setValueValue();
                int childIndex = setValueValue();
                setValueTable(parentIndex);
                setValueTable(childIndex);
                return;
            case 97:
            case 101:
            case 105:
            case 109:
            case 113:
            case 127:
            case 129:
            case 131:
                setValueValue(4);
                setValueTable(VALUE_4194308);
                setValueTable(4194304);
                return;
            case 99:
            case 103:
            case 107:
            case 111:
            case 115:
                setValueValue(4);
                setValueTable(VALUE_4194307);
                setValueTable(4194304);
                return;
            case 121:
            case 123:
            case 125:
                setValueValue(3);
                setValueTable(VALUE_4194308);
                setValueTable(4194304);
                return;
            case 132:
                setIntsNode(secondaryIndex, VALUE_4194305);
                return;
            case 133:
            case 140:
                setValueValue(1);
                setValueTable(VALUE_4194308);
                setValueTable(4194304);
                return;
            case 134:
                setValueValue(1);
                setValueTable(VALUE_4194306);
                return;
            case 135:
            case 141:
                setValueValue(1);
                setValueTable(VALUE_4194307);
                setValueTable(4194304);
                return;
            case 139:
            case 190:
            case 193:
                setValueValue(1);
                setValueTable(VALUE_4194305);
                return;
            case 148:
            case 151:
            case 152:
                setValueValue(4);
                setValueTable(VALUE_4194305);
                return;
            case 168:
            case 169:
                throw new IllegalArgumentException("JSR/RET are not supported with computeFrames option");
            case 178:
                processClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, mappingLogEntry.string);
                return;
            case 179:
                processString(mappingLogEntry.string);
                return;
            case 180:
                setValueValue(1);
                processClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, mappingLogEntry.string);
                return;
            case 181:
                processString(mappingLogEntry.string);
                setValueValue();
                return;
            case 182:
            case 183:
            case 184:
            case 185:
                processString(mappingLogEntry.string);
                if (index != 184) {
                    int originalIndex = setValueValue();
                    if (index == 183 && mappingLogEntry.stringEntry.charAt(0) == '<') {
                        setValueEntry(originalIndex);
                    }
                }
                processClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, mappingLogEntry.string);
                return;
            case 186:
                processString(mappingLogEntry.string);
                processClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, mappingLogEntry.string);
                return;
            case 187:
                setValueTable(12582912 | secondaryClassFileConstantPoolBuilder.getValueNode(mappingLogEntry.string, secondaryIndex));
                return;
            case 188:
                setValueValue();
                switch (secondaryIndex) {
                    case 4:
                        setValueTable(71303177);
                        return;
                    case 5:
                        setValueTable(71303179);
                        return;
                    case 6:
                        setValueTable(71303170);
                        return;
                    case 7:
                        setValueTable(71303171);
                        return;
                    case 8:
                        setValueTable(71303178);
                        return;
                    case 9:
                        setValueTable(71303180);
                        return;
                    case 10:
                        setValueTable(71303169);
                        return;
                    case 11:
                        setValueTable(71303172);
                        return;
                    default:
                        throw new IllegalArgumentException();
                }
            case 189:
                String text = mappingLogEntry.string;
                setValueValue();
                if (text.charAt(0) == '[') {
                    processClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, convertStringToStringValue(text));
                    return;
                } else {
                    setValueTable(75497472 | secondaryClassFileConstantPoolBuilder.getValueNode(text));
                    return;
                }
            case 192:
                String secondaryText = mappingLogEntry.string;
                setValueValue();
                if (secondaryText.charAt(0) == '[') {
                    processClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, secondaryText);
                    return;
                } else {
                    setValueTable(8388608 | secondaryClassFileConstantPoolBuilder.getValueNode(secondaryText));
                    return;
                }
            case 197:
                setValueValue(secondaryIndex);
                processClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, mappingLogEntry.string);
                return;
        }
    }

    public static boolean checkClassFileConstantPoolBuilder(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, int index, int[] valueArray, int secondaryIndex) {
        int min;
        int alternateIndex;
        int auxiliaryIndex = valueArray[secondaryIndex];
        if (auxiliaryIndex == index) {
            return false;
        }
        int additionalIndex = index;
        if ((index & 67108863) == 4194309) {
            if (auxiliaryIndex == 4194309) {
                return false;
            }
            additionalIndex = 4194309;
        }
        if (auxiliaryIndex == 0) {
            valueArray[secondaryIndex] = additionalIndex;
            return true;
        }
        if ((auxiliaryIndex & (-67108864)) == 0 && (auxiliaryIndex & VALUE_62914560) != 8388608) {
            if (auxiliaryIndex == 4194309) {
                alternateIndex = ((additionalIndex & (-67108864)) != 0 || (additionalIndex & VALUE_62914560) == 8388608) ? additionalIndex : 4194304;
                min = alternateIndex;
            } else {
                min = 4194304;
                alternateIndex = 4194304;
            }
        } else {
            if (additionalIndex == 4194309) {
                return false;
            }
            if ((additionalIndex & (-4194304)) == (auxiliaryIndex & (-4194304))) {
                if ((auxiliaryIndex & VALUE_62914560) == 8388608) {
                    min = (additionalIndex & (-67108864)) | VALUE_8388608 | secondaryClassFileConstantPoolBuilder.getValueEntry(additionalIndex & VALUE_1048575, auxiliaryIndex & VALUE_1048575);
                    alternateIndex = min;
                } else {
                    min = ((-67108864) + (additionalIndex & (-67108864))) | VALUE_8388608 | secondaryClassFileConstantPoolBuilder.getValueNode("java/lang/Object");
                    alternateIndex = min;
                }
            } else if ((additionalIndex & (-67108864)) != 0 || (additionalIndex & VALUE_62914560) == 8388608) {
                int workingIndex = additionalIndex & (-67108864);
                int temporaryIndex = workingIndex;
                if (workingIndex != 0 && (additionalIndex & VALUE_62914560) != 8388608) {
                    temporaryIndex = (-67108864) + temporaryIndex;
                }
                int candidateIndex = auxiliaryIndex & (-67108864);
                int sourceIndex = candidateIndex;
                if (candidateIndex != 0 && (auxiliaryIndex & VALUE_62914560) != 8388608) {
                    sourceIndex = (-67108864) + sourceIndex;
                }
                min = Math.min(temporaryIndex, sourceIndex) | VALUE_8388608 | secondaryClassFileConstantPoolBuilder.getValueNode("java/lang/Object");
                alternateIndex = min;
            } else {
                min = 4194304;
                alternateIndex = 4194304;
            }
        }
        if (min == auxiliaryIndex) {
            return false;
        }
        valueArray[secondaryIndex] = alternateIndex;
        return true;
    }

    public int computeValue(int resultIndex, int candidateIndex) {
        int sourceIndex = resultIndex & (-67108864);
        int targetIndex = resultIndex & VALUE_62914560;
        if (targetIndex == 20971520) {
            int pendingIndex = sourceIndex + this.intsValue[resultIndex & VALUE_1048575];
            if ((resultIndex & 1048576) != 0 && (pendingIndex == 4194308 || pendingIndex == 4194307)) {
                pendingIndex = 4194304;
            }
            return pendingIndex;
        }
        if (targetIndex != 25165824) {
            return resultIndex;
        }
        int processedIndex = sourceIndex + this.ints[candidateIndex - (resultIndex & VALUE_1048575)];
        if ((resultIndex & 1048576) != 0 && (processedIndex == 4194308 || processedIndex == 4194307)) {
            processedIndex = 4194304;
        }
        return processedIndex;
    }

    public final boolean setInts(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, VerificationTypeSupport secondaryAccessFlagConstants, int index) {
        int secondaryIndex;
        int outputIndex = 0;
        int length = this.intsValue.length;
        int secondaryLength = this.ints.length;
        if (secondaryAccessFlagConstants.intsValue == null) {
            secondaryAccessFlagConstants.intsValue = new int[length];
            outputIndex = -(-1);
        }
        int alternateIndex = 0;
        int auxiliaryIndex = 0;
        while (alternateIndex < length) {
            int additionalIndex = (this.intsNode == null || auxiliaryIndex >= this.intsNode.length || (secondaryIndex = this.intsNode[auxiliaryIndex]) == 0) ? this.intsValue[auxiliaryIndex] : computeValue(secondaryIndex, secondaryLength);
            if (this.flagValues != null) {
                additionalIndex = computeValue(secondaryClassFileConstantPoolBuilder, additionalIndex);
            }
            int workingIndex = auxiliaryIndex;
            auxiliaryIndex++;
            outputIndex |= checkClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, additionalIndex, secondaryAccessFlagConstants.intsValue, workingIndex) ? 1 : 0;
            alternateIndex = auxiliaryIndex;
        }
        if (index <= 0) {
            int alternateLength = this.ints.length + this.value;
            if (secondaryAccessFlagConstants.ints == null) {
                secondaryAccessFlagConstants.ints = new int[alternateLength + this.valueValue];
                outputIndex = 1;
            }
            int temporaryIndex = 0;
            int candidateIndex = 0;
            while (temporaryIndex < alternateLength) {
                int sourceIndex = this.ints[candidateIndex];
                if (this.flagValues != null) {
                    sourceIndex = computeValue(secondaryClassFileConstantPoolBuilder, sourceIndex);
                }
                int targetIndex = candidateIndex;
                candidateIndex++;
                outputIndex |= checkClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, sourceIndex, secondaryAccessFlagConstants.ints, targetIndex) ? 1 : 0;
                temporaryIndex = candidateIndex;
            }
            int resultIndex = 0;
            int pendingIndex = 0;
            while (resultIndex < this.valueValue) {
                int computedIndex = computeValue(this.intsEntry[pendingIndex], secondaryLength);
                if (this.flagValues != null) {
                    computedIndex = computeValue(secondaryClassFileConstantPoolBuilder, computedIndex);
                }
                int processedIndex = alternateLength + pendingIndex;
                pendingIndex++;
                outputIndex |= checkClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, computedIndex, secondaryAccessFlagConstants.ints, processedIndex) ? 1 : 0;
                resultIndex = pendingIndex;
            }
            return outputIndex != 0;
        }
        int resolvedIndex = 0;
        int fallbackIndex = 0;
        while (resolvedIndex < length) {
            int backupIndex = fallbackIndex;
            outputIndex |= checkClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, this.intsValue[fallbackIndex], secondaryAccessFlagConstants.intsValue, backupIndex) ? 1 : 0;
            fallbackIndex++; // fix-loop-order: iload_0/iaload (off 180-181) and checkClassFileConstantPoolBuilder index (off 186) precede iinc 0,1 (off 187)
            resolvedIndex = fallbackIndex;
        }
        if (secondaryAccessFlagConstants.ints == null) {
            secondaryAccessFlagConstants.ints = new int[1];
            outputIndex = 1;
        }
        return (outputIndex | (checkClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, index, secondaryAccessFlagConstants.ints, 0) ? 1 : 0)) != 0;
    }

    public final void processMethodWriter(MethodWriter methodWriter) {
        int[] valueArray = this.intsValue;
        int index = 0;
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (secondaryIndex < valueArray.length) {
            int alternateIndex = valueArray[secondaryIndex];
            secondaryIndex += (alternateIndex == 4194308 || alternateIndex == 4194307) ? 2 : 1;
            if (alternateIndex == 4194304) {
                outputIndex++;
            } else {
                index += outputIndex + 1;
                outputIndex = 0;
            }
        }
        int[] secondaryValueArray = this.ints;
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        int workingIndex = 0;
        while (additionalIndex < secondaryValueArray.length) {
            int temporaryIndex = secondaryValueArray[workingIndex];
            auxiliaryIndex++;
            workingIndex += (temporaryIndex == 4194308 || temporaryIndex == 4194307) ? 2 : 1;
            additionalIndex = workingIndex;
        }
        int candidateIndex = methodWriter.setIntsNode(this.instructionNode.valueEntry, index, auxiliaryIndex);
        int sourceIndex = 0;
        int targetIndex = index;
        while (true) {
            index--;
            if (targetIndex <= 0) {
                break;
            }
            int resultIndex = valueArray[sourceIndex];
            sourceIndex += (resultIndex == 4194308 || resultIndex == 4194307) ? 2 : 1;
            methodWriter.processValue(candidateIndex, resultIndex);
            targetIndex = index;
            candidateIndex++;
        }
        int pendingIndex = 0;
        int processedIndex = auxiliaryIndex;
        while (true) {
            auxiliaryIndex--;
            if (processedIndex <= 0) {
                methodWriter.setIntsNode();
                return;
            }
            int resolvedIndex = secondaryValueArray[pendingIndex];
            pendingIndex += (resolvedIndex == 4194308 || resolvedIndex == 4194307) ? 2 : 1;
            methodWriter.processValue(candidateIndex, resolvedIndex);
            processedIndex = auxiliaryIndex;
            candidateIndex++;
        }
    }

    public static void processClassFileConstantPoolBuilder(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, int index, ClassFileByteBuffer secondaryClassFileByteBuffer) {
        int secondaryIndex = (index & (-67108864)) >> 26;
        int alternateIndex = secondaryIndex;
        if (secondaryIndex == 0) {
            int auxiliaryIndex = index & VALUE_1048575;
            switch (index & VALUE_62914560) {
                case 4194304:
                    secondaryClassFileByteBuffer.writeU1(auxiliaryIndex);
                    return;
                case VALUE_8388608 /* 8388608 */:
                    secondaryClassFileByteBuffer.writeU1(7).writeU2(secondaryClassFileConstantPoolBuilder.newClassConstant(secondaryClassFileConstantPoolBuilder.convertValueToMappingLogEntryValue(auxiliaryIndex).string).valueNode);
                    return;
                case VALUE_12582912 /* 12582912 */:
                    secondaryClassFileByteBuffer.writeU1(8).writeU2((int) secondaryClassFileConstantPoolBuilder.convertValueToMappingLogEntryValue(auxiliaryIndex).valueValue);
                    return;
                case VALUE_16777216 /* 16777216 */:
                    secondaryClassFileByteBuffer.writeU1(8);
                    secondaryClassFileConstantPoolBuilder.getConstantObject(auxiliaryIndex).processClassFileByteBuffer(secondaryClassFileByteBuffer);
                    return;
                default:
                    throw new AssertionError();
            }
        }
        StringBuilder sb = new StringBuilder();
        int outputIndex = alternateIndex;
        while (true) {
            alternateIndex--;
            if (outputIndex <= 0) {
                break;
            }
            outputIndex = alternateIndex;
            sb.append('[');
        }
        if ((index & VALUE_62914560) != 8388608) {
            switch (index & VALUE_1048575) {
                case 1:
                    sb.append('I');
                    break;
                case 2:
                    sb.append('F');
                    break;
                case 3:
                    sb.append('D');
                    break;
                case 4:
                    sb.append('J');
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                default:
                    throw new AssertionError();
                case 9:
                    sb.append('Z');
                    break;
                case 10:
                    sb.append('B');
                    break;
                case 11:
                    sb.append('C');
                    break;
                case 12:
                    sb.append('S');
                    break;
            }
        } else {
            sb.append('L').append(secondaryClassFileConstantPoolBuilder.convertValueToMappingLogEntryValue(index & VALUE_1048575).string).append(';');
        }
        secondaryClassFileByteBuffer.writeU1(7).writeU2(secondaryClassFileConstantPoolBuilder.newClassConstant(sb.toString()).valueNode);
    }
}
