package com.allatori.config;
public class OutputLogConfig {
    public String logFileName;
    public final ObfuscationContext obfuscationContext;
    public int compressionLevel = -1;
    public boolean keepDuplicateEntries = false;

    public void setCompressionLevel(int index) {
        this.compressionLevel = index;
    }

    public int getCompressionLevel() {
        return this.compressionLevel;
    }

    public void setKeepDuplicateEntries(boolean condition) {
        this.keepDuplicateEntries = condition;
    }

    public void setLogFileName(String text) {
        this.logFileName = text;
    }

    public OutputLogConfig(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public boolean shouldKeepDuplicateEntries() {
        return this.keepDuplicateEntries;
    }

    public String getLogFileName() {
        return this.logFileName;
    }
}
