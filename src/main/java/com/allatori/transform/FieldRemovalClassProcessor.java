package com.allatori.transform;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.ObfuscationLogger;

public class FieldRemovalClassProcessor implements ClassProcessor {
    public RenamedClassRegistry scopeFilter;

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    public FieldRemovalClassProcessor(RenamedClassRegistry secondaryScopeFilter) {
        this.scopeFilter = secondaryScopeFilter;
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
        int length = constantPoolNameAndTypeArray.length - 1;
        int index = length;
        while (length >= 0) {
            ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[index];
            if (ObfuscationContext.getClassNameCollector().checkRenamedClassRegistry(this.scopeFilter, secondaryClassFileContext, constantPoolNameAndType)) {
                secondaryClassFileContext.removeField(constantPoolNameAndType);
                ObfuscationContext.getClassNameCollector().processString("" + secondaryClassFileContext.getInternalClassName() + "." + constantPoolNameAndType.getString() + constantPoolNameAndType.getStringValue());
                ObfuscationLogger.logMessageToMapping(" [remove-fields] removed " + secondaryClassFileContext.getInternalClassName() + "." + constantPoolNameAndType.getString() + " " + constantPoolNameAndType.getStringValue());
            }
            index--;
            length = index;
        }
    }
}
