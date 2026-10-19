package com.allatori.bytecode.model;

import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.Type;

public class MethodSignatureModel {
    public int value;
    public Type[] argumentTypes;
    public Type returnType;
    public String methodName;
    public String ownerClassName;

    public MethodSignatureModel(String text, String secondaryMethodName, Type secondaryReturnType, Type[] c411Arr, int index) {
        this.ownerClassName = text;
        this.methodName = secondaryMethodName;
        this.returnType = secondaryReturnType;
        this.argumentTypes = c411Arr;
        this.value = index;
    }
}
