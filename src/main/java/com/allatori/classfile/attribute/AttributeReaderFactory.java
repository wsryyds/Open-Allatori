package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import java.io.DataInputStream;
import com.allatori.classfile.constpool.ParsedConstantPool;


public interface AttributeReaderFactory {
    public ClassFileAttribute readAttribute(int index, int secondaryIndex, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool);
}
