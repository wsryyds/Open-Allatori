package com.allatori.naming;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.transform.*;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;
import com.allatori.transform.ClassProcessor;


public class DeclarationSorter implements ClassProcessor {
    public RenamedClassRegistry renamedClassRegistry;
    public Vector items = new Vector();
    public Vector itemsValue = new Vector();

    public DeclarationSorter(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    public void reorderDeclarations(ClassFileContext secondaryClassFileContext, int index) {
        ObfuscationContext.getStringEncryptionPolicyConfig();
        if (index == 1) {
            ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
            int length = parsedMethodArray.length - 1;
            int secondaryIndex = length;
            while (length >= 0) {
                int alternateIndex = secondaryIndex;
                secondaryIndex--;
                secondaryClassFileContext.removeMethod(parsedMethodArray[alternateIndex]);
                length = secondaryIndex;
            }
            List listAsList = Arrays.asList(parsedMethodArray);
            ShuffleRandomizer.shuffleList(listAsList);
            int size = listAsList.size() - 1;
            int auxiliaryIndex = size;
            while (size >= 0) {
                int additionalIndex = auxiliaryIndex;
                auxiliaryIndex--;
                secondaryClassFileContext.addMethod(parsedMethodArray[additionalIndex]);
                size = auxiliaryIndex;
            }
            return;
        }
        ObfuscationContext.getStringEncryptionPolicyConfig();
        if (index < 100) {
            return;
        }
        ParsedMethod[] secondaryParsedMethodArray = secondaryClassFileContext.getMethods();
        int outputLength = secondaryParsedMethodArray.length - 1;
        int workingIndex = outputLength;
        while (outputLength >= 0) {
            int temporaryIndex = workingIndex;
            workingIndex--;
            secondaryClassFileContext.removeMethod(secondaryParsedMethodArray[temporaryIndex]);
            outputLength = workingIndex;
        }
        List lengthListAsList = Arrays.asList(secondaryParsedMethodArray);
        Collections.sort(lengthListAsList, new FieldNameComparator(this, index));
        int outputSize = lengthListAsList.size() - 1;
        int candidateIndex = outputSize;
        while (outputSize >= 0) {
            int sourceIndex = candidateIndex;
            candidateIndex--;
            secondaryClassFileContext.addMethod(secondaryParsedMethodArray[sourceIndex]);
            outputSize = candidateIndex;
        }
    }

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
        Iterator iterator = this.items.iterator();
        while (iterator.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) iterator.next();
            iterator = iterator;
            ObfuscationContext.getStringEncryptionPolicyConfig();
            processClassFileContext(secondaryClassFileContext, 100);
            ObfuscationContext.getStringEncryptionPolicyConfig();
            reorderDeclarations(secondaryClassFileContext, 100);
        }
        Iterator currentIterator = this.itemsValue.iterator();
        while (currentIterator.hasNext()) {
            ClassFileContext alternateClassFileContext = (ClassFileContext) currentIterator.next();
            currentIterator = currentIterator;
            ObfuscationContext.getStringEncryptionPolicyConfig();
            processClassFileContext(alternateClassFileContext, 101);
            ObfuscationContext.getStringEncryptionPolicyConfig();
            reorderDeclarations(alternateClassFileContext, 101);
        }
        this.items = null;
        this.itemsValue = null;
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
        int resolvedIndex = ObfuscationContext.getStringEncryptionPolicyConfig().resolveClassStringEncryptionMode(this.renamedClassRegistry, secondaryClassFileContext);
        ObfuscationContext.getStringEncryptionPolicyConfig();
        if (resolvedIndex == 100) {
            this.items.add(secondaryClassFileContext);
            return;
        }
        ObfuscationContext.getStringEncryptionPolicyConfig();
        if (resolvedIndex == 101) {
            this.itemsValue.add(secondaryClassFileContext);
        } else {
            processClassFileContext(secondaryClassFileContext, resolvedIndex);
            reorderDeclarations(secondaryClassFileContext, resolvedIndex);
        }
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, int index) {
        ObfuscationContext.getStringEncryptionPolicyConfig();
        if (index == 1) {
            ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
            int length = constantPoolNameAndTypeArray.length - 1;
            int secondaryIndex = length;
            while (length >= 0) {
                int alternateIndex = secondaryIndex;
                secondaryIndex--;
                secondaryClassFileContext.removeField(constantPoolNameAndTypeArray[alternateIndex]);
                length = secondaryIndex;
            }
            List listAsList = Arrays.asList(constantPoolNameAndTypeArray);
            ShuffleRandomizer.shuffleList(listAsList);
            int size = listAsList.size() - 1;
            int auxiliaryIndex = size;
            while (size >= 0) {
                int additionalIndex = auxiliaryIndex;
                auxiliaryIndex--;
                secondaryClassFileContext.addField((ConstantPoolNameAndType) listAsList.get(additionalIndex));
                size = auxiliaryIndex;
            }
            return;
        }
        ObfuscationContext.getStringEncryptionPolicyConfig();
        if (index >= 100) {
            ConstantPoolNameAndType[] secondaryConstantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
            int outputLength = secondaryConstantPoolNameAndTypeArray.length - 1;
            int workingIndex = outputLength;
            while (outputLength >= 0) {
                int temporaryIndex = workingIndex;
                workingIndex--;
                secondaryClassFileContext.removeField(secondaryConstantPoolNameAndTypeArray[temporaryIndex]);
                outputLength = workingIndex;
            }
            List lengthListAsList = Arrays.asList(secondaryConstantPoolNameAndTypeArray);
            Collections.sort(lengthListAsList, new MemberNameComparator(this, index));
            int outputSize = lengthListAsList.size() - 1;
            int candidateIndex = outputSize;
            while (outputSize >= 0) {
                int sourceIndex = candidateIndex;
                candidateIndex--;
                secondaryClassFileContext.addField((ConstantPoolNameAndType) lengthListAsList.get(sourceIndex));
                outputSize = candidateIndex;
            }
        }
    }
}
