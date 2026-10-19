package com.allatori.classfile.constpool;

import com.allatori.bytecode.instruction.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.allatori.classfile.model.IntHolder;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.naming.ClassName;


public class ConstantPoolGen implements Serializable {
    public Map entries;
    public Map classNameIndexes;
    public int value;
    public ConstantPoolEntry[] constantEntries;
    public Map stringConstantIndexes;
    public int valueValue;
    public Map entriesValue;
    public Map methodReferenceIndexes;
    public static final String TEXT = ":";
    public static final String TEXTValue = "#";
    public static final String TEXTEntry = "&";
    public static final String TEXTNode = "%";

    public int getValue(String text, String secondaryText, String alternateText) {
        IntHolder intHolder = (IntHolder) this.methodReferenceIndexes.get("" + text + ":" + secondaryText + ":" + alternateText);
        if (intHolder != null) {
            return intHolder.value;
        }
        return -1;
    }

    public int lookupClass(String text) {
        return addClass(text.replace('.', '/'));
    }

    public int getValue(String text) {
        IntHolder intHolder = (IntHolder) this.classNameIndexes.get(text.replace('.', '/'));
        if (intHolder != null) {
            return intHolder.value;
        }
        return -1;
    }

    public ConstantPoolEntry getConstant(int index) {
        return this.constantEntries[index];
    }

    public int convertMethodInfoToValue(MethodInfo secondaryMethodInfo) {
        return addInterfaceMethodref(secondaryMethodInfo.getStringValue(), secondaryMethodInfo.getName(), secondaryMethodInfo.getMemberName());
    }

    public void setConstant(int index, ConstantPoolEntry referenceBase) {
        this.constantEntries[index] = referenceBase;
    }

    public int convertMethodInfoToValueValue(MethodInfo secondaryMethodInfo) {
        return getValueValue(secondaryMethodInfo.getStringValue(), secondaryMethodInfo.getName(), secondaryMethodInfo.getMemberName());
    }

    public int computeValue(com.allatori.classfile.constpool.ConstantPoolEntry referenceBase, com.allatori.classfile.constpool.ConstantPoolGen secondaryConstantPoolGen) {
        ConstantPoolEntry[] c525Arr = secondaryConstantPoolGen.getConstantPool().getReferenceBases();
        switch (referenceBase.getValue()) {
            case 1:
                return addUtf8(((Utf8Constant) referenceBase).getUtf8Value());
            case 2:
            default:
                throw new RuntimeException("Unknown constant type " + referenceBase);
            case 3:
                return addInteger(((IntegerConstant) referenceBase).getValueInvokeInstruction());
            case 4:
                return addFloat(((FloatConstant) referenceBase).getValueInterfaceMethodref());
            case 5:
                return addLong(((LongConstant) referenceBase).getLongValue());
            case 6:
                return convertValueToValue(((DoubleConstant) referenceBase).getValueDoubleConstantPoolEntry());
            case 7:
                ClassConstant classConstantPoolEntry = (ClassConstant) referenceBase;
                Utf8Constant utf8Constant = (Utf8Constant) c525Arr[classConstantPoolEntry.getValueClassConstantPoolEntry()];
                return lookupClass(utf8Constant.getUtf8Value());
            case 8:
                StringConstant constantPoolStringEntry = (StringConstant) referenceBase;
                Utf8Constant secondaryUtf8Constant = (Utf8Constant) c525Arr[constantPoolStringEntry.getValueConstantPoolStringEntry2()];
                return addString(secondaryUtf8Constant.getUtf8Value());
            case 9:
            case 10:
            case 11:
                AbstractMemberReferenceConstant abstractMemberReferenceConstant = (AbstractMemberReferenceConstant) referenceBase;
                ClassConstant secondaryClassConstantPoolEntry = (ClassConstant) c525Arr[abstractMemberReferenceConstant.getClassIndex()];
                NameAndTypeConstant fieldReference = (NameAndTypeConstant) c525Arr[abstractMemberReferenceConstant.getNameAndTypeIndex()];
                String replace = ((Utf8Constant) c525Arr[secondaryClassConstantPoolEntry.getValueClassConstantPoolEntry()]).getUtf8Value().replace('/', '.');
                String text = ((Utf8Constant) c525Arr[fieldReference.getValueValue()]).getUtf8Value();
                String secondaryText = ((Utf8Constant) c525Arr[fieldReference.getValueFieldReference()]).getUtf8Value();
                switch (referenceBase.getValue()) {
                    case 9:
                        return addFieldref(replace, text, secondaryText);
                    case 10:
                        return addMethodref(replace, text, secondaryText);
                    case 11:
                        return addInterfaceMethodref(replace, text, secondaryText);
                    default:
                        throw new RuntimeException("Unknown constant type " + referenceBase);
                }
            case 12:
                NameAndTypeConstant secondaryFieldReference = (NameAndTypeConstant) referenceBase;
                Utf8Constant alternateUtf8Constant = (Utf8Constant) c525Arr[secondaryFieldReference.getValueValue()];
                Utf8Constant auxiliaryUtf8Constant = (Utf8Constant) c525Arr[secondaryFieldReference.getValueFieldReference()];
                return addNameAndType(alternateUtf8Constant.getUtf8Value(), auxiliaryUtf8Constant.getUtf8Value());
        }
    }

