package com.allatori.util;


import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import java.util.HashSet;
import java.util.Vector;
import com.allatori.bytecode.model.BranchTarget;
import com.allatori.bytecode.model.LabelNode;
import com.allatori.bytecode.model.ObjectTypePair;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.type.TypeComparator;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.ShuffleRandomizer;
import com.allatori.classfile.attribute.SourceFileAttribute;



public class StackTraceSourceFileRemapper {
    public TypeComparator typeComparator = ObfuscationContext.getObfuscationConfig().getNamingConfig().createSourceFileNameGenerator();
    public Vector renamedSourceFiles = new Vector();
    public LabelNode sourceFileMap = new LabelNode();
    public HashSet items = new HashSet();
    public Vector itemsValue = new Vector();
    public LabelNode methodLineRanges = new LabelNode();
    public String string = "\" s=\"";
    public String stringValue = "\" e=\"";

    public Vector getRenamedSourceFiles() {
        return this.renamedSourceFiles;
    }

    public Vector getItemsValue() {
        return this.itemsValue;
    }

    public void registerRename(String text, String secondaryText) {
        this.renamedSourceFiles.add(new ObjectTypePair(text, secondaryText));
        this.sourceFileMap.processString(text, secondaryText);
        this.items.add(secondaryText);
    }

    public LabelNode getMethodLineRanges() {
        return this.methodLineRanges;
    }

    public void remapClassSourceFile(ClassFileContext secondaryClassFileContext) {
        int secondaryIndex = ObfuscationContext.getObfuscationConfig().getLevelConfig().getSourceFileMode();
        ObfuscationContext.getObfuscationConfig().getLevelConfig();
        if (secondaryIndex == 2) {
            return;
        }
        int alternateIndex = ObfuscationContext.getObfuscationConfig().getLevelConfig().getSourceFileMode();
        ObfuscationContext.getObfuscationConfig().getLevelConfig();
        if (alternateIndex == 3) {
            ClassFileAttribute[] classFileAttributeArray = secondaryClassFileContext.getAttributes();
            int length = classFileAttributeArray.length - 1;
            int index = length;
            while (length >= 0) {
                ClassFileAttribute classFileAttribute = classFileAttributeArray[index];
                if (classFileAttribute instanceof SourceFileAttribute) {
                    secondaryClassFileContext.removeAttribute(classFileAttribute);
                    return;
                } else {
                    index--;
                    length = index;
                }
            }
            return;
        }
        int auxiliaryIndex = ObfuscationContext.getObfuscationConfig().getLevelConfig().getSourceFileMode();
        ObfuscationContext.getObfuscationConfig().getLevelConfig();
        if (auxiliaryIndex == 1) {
            ClassFileAttribute[] secondaryClassFileAttributeArray = secondaryClassFileContext.getAttributes();
            int outputLength = secondaryClassFileAttributeArray.length - 1;
            int additionalIndex = outputLength;
            while (outputLength >= 0) {
                ClassFileAttribute secondaryClassFileAttribute = secondaryClassFileAttributeArray[additionalIndex];
                if (!(secondaryClassFileAttribute instanceof SourceFileAttribute)) {
                    additionalIndex--;
                    outputLength = additionalIndex;
                } else {
                    SourceFileAttribute constantPoolStringEntry = (SourceFileAttribute) secondaryClassFileAttribute;
                    String text = constantPoolStringEntry.getStringConstantPoolStringEntry();
                    String secondaryText = this.sourceFileMap.convertStringToString(text);
                    String alternateText = secondaryText;
                    if (secondaryText == null) {
                        do {
                            alternateText = this.typeComparator.nextName();
                        } while (this.items.contains(alternateText));
                        this.renamedSourceFiles.add(new ObjectTypePair(text, alternateText));
                        this.sourceFileMap.processString(text, alternateText);
                        this.items.add(alternateText);
                    }
                    constantPoolStringEntry.setValue(secondaryClassFileContext.getConstantPoolGen().addUtf8(alternateText));
                    return;
                }
            }
        }
    }

    public void processString(String text, MethodInfo secondaryMethodInfo) {
        int secondaryIndex = ObfuscationContext.getObfuscationConfig().getLevelConfig().getSourceFileMode();
        ObfuscationContext.getObfuscationConfig().getLevelConfig();
        if (secondaryIndex == 2) {
            return;
        }
        int alternateIndex = ObfuscationContext.getObfuscationConfig().getLevelConfig().getSourceFileMode();
        ObfuscationContext.getObfuscationConfig().getLevelConfig();
        if (alternateIndex == 3) {
            secondaryMethodInfo.executeValueMethodInfo();
            return;
        }
        int auxiliaryIndex = ObfuscationContext.getObfuscationConfig().getLevelConfig().getSourceFileMode();
        ObfuscationContext.getObfuscationConfig().getLevelConfig();
        if (auxiliaryIndex != 1) {
            return;
        }
        BranchTarget[] branchTargetArray = secondaryMethodInfo.getBranchTargets();
        int index = Integer.MAX_VALUE;
        int additionalIndex = Integer.MIN_VALUE;
        int length = branchTargetArray.length - 1;
        int workingIndex = length;
        while (length >= 0) {
            BranchTarget secondaryBranchTarget = branchTargetArray[workingIndex];
            int temporaryIndex = secondaryBranchTarget.getByteOffset();
            if (temporaryIndex < index) {
                index = temporaryIndex;
            }
            if (temporaryIndex > additionalIndex) {
                additionalIndex = temporaryIndex;
            }
            if (temporaryIndex > this.itemsValue.size() - 1) {
                int size = this.itemsValue.size();
                int candidateIndex = (temporaryIndex - size) + 200;
                Vector vector = new Vector(candidateIndex);
                int outputIndex = 0;
                int sourceIndex = 0;
                while (outputIndex < candidateIndex) {
                    int targetIndex = sourceIndex;
                    sourceIndex++;
                    vector.add(new Integer(size + targetIndex));
                    outputIndex = sourceIndex;
                }
                ShuffleRandomizer.shuffleList(vector);
                this.itemsValue.addAll(vector);
            }
            workingIndex--;
            secondaryBranchTarget.setByteOffset(((Integer) this.itemsValue.get(temporaryIndex)).intValue());
            length = workingIndex;
        }
        if (index < Integer.MAX_VALUE) {
            this.methodLineRanges.processString("" + text + "&" + secondaryMethodInfo.getName() + "&" + secondaryMethodInfo.getMemberName(), "" + this.string + index + this.stringValue + additionalIndex);
        }
    }
}
