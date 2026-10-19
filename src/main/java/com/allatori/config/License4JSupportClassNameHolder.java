package com.allatori.config;
public class License4JSupportClassNameHolder {
    public final ObfuscationContext programContext;
    public String supportClassName = null;

    public void setSupportClassName(String text) {
        this.supportClassName = text;
    }

    public boolean hasSupportClassName() {
        return this.supportClassName != null;
    }

    public License4JSupportClassNameHolder(ObfuscationContext secondaryProgramContext) {
        this.programContext = secondaryProgramContext;
    }

    public String getSupportClassName() {
        return this.supportClassName;
    }
}
