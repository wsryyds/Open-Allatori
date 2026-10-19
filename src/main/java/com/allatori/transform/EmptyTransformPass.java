package com.allatori.transform;


import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.parser.ClassFileParserCallback;

public class EmptyTransformPass implements ClassFileParserCallback {
    @Override // com.allatori.classfile.parser.ClassFileParserCallback
    public void processClassFileContext(ClassFileContext secondaryClassFileContext) {
    }
}
