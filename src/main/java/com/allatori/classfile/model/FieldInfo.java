package com.allatori.classfile.model;

import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import com.allatori.classfile.attribute.SignatureAttribute;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.attribute.annotation.AnnotationsAttributeBase;
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;



public abstract class FieldInfo extends AccessFlags implements Cloneable, ClassFileElement {
    public boolean enabled;
    public ParsedConstantPool constantPool;
    public int value;
    public String string;
    public int valueValue;
    public ClassFileAnnotation[] constantEntries;
    public ClassFileAttribute[] attributes;
    public int valueEntry;
    public boolean enabledValue;

    public final int getValueEntry() {
        return this.valueEntry;
    }

    public final void setConstantPool(ParsedConstantPool secondaryConstantPool) {
        this.constantPool = secondaryConstantPool;
    }

    public final String getString() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.valueEntry, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public final ClassFileAttribute[] getAttributes() {
        return this.attributes;
    }

    public FieldInfo(FieldInfo fieldInfo) {
        this(fieldInfo.getAccessFlags(), fieldInfo.getValueEntry(), fieldInfo.getValue(), fieldInfo.getAttributes(), fieldInfo.getConstantPool());
    }

    public final void setValueEntry(int index) {
        this.valueEntry = index;
    }

    public void setConstantEntries(ClassFileAnnotation classFileAnnotation) {
        setEnabled();
        int length = this.constantEntries.length;
        ClassFileAnnotation[] c198Arr = new ClassFileAnnotation[length + 1];
        System.arraycopy(this.constantEntries, 0, c198Arr, 0, length);
        c198Arr[length] = classFileAnnotation;
        this.constantEntries = c198Arr;
    }

    public FieldInfo(int index, int secondaryValueEntry, int secondaryValue, ClassFileAttribute[] c349Arr, ParsedConstantPool secondaryConstantPool) {
        this.string = null;
        this.enabledValue = false;
        this.enabled = true;
        this.accessFlags = index;
        this.valueEntry = secondaryValueEntry;
        this.value = secondaryValue;
        this.constantPool = secondaryConstantPool;
        setValueValue(c349Arr);
    }

    public FieldInfo() {
        this.string = null;
        this.enabledValue = false;
        this.enabled = false;
    }

    public final int getValue() {
        return this.value;
    }

    public final ParsedConstantPool getConstantPool() {
        return this.constantPool;
    }

    public final String getStringValue() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.value, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public final void setValueValue(ClassFileAttribute[] c349Arr) {
        this.attributes = c349Arr;
        this.valueValue = c349Arr == null ? 0 : c349Arr.length;
    }

    public final void setValue(int index) {
        this.value = index;
    }

    public ClassFileAnnotation[] getConstantEntries() {
        setEnabled();
        return this.constantEntries;
    }

    public FieldInfo setAttributes(ParsedConstantPool secondaryParsedConstantPool) {
        int index;
        int secondaryIndex;
        FieldInfo fieldInfo = null;
        try {
            fieldInfo = (FieldInfo) clone();
            fieldInfo.constantPool = this.constantPool;
            fieldInfo.attributes = new ClassFileAttribute[this.valueValue];
            index = 0;
            secondaryIndex = 0;
        } catch (CloneNotSupportedException cloneNotSupportedException) {
            fieldInfo.constantPool = this.constantPool;
            fieldInfo.attributes = new ClassFileAttribute[this.valueValue];
            index = 0;
            secondaryIndex = 0;
        }
        while (index < this.valueValue) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            fieldInfo.attributes[alternateIndex] = this.attributes[alternateIndex].setConstantPoolClassFileAttribute(this.constantPool);
            index = secondaryIndex;
        }
        return fieldInfo;
    }

    public FieldInfo(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws IOException {
        this(dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), null, secondaryParsedConstantPool);
        this.valueValue = dataInputStream.readUnsignedShort();
        this.attributes = new ClassFileAttribute[this.valueValue];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.valueValue) {
            this.attributes[secondaryIndex] = ClassFileAttribute.readAttribute(dataInputStream, secondaryParsedConstantPool);
            // 与字节码一致：先按下标写入，再自增（iinc 3,1 在 aastore 之前）
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        dataOutputStream.writeShort(this.accessFlags);
        dataOutputStream.writeShort(this.valueEntry);
        dataOutputStream.writeShort(this.value);
        dataOutputStream.writeShort(this.valueValue);
        int secondaryIndex = 0;
        while (index < this.valueValue) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            this.attributes[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }

    public void setEnabled() {
        if (!this.enabled) {
            return;
        }
        ClassFileAttribute[] classFileAttributeArray = getAttributes();
        ArrayList arrayList = new ArrayList();
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAttributeArray.length) {
            ClassFileAttribute classFileAttribute = classFileAttributeArray[secondaryIndex];
            if (classFileAttribute instanceof AnnotationsAttributeBase) {
                AnnotationsAttributeBase annotationListAttribute = (AnnotationsAttributeBase) classFileAttribute;
                int outputIndex = 0;
                int alternateIndex = 0;
                while (outputIndex < annotationListAttribute.getAnnotations().length) {
                    int auxiliaryIndex = alternateIndex;
                    alternateIndex++;
                    arrayList.add(annotationListAttribute.getAnnotations()[auxiliaryIndex]);
                    outputIndex = alternateIndex;
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        this.constantEntries = (ClassFileAnnotation[]) arrayList.toArray(new ClassFileAnnotation[arrayList.size()]);
        this.enabled = false;
    }

    public final String getStringEntry() {
        if (!this.enabledValue) {
            boolean condition = false;
            int index = 0;
            for (boolean outputCondition = false; !outputCondition && index < this.valueValue; outputCondition = condition) {
                if (this.attributes[index] instanceof SignatureAttribute) {
                    this.string = ((SignatureAttribute) this.attributes[index]).getStringAnnotationDefaultAttribute();
                    condition = true;
                }
                index++;
            }
            this.enabledValue = true;
        }
        return this.string;
    }
}
