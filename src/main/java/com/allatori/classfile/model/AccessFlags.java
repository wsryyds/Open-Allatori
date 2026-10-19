package com.allatori.classfile.model;
import java.io.Serializable;

public abstract class AccessFlags implements Serializable {
    public int accessFlags;

    public final boolean isProtected() {
        return (this.accessFlags & 4) != 0;
    }

    public final boolean isStrict() {
        return (this.accessFlags & 2048) != 0;
    }

    public final boolean isEnum() {
        return (this.accessFlags & 16384) != 0;
    }

    public final void setEnum(boolean condition) {
        setFlag(16384, condition);
    }

    public final void setPrivate(boolean condition) {
        setFlag(2, condition);
    }

    public final void setStrict(boolean condition) {
        setFlag(2048, condition);
    }

    public final void setAccessFlags(int index) {
        this.accessFlags = index;
    }

    public final void setFinal(boolean condition) {
        setFlag(16, condition);
    }

    public final void setNative(boolean condition) {
        setFlag(256, condition);
    }

    public final void setPublic(boolean condition) {
        setFlag(1, condition);
    }

    public final void setProtected(boolean condition) {
        setFlag(4, condition);
    }

    public final boolean isAbstract() {
        return (this.accessFlags & 1024) != 0;
    }

    public final int getAccessFlags() {
        return this.accessFlags;
    }

    public final boolean isSynchronizedOrSuper() {
        return (this.accessFlags & 32) != 0;
    }

    public final boolean isPublic() {
        return (this.accessFlags & 1) != 0;
    }

    public final boolean isFinal() {
        return (this.accessFlags & 16) != 0;
    }

    public final boolean isVolatileOrBridge() {
        return (this.accessFlags & 64) != 0;
    }

    public final void setVolatileOrBridge(boolean condition) {
        setFlag(64, condition);
    }

    public final int getRawAccessFlags() {
        return this.accessFlags;
    }

    public AccessFlags() {
    }

    public final boolean isAnnotation() {
        return (this.accessFlags & 8192) != 0;
    }

    public final boolean isInterface() {
        return (this.accessFlags & 512) != 0;
    }

    public final void setFlag(int index) {
        setAccessFlags(index);
    }

    public final boolean isSynthetic() {
        return (this.accessFlags & 4096) != 0;
    }

    public final void setSynthetic(boolean condition) {
        setFlag(4096, condition);
    }

    public final void setSynchronizedOrSuper(boolean condition) {
        setFlag(32, condition);
    }

    public final boolean isStatic() {
        return (this.accessFlags & 8) != 0;
    }

    public AccessFlags(int index) {
        this.accessFlags = index;
    }

    public final void setInterface(boolean condition) {
        setFlag(512, condition);
    }

    public final void setAnnotation(boolean condition) {
        setFlag(8192, condition);
    }

    public final boolean isTransientOrVarargs() {
        return (this.accessFlags & 128) != 0;
    }

    public final boolean isPrivate() {
        return (this.accessFlags & 2) != 0;
    }

    public final void setAbstract(boolean condition) {
        setFlag(1024, condition);
    }

    public final void setStatic(boolean condition) {
        setFlag(8, condition);
    }

    public final boolean isNative() {
        return (this.accessFlags & 256) != 0;
    }

    public final void setTransientOrVarargs(boolean condition) {
        setFlag(128, condition);
    }

    public final void setFlag(int index, boolean condition) {
        if ((this.accessFlags & index) != 0) {
            if (condition) {
                return;
            }
            this.accessFlags ^= index;
        } else if (condition) {
            this.accessFlags |= index;
        }
    }
}
