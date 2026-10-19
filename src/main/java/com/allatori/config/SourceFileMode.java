package com.allatori.config;
public class SourceFileMode {
    public int sourceFileMode = 1;
    public final ObfuscationConfig obfuscationConfig;

    public int getSourceFileMode() {
        return this.sourceFileMode;
    }

    public void setSourceFileMode(int index) {
        this.sourceFileMode = index;
    }

    public SourceFileMode(ObfuscationConfig secondaryObfuscationConfig) {
        this.obfuscationConfig = secondaryObfuscationConfig;
    }
}
