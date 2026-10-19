package com.allatori.classfile.model;
import java.io.Serializable;
import java.util.Stack;

public class ClassInfoStack implements Serializable {
    public Stack stack = new Stack();

    public boolean isEmpty() {
        return this.stack.empty();
    }

    public void push(ParsedClassInfo secondaryParsedClassInfo) {
        this.stack.push(secondaryParsedClassInfo);
    }

    public ParsedClassInfo pop() {
        return (ParsedClassInfo) this.stack.pop();
    }

    public ParsedClassInfo peek() {
        return (ParsedClassInfo) this.stack.peek();
    }
}
