package com.allatori.naming;


import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.util.*;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import com.allatori.analysis.verifier.VerificationContext;
import com.allatori.util.EmptyClass;
import java.io.IOException;


public class NameRegistry {
    public static Map entryMap = new HashMap();
    public static List listeners = new Vector();

    public static void removeListener(EmptyClass emptyClass) {
        listeners.remove(emptyClass);
    }

    public static void addListener(EmptyClass emptyClass) {
        listeners.add(emptyClass);
    }

    public static VerificationContext[] getEntries() {
        return (VerificationContext[]) entryMap.values().toArray(new VerificationContext[entryMap.values().size()]);
    }

    public static VerificationContext getOrCreateEntry(String text) throws java.io.IOException {
        VerificationContext secondaryVerificationContext = (VerificationContext) entryMap.get(text);
        VerificationContext resultVerificationContext = secondaryVerificationContext;
        if (secondaryVerificationContext == null) {
            resultVerificationContext = new VerificationContext(text);
            entryMap.put(text, resultVerificationContext);
            notifyListeners(text);
        }
        return resultVerificationContext;
    }

    public static void notifyListeners(String text) throws java.io.IOException {
        Iterator iterator = listeners.iterator();
        while (iterator.hasNext()) {
            ((EmptyClass) iterator.next()).processString(text);
            iterator = iterator;
        }
    }
}
