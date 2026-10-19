package com.allatori.classfile.type;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.naming.ClassName;

public class UninitializedObjectVerificationType extends ReferenceType implements BytecodeConstants {
    public ClassName classNameC523;

    public ClassName getClassName() {
        return this.classNameC523;
    }

    @Override // com.allatori.classfile.type.Type
    public int hashCode() {
        return this.classNameC523.hashCode();
    }

    public UninitializedObjectVerificationType(ClassName secondaryClassName) {
        super(TypeTags.UNKNOWN, "<UNINITIALIZED OBJECT OF TYPE '" + secondaryClassName.getClassName() + "'>");
        this.classNameC523 = secondaryClassName;
    }

    @Override // com.allatori.classfile.type.Type
    public boolean equals(Object objectValue) {
        if (objectValue instanceof UninitializedObjectVerificationType) {
            return this.classNameC523.equals(((UninitializedObjectVerificationType) objectValue).classNameC523);
        }
        return false;
    }
}
