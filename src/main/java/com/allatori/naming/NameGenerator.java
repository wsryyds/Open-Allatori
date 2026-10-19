package com.allatori.naming;


import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Vector;
import com.allatori.app.NameRemappingClassLoader;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.parser.BytecodeParser;
import com.allatori.classfile.parser.ReflectionCommonSuperclassFinder;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.FileIoUtil;
import com.allatori.util.ObfuscationLogger;
import com.allatori.util.StreamIoUtil;
import java.io.FileNotFoundException;


public class NameGenerator {
    public RenamedClassRegistry renamedClassRegistry;
    public String string;
    public HashSet items = new HashSet();
    public boolean enabled = false;

    public static HashSet getItems(NameGenerator secondaryNameGenerator) {
        return secondaryNameGenerator.items;
    }

    public static boolean isEnabled(NameGenerator secondaryNameGenerator) {
        return secondaryNameGenerator.enabled;
    }

    public static boolean setEnabled(NameGenerator secondaryNameGenerator, boolean condition) {
        secondaryNameGenerator.enabled = condition;
        return condition;
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, File file) throws java.io.FileNotFoundException, java.io.IOException {
        BufferedOutputStream bufferedOutputStream;
        file.getParentFile().mkdirs();
        BufferedOutputStream secondaryBufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        if (secondaryClassFileContext.getMajorVersion() > 50) {
            NameRemappingClassLoader nameRemappingClassLoader = new NameRemappingClassLoader(this.renamedClassRegistry, ObfuscationContext.getLabelRef().labelNodeValue);
            BytecodeParser secondaryClassFileParser = new BytecodeParser(secondaryClassFileContext.getParsedClassInfo().getBytes());
            ReflectionCommonSuperclassFinder reflectionCommonSuperclassFinder = new ReflectionCommonSuperclassFinder(this, 2, nameRemappingClassLoader);
            bufferedOutputStream = secondaryBufferedOutputStream;
            secondaryClassFileParser.processAbstractClassVisitor(reflectionCommonSuperclassFinder, 4);
            bufferedOutputStream.write(reflectionCommonSuperclassFinder.toByteArray());
        } else {
            bufferedOutputStream = secondaryBufferedOutputStream;
            bufferedOutputStream.write(secondaryClassFileContext.getParsedClassInfo().getBytes());
        }
        bufferedOutputStream.close();
    }

    public void setString(String text, String secondaryString, RenamedClassRegistry secondaryRenamedClassRegistry) throws java.io.IOException {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
        this.string = secondaryString;
        if (text.equals(secondaryString)) {
            processFile(new File(text), secondaryRenamedClassRegistry, "");
        } else {
            processFile(new File(text), new File(secondaryString), secondaryRenamedClassRegistry, "");
        }
    }

