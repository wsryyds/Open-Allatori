package com.allatori.transform;


import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.app.ObfuscationEngine;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.model.ClassFileContext;
import java.io.IOException;

public class ObfuscationPhase implements ClassProcessor {
    public RenamedClassRegistry renamedClassRegistry;

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        new ObfuscationEngine(this.renamedClassRegistry).processClassFileContext(secondaryClassFileContext);
    }

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
        executeValue();
    }

    public void executeValue() {
    }

    public ObfuscationPhase(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }
}