    public int convertMethodInfoToValueEntry(MethodInfo secondaryMethodInfo) {
        return getValue(secondaryMethodInfo.getStringValue(), secondaryMethodInfo.getName(), secondaryMethodInfo.getMemberName());
    }

    public int getValueValue(String text, String secondaryText, String alternateText) {
        IntHolder intHolder = (IntHolder) this.methodReferenceIndexes.get("" + text + "#" + secondaryText + "#" + alternateText);
        if (intHolder != null) {
            return intHolder.value;
        }
        return -1;
    }

    public ConstantPoolGen() {
        this.valueValue = 1024;
        this.constantEntries = new ConstantPoolEntry[this.valueValue];
        this.value = 1;
        this.stringConstantIndexes = new HashMap();
        this.classNameIndexes = new HashMap();
        this.entries = new HashMap();
        this.entriesValue = new HashMap();
        this.methodReferenceIndexes = new HashMap();
    }

    public int getValueEntry(String text) {
        IntHolder intHolder = (IntHolder) this.entries.get(text);
        if (intHolder != null) {
            return intHolder.value;
        }
        return -1;
    }

    public int convertClassNameToValue(ClassName secondaryClassName) {
        return lookupClass(secondaryClassName.getClassName());
    }

    public int convertMethodInfoToValueItem(MethodInfo secondaryMethodInfo) {
        return addMethodref(secondaryMethodInfo.getStringValue(), secondaryMethodInfo.getName(), secondaryMethodInfo.getMemberName());
    }

    public int lookupString(String text) {
        IntHolder intHolder = (IntHolder) this.stringConstantIndexes.get(text);
        if (intHolder != null) {
            return intHolder.value;
        }
        return -1;
    }

    public ParsedConstantPool buildImmutablePool() {
        ConstantPoolEntry[] c525Arr = new ConstantPoolEntry[this.value];
        System.arraycopy(this.constantEntries, 0, c525Arr, 0, this.value);
        return new ParsedConstantPool(c525Arr);
    }

    public int convertClassReferenceTypeToValue(ClassReferenceType classReferenceType) {
        return addClass(classReferenceType.getString());
    }

    public int getValueItem(String text, String secondaryText, String alternateText) {
        IntHolder intHolder = (IntHolder) this.methodReferenceIndexes.get("" + text + "&" + secondaryText + "&" + alternateText);
        if (intHolder != null) {
            return intHolder.value;
        }
        return -1;
    }

    public ConstantPoolGen(ParsedConstantPool secondaryParsedConstantPool) {
        this(secondaryParsedConstantPool.getReferenceBases());
    }

    public int getValue(String text, String secondaryText) {
        IntHolder intHolder = (IntHolder) this.entriesValue.get("" + text + "%" + secondaryText);
        if (intHolder != null) {
            return intHolder.value;
        }
        return -1;
    }

    public ParsedConstantPool getConstantPool() {
        return new ParsedConstantPool(this.constantEntries);
    }

    public int getLength() {
        return this.value;
    }

