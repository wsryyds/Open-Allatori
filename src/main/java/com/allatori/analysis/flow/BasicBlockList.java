package com.allatori.analysis.flow;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import com.allatori.bytecode.model.BytecodeInstructionNode;
import com.allatori.util.EmptyConstructorToken;


public final class BasicBlockList {
    public List blocks;
    public List edges;

    public void execute() {
        processValue(0);
    }

    public BytecodeInstructionNode convertValueToBytecodeInstructionNode(int index) {
        return (BytecodeInstructionNode) this.edges.get(index);
    }

    public BasicBlockList(EmptyConstructorToken emptyConstructorToken) {
        this();
    }

    public int getValue() {
        return this.edges.size();
    }

    public boolean checkCondition() {
        return this.edges.isEmpty();
    }

    public void processBytecodeInstructionNode(BytecodeInstructionNode secondaryBytecodeInstructionNode, ArrayList arrayList) {
        this.edges.add(secondaryBytecodeInstructionNode);
        this.blocks.add(arrayList);
    }

    public ArrayList convertValueToItems(int index) {
        return (ArrayList) this.blocks.get(index);
    }

    public void processValue(int index) {
        this.edges.remove(index);
        this.blocks.remove(index);
    }

    public BasicBlockList() {
        this.edges = new Vector();
        this.blocks = new Vector();
    }
}
