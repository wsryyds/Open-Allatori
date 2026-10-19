package com.allatori.app;


import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.util.Iterator;
import java.util.Vector;
import com.allatori.bytecode.support.DateInitializerFactory;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.DeclarationSorter;
import com.allatori.naming.FieldEqualityStrategy;
import com.allatori.naming.NameMappingBuilder;
import com.allatori.transform.AnnotationProcessingClassProcessor;
import com.allatori.transform.ClassProcessor;
import com.allatori.transform.ConfusableNameGenerator;
import com.allatori.transform.ControlFlowObfuscationPass;
import com.allatori.transform.FieldRemovalClassProcessor;
import com.allatori.transform.MethodRemovalClassProcessor;
import com.allatori.transform.ObfuscationPhase;
import com.allatori.transform.StringConstantEnvelopePass;
import com.allatori.transform.StringDecryptorGenerator;
import com.allatori.transform.StringDecryptorInjector;
import com.allatori.transform.StringEncryptionPass;
import com.allatori.transform.StringTableHolder;
import com.allatori.transform.SyntheticMemberMarkingPass;
import com.allatori.transform.WatermarkInjector;
import com.allatori.util.ClassFormatException;
import com.allatori.util.LicenseCheckInjector;
import com.allatori.util.LicenseHardwareIdPatcher;
import com.allatori.util.ObfuscationLogger;
import java.io.IOException;


public class JarOutputWriter {
    public RenamedClassRegistry programContext;
    public boolean closed = false;

    public JarOutputWriter(RenamedClassRegistry secondaryProgramContext) {
        this.programContext = secondaryProgramContext;
        ParsedMethod.setMethodEqualityStrategy(FieldEqualityStrategy.getFieldEqualityStrategy());
        StringTableHolder.updateMaxLength(Integer.toBinaryString(secondaryProgramContext.getValue()).length());
        ConfusableNameGenerator.setValueValue(Integer.toBinaryString(secondaryProgramContext.getValue()).length() + 1);
    }

    public void writeManifest() throws java.io.IOException {
        if (ObfuscationContext.getLicense4JSupportClassNameHolder().hasSupportClassName()) {
            new LicenseHardwareIdPatcher(this.programContext).encryptStringsInClass(null);
        }
        Vector vector = new Vector();
        vector.add(new WatermarkInjector());
        vector.add(new AnnotationProcessingClassProcessor(this.programContext));
        vector.add(new MethodRemovalClassProcessor(this.programContext));
        vector.add(new FieldRemovalClassProcessor(this.programContext));
        if (ObfuscationContext.getArchiveWriteContext().getEntryName() != null && ObfuscationContext.getArchiveWriteContext().getArchiveName() != null) {
            vector.add(new LicenseCheckInjector(this.programContext));
        }
        if (ObfuscationContext.getArchiveContext().getTimestamp() != null) {
            vector.add(new DateInitializerFactory(this.programContext));
        }
        int secondaryIndex = ObfuscationContext.getStringEncryptionPolicyConfig().getStringEncryptionLevel();
        ObfuscationContext.getStringEncryptionPolicyConfig();
        if (secondaryIndex == 1) {
            StringEncryptionPass stringEncryptionPass = new StringEncryptionPass(this.programContext);
            if (stringEncryptionPass.isEnabled()) {
                vector.add(stringEncryptionPass);
                this.closed = true;
            } else {
                vector.add(new StringDecryptorGenerator(this.programContext));
            }
        } else {
            vector.add(new StringDecryptorGenerator(this.programContext));
        }
        vector.add(new SyntheticMemberMarkingPass(this.programContext));
        vector.add(new ControlFlowObfuscationPass(this.programContext));
        vector.add(new ObfuscationPhase(this.programContext));
        Iterator itM = this.programContext.getIterator();
        while (itM.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) itM.next();
            if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.programContext, secondaryClassFileContext)) {
                Iterator iterator = vector.iterator();
                while (iterator.hasNext()) {
                    ClassProcessor transformer = (ClassProcessor) iterator.next();
                    transformer.encryptStringsInClass(secondaryClassFileContext);
                    iterator = iterator;
                }
            }
        }
        Iterator currentIterator = vector.iterator();
        while (currentIterator.hasNext()) {
            ClassProcessor classProcessor = (ClassProcessor) currentIterator.next();
            currentIterator = currentIterator;
            classProcessor.addDecryptorClassIfNeeded();
        }
    }

    public void writeClasses() throws java.io.IOException {
        Iterator itM = this.programContext.getIterator();
        while (itM.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) itM.next();
            if (secondaryClassFileContext.getSuperClassName().startsWith("javax.microedition.")) {
                ObfuscationContext.getStringEncryptionPolicyConfig().setFlagValue(true);
                break;
            } else if (secondaryClassFileContext.getSuperClassName().startsWith("android.")) {
                ObfuscationContext.getStringEncryptionPolicyConfig().setFlagEntry(true);
                break;
            }
        }
        writeManifest();
        DeclarationSorter secondaryDeclarationSorter = new DeclarationSorter(this.programContext);
        Iterator currentItM = this.programContext.getIterator();
        while (currentItM.hasNext()) {
            ClassFileContext alternateClassFileContext = (ClassFileContext) currentItM.next();
            if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.programContext, alternateClassFileContext)) {
                secondaryDeclarationSorter.encryptStringsInClass(alternateClassFileContext);
            }
        }
        writeResources();
        secondaryDeclarationSorter.addDecryptorClassIfNeeded();
        ClassProcessor classProcessor = this.closed ? new StringConstantEnvelopePass(this.programContext) : new ArchiveWriterContext(this.programContext);
        Iterator secondaryItM = this.programContext.getIterator();
        while (secondaryItM.hasNext()) {
            ClassFileContext auxiliaryClassFileContext = (ClassFileContext) secondaryItM.next();
            if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.programContext, auxiliaryClassFileContext)) {
                classProcessor.encryptStringsInClass(auxiliaryClassFileContext);
            }
        }
        classProcessor.addDecryptorClassIfNeeded();
        finalizeJar();
        new StringDecryptorInjector(this.programContext).encryptStringsInClass(null);
    }

    public void writeResources() throws java.io.IOException {
        try {
            new NameMappingBuilder(this.programContext).buildAllMappings();
        } catch (ClassFormatException unused) {
            try {
                ObfuscationLogger.logWarning("Rerunning obfuscation due to un-renamed packages.");
                new NameMappingBuilder(this.programContext).buildAllMappings();
            } catch (ClassFormatException secondaryUnused) {
            }
        }
    }

    public void finalizeJar() throws java.io.IOException {
        ObfuscationTaskState secondaryObfuscationTaskState = new ObfuscationTaskState(this.programContext);
        Iterator itM = this.programContext.getIterator();
        while (itM.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) itM.next();
            if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.programContext, secondaryClassFileContext)) {
                secondaryObfuscationTaskState.setClassfileReader(secondaryClassFileContext);
            }
        }
    }
}
