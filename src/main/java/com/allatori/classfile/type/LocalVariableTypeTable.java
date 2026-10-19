package com.allatori.classfile.type;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.analysis.SubroutineValidationException;
import com.allatori.bytecode.support.BytecodeProcessingException;

public class LocalVariableTypeTable {
    public Type[] localVariableTypes;

    public int getValue() {
        return this.localVariableTypes.length;
    }

    public int hashCode() {
        return this.localVariableTypes.length;
    }

    public Type convertValueToType(int index) {
        return this.localVariableTypes[index];
    }

    public LocalVariableTypeTable getLocalVariableTypeTable() {
        return (LocalVariableTypeTable) clone();
    }

    public void mergeFrom(LocalVariableTypeTable localVariableTypeTable) {
        if (this.localVariableTypes.length != localVariableTypeTable.localVariableTypes.length) {
            throw new BytecodeProcessingException("Merging LocalVariables of different size?!? From different methods or what?!?");
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.localVariableTypes.length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            mergeSlotAt(localVariableTypeTable, alternateIndex);
            index = secondaryIndex;
        }
    }

    public LocalVariableTypeTable(int index) {
        this.localVariableTypes = new Type[index];
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < index) {
            this.localVariableTypes[secondaryIndex] = Type.type;
            secondaryIndex++; // fix-loop-order: iinc 0,1 (off 29) precedes aastore (off 32); store uses pre-increment index
            outputIndex = secondaryIndex;
        }
    }

    public void setLocalType(int index, Type secondaryType) {
        if (secondaryType == Type.basicTypeItem || secondaryType == Type.basicTypeNode || secondaryType == Type.basicTypeValue || secondaryType == Type.basicTypeSource) {
            throw new BytecodeProcessingException("LocalVariables do not know about '" + secondaryType + "'. Use Type.INT instead.");
        }
        this.localVariableTypes[index] = secondaryType;
    }

    public boolean equals(Object objectValue) {
        if (!(objectValue instanceof LocalVariableTypeTable)) {
            return false;
        }
        LocalVariableTypeTable localVariableTypeTable = (LocalVariableTypeTable) objectValue;
        if (this.localVariableTypes.length != localVariableTypeTable.localVariableTypes.length) {
            return false;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.localVariableTypes.length) {
            if (!this.localVariableTypes[secondaryIndex].equals(localVariableTypeTable.localVariableTypes[secondaryIndex])) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return true;
    }

    public Object clone() {
        LocalVariableTypeTable localVariableTypeTable = new LocalVariableTypeTable(this.localVariableTypes.length);
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.localVariableTypes.length) {
            Type[] c411Arr = localVariableTypeTable.localVariableTypes;
            int alternateIndex = secondaryIndex;
            Type secondaryType = this.localVariableTypes[alternateIndex];
            secondaryIndex++;
            c411Arr[alternateIndex] = secondaryType;
            index = secondaryIndex;
        }
        return localVariableTypeTable;
    }

    public void mergeSlotAt(LocalVariableTypeTable localVariableTypeTable, int index) {
        try {
            if (!(this.localVariableTypes[index] instanceof UninitializedObjectVerificationType) && (localVariableTypeTable.localVariableTypes[index] instanceof UninitializedObjectVerificationType)) {
                throw new SubroutineValidationException("Backwards branch with an uninitialized object in the local variables detected.");
            }
            if (!this.localVariableTypes[index].equals(localVariableTypeTable.localVariableTypes[index]) && (this.localVariableTypes[index] instanceof UninitializedObjectVerificationType) && (localVariableTypeTable.localVariableTypes[index] instanceof UninitializedObjectVerificationType)) {
                throw new SubroutineValidationException("Backwards branch with an uninitialized object in the local variables detected.");
            }
            if ((this.localVariableTypes[index] instanceof UninitializedObjectVerificationType) && !(localVariableTypeTable.localVariableTypes[index] instanceof UninitializedObjectVerificationType)) {
                this.localVariableTypes[index] = ((UninitializedObjectVerificationType) this.localVariableTypes[index]).getClassName();
            }
            if (!(this.localVariableTypes[index] instanceof ReferenceType) || !(localVariableTypeTable.localVariableTypes[index] instanceof ReferenceType)) {
                if (this.localVariableTypes[index].equals(localVariableTypeTable.localVariableTypes[index])) {
                    return;
                }
                this.localVariableTypes[index] = Type.type;
            } else {
                if (this.localVariableTypes[index].equals(localVariableTypeTable.localVariableTypes[index])) {
                    return;
                }
                ReferenceType secondaryReferenceType = ((ReferenceType) this.localVariableTypes[index]).mergeTypes((ReferenceType) localVariableTypeTable.localVariableTypes[index]);
                if (secondaryReferenceType == null) {
                    throw new BytecodeProcessingException("Could not load all the super classes of '" + this.localVariableTypes[index] + "' and '" + localVariableTypeTable.localVariableTypes[index] + "'.");
                }
                this.localVariableTypes[index] = secondaryReferenceType;
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    public void replaceUninitializedObject(UninitializedObjectVerificationType uninitializedObjectVerificationType) {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.localVariableTypes.length) {
            if (this.localVariableTypes[secondaryIndex] == uninitializedObjectVerificationType) {
                this.localVariableTypes[secondaryIndex] = uninitializedObjectVerificationType.getClassName();
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }
}
