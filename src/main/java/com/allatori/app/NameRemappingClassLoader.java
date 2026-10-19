package com.allatori.app;


import com.allatori.bytecode.model.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import java.net.URL;
import java.net.URLClassLoader;
import com.allatori.bytecode.model.LabelNode;
import com.allatori.classfile.model.ClassFileContext;
import java.io.IOException;


public class NameRemappingClassLoader extends URLClassLoader {
    public RenamedClassRegistry renamedClassRegistry;
    public LabelNode labelNode;

    public Class convertStringToClass(String text) throws java.io.IOException {
        ClassFileContext foundClassFileContext = this.renamedClassRegistry.findClassByName(text);
        byte[] bArrM = foundClassFileContext.getParsedClassInfo().getBytes();
        return defineClass(foundClassFileContext.getInternalClassName(), bArrM, 0, bArrM.length);
    }

    public NameRemappingClassLoader(RenamedClassRegistry secondaryRenamedClassRegistry, LabelNode secondaryLabelNode) {
        super(new URL[0], secondaryRenamedClassRegistry.getObfuscationClassLoader());
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
        this.labelNode = secondaryLabelNode;
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public Class findClass(String text) throws ClassNotFoundException {
        try {
            if (this.labelNode.checkString(text)) {
                text = this.labelNode.convertStringToString(text);
            }
            if (this.renamedClassRegistry.findClassByName(text) != null) {
                return convertStringToClass(text);
            }
        } catch (Exception unused) {
        }
        return super.findClass(text);
    }
}
