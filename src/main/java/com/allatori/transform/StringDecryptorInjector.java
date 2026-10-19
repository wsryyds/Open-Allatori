package com.allatori.transform;


import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import java.util.Iterator;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.attribute.InnerClassesAttribute;
import com.allatori.classfile.constpool.InnerClassEntry;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.config.ObfuscationContext;


public class StringDecryptorInjector implements ClassProcessor {
    public RenamedClassRegistry renamedClassRegistry;

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    public StringDecryptorInjector(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
        ClassFileContext alternateClassFileContext;
        String text = ObfuscationContext.getReorderContext().getString();
        if (text == null || (alternateClassFileContext = this.renamedClassRegistry.findClassByName(text)) == null) {
            return;
        }
        Vector vector = new Vector();
        Iterator itM = this.renamedClassRegistry.getIterator();
        String string = "" + text + "$";
        while (itM.hasNext()) {
            ClassFileContext auxiliaryClassFileContext = (ClassFileContext) itM.next();
            if (auxiliaryClassFileContext.getInternalClassName().startsWith(string)) {
                vector.add(new InnerClassEntry(alternateClassFileContext.getConstantPoolGen().lookupClass(auxiliaryClassFileContext.getInternalClassName()), 0, 0, 0));
            }
        }
        alternateClassFileContext.addAttribute(new InnerClassesAttribute(alternateClassFileContext.getConstantPoolGen().addUtf8("InnerClasses"), (vector.size() * 8) + 2, (InnerClassEntry[]) vector.toArray(new InnerClassEntry[0]), alternateClassFileContext.getConstantPoolGen().getConstantPool()));
    }
}
