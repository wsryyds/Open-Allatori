package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public class BootstrapMethodsAttribute extends ClassFileAttribute {
    public BootstrapMethodEntry[] bootstrapMethods;

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public /* bridge */ ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        return copyWithConstantPool(secondaryParsedConstantPool);
    }

    public BootstrapMethodsAttribute(int index, int secondaryIndex, BootstrapMethodEntry[] c514Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.BOOTSTRAP_METHODS, index, secondaryIndex, secondaryParsedConstantPool);
        this.bootstrapMethods = c514Arr;
    }

    public final void setBootstrapMethods(BootstrapMethodEntry[] c514Arr) {
        this.bootstrapMethods = c514Arr;
    }

    public final BootstrapMethodEntry[] getBootstrapMethods() {
        return this.bootstrapMethods;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public BootstrapMethodsAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws IOException {
        this(alternateIndex, auxiliaryIndex, (BootstrapMethodEntry[]) null, alternateParsedConstantPool);
        int unsignedShort = dataInputStream.readUnsignedShort();
        this.bootstrapMethods = new BootstrapMethodEntry[unsignedShort];
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < unsignedShort) {
            this.bootstrapMethods[additionalIndex] = new BootstrapMethodEntry(dataInputStream);
            additionalIndex++; // bytecode 47: iinc before store -> store first, then increment
            outputIndex = additionalIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.bootstrapMethods.length);
        BootstrapMethodEntry[] c514Arr = this.bootstrapMethods;
        int length = c514Arr.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c514Arr[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }

    public BootstrapMethodsAttribute copyWithConstantPool(ParsedConstantPool secondaryConstantPool) {
        BootstrapMethodsAttribute bootstrapMethodsAttribute = (BootstrapMethodsAttribute) clone();
        bootstrapMethodsAttribute.bootstrapMethods = new BootstrapMethodEntry[this.bootstrapMethods.length];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.bootstrapMethods.length) {
            BootstrapMethodEntry[] c514Arr = bootstrapMethodsAttribute.bootstrapMethods;
            int alternateIndex = secondaryIndex;
            BootstrapMethodEntry bootstrapMethodEntry = this.bootstrapMethods[alternateIndex].getBootstrapMethodEntry();
            secondaryIndex++;
            c514Arr[alternateIndex] = bootstrapMethodEntry;
            index = secondaryIndex;
        }
        bootstrapMethodsAttribute.constantPool = secondaryConstantPool;
        return bootstrapMethodsAttribute;
    }
}
