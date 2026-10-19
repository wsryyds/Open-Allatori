package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.parser.StringByteStream;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class SignatureAttribute extends ClassFileAttribute {
    public int value;

    public static boolean checkValue(int index) {
        return index == 84 || index == 76;
    }

    public SignatureAttribute(SignatureAttribute annotationDefaultAttribute) {
        this(annotationDefaultAttribute.getNameIndex(), annotationDefaultAttribute.getAttributeLength(), annotationDefaultAttribute.getValue(), annotationDefaultAttribute.getConstantPool());
    }

    public final void setValue(int index) {
        this.value = index;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
    }

    public static final boolean checkString(String text) {
        return text.startsWith("<") && text.indexOf(58) > 0;
    }

    public final String getStringAnnotationDefaultAttribute() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.value, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public static final boolean checkStringValue(String text) {
        return text.startsWith("L") && text.endsWith(">;");
    }

    public SignatureAttribute(int index, int secondaryIndex, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        this(index, secondaryIndex, dataInputStream.readUnsignedShort(), secondaryParsedConstantPool);
    }

    public SignatureAttribute(int alternateIndex, int auxiliaryIndex, int secondaryValue, ParsedConstantPool alternateParsedConstantPool) {
        super(AttributeTags.SIGNATURE, alternateIndex, auxiliaryIndex, alternateParsedConstantPool);
        this.value = secondaryValue;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processSignatureAttribute(this);
    }

    public final int getValue() {
        return this.value;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        return (SignatureAttribute) clone();
    }

    public static final void processStringByteStream(StringByteStream stringByteStream, StringBuffer stringBuffer) {
        int index = stringByteStream.read();
        int secondaryIndex = index;
        if (index == -1) {
            throw new RuntimeException("Illegal signature: " + stringByteStream.getContent() + " no ident, reaching EOF");
        }
        if (!checkValue(secondaryIndex)) {
            StringBuffer secondaryStringBuffer = new StringBuffer();
            int outputIndex = 1;
            while (Character.isJavaIdentifierPart((char) secondaryIndex)) {
                outputIndex++;
                secondaryStringBuffer.append((char) secondaryIndex);
                secondaryIndex = stringByteStream.read();
            }
            if (secondaryIndex == 58) {
                stringByteStream.skip("Ljava/lang/Object".length());
                stringBuffer.append(secondaryStringBuffer);
                stringByteStream.read();
                stringByteStream.rewindOneByte();
                return;
            }
            int alternateIndex = 0;
            int auxiliaryIndex = 0;
            while (alternateIndex < outputIndex) {
                auxiliaryIndex++;
                stringByteStream.rewindOneByte();
                alternateIndex = auxiliaryIndex;
            }
            return;
        }
        StringBuffer alternateStringBuffer = new StringBuffer();
        int readIndex = stringByteStream.read();
        while (true) {
            alternateStringBuffer.append((char) readIndex);
            readIndex = stringByteStream.read();
            if (readIndex == -1 || (!Character.isJavaIdentifierPart((char) readIndex) && readIndex != 47)) {
                break;
            }
        }
        stringBuffer.append(alternateStringBuffer.toString().replace('/', '.'));
        if (readIndex != -1) {
            stringByteStream.rewindOneByte();
        }
    }

    public static final void processStringByteStreamValue(StringByteStream stringByteStream, StringBuffer stringBuffer) {
        int index;
        StringByteStream secondaryStringByteStream;
        processStringByteStream(stringByteStream, stringBuffer);
        int readIndex = stringByteStream.read();
        if (readIndex != 60 && readIndex != 40) {
            secondaryStringByteStream = stringByteStream;
            secondaryStringByteStream.rewindOneByte();
        } else {
            stringBuffer.append((char) readIndex);
            processStringByteStreamValue(stringByteStream, stringBuffer);
            while (true) {
                index = stringByteStream.read();
                if (index == 62 || index == 41) {
                    break;
                }
                if (index == -1) {
                    throw new RuntimeException("Illegal signature: " + stringByteStream.getContent() + " reaching EOF");
                }
                stringBuffer.append(", ");
                stringByteStream.rewindOneByte();
                processStringByteStreamValue(stringByteStream, stringBuffer);
            }
            stringBuffer.append((char) index);
            secondaryStringByteStream = stringByteStream;
        }
        int secondaryIndex = secondaryStringByteStream.read();
        if (checkValue(secondaryIndex)) {
            stringByteStream.rewindOneByte();
            processStringByteStreamValue(stringByteStream, stringBuffer);
        } else if (secondaryIndex == 41) {
            stringByteStream.rewindOneByte();
        } else if (secondaryIndex != 59) {
            throw new RuntimeException("Illegal signature: " + stringByteStream.getContent() + " read " + ((char) secondaryIndex));
        }
    }
}