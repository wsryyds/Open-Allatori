package com.allatori.analysis.verifier;

import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.classfile.model.ConstantPoolCacheEntry;

public final class VerificationStackFrame extends ConstantPoolCacheEntry {
    public VerificationStackFrame verificationStackFrame;
    public final int valueInt;

    public VerificationStackFrame(int index, int secondaryIndex, String text, String secondaryText, String alternateText, long alternateIndex, int secondaryValueInt) {
        super(index, secondaryIndex, text, secondaryText, alternateText, alternateIndex);
        this.valueInt = secondaryValueInt;
    }

    public VerificationStackFrame(int index, int secondaryIndex, String text, int secondaryValueInt) {
        super(index, secondaryIndex, null, null, text, 0L);
        this.valueInt = secondaryValueInt;
    }

    public VerificationStackFrame(int index, int secondaryIndex, String text, long alternateIndex, int secondaryValueInt) {
        super(index, secondaryIndex, null, null, text, alternateIndex);
        this.valueInt = secondaryValueInt;
    }

    public VerificationStackFrame(int auxiliaryIndex, int additionalIndex, String secondaryText, String alternateText, int alternateValueInt) {
        super(auxiliaryIndex, additionalIndex, null, secondaryText, alternateText, 0L);
        this.valueInt = alternateValueInt;
    }

    public VerificationStackFrame(int alternateIndex, int auxiliaryIndex, long additionalIndex, int alternateValueInt) {
        super(alternateIndex, auxiliaryIndex, null, null, null, additionalIndex);
        this.valueInt = alternateValueInt;
    }
}
