package com.allatori.analysis.hierarchy;

import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ClassNameComparator;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.SortedClassNameSet;
import com.allatori.util.ObfuscationLogger;


public class ClassHierarchyGraph {
    public Vector items;
    public RenamedClassRegistry renamedClassRegistry;
    public static final String value404 = "-=404=-";
    public static final Vector itemsValue = new Vector();
    public static final Set itemsEntry = new SortedClassNameSet();
    public Hashtable entries = new Hashtable();
    public Set itemsNode = new TreeSet();
    public Hashtable entriesValue = new Hashtable();

    public Vector getItems() {
        return this.items;
    }

    public Set convertClassFileContextToItems(ClassFileContext secondaryClassFileContext) {
        TreeSet treeSet = new TreeSet();
        processItems(treeSet, secondaryClassFileContext.getInternalClassName());
        return treeSet;
    }

    public Vector convertStringToItems(String text) {
        Vector vector = (Vector) this.entries.get(text);
        return vector != null ? vector : itemsValue;
    }

    public ClassHierarchyGraph(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    public boolean checkString(String text, String secondaryText, String alternateText) {
        return this.itemsNode.contains("" + text + "&" + secondaryText + "&" + alternateText);
    }

    public void processString(String text, ClassFileContext secondaryClassFileContext) {
        if (this.renamedClassRegistry.findClassByName(text) != null) {
            Vector vector = (Vector) this.entries.get(text);
            Vector secondaryVector = vector;
            if (vector == null) {
                secondaryVector = new Vector();
            }
            secondaryVector.add(secondaryClassFileContext);
            this.entries.put(text, secondaryVector);
        }
    }

    public void processItems(Set set, String text) {
        set.add(text);
        ClassFileContext foundClassFileContext = this.renamedClassRegistry.findClassByName(text);
        if (foundClassFileContext == null) {
            try {
                Class<?> cls = Class.forName(text, false, this.renamedClassRegistry.getObfuscationClassLoader());
                if (cls.getSuperclass() != null) {
                    processItems(set, cls.getSuperclass().getName());
                }
                Class<?>[] interfaces = cls.getInterfaces();
                int length = interfaces.length - 1;
                while (length >= 0) {
                    int index = length;
                    length--;
                    processItems(set, interfaces[index].getName());
                }
                return;
            } catch (Exception exception) {
                set.add("-=404=-");
                if (!this.entriesValue.containsKey(text)) {
                    this.entriesValue.put(text, "");
                    ObfuscationLogger.logWarning("Class '" + text + "' cannot be found.");
                    return;
                }
                return;
            }
        }
        processItems(set, foundClassFileContext.getSuperClassName());
        String[] interfaceNames = foundClassFileContext.getInterfaceNames();
        int outputLength = interfaceNames.length - 1;
        int secondaryIndex = outputLength;
        while (outputLength >= 0) {
            int alternateIndex = secondaryIndex;
            secondaryIndex--;
            processItems(set, interfaceNames[alternateIndex]);
            outputLength = secondaryIndex;
        }
    }

    public void execute() {
        Hashtable hashtable = new Hashtable();
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.items.size()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) this.items.get(secondaryIndex);
            hashtable.put(secondaryClassFileContext, "");
            Vector vectorM = convertStringToItems(secondaryClassFileContext.getInternalClassName());
            for (int loopIndex = 0; loopIndex < vectorM.size(); loopIndex++) {
                if (hashtable.containsKey((ClassFileContext) vectorM.get(loopIndex))) {
                    ObfuscationLogger.logError("Incorrect classes order");
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public boolean checkMethod(Method method) {
        if (!Modifier.isPrivate(method.getModifiers()) && !Modifier.isStatic(method.getModifiers())) {
            return true;
        }
        return false;
    }

    public void setItems() {
        Vector<ClassFileContext> vector = new Vector<ClassFileContext>();
        Iterator itM = this.renamedClassRegistry.getIterator();
        while (itM.hasNext()) {
            itM = itM;
            vector.add((ClassFileContext) itM.next());
        }
        Collections.sort(vector, new ClassNameComparator(this));
        this.items = new Vector();
        for (ClassFileContext loopClassFileContext : vector) {
            if (convertStringToItems(loopClassFileContext.getInternalClassName()).size() == 0) {
                processClassFileContextValue(loopClassFileContext);
            }
        }
        Collections.sort(this.items, new InterfaceFirstClassComparator(this));
        execute();
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext) {
        Set setM = convertClassFileContextToItemsValue(secondaryClassFileContext);
        Set secondarySetM = convertClassFileContextToItems(secondaryClassFileContext);
        Set alternateSetM = getItemsEntry(secondarySetM);
        Iterator iterator = computeItems(setM, alternateSetM).iterator();
        while (iterator.hasNext()) {
            iterator = iterator;
            this.itemsNode.add("" + secondaryClassFileContext.getInternalClassName() + "&" + iterator.next());
        }
        processItems(secondarySetM, alternateSetM);
    }

    public boolean checkParsedMethod(ParsedMethod secondaryParsedMethod) {
        return (secondaryParsedMethod.isPrivate() || secondaryParsedMethod.isStatic()) ? false : true;
    }

    public Set getItemsEntry(Set set) {
        if (set.contains("-=404=-")) {
            return itemsEntry;
        }
        TreeSet treeSet = new TreeSet();
        Iterator iterator = set.iterator();
        while (iterator.hasNext()) {
            String text = (String) iterator.next();
            if (this.renamedClassRegistry.findClassByName(text) == null) {
                try {
                    Method[] declaredMethods = Class.forName(text, false, this.renamedClassRegistry.getObfuscationClassLoader()).getDeclaredMethods();
                    for (int length = declaredMethods.length - 1; length >= 0; length--) {
                        Method method = declaredMethods[length];
                        if (checkMethod(method)) {
                            treeSet.add(method.getName() + "&" + Type.convertMethodToString(method));
                        }
                    }
                } catch (ClassNotFoundException classNotFoundException) {
                } catch (NoClassDefFoundError noClassDefFoundError) {
                    String message = noClassDefFoundError.getMessage();
                    if (message.length() > 0) {
                        String replace = message.replace('/', '.');
                        if (!this.entriesValue.containsKey(replace)) {
                            this.entriesValue.put(replace, "");
                            ObfuscationLogger.logWarning("Class '" + replace + "' cannot be found.");
                        }
                    }
                } catch (VerifyError verifyError) {
                    ObfuscationLogger.logWarning("Cannot read class. Possible JVM compile and runtime versions mismatch: " + verifyError.getMessage());
                }
            } else if (ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.renamedClassRegistry, this.renamedClassRegistry.findClassByName(text))) {
                ParsedMethod[] parsedMethodArray = this.renamedClassRegistry.findClassByName(text).getMethods();
                int outputLength = parsedMethodArray.length - 1;
                int index = outputLength;
                while (outputLength >= 0) {
                    ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
                    if (!secondaryParsedMethod.isPrivate() && !secondaryParsedMethod.isStatic()) {
                        treeSet.add("" + secondaryParsedMethod.getString() + "&" + secondaryParsedMethod.getStringValue());
                    }
                    index--;
                    outputLength = index;
                }
            }
        }
        return treeSet;
    }

    public void executeValue() {
        Iterator itM = this.renamedClassRegistry.getIterator();
        while (itM.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) itM.next();
            itM = itM;
            processClassFileContextEntry(secondaryClassFileContext);
            processClassFileContext(secondaryClassFileContext);
        }
        if (this.entriesValue.size() > 0) {
            ObfuscationLogger.logWarning("Some classes weren't found. It may result in weaker obfuscation. Add needed jars to the 'classpath' element of the configuration file.");
        }
        setItems();
    }

    public Set convertClassFileContextToItemsValue(ClassFileContext secondaryClassFileContext) {
        TreeSet treeSet = new TreeSet();
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int length = parsedMethodArray.length - 1;
        int index = length;
        while (length >= 0) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
            if (checkParsedMethod(secondaryParsedMethod)) {
                treeSet.add(secondaryParsedMethod.getString() + "&" + secondaryParsedMethod.getStringValue());
            }
            index--;
            length = index;
        }
        return treeSet;
    }

