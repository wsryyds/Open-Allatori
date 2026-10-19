package com.allatori.naming;


import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import java.util.List;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.config.ObfuscationContext;
import com.allatori.classfile.attribute.annotation.AnnotationValueReference;



public class NameRegistryContext {
    public final ObfuscationContext programContext;
    public MemberRuleTable counter = new MemberRuleTable(1);

    public NameRegistryContext(ObfuscationContext secondaryProgramContext) {
        this.programContext = secondaryProgramContext;
    }

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.counter.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public int computeValue(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo) {
        List listM;
        if (!ObfuscationContext.getStringEncryptionPolicyConfig().isFlagValue() && secondaryMethodInfo.getName().startsWith("Allatori")) {
            return 1;
        }
        boolean condition = true;
        MemberReference[] memberReferenceArray = secondaryMethodInfo.getMemberReferences();
        while (true) {
            MemberReference[] c237Arr = memberReferenceArray;
            int length = c237Arr.length;
            int index = 0;
            int secondaryIndex = 0;
            while (index < length) {
                MemberReference secondaryMemberReference = c237Arr[secondaryIndex];
                if ("Lcom/allatori/annotations/DisableExtensiveFlowObfuscation;".equals(secondaryMemberReference.getRawName())) {
                    return 0;
                }
                if ("Lcom/allatori/annotations/NormalExtensiveFlowObfuscation;".equals(secondaryMemberReference.getRawName())) {
                    return 1;
                }
                if ("Lcom/allatori/annotations/MaximumExtensiveFlowObfuscation;".equals(secondaryMemberReference.getRawName())) {
                    return 2;
                }
                if ("Lcom/allatori/annotations/ExtensiveFlowObfuscation;".equals(secondaryMemberReference.getRawName()) && (listM = secondaryMemberReference.getParts()) != null && listM.size() > 0 && ((AnnotationValueReference) listM.get(0)).getConstantValue() != null) {
                    if ("maximum".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                        return 2;
                    }
                    if ("normal".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                        return 1;
                    }
                    if ("disable".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                        return 0;
                    }
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
            if (!condition) {
                if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry() && ObfuscationContext.getStringEncryptionPolicyConfig().isFlagNode()) {
                    return 0;
                }
                return this.counter.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryMethodInfo);
            }
            condition = false;
            memberReferenceArray = secondaryClassFileContext.getMemberReferences();
        }
    }
}
