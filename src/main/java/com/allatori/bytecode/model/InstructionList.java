package com.allatori.bytecode.model;

import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import java.io.Serializable;
import java.util.LinkedList;
import com.allatori.classfile.model.ParsedClassInfo;


public class InstructionList implements Serializable {
    public LinkedList items = new LinkedList();

    public boolean checkCondition() {
        return this.items.isEmpty();
    }

    public ParsedClassInfo getParsedClassInfo() {
        return (ParsedClassInfo) this.items.removeFirst();
    }

    public void processParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo) {
        this.items.addLast(secondaryParsedClassInfo);
    }
}
