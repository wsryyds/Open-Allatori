package com.allatori.classfile.model;

import com.allatori.classfile.parser.*;
import com.allatori.app.*;
import com.allatori.util.*;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.parser.ClassFileReader;
import com.allatori.util.ObfuscationLogger;


public class ClassFileLoader {
    public static ClassFileContext load(InputStream inputStream, String text) throws IOException {
        ClassFileContext resultClassFileContext = new ClassFileContext(new ClassFileReader(inputStream, text).parseToClassModel());
        inputStream.close();
        return resultClassFileContext;
    }

    public static void loadFromName(String text, RenamedClassRegistry secondaryRenamedClassRegistry, String secondaryText) {
        File[] fileArrListFiles = new File(text).listFiles();
        int index = 0;
        int secondaryIndex = 0;
        while (index < fileArrListFiles.length) {
            File file = fileArrListFiles[secondaryIndex];
            if (file.isDirectory()) {
                loadFromName(file.getPath(), secondaryRenamedClassRegistry, secondaryText);
            }
            if (file.getName().endsWith(".class")) {
                try {
                    secondaryRenamedClassRegistry.processClassFileContext(load(new BufferedInputStream(new FileInputStream(file)), file.getName()), secondaryText);

                } catch (Exception unused) {
                    if (!file.getName().endsWith("module-info.class")) {
                        ObfuscationLogger.logError("Cannot parse class " + file.getName());
                    }

                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }
}
