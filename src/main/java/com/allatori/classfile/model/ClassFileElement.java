package com.allatori.classfile.model;

import com.allatori.classfile.visitor.*;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;

public interface ClassFileElement {
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor)throws java.io.IOException ;
}
