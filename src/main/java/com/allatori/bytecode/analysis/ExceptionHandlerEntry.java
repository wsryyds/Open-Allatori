package com.allatori.bytecode.analysis;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import java.io.IOException;

public class ExceptionHandlerEntry {
    public ClassFileContext classFileContext;
    public ParsedMethod parsedMethod;
    public MethodInfo methodInfo;

    public static ClassFileContext getClassFileContext(ExceptionHandlerEntry exceptionHandlerEntry) {
        return exceptionHandlerEntry.classFileContext;
    }

    public static MethodInfo getMethodInfo(ExceptionHandlerEntry exceptionHandlerEntry) {
        return exceptionHandlerEntry.methodInfo;
    }

    public static ParsedMethod getParsedMethod(ExceptionHandlerEntry exceptionHandlerEntry) {
        return exceptionHandlerEntry.parsedMethod;
    }

    public ExceptionHandlerEntry(ClassFileContext secondaryClassFileContext, ParsedMethod secondaryParsedMethod) throws java.io.IOException {
        this.classFileContext = secondaryClassFileContext;
        this.parsedMethod = secondaryParsedMethod;
        this.methodInfo = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
    }
}
