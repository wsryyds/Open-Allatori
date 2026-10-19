package com.allatori.classfile.constpool;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.util.Arrays;
import com.allatori.bytecode.support.ReferenceTypeComparator;
import com.allatori.util.EntryNameComparator;


public class ReferenceTypeEntry extends ReferenceTypeComparator {
    public static String[] stringsStringArray = {"abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const", "continue", "default", "do", "double", "else", "enum", "extends", "false", "final", "finally", "float", "for", "goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native", "new", "null", "package", "private", "protected", "public", "return", "short", "static", "strictfp", "super", "switch", "synchronized", "this", "throw", "throws", "transient", "true", "try", "void", "volatile", "while"};

    static {
        Arrays.sort(stringsStringArray, new EntryNameComparator());
    }

    public ReferenceTypeEntry() {
        super(stringsStringArray);
    }
}
