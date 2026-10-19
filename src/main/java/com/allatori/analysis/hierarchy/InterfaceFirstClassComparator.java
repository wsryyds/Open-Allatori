package com.allatori.analysis.hierarchy;

import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import java.util.Comparator;
import com.allatori.classfile.model.ClassFileContext;


public class InterfaceFirstClassComparator implements Comparator {
    public final ClassHierarchyGraph hierarchyGraph;

    public InterfaceFirstClassComparator(ClassHierarchyGraph secondaryHierarchyGraph) {
        this.hierarchyGraph = secondaryHierarchyGraph;
    }

    @Override // java.util.Comparator
    public int compare(Object objectValue, Object secondaryObjectValue) {
        boolean condition = ((ClassFileContext) objectValue).isInterface();
        if (condition == ((ClassFileContext) secondaryObjectValue).isInterface()) {
            return 0;
        }
        return condition ? -1 : 1;
    }
}
