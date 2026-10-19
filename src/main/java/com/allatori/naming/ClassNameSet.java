package com.allatori.naming;


import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import com.allatori.classfile.model.ParsedClassInfo;


public class ClassNameSet implements Serializable {
    public Map nameMap = new HashMap();

    public String[] getStrings() {
        return (String[]) this.nameMap.keySet().toArray(new String[this.nameMap.keySet().size()]);
    }

    public ParsedClassInfo[] getParsedClassInfos() {
        Collection collectionValues = this.nameMap.values();
        ParsedClassInfo[] c092Arr = new ParsedClassInfo[collectionValues.size()];
        collectionValues.toArray(c092Arr);
        return c092Arr;
    }

    public void processParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo) {
        this.nameMap.remove(secondaryParsedClassInfo.getInternalClassName());
    }

    public boolean checkCondition() {
        return this.nameMap.isEmpty();
    }

    public boolean checkParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo) {
        boolean changed = false;
        if (!this.nameMap.containsKey(secondaryParsedClassInfo.getInternalClassName())) {
            changed = true;
            this.nameMap.put(secondaryParsedClassInfo.getInternalClassName(), secondaryParsedClassInfo);
        }
        return changed;
    }
}
