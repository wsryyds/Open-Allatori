package com.allatori.classfile.model;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.ConstantValueAttribute;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.ConstantValueResolver;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.type.FieldNameDescriptorEquality;
import com.allatori.classfile.type.Type;
import com.allatori.naming.ClassName;
import com.allatori.util.BytecodeFormatUtil;
import com.allatori.util.EmptyMarker;
import com.allatori.util.MalformedBytecodeException;
import java.io.IOException;
import com.allatori.classfile.attribute.annotation.AnnotationsAttributeBase;
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;



public class FieldGen extends MemberInfoBase {
    public List items;
    public static EqualityComparator equalityComparator = new FieldNameDescriptorEquality();
    public Object constantValue;

    public static void setEqualityComparator(EqualityComparator secondaryEqualityComparator) {
        equalityComparator = secondaryEqualityComparator;
    }

    public void setConstantValue(int index) {
        ParsedConstantPool secondaryParsedConstantPool = this.constantPool.getConstantPool();
        this.constantValue = ((ConstantValueResolver) secondaryParsedConstantPool.convertValueToReferenceBase(index)).convertParsedConstantPoolToObject(secondaryParsedConstantPool);
    }

    public static EqualityComparator getEqualityComparator() {
        return equalityComparator;
    }

    public int hashCode() {
        return equalityComparator.hashCode(this);
    }

    public FieldGen convertConstantPoolGenToFieldGen(ConstantPoolGen secondaryConstantPoolGen) {
        FieldGen fieldGen = (FieldGen) clone();
        fieldGen.setConstantPool(secondaryConstantPoolGen);
        return fieldGen;
    }

    public boolean equals(Object objectValue) {
        return equalityComparator.equals(this, objectValue);
    }

    public void setConstantValue() {
        this.constantValue = null;
    }

    public FieldGen(int index, Type secondaryType, String text, ConstantPoolGen secondaryConstantPoolGen) {
        this.constantValue = null;
        setAccessFlags(index);
        setDescriptor(secondaryType);
        setName(text);
        setConstantPool(secondaryConstantPoolGen);
    }

    @Override // com.allatori.classfile.model.MemberInfoBase
    public String getMemberName() {
        return this.declaringType.getString();
    }

    public void setConstantValue(byte byteValue) {
        processType(Type.basicTypeItem);
        if (byteValue != 0) {
            this.constantValue = new Integer(byteValue);
        }
    }

    public void setItems(EmptyMarker emptyMarker) {
        if (this.items == null) {
            this.items = new ArrayList();
        }
        this.items.add(emptyMarker);
    }

