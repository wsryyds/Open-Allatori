package com.allatori.classfile.visitor;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.model.LinkedListNode;
import com.allatori.bytecode.support.JvmOpcodeConstants;
import com.allatori.classfile.attribute.NamedAttributeChain;
import com.allatori.classfile.type.TypePath;

public abstract class AbstractClassVisitor {
    public final int value;
    public AbstractClassVisitor abstractClassVisitor;

    public AbstractClassVisitor(int index) {
        this(index, null);
    }

    public static String convertValueToString(int index) {
        return "Unsupported api " + index;
    }

    public AbstractClassVisitor getAbstractClassVisitor() {
        return this.abstractClassVisitor;
    }

    public void beginClass(int index, int secondaryIndex, String text, String secondaryText, String alternateText, String[] interfaceNames) {
        if (this.value < 524288 && (secondaryIndex & 65536) != 0) {
            throw new UnsupportedOperationException("Records requires ASM8");
        }
        if (this.abstractClassVisitor != null) {
            this.abstractClassVisitor.beginClass(index, secondaryIndex, text, secondaryText, alternateText, interfaceNames);
        }
    }

    public FieldVisitorBase addRecordComponent(String text, String secondaryText, String alternateText) {
        if (this.value < 524288) {
            throw new UnsupportedOperationException("Record requires ASM8");
        }
        if (this.abstractClassVisitor != null) {
            return this.abstractClassVisitor.addRecordComponent(text, secondaryText, alternateText);
        }
        return null;
    }

    public void setEnclosingMethod(String text, String secondaryText, String alternateText) {
        if (this.abstractClassVisitor != null) {
            this.abstractClassVisitor.setEnclosingMethod(text, secondaryText, alternateText);
        }
    }

    public void addPermittedSubclass(String text) {
        if (this.value < 589824) {
            throw new UnsupportedOperationException("PermittedSubclasses requires ASM9");
        }
        if (this.abstractClassVisitor != null) {
            this.abstractClassVisitor.addPermittedSubclass(text);
        }
    }

    public ModuleVisitor setModuleWriter(String text, int index, String secondaryText) {
        if (this.value < 393216) {
            throw new UnsupportedOperationException("Module requires ASM6");
        }
        if (this.abstractClassVisitor != null) {
            return this.abstractClassVisitor.setModuleWriter(text, index, secondaryText);
        }
        return null;
    }

    public AsmAnnotationVisitor addTypeAnnotation(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (this.value < 327680) {
            throw new UnsupportedOperationException("TypeAnnotation requires ASM5");
        }
        if (this.abstractClassVisitor != null) {
            return this.abstractClassVisitor.addTypeAnnotation(index, secondaryTypePath, text, condition);
        }
        return null;
    }

    public void execute() {
        if (this.abstractClassVisitor != null) {
            this.abstractClassVisitor.execute();
        }
    }

    public void addNestMember(String text) {
        if (this.value < 458752) {
            throw new UnsupportedOperationException("NestMember requires ASM7");
        }
        if (this.abstractClassVisitor != null) {
            this.abstractClassVisitor.addNestMember(text);
        }
    }

    public void addTypeReference(NamedAttributeChain secondaryNamedAttributeChain) {
        if (this.abstractClassVisitor != null) {
            this.abstractClassVisitor.addTypeReference(secondaryNamedAttributeChain);
        }
    }

    public AbstractClassVisitor(int index, AbstractClassVisitor secondaryAbstractClassVisitor) {
        if (index != 589824 && index != 524288 && index != 458752 && index != 393216 && index != 327680 && index != 262144 && index != 17432576) {
            throw new IllegalArgumentException(convertValueToString(index));
        }
        if (index == 17432576) {
            JvmOpcodeConstants.processObject(this);
        }
        this.value = index;
        this.abstractClassVisitor = secondaryAbstractClassVisitor;
    }

    public void setSourceFile(String text, String secondaryText) {
        if (this.abstractClassVisitor != null) {
            this.abstractClassVisitor.setSourceFile(text, secondaryText);
        }
    }

    public void addInnerClass(String text, String secondaryText, String alternateText, int index) {
        if (this.abstractClassVisitor != null) {
            this.abstractClassVisitor.addInnerClass(text, secondaryText, alternateText, index);
        }
    }

    public MethodVisitorBase addMethod(int index, String text, String secondaryText, String alternateText, String[] interfaceNames) {
        if (this.abstractClassVisitor != null) {
            return this.abstractClassVisitor.addMethod(index, text, secondaryText, alternateText, interfaceNames);
        }
        return null;
    }

    public AsmAnnotationVisitor addAnnotation(String text, boolean condition) {
        if (this.abstractClassVisitor != null) {
            return this.abstractClassVisitor.addAnnotation(text, condition);
        }
        return null;
    }

    public void setNestHost(String text) {
        if (this.value < 458752) {
            throw new UnsupportedOperationException("NestHost requires ASM7");
        }
        if (this.abstractClassVisitor != null) {
            this.abstractClassVisitor.setNestHost(text);
        }
    }

    public LinkedListNode addField(int index, String text, String secondaryText, String alternateText, Object objectValue) {
        if (this.abstractClassVisitor != null) {
            return this.abstractClassVisitor.addField(index, text, secondaryText, alternateText, objectValue);
        }
        return null;
    }
}
