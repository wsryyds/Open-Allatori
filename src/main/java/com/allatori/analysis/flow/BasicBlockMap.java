package com.allatori.analysis.flow;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import com.allatori.bytecode.analysis.ExceptionHandlerNode;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.naming.NameWithPackage;


public class BasicBlockMap {
    public Map entries = new HashMap();

    public BasicBlockMap(MethodInfo secondaryMethodInfo) {
        ExceptionHandlerNode[] exceptionHandlerNodeArray = secondaryMethodInfo.getExceptionHandlerNodes();
        int index = 0;
        int secondaryIndex = 0;
        while (index < exceptionHandlerNodeArray.length) {
            NameWithPackage nameWithPackage = new NameWithPackage(exceptionHandlerNodeArray[secondaryIndex].getCatchType(), exceptionHandlerNodeArray[secondaryIndex].getHandlerHandle());
            BytecodeInstructionHandle outputBytecodeInstructionHandle = exceptionHandlerNodeArray[secondaryIndex].getEndHandle();
            BytecodeInstructionHandle currentBytecodeInstructionHandle = outputBytecodeInstructionHandle;
            while (outputBytecodeInstructionHandle != exceptionHandlerNodeArray[secondaryIndex].getStartHandle().getNext()) {
                Set set = (Set) this.entries.get(currentBytecodeInstructionHandle);
                Set hashSet = set;
                if (set == null) {
                    hashSet = new HashSet();
                    this.entries.put(currentBytecodeInstructionHandle, hashSet);
                }
                hashSet.add(nameWithPackage);
                currentBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                outputBytecodeInstructionHandle = currentBytecodeInstructionHandle;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public NameWithPackage[] convertBytecodeInstructionHandleToNameWithPackages(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        Set set = (Set) this.entries.get(secondaryBytecodeInstructionHandle);
        return set == null ? new NameWithPackage[0] : (NameWithPackage[]) set.toArray(new NameWithPackage[set.size()]);
    }
}
