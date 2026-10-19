package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class Utf8Constant extends ConstantPoolEntry {
    public String utf8Value;

    public final String getUtf8Value() {
        return this.utf8Value;
    }

    public Utf8Constant(DataInputStream dataInputStream) throws java.io.IOException {
        super(ConstantPoolTags.UTF8);
        this.utf8Value = dataInputStream.readUTF();
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeUTF(this.utf8Value);
    }

    public Utf8Constant(Utf8Constant utf8Constant) {
        this(utf8Constant.getUtf8Value());
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processUtf8Constant(this);
    }

    public final void setUtf8Value(String text) {
        this.utf8Value = text;
    }

    public Utf8Constant(String text) {
        super(ConstantPoolTags.UTF8);
        if (text == null) {
            throw new IllegalArgumentException("bytes must not be null!");
        }
        this.utf8Value = text;
    }
}