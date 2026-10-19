package com.allatori.bytecode.model;
public final class InstructionEdge {
    public final int weight;
    public InstructionEdge nextEdge;
    public final InstructionNode targetNode;
    public static final int value = Integer.MAX_VALUE;

    public InstructionEdge(int index, InstructionNode secondaryTargetNode, InstructionEdge secondaryNextEdge) {
        this.weight = index;
        this.targetNode = secondaryTargetNode;
        this.nextEdge = secondaryNextEdge;
    }
}
