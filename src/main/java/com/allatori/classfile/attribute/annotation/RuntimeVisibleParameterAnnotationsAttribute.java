package com.allatori.classfile.attribute.annotation;
import com.allatori.classfile.attribute.AttributeTags;

import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import java.io.DataInputStream;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.constpool.ParsedConstantPool;
import java.io.IOException;


public class RuntimeVisibleParameterAnnotationsAttribute extends ParameterAnnotationsAttributeBase {
    public RuntimeVisibleParameterAnnotationsAttribute(int index, int secondaryIndex, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        super(AttributeTags.RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS, index, secondaryIndex, dataInputStream, secondaryParsedConstantPool, true);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        return (AnnotationsAttributeBase) clone();
    }
}