    public void processFile(File file, RenamedClassRegistry secondaryRenamedClassRegistry, String text) throws java.io.FileNotFoundException, java.io.IOException {
        File[] fileArrListFiles = file.listFiles();
        int index = 0;
        int secondaryIndex = 0;
        while (index < fileArrListFiles.length) {
            File secondaryFile = fileArrListFiles[secondaryIndex];
            if (secondaryFile.isDirectory()) {
                String string = "" + text + "." + secondaryFile.getName();
                String substring = string;
                if (string.startsWith(".")) {
                    substring = substring.substring(1);
                }
                processFile(secondaryFile, secondaryRenamedClassRegistry, substring);
            } else if (secondaryFile.getName().endsWith(".class")) {
                String name = secondaryFile.getName();
                String secondarySubstring = name.substring(0, name.length() - 6);
                if (text.length() > 0) {
                    secondarySubstring = "" + text + "." + secondarySubstring;
                }
                ClassFileContext foundClassFileContext = secondaryRenamedClassRegistry.findClassByName(secondarySubstring);
                if (foundClassFileContext != null && !ObfuscationContext.getImportCollector().checkRenamedClassRegistry(secondaryRenamedClassRegistry, foundClassFileContext)) {
                    secondaryFile.delete();
                    processClassFileContext(foundClassFileContext, new File("" + this.string + "/" + ("" + foundClassFileContext.getInternalClassName().replace('.', '/') + ".class")));
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        Vector vectorM = secondaryRenamedClassRegistry.getItemsValue();
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < vectorM.size()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) vectorM.get(alternateIndex);
            alternateIndex++;
            processClassFileContext(secondaryClassFileContext, new File("" + this.string + "/" + ("" + secondaryClassFileContext.getInternalClassName().replace('.', '/') + ".class")));
            outputIndex = alternateIndex;
        }
    }

    public void processFile(File file, File secondaryFile, RenamedClassRegistry secondaryRenamedClassRegistry, String text) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        int index = 0;
        int secondaryIndex = 0;
        while (index < fileArrListFiles.length) {
            File alternateFile = fileArrListFiles[secondaryIndex];
            if (alternateFile.isDirectory()) {
                String string = "" + text + "." + alternateFile.getName();
                String substring = string;
                if (string.startsWith(".")) {
                    substring = substring.substring(1);
                }
                processFile(alternateFile, new File("" + secondaryFile.getPath() + "/" + alternateFile.getName()), secondaryRenamedClassRegistry, substring);
            } else if (alternateFile.getName().endsWith(".class")) {
                String name = alternateFile.getName();
                String secondarySubstring = name.substring(0, name.length() - 6);
                if (text.length() > 0) {
                    secondarySubstring = "" + text + "." + secondarySubstring;
                }
                ClassFileContext foundClassFileContext = secondaryRenamedClassRegistry.findClassByName(secondarySubstring);
                if (foundClassFileContext == null || ObfuscationContext.getImportCollector().checkRenamedClassRegistry(secondaryRenamedClassRegistry, foundClassFileContext)) {
                    if (foundClassFileContext == null) {
                        ObfuscationLogger.logWarning("File " + alternateFile.getPath() + " is copied with no modifications, as it is not in its package.");
                    }
                    new File(secondaryFile.getPath()).mkdirs();
                    FileIoUtil.processFile(alternateFile, new File("" + secondaryFile.getPath() + "/" + alternateFile.getName()));
                } else {
                    processClassFileContext(foundClassFileContext, new File("" + this.string + "/" + ("" + foundClassFileContext.getInternalClassName().replace('.', '/') + ".class")));
                }
            } else {
                String secondaryString = "" + secondaryFile.getPath() + "/" + alternateFile.getName();
                if (ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().isFlag()) {
                    String alternateString = "" + this.string + "/" + StreamIoUtil.readAsString("", "" + text.replace('.', '/') + '/' + alternateFile.getName());
                    secondaryString = alternateString;
                    if (alternateString.contains("/")) {
                        new File(secondaryString.substring(0, secondaryString.lastIndexOf(47))).mkdirs();
                    }
                } else {
                    new File(secondaryFile.getPath()).mkdirs();
                }
                if (ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().matchesEncodingRule(alternateFile.getName())) {
                    FileInputStream fileInputStream = new FileInputStream(alternateFile);
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(secondaryString));
                    StreamIoUtil.copyStream(fileInputStream, fileOutputStream, ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().getEncodingForResource(alternateFile.getName()));
                    fileInputStream.close();
                    fileOutputStream.close();
                } else {
                    FileIoUtil.processFile(alternateFile, new File(secondaryString));
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        Vector vectorM = secondaryRenamedClassRegistry.getItemsValue();
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < vectorM.size()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) vectorM.get(alternateIndex);
            StringBuilder sbAppend = new StringBuilder(this.string).append("/").append("" + secondaryClassFileContext.getInternalClassName().replace('.', '/') + ".class");
            alternateIndex++;
            processClassFileContext(secondaryClassFileContext, new File(sbAppend.toString()));
            outputIndex = alternateIndex;
        }
    }
}
