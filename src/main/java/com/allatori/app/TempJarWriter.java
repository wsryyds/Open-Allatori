package com.allatori.app;


import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.writer.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import java.util.zip.CRC32;
import java.util.zip.ZipException;
import java.util.zip.ZipOutputStream;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.parser.BytecodeParser;
import com.allatori.classfile.parser.ClassFileReader;
import com.allatori.classfile.writer.PackagingClassWriter;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.JarEntryRecord;
import com.allatori.util.ObfuscationLogger;
import com.allatori.util.StreamIoUtil;
import java.io.FileNotFoundException;


public class TempJarWriter {
    public Hashtable entryTable;
    public RenamedClassRegistry programContext;
    public final String TEMP_SUFFIX = ".tmp";
    public Vector orderedEntries = new Vector();
    public HashSet writtenNames = new HashSet();
    public boolean enabled = false;


    public void writeJar(JarOutputStream jarOutputStream) {
        String text = ObfuscationContext.getStringEncryptionPolicyConfig().getStringValue();
        if (text != null) {
            jarOutputStream.setComment(text);
        }
    }

    public static boolean isEnabled(TempJarWriter tempJarWriter) {
        return tempJarWriter.enabled;
    }

    public static boolean setEnabled(TempJarWriter tempJarWriter, boolean condition) {
        tempJarWriter.enabled = condition;
        return condition;
    }

    public static HashSet getWrittenEntries(TempJarWriter tempJarWriter) {
        return tempJarWriter.writtenNames;
    }

