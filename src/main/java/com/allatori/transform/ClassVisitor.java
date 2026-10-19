package com.allatori.transform;


import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.classfile.model.MethodInfo;

public interface ClassVisitor {
    public void visitClassModel(MethodInfo secondaryMethodInfo);
}
