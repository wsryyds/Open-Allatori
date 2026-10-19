package com.allatori.util;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.transform.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.config.ObfuscationContext;
import com.allatori.transform.ClassProcessor;

public class LicenseHardwareIdPatcher implements ClassProcessor {
    public RenamedClassRegistry renamedClassRegistry;

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    public LicenseHardwareIdPatcher(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
        int secondaryIndex;
        try {
            ClassFileContext foundClassFileContext = this.renamedClassRegistry.findClassByName("com.license4j.HardwareID");
            if (foundClassFileContext != null && (secondaryIndex = foundClassFileContext.getConstantPoolGen().getValueEntry("resources/d.bfi")) != -1) {
                ((Utf8Constant) foundClassFileContext.getConstantPoolGen().getConstant(secondaryIndex)).setUtf8Value(ObfuscationContext.getLicense4JSupportClassNameHolder().getSupportClassName());
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}
