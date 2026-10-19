package com.allatori.app;


import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import com.allatori.config.*;
import com.allatori.util.*;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Vector;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import com.allatori.bytecode.model.LocalVariableEntry;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.ObfuscationLogger;


public class ObfuscationClassLoader extends URLClassLoader {
    public RenamedClassRegistry renamedClassRegistry;

    public ObfuscationClassLoader(URL[] urlArr) {
        super(urlArr, ObfuscationClassLoader.class.getClassLoader());
    }

    public byte[] computeBytes(JarFile jarFile, ZipEntry zipEntry) throws IOException {
        byte[] resultBArr = new byte[(int) zipEntry.getSize()];
        DataInputStream dataInputStream = new DataInputStream(jarFile.getInputStream(zipEntry));
        dataInputStream.readFully(resultBArr, 0, resultBArr.length);
        dataInputStream.close();
        return resultBArr;
    }

    public void setRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public Class findClass(String text) throws ClassNotFoundException {
        try {
            try {
                if (this.renamedClassRegistry.findClassByName(text) != null) {
                    return convertStringToClass(text);
                }
            } catch (ClassNotFoundException classNotFoundException) {
                try {
                    return convertStringToClass(text);
                } catch (Exception unused) {
                    throw classNotFoundException;
                }
            }
        } catch (Exception exception) {
        }
        return super.findClass(text);
    }

    public Class convertStringToClass(String text) throws Exception {
        try {
            String concat = text.replace('.', '/').concat(".class");
            Vector vectorM = ObfuscationContext.getConfigStringEntryTable().getPairEntries();
            int index = 0;
            int secondaryIndex = 0;
            while (index < vectorM.size()) {
                JarFile jarFile = new JarFile(((LocalVariableEntry) vectorM.get(secondaryIndex)).stringValue);
                try {
                    ZipEntry entry = jarFile.getEntry(concat);
                    if (entry == null) {
                        if (jarFile != null) {
                            jarFile.close();
                            secondaryIndex++;
                            index = secondaryIndex;
                        } else {
                            secondaryIndex++;
                            index = secondaryIndex;
                        }
                    } else {
                        byte[] bArrM = computeBytes(jarFile, entry);
                        try {
                            Class clsDefineClass = defineClass(text, bArrM, 0, bArrM.length);
                            if (jarFile != null) {
                                jarFile.close();
                            }
                            return clsDefineClass;
                        } catch (IncompatibleClassChangeError incompatibleClassChangeError) {
                            ObfuscationLogger.logError("IncompatibleClassChangeError for class " + text);
                            throw incompatibleClassChangeError;
                        }
                    }
                } catch (Throwable th) {
                    if (jarFile != null) {
                        jarFile.close();
                    }
                    throw th;
                }
            }
            throw new Exception();
        } catch (Exception exception) {
            throw exception;
        }
    }
}
