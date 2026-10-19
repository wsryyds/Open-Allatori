package com.allatori.naming;


import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import java.util.TreeSet;
import com.allatori.bytecode.model.InstructionEdge;


public class SortedClassNameSet extends TreeSet {
    @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return InstructionEdge.value;
    }

    @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object objectValue) {
        return true;
    }
}
