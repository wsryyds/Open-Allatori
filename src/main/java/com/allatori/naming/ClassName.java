package com.allatori.naming;
import com.allatori.classfile.type.TypeTags;


import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.ReferenceType;

public class ClassName extends ReferenceType {
    public String classNameString;

    public boolean checkCondition() throws ClassNotFoundException {
        return !ClassRepositoryFacade.lookupClass(this.classNameString).isNonInterfaceClass();
    }

    public boolean checkConditionValue() throws ClassNotFoundException {
        return ClassRepositoryFacade.lookupClass(this.classNameString).isNonInterfaceClass();
    }

    public String getClassName() {
        return this.classNameString;
    }

    @Override // com.allatori.classfile.type.Type
    public int hashCode() {
        return this.classNameString.hashCode();
    }

    @Override // com.allatori.classfile.type.Type
    public boolean equals(Object objectValue) {
        if (objectValue instanceof ClassName) {
            return ((ClassName) objectValue).classNameString.equals(this.classNameString);
        }
        return false;
    }

    public ClassName(String text) {
        super(TypeTags.OBJECT, "L" + text.replace('.', '/') + ";");
        this.classNameString = text.replace('/', '.');
    }

    /**
     * Helper that re-declares the checked exception the original bytecode's
     * exception table guarded (the handler is unreachable at run time, but the
     * catch clause below only compiles if the try body can throw it).
     */
    private static ParsedClassInfo m0995Checked(String text) throws ClassNotFoundException {
        return ClassRepositoryFacade.lookupClass(text);
    }

    public boolean checkConditionEntry() {
        try {
            return m0995Checked(this.classNameString).isNonInterfaceClass();
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public boolean checkConditionItem() {
        try {
            return !m0995Checked(this.classNameString).isNonInterfaceClass();
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public boolean checkClassName(ClassName secondaryClassName) throws ClassNotFoundException {
        if (checkConditionItem() || secondaryClassName.checkConditionItem()) {
            return false;
        }
        return ClassRepositoryFacade.isSubclassOf(this.classNameString, secondaryClassName.classNameString);
    }

    public boolean checkClassNameValue(ClassName secondaryClassName) throws ClassNotFoundException {
        ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(this.classNameString);
        if (secondaryParsedClassInfo.isPublic()) {
            return true;
        }
        return ClassRepositoryFacade.lookupClass(secondaryClassName.classNameString).getPackageName().equals(secondaryParsedClassInfo.getPackageName());
    }
}
