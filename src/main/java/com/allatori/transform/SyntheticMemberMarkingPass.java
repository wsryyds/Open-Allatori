package com.allatori.transform;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;

public class SyntheticMemberMarkingPass implements ClassProcessor {
    public RenamedClassRegistry classCollection;

    public SyntheticMemberMarkingPass(RenamedClassRegistry secondaryClassCollection) {
        this.classCollection = secondaryClassCollection;
    }

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
        try {
            ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
            int length = constantPoolNameAndTypeArray.length - 1;
            int index = length;
            while (length >= 0) {
                ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[index];
                if (ObfuscationContext.getSynthetizeMemberPolicy().shouldSynthetizeMethod(this.classCollection, secondaryClassFileContext, constantPoolNameAndType)) {
                    constantPoolNameAndType.setSynthetic(true);
                }
                index--;
                length = index;
            }
            ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
            for (int loopIndex = parsedMethodArray.length - 1; loopIndex >= 0; loopIndex--) {
                ParsedMethod secondaryParsedMethod = parsedMethodArray[loopIndex];
                if (ObfuscationContext.getSynthetizeMemberPolicy().shouldSynthetizeField(this.classCollection, secondaryClassFileContext, secondaryParsedMethod)) {
                    secondaryParsedMethod.setSynthetic(true);
                }
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}
