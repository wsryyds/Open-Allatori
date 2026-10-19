package com.allatori.bytecode.model;

import com.allatori.bytecode.support.*;
import java.util.Arrays;
import com.allatori.bytecode.support.InstructionStreamReader;


public final class InvokeDynamicCallSite {
    public final Object[] bootstrapArgs;
    public final String methodName;
    public final String descriptor;
    public final InstructionStreamReader bootstrapMethod;

    public static String buildCallSite(String text, String secondaryText, String alternateText, String auxiliaryText) {
        return "" + text + " : " + secondaryText + " " + alternateText + " " + auxiliaryText;
    }

    public InstructionStreamReader getBootstrapMethod() {
        return this.bootstrapMethod;
    }

    public InvokeDynamicCallSite(String text, String secondaryDescriptor, InstructionStreamReader secondaryBootstrapMethod, Object... objArr) {
        this.methodName = text;
        this.descriptor = secondaryDescriptor;
        this.bootstrapMethod = secondaryBootstrapMethod;
        this.bootstrapArgs = objArr;
    }

    public Object convertValueToObject(int index) {
        return this.bootstrapArgs[index];
    }

    public int getValue() {
        return this.bootstrapArgs.length;
    }

    public String getMethodName() {
        return this.methodName;
    }

    public Object[] getBootstrapArgs() {
        return this.bootstrapArgs;
    }

    public int hashCode() {
        return ((this.methodName.hashCode() ^ Integer.rotateLeft(this.descriptor.hashCode(), 8)) ^ Integer.rotateLeft(this.bootstrapMethod.hashCode(), 16)) ^ Integer.rotateLeft(Arrays.hashCode(this.bootstrapArgs), 24);
    }

    public int getValueValue() {
        char charAt = this.descriptor.charAt(0);
        return (charAt == 'J' || charAt == 'D') ? 2 : 1;
    }

    public String getDescriptor() {
        return this.descriptor;
    }

    public boolean equals(Object objectValue) {
        if (objectValue == this) {
            return true;
        }
        if (!(objectValue instanceof InvokeDynamicCallSite)) {
            return false;
        }
        InvokeDynamicCallSite invokeDynamicCallSite = (InvokeDynamicCallSite) objectValue;
        return this.methodName.equals(invokeDynamicCallSite.methodName) && this.descriptor.equals(invokeDynamicCallSite.descriptor) && this.bootstrapMethod.equals(invokeDynamicCallSite.bootstrapMethod) && Arrays.equals(this.bootstrapArgs, invokeDynamicCallSite.bootstrapArgs);
    }
}
