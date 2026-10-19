package com.allatori.analysis.flow;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import java.util.HashMap;
import java.util.Map;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.BytecodeInstructionNode;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.classfile.model.MethodInfo;


public class BasicBlock {
    public final DominatorTree dominatorTree;
    public final BasicBlockMap blockMap;
    public Map entries = new HashMap();

    public static BasicBlockMap getBlockMap(BasicBlock secondaryBasicBlock) {
        return secondaryBasicBlock.blockMap;
    }

    public boolean containsOffset(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        return this.dominatorTree.findBasicBlockContaining(secondaryBytecodeInstructionHandle) == null;
    }

    public BytecodeInstructionNode[] getSuccessors() {
        return (BytecodeInstructionNode[]) this.entries.values().toArray(new BytecodeInstructionNode[this.entries.values().size()]);
    }

    public static DominatorTree getDominatorTree(BasicBlock secondaryBasicBlock) {
        return secondaryBasicBlock.dominatorTree;
    }

    public BytecodeInstructionNode[] getSuccessorsOf(BytecodeInstructionHandle[] c323Arr) {
        BytecodeInstructionNode[] c297Arr = new BytecodeInstructionNode[c323Arr.length];
        int index = 0;
        int secondaryIndex = 0;
        while (index < c323Arr.length) {
            int alternateIndex = secondaryIndex;
            BytecodeInstructionNode secondaryBytecodeInstructionNode = getBlockAt(c323Arr[alternateIndex]);
            secondaryIndex++;
            c297Arr[alternateIndex] = secondaryBytecodeInstructionNode;
            index = secondaryIndex;
        }
        return c297Arr;
    }

    public BasicBlock(MethodInfo secondaryMethodInfo) {
        this.dominatorTree = new DominatorTree(secondaryMethodInfo);
        this.blockMap = new BasicBlockMap(secondaryMethodInfo);
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = secondaryMethodInfo.getDoublyLinkedNode().getBytecodeInstructionHandles();
        int index = 0;
        int secondaryIndex = 0;
        while (index < bytecodeInstructionHandleArray.length) {
            Map map = this.entries;
            BytecodeInstructionHandle secondaryBytecodeInstructionHandle = bytecodeInstructionHandleArray[secondaryIndex];
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            map.put(secondaryBytecodeInstructionHandle, new ControlFlowGraphBuilder(this, bytecodeInstructionHandleArray[alternateIndex]));
            index = secondaryIndex;
        }
    }

    public BytecodeInstructionNode getBlockAt(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        BytecodeInstructionNode resultBytecodeInstructionNode = (BytecodeInstructionNode) this.entries.get(secondaryBytecodeInstructionHandle);
        if (resultBytecodeInstructionNode == null) {
            throw new BytecodeProcessingException("InstructionContext requested for an InstructionHandle that's not known!");
        }
        return resultBytecodeInstructionNode;
    }
}
