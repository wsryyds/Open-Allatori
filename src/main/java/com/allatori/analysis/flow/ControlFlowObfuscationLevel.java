package com.allatori.analysis.flow;
import com.allatori.config.*;
import com.allatori.config.ControlFlowObfuscationTuner;

public class ControlFlowObfuscationLevel {
    public String string;
    public int value;
    public int valueValue;

    public static int getLevel(ControlFlowObfuscationLevel controlFlowObfuscationLevel) {
        return controlFlowObfuscationLevel.value;
    }

    public ControlFlowObfuscationLevel(String text, int index, int secondaryIndex, ControlFlowObfuscationTuner controlFlowObfuscationTuner) {
        this(text, index, secondaryIndex);
    }

    public ControlFlowObfuscationLevel(String text, int index, int secondaryValue) {
        this.string = text;
        this.valueValue = index;
        this.value = secondaryValue;
    }

    public static String getName(ControlFlowObfuscationLevel controlFlowObfuscationLevel) {
        return controlFlowObfuscationLevel.string;
    }

    public static int getOrdinal(ControlFlowObfuscationLevel controlFlowObfuscationLevel) {
        return controlFlowObfuscationLevel.valueValue;
    }
}
