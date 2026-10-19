package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.bytecode.*;
import java.io.DataOutputStream;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.classfile.constpool.ConstantPoolGen;
import java.io.IOException;


public class GeneratedNestedAnnotationValue extends GeneratedAnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public MemberReference memberReference;

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public void writeTo(DataOutputStream dataOutputStream) {
        try {
            dataOutputStream.writeByte(this.elementTag);
            this.memberReference.processDataOutputStream(dataOutputStream);
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }

    public GeneratedNestedAnnotationValue(ParsedNestedAnnotationValue annotationElementValueNode, ConstantPoolGen secondaryConstantPoolGen, boolean condition) {
        super(64, secondaryConstantPoolGen);
        this.memberReference = new MemberReference(annotationElementValueNode.getAnnotationValue(), secondaryConstantPoolGen, condition);
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public AnnotationValueBase getConstantPoolEntry() {
        return new ParsedNestedAnnotationValue(this.elementTag, this.memberReference.getClassFileAnnotation(), this.constantPool.getConstantPool());
    }

    public MemberReference getMemberReference() {
        return this.memberReference;
    }

    public GeneratedNestedAnnotationValue(MemberReference secondaryMemberReference, ConstantPoolGen secondaryConstantPoolGen) {
        super(64, secondaryConstantPoolGen);
        this.memberReference = secondaryMemberReference;
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public String getString() {
        throw new RuntimeException("Not implemented yet");
    }

    public GeneratedNestedAnnotationValue(int index, MemberReference secondaryMemberReference, ConstantPoolGen alternateConstantPoolGen) {
        super(index, alternateConstantPoolGen);
        if (index != 64) {
            throw new RuntimeException("Only element values of type annotation can be built with this ctor");
        }
        this.memberReference = secondaryMemberReference;
    }
}
