package com.allatori.classfile.attribute;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.classfile.attribute.annotation.AnnotationDefaultAttribute;
import com.allatori.classfile.attribute.annotation.RuntimeInvisibleAnnotationsAttribute;
import com.allatori.classfile.attribute.annotation.RuntimeInvisibleParameterAnnotationsAttribute;
import com.allatori.classfile.attribute.annotation.RuntimeVisibleAnnotationsAttribute;
import com.allatori.classfile.attribute.annotation.RuntimeVisibleParameterAnnotationsAttribute;



public abstract class ClassFileAttribute implements Cloneable, ClassFileElement, Serializable {
    public byte kindTag;
    public int nameIndex;
    public int attributeLength;
    public static Map attributeHandlerRegistry = new HashMap();
    public ParsedConstantPool constantPool;

    public ClassFileAttribute(byte secondaryKindTag, int index, int secondaryAttributeLength, ParsedConstantPool secondaryConstantPool) {
        this.kindTag = secondaryKindTag;
        this.nameIndex = index;
        this.attributeLength = secondaryAttributeLength;
        this.constantPool = secondaryConstantPool;
    }

    public final void setConstantPool(ParsedConstantPool secondaryConstantPool) {
        this.constantPool = secondaryConstantPool;
    }

    public static void unregisterAttributeHandler(String text) {
        attributeHandlerRegistry.remove(text);
    }

    public abstract ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool);

    public final ParsedConstantPool getConstantPool() {
        return this.constantPool;
    }

    public void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.nameIndex);
        dataOutputStream.writeInt(this.attributeLength);
    }

    public static void registerAttributeHandler(String text, AttributeReaderFactory attributeReaderFactory) {
        attributeHandlerRegistry.put(text, attributeReaderFactory);
    }

    public final void setNameIndex(int index) {
        this.nameIndex = index;
    }

    public abstract void writeTo(ClassFileVisitor secondaryClassFileVisitor)throws java.io.IOException ;

    public final int getAttributeLength() {
        return this.attributeLength;
    }

    public final void setAttributeLength(int index) {
        this.attributeLength = index;
    }

    public final byte getKindTag() {
        return this.kindTag;
    }

    public String getString() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.nameIndex, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public final int getNameIndex() {
        return this.nameIndex;
    }

    public static final ClassFileAttribute readAttribute(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws IOException {
        int index;
        int secondaryIndex = (-4) >> 2;
        int unsignedShort = dataInputStream.readUnsignedShort();
        String text = ((Utf8Constant) secondaryParsedConstantPool.computeReferenceBase(unsignedShort, ConstantPoolTags.UTF8)).getUtf8Value();
        int readIndex = dataInputStream.readInt();
        byte byteValue = 0;
        while (true) {
            byte alternateIndex = byteValue;
            if (byteValue >= 24) {
                index = secondaryIndex;
                break;
            }
            if (text.equals(BytecodeConstants.stringsMap[alternateIndex])) {
                index = alternateIndex;
                break;
            }
            byteValue = (byte) (alternateIndex + 1);
        }
        switch (index) {
            case -1:
                Map map = attributeHandlerRegistry;
                
                AttributeReaderFactory attributeReaderFactory = (AttributeReaderFactory) map.get(text);
                return attributeReaderFactory != null ? attributeReaderFactory.readAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool) : new UnknownAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 0:
                return new SourceFileAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 1:
                return new ConstantValueAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 2:
                return new CodeAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 3:
                return new ExceptionsAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 4:
                return new LineNumberTableAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 5:
                return new LocalVariableTableAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 6:
                return new InnerClassesAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 7:
                return new SyntheticAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 8:
                return new DeprecatedAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 9:
                return new PmgClassAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 10:
                return new SignatureAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 11:
                return new StackMapAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 12:
                return new RuntimeVisibleAnnotationsAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 13:
                return new RuntimeInvisibleAnnotationsAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 14:
                return new RuntimeVisibleParameterAnnotationsAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 15:
                return new RuntimeInvisibleParameterAnnotationsAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 16:
                return new AnnotationDefaultAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 17:
                return new LocalVariableTypeTableAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 18:
                return new EnclosingMethodAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 19:
                return new StackMapTableAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 20:
                return new BootstrapMethodsAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 21:
                return new MethodParametersAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 22:
                return new NestHostAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            case 23:
                return new NestMembersAttribute(unsignedShort, readIndex, dataInputStream, secondaryParsedConstantPool);
            default:
                throw new IllegalStateException("Ooops! default case reached.");
        }
    }

    public Object clone() {
        Object objClone = null;
        try {
            objClone = super.clone();
            return objClone;
        } catch (CloneNotSupportedException cloneNotSupportedException) {
            Object objectValue = objClone;
            cloneNotSupportedException.printStackTrace();
            return objectValue;
        }
    }
}