    public void processClassFileContextValue(ClassFileContext secondaryClassFileContext) {
        this.items.remove(secondaryClassFileContext);
        this.items.add(0, secondaryClassFileContext);
        ClassFileContext foundClassFileContext = this.renamedClassRegistry.findClassByName(secondaryClassFileContext.getSuperClassName());
        if (foundClassFileContext != null) {
            processClassFileContextValue(foundClassFileContext);
        }
        String[] interfaceNames = secondaryClassFileContext.getInterfaceNames();
        int length = interfaceNames.length - 1;
        int index = length;
        while (length >= 0) {
            ClassFileContext alternateClassFileContext = this.renamedClassRegistry.findClassByName(interfaceNames[index]);
            if (alternateClassFileContext != null) {
                processClassFileContextValue(alternateClassFileContext);
            }
            index--;
            length = index;
        }
    }

    public Set computeItems(Set set, Set lengthSet) {
        TreeSet treeSet = new TreeSet();
        Set secondarySet = set.size() < lengthSet.size() ? set : lengthSet;
        Set alternateSet = set.size() < lengthSet.size() ? lengthSet : set;
        for (Object objectValue : secondarySet) {
            if (alternateSet.contains(objectValue)) {
                treeSet.add(objectValue);
            }
        }
        return treeSet;
    }

    public void processItems(Set set, Set secondarySet) {
        Iterator iterator = set.iterator();
        while (true) {
            while (iterator.hasNext()) {
                String secondaryText = (String) iterator.next();
                if (!"-=404=-".equals(secondaryText)) {
                    ClassFileContext secondaryClassFileContext = this.renamedClassRegistry.findClassByName(secondaryText);
                    if (secondaryClassFileContext != null && secondaryClassFileContext.isInterface()) {
                        Iterator currentIterator = computeItems(convertClassFileContextToItemsValue(secondaryClassFileContext), secondarySet).iterator();
                        while (currentIterator.hasNext()) {
                            Set alternateSet = this.itemsNode;
                            StringBuilder sbAppend = new StringBuilder(secondaryClassFileContext.getInternalClassName()).append("&");
                            currentIterator = currentIterator;
                            alternateSet.add(sbAppend.append(currentIterator.next()).toString());
                        }
                    }
                }
            }
            return;
        }
    }

    public void processClassFileContextEntry(ClassFileContext secondaryClassFileContext) {
        processString(secondaryClassFileContext.getSuperClassName(), secondaryClassFileContext);
        String[] interfaceNames = secondaryClassFileContext.getInterfaceNames();
        int length = interfaceNames.length - 1;
        int index = length;
        while (length >= 0) {
            int secondaryIndex = index;
            index--;
            processString(interfaceNames[secondaryIndex], secondaryClassFileContext);
            length = index;
        }
    }
}
