package com.allatori.classfile.model;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import java.io.DataInputStream;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.CodeAttribute;
import com.allatori.classfile.attribute.LineNumberTableAttribute;
import com.allatori.classfile.attribute.LocalVariableTableAttribute;
import com.allatori.classfile.attribute.ExceptionsAttribute;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;


public final class ParsedMethod extends FieldInfo {
    public static EqualityComparator methodEqualityStrategy = new MemberEqualityComparator();

    public Type getDescriptor() {
        return Type.convertStringToType(getStringValue());
    }

    public ParsedMethod(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        super(dataInputStream, secondaryParsedConstantPool);
    }

    public final ParsedMethod copyWithConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
        return (ParsedMethod) setAttributes(secondaryParsedConstantPool);
    }

    public Type[] getThrownExceptionDescriptors() {
        return Type.convertStringToTypes(getStringValue());
    }

    public ParsedMethod(int index, int secondaryIndex, int alternateIndex, ClassFileAttribute[] c349Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(index, secondaryIndex, alternateIndex, c349Arr, secondaryParsedConstantPool);
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.visitMethod(this);
    }

    public ParsedMethod(ParsedMethod secondaryParsedMethod) {
        super(secondaryParsedMethod);
    }

    public static EqualityComparator getMethodEqualityStrategy() {
        return methodEqualityStrategy;
    }

    public ParsedMethod() {
    }

    public static void setMethodEqualityStrategy(EqualityComparator secondaryEqualityComparator) {
        methodEqualityStrategy = secondaryEqualityComparator;
    }

    public boolean equals(Object objectValue) {
        return methodEqualityStrategy.equals(this, objectValue);
    }

    public int hashCode() {
        return methodEqualityStrategy.hashCode(this);
    }

    public final ExceptionsAttribute getStackMapTableAttribute() {
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.valueValue) {
            if (this.attributes[secondaryIndex] instanceof ExceptionsAttribute) {
                return (ExceptionsAttribute) this.attributes[secondaryIndex];
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return null;
    }

    public final LineNumberTableAttribute getMethodParameterAttribute() {
        CodeAttribute secondaryLineNumberTableAttribute = getCodeAttribute();
        if (secondaryLineNumberTableAttribute == null) {
            return null;
        }
        return secondaryLineNumberTableAttribute.getMethodParameterAttribute();
    }

    public final CodeAttribute getCodeAttribute() {
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.valueValue) {
            if (this.attributes[secondaryIndex] instanceof CodeAttribute) {
                return (CodeAttribute) this.attributes[secondaryIndex];
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return null;
    }

    public final LocalVariableTableAttribute getSignatureAttribute() {
        CodeAttribute secondaryLineNumberTableAttribute = getCodeAttribute();
        if (secondaryLineNumberTableAttribute == null) {
            return null;
        }
        return secondaryLineNumberTableAttribute.getSignatureAttribute();
    }
}
