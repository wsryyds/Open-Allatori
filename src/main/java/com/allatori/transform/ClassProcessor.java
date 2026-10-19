package com.allatori.transform;


import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.classfile.model.ClassFileContext;
import java.io.IOException;

public interface ClassProcessor {
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext)throws java.io.IOException ;

    public void addDecryptorClassIfNeeded()throws java.io.IOException ;
}
