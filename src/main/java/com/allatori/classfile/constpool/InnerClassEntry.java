package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.util.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.Serializable;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.util.BytecodeFormatUtil;
import java.io.IOException;


public final class InnerClassEntry implements Cloneable, ClassFileElement, Serializable {
    public int innerNameIndex;
    public int accessFlags;
    public int innerClassIndex;
    public int outerClassIndex;

    public final void setOuterClassIndex(int index) {
        this.outerClassIndex = index;
    }

    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.innerClassIndex);
        dataOutputStream.writeShort(this.outerClassIndex);
        dataOutputStream.writeShort(this.innerNameIndex);
        dataOutputStream.writeShort(this.accessFlags);
    }

    public InnerClassEntry(int index, int secondaryOuterClassIndex, int secondaryInnerNameIndex, int secondaryAccessFlags) {
        this.innerClassIndex = index;
        this.outerClassIndex = secondaryOuterClassIndex;
        this.innerNameIndex = secondaryInnerNameIndex;
        this.accessFlags = secondaryAccessFlags;
    }

    public final int getInnerClassIndex() {
        return this.innerClassIndex;
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processInnerClassEntry(this);
    }

    public InnerClassEntry(DataInputStream dataInputStream) throws java.io.IOException {
        this(dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort());
    }

    public final void setInnerNameIndex(int index) {
        this.innerNameIndex = index;
    }

    public final void setInnerClassIndex(int index) {
        this.innerClassIndex = index;
    }

    public final int getInnerNameIndex() {
        return this.innerNameIndex;
    }

    public final void setAccessFlags(int index) {
        this.accessFlags = index;
    }

    public final int getOuterClassIndex() {
        return this.outerClassIndex;
    }

    public final int getAccessFlags() {
        return this.accessFlags;
    }

    public InnerClassEntry(InnerClassEntry innerClassEntry) {
        this(innerClassEntry.getInnerClassIndex(), innerClassEntry.getOuterClassIndex(), innerClassEntry.getInnerNameIndex(), innerClassEntry.getAccessFlags());
    }

    public InnerClassEntry getInnerClassEntry() {
        try {
            return (InnerClassEntry) clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        String text = BytecodeFormatUtil.escapeHtml(secondaryParsedConstantPool.computeStringValue(this.innerClassIndex, ConstantPoolTags.CLASS));
        String secondaryText = this.outerClassIndex != 0 ? BytecodeFormatUtil.escapeHtml(secondaryParsedConstantPool.computeStringValue(this.outerClassIndex, ConstantPoolTags.CLASS)) : "<not a member>";
        String alternateText = this.innerNameIndex != 0 ? ((Utf8Constant) secondaryParsedConstantPool.computeReferenceBase(this.innerNameIndex, ConstantPoolTags.UTF8)).getUtf8Value() : "<anonymous>";
        String auxiliaryText = BytecodeFormatUtil.accessFlagsToStringDetailed(this.accessFlags, true);
        return "InnerClass:" + (auxiliaryText.equals("") ? "" : "" + auxiliaryText + " ") + text + "(\"" + secondaryText + "\", \"" + alternateText + "\")";
    }
}