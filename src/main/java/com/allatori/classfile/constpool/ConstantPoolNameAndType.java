package com.allatori.classfile.constpool;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import java.io.DataInputStream;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.ConstantValueAttribute;
import com.allatori.classfile.model.FieldInfo;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;


public final class ConstantPoolNameAndType extends FieldInfo {
    public static EqualityComparator equalityComparator = new ConstantPoolEntryComparator();

    public ConstantPoolNameAndType(ConstantPoolNameAndType constantPoolNameAndType) {
        super(constantPoolNameAndType);
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.visitField(this);
    }

    public int hashCode() {
        return equalityComparator.hashCode(this);
    }

    public static EqualityComparator getEqualityComparator() {
        return equalityComparator;
    }

    public ConstantPoolNameAndType(int index, int secondaryIndex, int alternateIndex, ClassFileAttribute[] c349Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(index, secondaryIndex, alternateIndex, c349Arr, secondaryParsedConstantPool);
    }

    public ConstantPoolNameAndType(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        super(dataInputStream, secondaryParsedConstantPool);
    }

    public static void setEqualityComparator(EqualityComparator secondaryEqualityComparator) {
        equalityComparator = secondaryEqualityComparator;
    }

    public final ConstantPoolNameAndType convertParsedConstantPoolToConstantPoolNameAndType(ParsedConstantPool secondaryParsedConstantPool) {
        return (ConstantPoolNameAndType) setAttributes(secondaryParsedConstantPool);
    }

    public Type getType() {
        return Type.convertStringToType(getStringValue());
    }

    public boolean equals(Object objectValue) {
        return equalityComparator.equals(this, objectValue);
    }

    public final ConstantValueAttribute getConstantValueAttribute() {
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.valueValue) {
            if (this.attributes[secondaryIndex].getKindTag() == (1)) {
                return (ConstantValueAttribute) this.attributes[secondaryIndex];
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return null;
    }
}
