package com.allatori.classfile.model;
import com.allatori.analysis.hierarchy.*;
import com.allatori.analysis.*;
import java.util.Comparator;
import com.allatori.analysis.hierarchy.ClassHierarchyGraph;


public class ClassNameComparator implements Comparator {
    public final ClassHierarchyGraph classHierarchyGraph;

    @Override // java.util.Comparator
    public int compare(Object objectValue, Object secondaryObjectValue) {
        return ((ClassFileContext) objectValue).getInternalClassName().compareTo(((ClassFileContext) secondaryObjectValue).getInternalClassName());
    }

    public ClassNameComparator(ClassHierarchyGraph secondaryClassHierarchyGraph) {
        this.classHierarchyGraph = secondaryClassHierarchyGraph;
    }
}
