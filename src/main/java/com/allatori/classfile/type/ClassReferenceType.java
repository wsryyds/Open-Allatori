package com.allatori.classfile.type;
import com.allatori.naming.*;
import com.allatori.util.*;
import com.allatori.naming.ClassName;
import com.allatori.util.MalformedBytecodeException;

public final class ClassReferenceType extends ReferenceType {
    public int valueInt;
    public Type typeC411;

    @Override // com.allatori.classfile.type.Type
    public int hashCode() {
        return this.typeC411.hashCode() ^ this.valueInt;
    }

    public ClassReferenceType(String text, int index) {
        this(new ClassName(text), index);
    }

    public Type getType() {
        return this.typeC411;
    }

    public int getValueClassReferenceType() {
        return this.valueInt;
    }

    public ClassReferenceType(byte byteValue, int secondaryIndex) {
        this(BasicType.getBasicType(byteValue), secondaryIndex);
    }

    public Type getTypeValue() {
        return this.valueInt == 1 ? this.typeC411 : new ClassReferenceType(this.typeC411, this.valueInt - 1);
    }

    public ClassReferenceType(Type secondaryType, int secondaryValueInt) {
        super(TypeTags.ARRAY, "<dummy>");
        if (secondaryValueInt < 1 || secondaryValueInt > 255) {
            throw new MalformedBytecodeException("Invalid number of dimensions: " + secondaryValueInt);
        }
        switch (secondaryType.getValue()) {
            case 12:
                throw new MalformedBytecodeException("Invalid type: void[]");
            case 13:
                
                ClassReferenceType classReferenceType = (ClassReferenceType) secondaryType;
                this.valueInt = secondaryValueInt + classReferenceType.valueInt;
                this.typeC411 = classReferenceType.typeC411;
                break;
            default:
                this.valueInt = secondaryValueInt;
                this.typeC411 = secondaryType;
                break;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < this.valueInt) {
            alternateIndex++;
            stringBuffer.append('[');
            outputIndex = alternateIndex;
        }
        stringBuffer.append(this.typeC411.getString());
        this.string = stringBuffer.toString();
    }

    @Override // com.allatori.classfile.type.Type
    public boolean equals(Object objectValue) {
        if (!(objectValue instanceof ClassReferenceType)) {
            return false;
        }
        ClassReferenceType classReferenceType = (ClassReferenceType) objectValue;
        return classReferenceType.valueInt == this.valueInt && classReferenceType.typeC411.equals(this.typeC411);
    }
}
