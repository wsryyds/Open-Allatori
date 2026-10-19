package com.allatori.bytecode.model;

import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.classfile.model.ClassInfoCollection;
import com.allatori.config.ObfuscationContext;

public class LabelRef {
    public LabelNode labelNode;
    public LabelNode labelNodeValue;
    public ClassInfoCollection classInfoCollection;
    public final ObfuscationContext obfuscationContext;

    public LabelRef(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }
}
