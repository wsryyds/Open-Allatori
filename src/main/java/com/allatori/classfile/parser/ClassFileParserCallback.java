package com.allatori.classfile.parser;

import com.allatori.classfile.model.*;
import com.allatori.classfile.model.ClassFileContext;
import java.io.IOException;

public interface ClassFileParserCallback {
    public void processClassFileContext(ClassFileContext secondaryClassFileContext)throws java.io.IOException ;
}