    public int addMethodref(String text, String secondaryText, String alternateText) {
        int resultIndex = getValue(text, secondaryText, alternateText);
        if (resultIndex != -1) {
            return resultIndex;
        }
        ensureCapacity();
        int secondaryIndex = addNameAndType(secondaryText, alternateText);
        int alternateIndex = lookupClass(text);
        int index = this.value;
        ConstantPoolEntry[] c525Arr = this.constantEntries;
        int auxiliaryIndex = this.value;
        this.value = auxiliaryIndex + 1;
        c525Arr[auxiliaryIndex] = new MethodrefConstant(alternateIndex, secondaryIndex);
        String string = "" + text + ":" + secondaryText + ":" + alternateText;
        if (!this.methodReferenceIndexes.containsKey(string)) {
            this.methodReferenceIndexes.put(string, new IntHolder(index));
        }
        return index;
    }

    public int addLong(long index) {
        int resultIndex = convertValueToValue(index);
        if (resultIndex != -1) {
            return resultIndex;
        }
        ensureCapacity();
        int secondaryIndex = this.value;
        this.constantEntries[this.value] = new LongConstant(index);
        this.value += 2;
        return secondaryIndex;
    }

    public ConstantPoolGen(ConstantPoolEntry[] c525Arr) {
        this.valueValue = 1024;
        this.constantEntries = new ConstantPoolEntry[this.valueValue];
        this.value = 1;
        this.stringConstantIndexes = new HashMap();
        this.classNameIndexes = new HashMap();
        this.entries = new HashMap();
        this.entriesValue = new HashMap();
        this.methodReferenceIndexes = new HashMap();
        if (c525Arr.length > this.valueValue) {
            this.valueValue = c525Arr.length;
            this.constantEntries = new ConstantPoolEntry[this.valueValue];
        }
        System.arraycopy(c525Arr, 0, this.constantEntries, 0, c525Arr.length);
        if (c525Arr.length > 0) {
            this.value = c525Arr.length;
        }
        int index = 1;
        int secondaryIndex = 1;
        while (index < this.value) {
            ConstantPoolEntry referenceBase = this.constantEntries[secondaryIndex];
            if (referenceBase instanceof StringConstant) {
                String secondaryText = ((Utf8Constant) this.constantEntries[((StringConstant) referenceBase).getValueConstantPoolStringEntry2()]).getUtf8Value();
                if (!this.stringConstantIndexes.containsKey(secondaryText)) {
                    this.stringConstantIndexes.put(secondaryText, new IntHolder(secondaryIndex));
                }
            } else if (referenceBase instanceof ClassConstant) {
                String alternateText = ((Utf8Constant) this.constantEntries[((ClassConstant) referenceBase).getValueClassConstantPoolEntry()]).getUtf8Value();
                if (!this.classNameIndexes.containsKey(alternateText)) {
                    this.classNameIndexes.put(alternateText, new IntHolder(secondaryIndex));
                }
            } else if (referenceBase instanceof NameAndTypeConstant) {
                NameAndTypeConstant fieldReference = (NameAndTypeConstant) referenceBase;
                String string = "" + ((Utf8Constant) this.constantEntries[fieldReference.getValueValue()]).getUtf8Value() + "%" + ((Utf8Constant) this.constantEntries[fieldReference.getValueFieldReference()]).getUtf8Value();
                if (!this.entriesValue.containsKey(string)) {
                    this.entriesValue.put(string, new IntHolder(secondaryIndex));
                }
            } else if (referenceBase instanceof Utf8Constant) {
                String auxiliaryText = ((Utf8Constant) referenceBase).getUtf8Value();
                if (!this.entries.containsKey(auxiliaryText)) {
                    this.entries.put(auxiliaryText, new IntHolder(secondaryIndex));
                }
            } else if (referenceBase instanceof AbstractMemberReferenceConstant) {
                AbstractMemberReferenceConstant abstractMemberReferenceConstant = (AbstractMemberReferenceConstant) referenceBase;
                ClassConstant classConstantPoolEntry = (ClassConstant) this.constantEntries[abstractMemberReferenceConstant.getClassIndex()];
                NameAndTypeConstant secondaryFieldReference = (NameAndTypeConstant) this.constantEntries[abstractMemberReferenceConstant.getNameAndTypeIndex()];
                String replace = ((Utf8Constant) this.constantEntries[classConstantPoolEntry.getValueClassConstantPoolEntry()]).getUtf8Value().replace('/', '.');
                String additionalText = ((Utf8Constant) this.constantEntries[secondaryFieldReference.getValueValue()]).getUtf8Value();
                String workingText = ((Utf8Constant) this.constantEntries[secondaryFieldReference.getValueFieldReference()]).getUtf8Value();
                String text = ":";
                if (referenceBase instanceof InterfaceMethodrefConstant) {
                    text = "#";
                } else if (referenceBase instanceof FieldrefConstant) {
                    text = "&";
                }
                String secondaryString = "" + replace + text + additionalText + text + workingText;
                if (!this.methodReferenceIndexes.containsKey(secondaryString)) {
                    this.methodReferenceIndexes.put(secondaryString, new IntHolder(secondaryIndex));
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public void ensureCapacity() {
        if (this.value + 3 >= this.valueValue) {
            ConstantPoolEntry[] c525Arr = this.constantEntries;
            this.valueValue *= 2;
            this.constantEntries = new ConstantPoolEntry[this.valueValue];
            System.arraycopy(c525Arr, 0, this.constantEntries, 0, this.value);
        }
    }

    public int addUtf8(String text) {
        int resultIndex = getValueEntry(text);
        if (resultIndex != -1) {
            return resultIndex;
        }
        ensureCapacity();
        int index = this.value;
        ConstantPoolEntry[] c525Arr = this.constantEntries;
        int secondaryIndex = this.value;
        this.value = secondaryIndex + 1;
        c525Arr[secondaryIndex] = new Utf8Constant(text);
        if (!this.entries.containsKey(text)) {
            this.entries.put(text, new IntHolder(index));
        }
        return index;
    }

    public int convertValueToValue(float secondaryFloatValue) {
        int floatToIntBits = Float.floatToIntBits(secondaryFloatValue);
        int index = 1;
        int resultIndex = 1;
        while (index < this.value) {
            if ((this.constantEntries[resultIndex] instanceof FloatConstant) && Float.floatToIntBits(((FloatConstant) this.constantEntries[resultIndex]).getValueInterfaceMethodref()) == floatToIntBits) {
                return resultIndex;
            }
            resultIndex++;
            index = resultIndex;
        }
        return -1;
    }

    public int addString(String text) {
        int resultIndex = lookupString(text);
        if (resultIndex != -1) {
            return resultIndex;
        }
        int secondaryIndex = addUtf8(text);
        ensureCapacity();
        StringConstant constantPoolStringEntry = new StringConstant(secondaryIndex);
        int index = this.value;
        ConstantPoolEntry[] c525Arr = this.constantEntries;
        int alternateIndex = this.value;
        this.value = alternateIndex + 1;
        c525Arr[alternateIndex] = constantPoolStringEntry;
        if (!this.stringConstantIndexes.containsKey(text)) {
            this.stringConstantIndexes.put(text, new IntHolder(index));
        }
        return index;
    }

    public int addDouble(double doubleValue) {
        long doubleToLongBits = Double.doubleToLongBits(doubleValue);
        int index = 1;
        int resultIndex = 1;
        while (index < this.value) {
            if ((this.constantEntries[resultIndex] instanceof DoubleConstant) && Double.doubleToLongBits(((DoubleConstant) this.constantEntries[resultIndex]).getValueDoubleConstantPoolEntry()) == doubleToLongBits) {
                return resultIndex;
            }
            resultIndex++;
            index = resultIndex;
        }
        return -1;
    }

    public int convertValueToValue(int secondaryIndex) {
        int outputIndex = -(-1);
        int alternateIndex = outputIndex;
        while (outputIndex < this.value) {
            if ((this.constantEntries[alternateIndex] instanceof IntegerConstant) && ((IntegerConstant) this.constantEntries[alternateIndex]).getValueInvokeInstruction() == secondaryIndex) {
                return alternateIndex;
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        return -1;
    }

    public int addFloat(float secondaryFloatValue) {
        int resultIndex = convertValueToValue(secondaryFloatValue);
        if (resultIndex != -1) {
            return resultIndex;
        }
        ensureCapacity();
        int index = this.value;
        ConstantPoolEntry[] c525Arr = this.constantEntries;
        int secondaryIndex = this.value;
        this.value = secondaryIndex + 1;
        c525Arr[secondaryIndex] = new FloatConstant(secondaryFloatValue);
        return index;
    }

    public int convertValueToValue(long auxiliaryIndex) {
        int additionalIndex = 1;
        int workingIndex = additionalIndex;
        while (additionalIndex < this.value) {
            if ((this.constantEntries[workingIndex] instanceof LongConstant) && ((LongConstant) this.constantEntries[workingIndex]).getLongValue() == auxiliaryIndex) {
                return workingIndex;
            }
            workingIndex++;
            additionalIndex = workingIndex;
        }
        return -1;
    }

    public int addInterfaceMethodref(String text, String secondaryText, String alternateText) {
        int resultIndex = getValueValue(text, secondaryText, alternateText);
        if (resultIndex != -1) {
            return resultIndex;
        }
        ensureCapacity();
        int secondaryIndex = lookupClass(text);
        int alternateIndex = addNameAndType(secondaryText, alternateText);
        int index = this.value;
        ConstantPoolEntry[] c525Arr = this.constantEntries;
        int auxiliaryIndex = this.value;
        this.value = auxiliaryIndex + 1;
        c525Arr[auxiliaryIndex] = new InterfaceMethodrefConstant(secondaryIndex, alternateIndex);
        String string = "" + text + "#" + secondaryText + "#" + alternateText;
        if (!this.methodReferenceIndexes.containsKey(string)) {
            this.methodReferenceIndexes.put(string, new IntHolder(index));
        }
        return index;
    }

    public int addClass(String text) {
        int resultIndex = getValue(text);
        if (resultIndex != -1) {
            return resultIndex;
        }
        ensureCapacity();
        ClassConstant classConstantPoolEntry = new ClassConstant(addUtf8(text));
        int index = this.value;
        ConstantPoolEntry[] c525Arr = this.constantEntries;
        int secondaryIndex = this.value;
        this.value = secondaryIndex + 1;
        c525Arr[secondaryIndex] = classConstantPoolEntry;
        if (!this.classNameIndexes.containsKey(text)) {
            this.classNameIndexes.put(text, new IntHolder(index));
        }
        return index;
    }

    public int addInteger(int index) {
        int resultIndex = convertValueToValue(index);
        if (resultIndex != -1) {
            return resultIndex;
        }
        ensureCapacity();
        int secondaryIndex = this.value;
        ConstantPoolEntry[] c525Arr = this.constantEntries;
        int alternateIndex = this.value;
        this.value = alternateIndex + 1;
        c525Arr[alternateIndex] = new IntegerConstant(index);
        return secondaryIndex;
    }

    public int convertValueToValue(double doubleValue) {
        int temporaryIndex = addDouble(doubleValue);
        if (temporaryIndex != -1) {
            return temporaryIndex;
        }
        ensureCapacity();
        int candidateIndex = this.value;
        this.constantEntries[this.value] = new DoubleConstant(doubleValue);
        this.value += 2;
        return candidateIndex;
    }

    public int addNameAndType(String text, String secondaryText) {
        int resultIndex = getValue(text, secondaryText);
        if (resultIndex != -1) {
            return resultIndex;
        }
        ensureCapacity();
        int secondaryIndex = addUtf8(text);
        int alternateIndex = addUtf8(secondaryText);
        int index = this.value;
        ConstantPoolEntry[] c525Arr = this.constantEntries;
        int auxiliaryIndex = this.value;
        this.value = auxiliaryIndex + 1;
        c525Arr[auxiliaryIndex] = new NameAndTypeConstant(secondaryIndex, alternateIndex);
        String string = "" + text + "%" + secondaryText;
        if (!this.entriesValue.containsKey(string)) {
            this.entriesValue.put(string, new IntHolder(index));
        }
        return index;
    }

    public int addFieldref(String text, String secondaryText, String alternateText) {
        int resultIndex = getValueItem(text, secondaryText, alternateText);
        if (resultIndex != -1) {
            return resultIndex;
        }
        ensureCapacity();
        int secondaryIndex = lookupClass(text);
        int alternateIndex = addNameAndType(secondaryText, alternateText);
        int index = this.value;
        ConstantPoolEntry[] c525Arr = this.constantEntries;
        int auxiliaryIndex = this.value;
        this.value = auxiliaryIndex + 1;
        c525Arr[auxiliaryIndex] = new FieldrefConstant(secondaryIndex, alternateIndex);
        String string = "" + text + "&" + secondaryText + "&" + alternateText;
        if (!this.methodReferenceIndexes.containsKey(string)) {
            this.methodReferenceIndexes.put(string, new IntHolder(index));
        }
        return index;
    }
}
