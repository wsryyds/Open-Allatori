package com.allatori.classfile.parser;

import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.util.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.util.ObfuscationLogger;


public class JarClassReader {
    public static ClassFileContext parseClassFromStream(InputStream inputStream, String text) throws IOException {
        ClassFileContext resultClassFileContext = new ClassFileContext(new ClassFileReader(inputStream, text).parseToClassModel());
        inputStream.close();
        return resultClassFileContext;
    }

    public static void parseClassesFromJar(String text, RenamedClassRegistry secondaryRenamedClassRegistry) throws java.io.IOException {
        JarFile jarFile = new JarFile(text);
        Enumeration<JarEntry> enumerationEntries = jarFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            JarEntry jarEntryNextElement = enumerationEntries.nextElement();
            if (!jarEntryNextElement.isDirectory() && jarEntryNextElement.getName().endsWith(".class")) {
                try {
                    secondaryRenamedClassRegistry.processClassFileContext(parseClassFromStream(jarFile.getInputStream(jarEntryNextElement), jarEntryNextElement.getName()), text, jarEntryNextElement.getName());
                } catch (Exception unused) {
                    if (!jarEntryNextElement.getName().endsWith("module-info.class")) {
                        ObfuscationLogger.logError("Cannot parse class " + jarEntryNextElement.getName());
                    }
                }
            }
        }
        jarFile.close();
    }
}
