package com.allatori.bytecode.model;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DoublyLinkedListIterator implements Iterator {
    public BytecodeInstructionHandle currentElement;
    public final DoublyLinkedNode nodeList;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.currentElement != null;
    }

    public DoublyLinkedListIterator(DoublyLinkedNode secondaryNodeList) {
        this.nodeList = secondaryNodeList;
        this.currentElement = DoublyLinkedNode.getHead(this.nodeList);
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.currentElement == null) {
            throw new NoSuchElementException();
        }
        BytecodeInstructionHandle resultBytecodeInstructionHandle = this.currentElement;
        this.currentElement = this.currentElement.bytecodeInstructionHandle;
        return resultBytecodeInstructionHandle;
    }
}
