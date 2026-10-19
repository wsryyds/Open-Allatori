package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.analysis.*;
import com.allatori.classfile.constpool.*;
import com.allatori.bytecode.*;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.allatori.classfile.constpool.ConstantPoolGen;
import java.io.IOException;


public class GeneratedArrayAnnotationValue extends GeneratedAnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public List items;

    public int getCount() {
        return this.items.size();
    }

    public List getAttributes() {
        return this.items;
    }

    public void addAttribute(GeneratedAnnotationValueBase exceptionTableEntry) {
        this.items.add(exceptionTableEntry);
    }

    public GeneratedArrayAnnotationValue(ConstantPoolGen secondaryConstantPoolGen) {
        super(91, secondaryConstantPoolGen);
        this.items = new ArrayList();
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public String getString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        Iterator iterator = this.items.iterator();
        while (iterator.hasNext()) {
            stringBuffer.append(((GeneratedAnnotationValueBase) iterator.next()).getString());
            if (iterator.hasNext()) {
                stringBuffer.append(",");
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public GeneratedArrayAnnotationValue(int index, AnnotationValueBase[] c454Arr, ConstantPoolGen secondaryConstantPoolGen) {
        super(index, secondaryConstantPoolGen);
        if (index != 91) {
            throw new RuntimeException("Only element values of type array can be built with this ctor");
        }
        this.items = new ArrayList();
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < c454Arr.length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            this.items.add(c454Arr[alternateIndex]);
            outputIndex = secondaryIndex;
        }
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public AnnotationValueBase getConstantPoolEntry() {
        AnnotationValueBase[] c454Arr = new AnnotationValueBase[this.items.size()];
        int index = 0;
        Iterator iterator = this.items.iterator();
        while (iterator.hasNext()) {
            GeneratedAnnotationValueBase exceptionTableEntry = (GeneratedAnnotationValueBase) iterator.next();
            iterator = iterator;
            c454Arr[index] = exceptionTableEntry.getConstantPoolEntry();
            // 与字节码一致：先按下标写入，再自增（iinc 2,1 在 aastore 之前）
            index++;
        }
        return new ParsedArrayAnnotationValue(this.elementTag, c454Arr, this.constantPool.getConstantPool());
    }

    public GeneratedArrayAnnotationValue(ParsedArrayAnnotationValue arrayElementValue, ConstantPoolGen alternateConstantPoolGen, boolean condition) {
        super(91, alternateConstantPoolGen);
        this.items = new ArrayList();
        AnnotationValueBase[] constantPoolEntryArray = arrayElementValue.getElementValues();
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < constantPoolEntryArray.length) {
            List list = this.items;
            AnnotationValueBase constantPoolEntry = constantPoolEntryArray[additionalIndex];
            additionalIndex++;
            list.add(GeneratedAnnotationValueBase.readValue(constantPoolEntry, alternateConstantPoolGen, condition));
            auxiliaryIndex = additionalIndex;
        }
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public void writeTo(DataOutputStream dataOutputStream) {
        try {
            dataOutputStream.writeByte(this.elementTag);
            dataOutputStream.writeShort(this.items.size());
            Iterator iterator = this.items.iterator();
            while (iterator.hasNext()) {
            ((GeneratedAnnotationValueBase) iterator.next()).writeTo(dataOutputStream);
            iterator = iterator;
            }
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }
}
