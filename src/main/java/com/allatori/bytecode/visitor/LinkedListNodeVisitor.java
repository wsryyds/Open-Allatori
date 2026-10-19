package com.allatori.bytecode.visitor;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.model.DoublyLinkedNode;

public interface LinkedListNodeVisitor {
    public void visitNode(DoublyLinkedNode secondaryDoublyLinkedNode);
}