    public void processConstantPoolGen(ConstantPoolGen secondaryConstantPoolGen) throws java.io.IOException {
        ClassFileAttribute[] classFileAttributeArray = BytecodeFormatUtil.buildAttributeArray(secondaryConstantPoolGen, this.orderedAttributes);
        if (classFileAttributeArray != null) {
            int index = 0;
            int secondaryIndex = 0;
            while (index < classFileAttributeArray.length) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                processClassFileAttributeValue(classFileAttributeArray[alternateIndex]);
                index = secondaryIndex;
            }
        }
    }

    public void setConstantValue(boolean condition) {
        processType(Type.basicTypeValue);
        if (condition) {
            this.constantValue = new Integer(1);
        }
    }

    public void processEmptyMarker(EmptyMarker emptyMarker) {
        if (this.items != null) {
            this.items.remove(emptyMarker);
        }
    }

    public void setConstantValue(char character) {
        processType(Type.basicTypeSource);
        if (character != 0) {
            this.constantValue = new Integer(character);
        }
    }

    public void executeFieldGen() {
        if (this.items != null) {
            Iterator iterator = this.items.iterator();
            while (iterator.hasNext()) {
                ((EmptyMarker) iterator.next()).processFieldGen(this);
                iterator = iterator;
            }
        }
    }

    public void setConstantValueValue(int index) {
        processType(Type.basicTypeEntry);
        if (index != 0) {
            this.constantValue = new Integer(index);
        }
    }

    public void setConstantValue(double doubleValue) {
        processType(Type.basicTypeList);
        if (doubleValue != 0.0d) {
            this.constantValue = new Double(doubleValue);
        }
    }

    public ConstantPoolNameAndType getConstantPoolNameAndType() throws java.io.IOException {
        String text = getMemberName();
        int secondaryIndex = this.constantPool.addUtf8(this.name);
        int alternateIndex = this.constantPool.addUtf8(text);
        if (this.constantValue != null) {
            processType(this.declaringType);
            processClassFileAttributeValue(new ConstantValueAttribute(this.constantPool.addUtf8("ConstantValue"), 2, getValue(), this.constantPool.getConstantPool()));
        }
        processConstantPoolGen(this.constantPool);
        return new ConstantPoolNameAndType(this.accessFlags, secondaryIndex, alternateIndex, getAttributes(), this.constantPool.getConstantPool());
    }

    public void setConstantValue(long secondaryIndex) {
        processType(Type.basicTypeTable);
        if (secondaryIndex != 0) {
            this.constantValue = new Long(secondaryIndex);
        }
    }

    public String getStringValue() {
        if (this.constantValue != null) {
            return this.constantValue.toString();
        }
        return null;
    }

    public int getValue() {
        switch (this.declaringType.getValue()) {
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
                
                return this.constantPool.addInteger(((Integer) this.constantValue).intValue());
            case 6:
                return this.constantPool.addFloat(((Float) this.constantValue).floatValue());
            case 7:
                return this.constantPool.convertValueToValue(((Double) this.constantValue).doubleValue());
            case 11:
                return this.constantPool.addLong(((Long) this.constantValue).longValue());
            case 12:
            case 13:
            default:
                throw new RuntimeException("Oops: Unhandled : " + ((int) this.declaringType.getValue()));
            case 14:
                return this.constantPool.addString((String) this.constantValue);
        }
    }

    public FieldGen(ConstantPoolNameAndType constantPoolNameAndType, ConstantPoolGen secondaryConstantPoolGen) {
        this(constantPoolNameAndType.getAccessFlags(), Type.convertStringToTypeValue(constantPoolNameAndType.getStringValue()), constantPoolNameAndType.getString(), secondaryConstantPoolGen);
        ClassFileAttribute[] classFileAttributeArray = constantPoolNameAndType.getAttributes();
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAttributeArray.length) {
            if (classFileAttributeArray[secondaryIndex] instanceof ConstantValueAttribute) {
                setConstantValue(((ConstantValueAttribute) classFileAttributeArray[secondaryIndex]).getConstantValueIndex());
            } else if (classFileAttributeArray[secondaryIndex] instanceof AnnotationsAttributeBase) {
                ClassFileAnnotation[] classFileAnnotationArray = ((AnnotationsAttributeBase) classFileAttributeArray[secondaryIndex]).getAnnotations();
                int outputIndex = 0;
                int alternateIndex = 0;
                while (outputIndex < classFileAnnotationArray.length) {
                    ClassFileAnnotation classFileAnnotation = classFileAnnotationArray[alternateIndex];
                    alternateIndex++;
                    processMemberReferenceValue(new MemberReference(classFileAnnotation, secondaryConstantPoolGen, false));
                    outputIndex = alternateIndex;
                }
            } else {
                processClassFileAttributeValue(classFileAttributeArray[secondaryIndex]);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public void setConstantValue(String text) {
        processType(new ClassName("java.lang.String"));
        if (text != null) {
            this.constantValue = text;
        }
    }

    public void processType(Type secondaryType) {
        if (this.declaringType == null) {
            throw new MalformedBytecodeException("You haven't defined the type of the field yet");
        }
        if (!this.declaringType.equals(secondaryType)) {
            throw new MalformedBytecodeException("Types are not compatible: " + this.declaringType + " vs. " + secondaryType);
        }
    }

    public void setConstantValue(float secondaryFloatValue) {
        processType(Type.basicTypeMap);
        if (secondaryFloatValue != 0.0d) {
            this.constantValue = new Float(secondaryFloatValue);
        }
    }

    public void setConstantValue(short shortValue) {
        processType(Type.basicTypeNode);
        if (shortValue != 0) {
            this.constantValue = new Integer(shortValue);
        }
    }
}
