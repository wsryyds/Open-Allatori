package com.allatori.classfile.model;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.model.InstructionNode;
import com.allatori.classfile.attribute.NamedAttributeChain;
import com.allatori.classfile.type.TypePath;

public final class ClassFileParseState {
    public NamedAttributeChain[] namedAttributeChains;
    public Object[] objects;
    public int value;
    public int[] ints;
    public String string;
    public int valueValue;
    public Object[] objectsValue;
    public TypePath typePath;
    public char[] chars;
    public InstructionNode[] instructionNodes;
    public InstructionNode[] instructionNodesValue;
    public InstructionNode[] instructionNodesEntry;
    public int valueEntry;
    public int valueNode;
    public int valueItem;
    public int valueTable;
    public int valueList;
    public int valueMap;
    public String stringValue;
}
