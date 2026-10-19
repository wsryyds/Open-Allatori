package com.allatori.transform;


import com.allatori.bytecode.model.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.Vector;
import com.allatori.app.ObfuscationClassLoader;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.app.TempJarWriter;
import com.allatori.bytecode.model.LocalVariableEntry;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ClassFileLoader;
import com.allatori.classfile.parser.JarClassReader;
import com.allatori.config.DirectoryInOutPair;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.NameGenerator;
import com.allatori.util.ConfigurationException;
import com.allatori.util.JarEntryRecord;
import com.allatori.util.ObfuscationLogger;
import java.io.FileNotFoundException;
import java.io.IOException;


public class StringDecryptorBootstrap {
    public static String readDecryptor(RenamedClassRegistry secondaryRenamedClassRegistry) throws StringEncryptionException {
        return new StringEncryptorConfig(secondaryRenamedClassRegistry, ObfuscationContext.getMemberReorderContext().getStringValue()).getString();
    }

    public static String getVersion() {
        return "";
    }

    public static void writeDecryptor(RenamedClassRegistry secondaryRenamedClassRegistry) throws StringEncryptionException {
        new StringEncryptorConfig(secondaryRenamedClassRegistry, ObfuscationContext.getMemberReorderContext().getStringValue()).registerCipher(ObfuscationContext.getMemberReorderContext().getString());
    }

    public static void embedDecryptor(RenamedClassRegistry secondaryRenamedClassRegistry) throws java.io.IOException {
        processRenamedClassRegistryEntry(secondaryRenamedClassRegistry);
        processRenamedClassRegistryVoid(secondaryRenamedClassRegistry);
    }

    public static boolean isDecryptorPresent(String text) {
        return checkString(text, false);
    }

    public static ObfuscationClassLoader getObfuscationClassLoader() {
        Vector vectorM = ObfuscationContext.getClasspathEntryList().getItems();
        int index = 0;
        int secondaryIndex = 0;
        while (index < vectorM.size()) {
            try {
                vectorM.set(secondaryIndex, new File((String) vectorM.get(secondaryIndex)).toURL());
                secondaryIndex++;
                index = secondaryIndex;
            } catch (Exception exception) {
                exception.printStackTrace();
                secondaryIndex++;
                index = secondaryIndex;
            }
        }
        return new ObfuscationClassLoader((URL[]) vectorM.toArray(new URL[0]));
    }

    public static StringBuffer computeStringBuffer(StringBuffer stringBuffer, char character, int index) {
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < index) {
            secondaryIndex++;
            stringBuffer.append(character);
            outputIndex = secondaryIndex;
        }
        return stringBuffer;
    }

    public static RenamedClassRegistry getRenamedClassRegistry() throws java.io.IOException {
        RenamedClassRegistry resultRenamedClassRegistry = new RenamedClassRegistry(getObfuscationClassLoader());
        Iterator iterator = ObfuscationContext.getConfigStringEntryTable().getQuadrupleStringEntries().iterator();
        while (iterator.hasNext()) {
            JarEntryRecord jarEntryRecord = (JarEntryRecord) iterator.next();
            iterator = iterator;
            JarClassReader.parseClassesFromJar(jarEntryRecord.stringValue, resultRenamedClassRegistry);
        }
        Iterator currentIterator = ObfuscationContext.getConfigStringEntryTable().getPairEntries().iterator();
        while (currentIterator.hasNext()) {
            LocalVariableEntry localVariableEntry = (LocalVariableEntry) currentIterator.next();
            currentIterator = currentIterator;
            JarClassReader.parseClassesFromJar(localVariableEntry.stringValue, resultRenamedClassRegistry);
        }
        Iterator secondaryIterator = ObfuscationContext.getConfigStringEntryTable().getEncodedStringEntries().iterator();
        while (secondaryIterator.hasNext()) {
            DirectoryInOutPair directoryInOutPair = (DirectoryInOutPair) secondaryIterator.next();
            secondaryIterator = secondaryIterator;
            ClassFileLoader.loadFromName(directoryInOutPair.stringValue, resultRenamedClassRegistry, directoryInOutPair.stringValue);
        }
        return resultRenamedClassRegistry;
    }

    public static void processRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry) {
        Iterator itM = secondaryRenamedClassRegistry.getIterator();
        while (itM.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) itM.next();
            if (secondaryClassFileContext.getMajorVersion() > 50) {
                secondaryClassFileContext.setMajorVersion(50);
            }
        }
    }

    public static void processString(String text) throws Exception {
        try {
            ObfuscationContext.processString(text);
        } catch (ConfigurationException configurationException) {
            if (configurationException.getCause() != null) {
                throw new Exception("Error reading configuration. " + configurationException.getCause().getMessage(), configurationException.getCause());
            }
            throw new Exception("Configuration error. " + configurationException.getMessage());
        }
    }

    public static void processRenamedClassRegistryVoid(RenamedClassRegistry secondaryRenamedClassRegistry) throws java.io.IOException {
        NameGenerator secondaryNameGenerator = new NameGenerator();
        Iterator iterator = ObfuscationContext.getConfigStringEntryTable().getEncodedStringEntries().iterator();
        while (iterator.hasNext()) {
            DirectoryInOutPair directoryInOutPair = (DirectoryInOutPair) iterator.next();
            iterator = iterator;
            secondaryNameGenerator.setString(directoryInOutPair.stringValue, directoryInOutPair.string, secondaryRenamedClassRegistry);
        }
    }

    public static void processRenamedClassRegistryEntry(RenamedClassRegistry secondaryRenamedClassRegistry) throws java.io.FileNotFoundException, java.io.IOException {
        TempJarWriter tempJarWriter = new TempJarWriter();
        Iterator iterator = ObfuscationContext.getConfigStringEntryTable().getQuadrupleStringEntries().iterator();
        while (iterator.hasNext()) {
            JarEntryRecord jarEntryRecord = (JarEntryRecord) iterator.next();
            iterator = iterator;
            tempJarWriter.setEntryTable(jarEntryRecord.stringValue, jarEntryRecord.string, secondaryRenamedClassRegistry);
        }
        Iterator currentIterator = ObfuscationContext.getConfigStringEntryTable().getPairEntries().iterator();
        while (currentIterator.hasNext()) {
            LocalVariableEntry localVariableEntry = (LocalVariableEntry) currentIterator.next();
            currentIterator = currentIterator;
            tempJarWriter.setEntryTable(localVariableEntry.stringValue, localVariableEntry.string, secondaryRenamedClassRegistry);
        }
        if (ObfuscationContext.getConfigStringEntryTable().getString() != null) {
            Vector vectorM = ObfuscationContext.getConfigStringEntryTable().getPairEntries();
            String[] names = new String[vectorM.size()];
            int index = 0;
            int secondaryIndex = 0;
            while (index < vectorM.size()) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                names[alternateIndex] = ((LocalVariableEntry) vectorM.get(alternateIndex)).string;
                index = secondaryIndex;
            }
            tempJarWriter.processStrings(names, ObfuscationContext.getConfigStringEntryTable().getString());
        }
        tempJarWriter.execute();
    }

    public static boolean checkString(String text, boolean condition) {
        try {
            ObfuscationContext.initializeFromXmlConfig(text, condition);
            return true;
        } catch (ConfigurationException configurationException) {
            if (configurationException.getCause() != null) {
                ObfuscationLogger.logError("Error reading configuration. " + configurationException.getCause().getMessage());
                return false;
            }
            ObfuscationLogger.logError("Configuration error. " + configurationException.getMessage());
            return false;
        }
    }
}