    public void execute() {
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.orderedEntries.size()) {
            String text = (String) this.orderedEntries.get(secondaryIndex);
            secondaryIndex++;
            processString(text);
            index = secondaryIndex;
        }
    }

    public void processString(String text, JarOutputStream jarOutputStream) throws IOException {
        String string = "";
        while (true) {
            String secondaryText = text;
            while (secondaryText.indexOf(47) > 0) {
                String alternateText = text;
                string = "" + string + alternateText.substring(0, alternateText.indexOf(47) + 1);
                String auxiliaryText = text;
                text = auxiliaryText.substring(auxiliaryText.indexOf(47) + 1);
                if (!this.entryTable.containsKey(string)) {
                    this.entryTable.put(string, ".tmp");
                    jarOutputStream.putNextEntry(new JarEntry(string));
                    jarOutputStream.closeEntry();
                }
                secondaryText = text;
            }
            return;
        }
    }

    public void setEntryTable(String text, String secondaryText, RenamedClassRegistry secondaryProgramContext) {
        JarEntry jarEntryNextElement;
        InputStream inputStream;
        JarEntry jarEntry;
        boolean condition;
        ClassFileContext secondaryClassFileContext;
        String alternateText;
        this.programContext = secondaryProgramContext;
        this.entryTable = new Hashtable();
        byte[] secondaryBArr = new byte[1 << 18];
        String auxiliaryText = "";
        try {
        JarFile jarFile;
        JarOutputStream jarOutputStream;
        try {
            jarFile = new JarFile(text);
            jarOutputStream = new JarOutputStream(new FileOutputStream("" + secondaryText + ".tmp"));
        } catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        HashSet hashSet = new HashSet();
        if (ObfuscationContext.getOutputLogConfig().shouldKeepDuplicateEntries()) {
            try {
                Field declaredField = ZipOutputStream.class.getDeclaredField("names");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    hashSet = (HashSet) declaredField.get(jarOutputStream);
                }
            } catch (RuntimeException runtimeException) {
                if (runtimeException.getClass().getName().endsWith("InaccessibleObjectException")) {
                    ObfuscationLogger.logWarning("Use '--add-opens java.base/java.util.zip=ALL-UNNAMED' Java launcher option to keep output jar duplicate entries https://allatori.com/doc.html#property-output-jar-duplicate-name-entries");
                }
            } catch (Exception exception) {
            }
        }
        if (ObfuscationContext.getOutputLogConfig().getCompressionLevel() != -1) {
            jarOutputStream.setLevel(ObfuscationContext.getOutputLogConfig().getCompressionLevel());
        }
        Vector vector = new Vector();
        Enumeration<JarEntry> enumerationEntries = jarFile.entries();
        while (true) {
            enumerationEntries = enumerationEntries;
            while (true) {
                if (!enumerationEntries.hasMoreElements()) {
                    processItems(vector, jarOutputStream, secondaryProgramContext, text);
                    processItems(secondaryProgramContext.getItemsValue(), jarOutputStream, secondaryProgramContext, text);
                    jarFile.close();
                    if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagItem() && !ObfuscationContext.getStringEncryptionPolicyConfig().isFlagValue()) {
                        writeJar(jarOutputStream);
                    }
                    jarOutputStream.finish();
                    jarOutputStream.close();
                    processString("" + secondaryText + ".tmp", secondaryText);
                    return;
                }
                jarEntryNextElement = enumerationEntries.nextElement();
                if (!jarEntryNextElement.isDirectory()) {
                    if (jarEntryNextElement.getName().endsWith(".class") && (alternateText = secondaryProgramContext.convertStringToStringValue("" + text + '#' + jarEntryNextElement.getName())) != null) {
                        auxiliaryText = secondaryProgramContext.getRenamedClassName("" + text + '#' + alternateText);
                        ClassFileContext foundClassFileContext = secondaryProgramContext.findClassByName(alternateText);
                        if (foundClassFileContext != null && !ObfuscationContext.getImportCollector().checkRenamedClassRegistry(secondaryProgramContext, foundClassFileContext)) {
                            vector.add(foundClassFileContext);
                            continue;
                        }
                    }
                    if (!jarEntryNextElement.getName().equals("META-INF/INDEX.LIST")) {
                        inputStream = jarFile.getInputStream(jarEntryNextElement);
                        String name = jarEntryNextElement.getName();
                        if (ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().isFlag()) {
                            if (auxiliaryText == null && text.endsWith(".war")) {
                                auxiliaryText = "WEB-INF/classes/";
                            }
                            if (jarEntryNextElement.getName().startsWith("BOOT-INF/classes/")) {
                                auxiliaryText = "BOOT-INF/classes/";
                            }
                            if (jarEntryNextElement.getName().startsWith("WEB-INF/classes/")) {
                                auxiliaryText = "WEB-INF/classes/";
                            }
                            name = StreamIoUtil.readAsString(auxiliaryText, jarEntryNextElement.getName());
                        }
                        if (ObfuscationContext.getLicense4JSupportClassNameHolder().hasSupportClassName() && "com/license4j/resources/d.bfi".equals(jarEntryNextElement.getName()) && (secondaryClassFileContext = secondaryProgramContext.findClassByName("com.license4j.HardwareID")) != null) {
                            String additionalText = secondaryClassFileContext.getInternalClassName();
                            name = additionalText.indexOf(46) > 0 ? "" + additionalText.substring(0, additionalText.lastIndexOf(46) + 1).replace('.', '/') + ObfuscationContext.getLicense4JSupportClassNameHolder().getSupportClassName() : ObfuscationContext.getLicense4JSupportClassNameHolder().getSupportClassName();
                        }
                        jarEntry = new JarEntry(name);
                        if (!name.endsWith(".jar")) {
                            break;
                        }
                        boolean outputCondition = false;
                        Iterator iterator = ObfuscationContext.getConfigStringEntryTable().getQuadrupleStringEntries().iterator();
                        while (true) {
                            if (!iterator.hasNext()) {
                                condition = false;
                                break;
                            }
                            JarEntryRecord jarEntryRecord = (JarEntryRecord) iterator.next();
                            if (jarEntryRecord.stringValueString.equals(text) && jarEntryRecord.stringString.equals(jarEntryNextElement.getName())) {
                                if (jarEntryNextElement.getMethod() == 0) {
                                    jarEntry.setMethod(0);
                                }
                                File file = new File(jarEntryRecord.string);
                                jarEntry.setSize(file.length());
                                FileInputStream fileInputStream = new FileInputStream(file);
                                CRC32 crc = new CRC32();
                                while (true) {
                                    int index = fileInputStream.read(secondaryBArr);
                                    if (index <= 0) {
                                        break;
                                    } else {
                                        crc.update(secondaryBArr, 0, index);
                                    }
                                }
                                jarEntry.setCrc(crc.getValue());
                                fileInputStream.close();
                                FileInputStream secondaryFileInputStream = new FileInputStream(file);
                                processString(jarEntry.getName(), jarOutputStream);
                                try {
                                    jarOutputStream.putNextEntry(jarEntry);
                                    if (ObfuscationContext.getOutputLogConfig().shouldKeepDuplicateEntries()) {
                                        hashSet.clear();
                                    }
                                    while (true) {
                                        int readIndex = secondaryFileInputStream.read(secondaryBArr);
                                        if (readIndex <= 0) {
                                            break;
                                        } else {
                                            jarOutputStream.write(secondaryBArr, 0, readIndex);
                                        }
                                    }
                                    secondaryFileInputStream.close();
                                    jarOutputStream.closeEntry();
                                    condition = true;
                                    outputCondition = true;
                                    break;
                                } catch (ZipException zipException) {
                                    if (!zipException.getMessage().contains("duplicate")) {
                                        throw zipException;
                                    }
                                    condition = true;
                                    outputCondition = true;
                                    break;
                                }
                            }
                        }
                        if (!condition && jarEntryNextElement.getMethod() == 0) {
                            jarEntry.setMethod(0);
                            jarEntry.setSize(jarEntryNextElement.getSize());
                            jarEntry.setCrc(jarEntryNextElement.getCrc());
                        }
                        if (!outputCondition) {
                            break;
                        }
                    } else {
                        this.orderedEntries.add(secondaryText);
                    }
                }
            }
            processString(jarEntry.getName(), jarOutputStream);
            try {
                jarOutputStream.putNextEntry(jarEntry);
                if (ObfuscationContext.getOutputLogConfig().shouldKeepDuplicateEntries()) {
                    hashSet.clear();
                }
                boolean secondaryCondition = ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().matchesEncodingRule(jarEntryNextElement.getName());
                InputStream secondaryInputStream = inputStream;
                if (!secondaryCondition) {
                    while (true) {
                        int secondaryIndex = secondaryInputStream.read(secondaryBArr);
                        if (secondaryIndex <= 0) {
                            break;
                        }
                        secondaryInputStream = inputStream;
                        jarOutputStream.write(secondaryBArr, 0, secondaryIndex);
                    }
                } else {
                    StreamIoUtil.copyStream(secondaryInputStream, jarOutputStream, ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().getEncodingForResource(jarEntryNextElement.getName()));
                }
                jarOutputStream.closeEntry();
            } catch (ZipException secondaryZipException) {
                if (!secondaryZipException.getMessage().contains("duplicate")) {
                    throw secondaryZipException;
                }
            }
        }
        } catch (IOException secondaryIOException) {
            throw new RuntimeException(secondaryIOException);
        }
    }

    public void processString(String text) {
        try {
            File file = new File(text);
            Runtime.getRuntime().exec("jar -i " + file.getName(), (String[]) null, file.getParentFile());
        } catch (Exception exception) {
        }
    }

    public void processStrings(String[] entries, String text) throws java.io.FileNotFoundException, java.io.IOException {
        byte[] secondaryBArr = new byte[1 << 18];
        JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream("" + text + ".tmp"));
        if (ObfuscationContext.getOutputLogConfig().getCompressionLevel() != -1) {
            jarOutputStream.setLevel(ObfuscationContext.getOutputLogConfig().getCompressionLevel());
        }
        Hashtable hashtable = new Hashtable();
        int index = 0;
        int secondaryIndex = 0;
        while (index < entries.length) {
            JarFile jarFile = new JarFile(entries[secondaryIndex]);
            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
            enumerationEntries = enumerationEntries;
            while (enumerationEntries.hasMoreElements()) {
                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                if (!hashtable.containsKey(jarEntryNextElement.getName())) {
                    hashtable.put(jarEntryNextElement.getName(), "");
                    InputStream inputStream = jarFile.getInputStream(jarEntryNextElement);
                    jarOutputStream.putNextEntry(new JarEntry(jarEntryNextElement.getName()));
                    while (true) {
                        int readIndex = inputStream.read(secondaryBArr);
                        if (readIndex <= 0) {
                            break;
                        } else {
                            jarOutputStream.write(secondaryBArr, 0, readIndex);
                        }
                    }
                    jarOutputStream.closeEntry();
                }
            }
            secondaryIndex++;
            jarFile.close();
            index = secondaryIndex;
        }
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagItem() && !ObfuscationContext.getStringEncryptionPolicyConfig().isFlagValue()) {
            writeJar(jarOutputStream);
        }
        jarOutputStream.finish();
        jarOutputStream.close();
        processString(text + ".tmp", text);
    }

    public void processString(String additionalText, String workingText) {
        File file = new File(additionalText);
        File secondaryFile = new File(workingText);
        if (secondaryFile.exists() && !secondaryFile.delete()) {
            ObfuscationLogger.logWarning("Cannot delete '" + secondaryFile.getPath() + "'");
        }
        if (!file.renameTo(secondaryFile)) {
            ObfuscationLogger.logWarning("Cannot rename '" + file.getPath() + "' to '" + secondaryFile.getPath() + "'");
            ObfuscationLogger.logWarning("Resulting file is '" + file.getPath() + "'");
        }
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, JarOutputStream jarOutputStream, RenamedClassRegistry secondaryRenamedClassRegistry, String text) throws IOException {
        String secondaryText = secondaryClassFileContext.getInternalClassName();
        String alternateText = secondaryText;
        if (ObfuscationContext.getLabelRef().labelNodeValue != null) {
            alternateText = ObfuscationContext.getLabelRef().labelNodeValue.convertStringToString(secondaryText);
        }
        String auxiliaryText = secondaryRenamedClassRegistry.getRenamedClassName("" + text + '#' + alternateText);
        String additionalText = auxiliaryText;
        if (auxiliaryText == null) {
            additionalText = "";
        }
        String string = "" + additionalText + secondaryText.replace('.', '/') + ".class";
        JarEntry jarEntry = new JarEntry(string);

        byte[] outBytes = secondaryClassFileContext.getParsedClassInfo().getBytes();
        if (secondaryClassFileContext.getMajorVersion() > 50) {
            NameRemappingClassLoader classLoader = new NameRemappingClassLoader(secondaryRenamedClassRegistry, ObfuscationContext.getLabelRef().labelNodeValue);
            PackagingClassWriter writer = new PackagingClassWriter(this, 2, classLoader);
            new BytecodeParser(outBytes).processAbstractClassVisitor(writer, 4);
            outBytes = writer.toByteArray();
        }

        processString(string, jarOutputStream);
        try {
            jarOutputStream.putNextEntry(jarEntry);
            jarOutputStream.write(outBytes);
            jarOutputStream.closeEntry();
        } catch (ZipException zipException) {
            if (!zipException.getMessage().contains("duplicate")) {
                throw zipException;
            }
        }
    }

    public void processItems(Vector vector, JarOutputStream jarOutputStream, RenamedClassRegistry secondaryRenamedClassRegistry, String text) throws IOException {
        int size = vector.size() - 1;
        int index = size;
        while (size >= 0) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) vector.get(index);
            index--;
            processClassFileContext(secondaryClassFileContext, jarOutputStream, secondaryRenamedClassRegistry, text);
            size = index;
        }
    }

    public String computeString(JarFile jarFile, JarEntry jarEntry) {
        try {
            InputStream inputStream = jarFile.getInputStream(jarEntry);
            ClassFileContext secondaryClassFileContext = new ClassFileContext(new ClassFileReader(inputStream, jarEntry.getName()).parseToClassModel());
            inputStream.close();
            return jarEntry.getName().substring(0, (jarEntry.getName().length() - secondaryClassFileContext.getInternalClassName().length()) - 6);
        } catch (Exception exception) {
            return "";
        }
    }
}
