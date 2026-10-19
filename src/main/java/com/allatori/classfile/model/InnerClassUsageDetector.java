package com.allatori.classfile.model;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.visitor.AnnotationVisitorBase;
import com.allatori.classfile.visitor.VisitorTraversalContext;
import java.io.IOException;

public class InnerClassUsageDetector extends AnnotationVisitorBase {
    public ParsedConstantPool constantPool;
    public boolean innerClassDetected = false;
    public ParsedClassInfo parsedClass;

    public InnerClassUsageDetector(ParsedClassInfo secondaryParsedClass) throws java.io.IOException {
        this.parsedClass = secondaryParsedClass;
        this.constantPool = this.parsedClass.getConstantPool();
        new VisitorTraversalContext(this.parsedClass, this).execute();
    }

    public boolean hasInnerClassUsage() {
        return this.innerClassDetected;
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processClassConstant(ClassConstant classConstantPoolEntry) {
        ConstantPoolEntry referenceBase = this.constantPool.convertValueToReferenceBase(classConstantPoolEntry.getValueClassConstantPoolEntry());
        if (!(referenceBase instanceof Utf8Constant) || !((Utf8Constant) referenceBase).getUtf8Value().startsWith(this.parsedClass.getInternalClassName().replace('.', '/') + "$")) {
            return;
        }
        this.innerClassDetected = true;
    }
}
