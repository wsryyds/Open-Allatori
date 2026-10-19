package com.allatori.classfile.attribute.annotation;
import com.allatori.classfile.attribute.AttributeTags;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import java.io.DataInputStream;
import com.allatori.classfile.constpool.ParsedConstantPool;
import java.io.IOException;
import com.allatori.classfile.attribute.ClassFileAttribute;



public class RuntimeInvisibleParameterAnnotationsAttribute extends ParameterAnnotationsAttributeBase {
    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        return (AnnotationsAttributeBase) clone();
    }

    public RuntimeInvisibleParameterAnnotationsAttribute(int index, int secondaryIndex, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        super(AttributeTags.RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS, index, secondaryIndex, dataInputStream, secondaryParsedConstantPool, false);
    }
}
