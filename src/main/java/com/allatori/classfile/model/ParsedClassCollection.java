package com.allatori.classfile.model;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ParsedClassCollection implements Serializable {
    public List parsedClasses = new ArrayList();

    public void addClass(ParsedClassInfo secondaryParsedClassInfo) {
        this.parsedClasses.add(secondaryParsedClassInfo);
    }

    public void removeClass(int index) {
        this.parsedClasses.remove(index);
    }

    public ParsedClassInfo getClassAt(int index) {
        return (ParsedClassInfo) this.parsedClasses.get(index);
    }

    public ParsedClassInfo[] toClassArray() {
        ParsedClassInfo[] c092Arr = new ParsedClassInfo[this.parsedClasses.size()];
        this.parsedClasses.toArray(c092Arr);
        return c092Arr;
    }
}
