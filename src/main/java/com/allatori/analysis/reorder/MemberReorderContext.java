package com.allatori.analysis.reorder;
import com.allatori.config.*;
import com.allatori.config.ObfuscationContext;

public class MemberReorderContext {
    public final ObfuscationContext obfuscationContext;
    public String string;
    public boolean flag = false;
    public String stringValue;

    public void setFlag(boolean condition) {
        this.flag = condition;
    }

    public MemberReorderContext(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public String getStringValue() {
        return this.stringValue;
    }

    public String getString() {
        return this.string;
    }

    public boolean isFlag() {
        return this.flag;
    }

    public void setStringValue(String text) {
        this.stringValue = text;
    }

    public void setString(String text) {
        this.string = text;
    }
}
