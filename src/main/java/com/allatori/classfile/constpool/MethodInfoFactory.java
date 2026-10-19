package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import java.io.IOException;

public class MethodInfoFactory {
    public static MethodInfo computeMethodInfo(ParsedMethod secondaryParsedMethod, String text, ConstantPoolGen secondaryConstantPoolGen, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        secondaryParsedMethod.setConstantPool(secondaryParsedConstantPool);
        return new MethodInfo(secondaryParsedMethod, text, secondaryConstantPoolGen);
    }
}
