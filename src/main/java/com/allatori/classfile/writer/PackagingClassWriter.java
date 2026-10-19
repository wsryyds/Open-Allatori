package com.allatori.classfile.writer;

import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.util.*;
import com.allatori.app.TempJarWriter;
import com.allatori.classfile.model.ClassWriterDelegate;
import com.allatori.util.ObfuscationLogger;

public class PackagingClassWriter extends ClassWriterDelegate {
    public final ClassLoader classLoader;
    public final TempJarWriter problemCollector;

    public PackagingClassWriter(TempJarWriter secondaryProblemCollector, int index, ClassLoader classLoader) {
        super(index);
        this.problemCollector = secondaryProblemCollector;
        this.classLoader = classLoader;
    }

    @Override // com.allatori.classfile.model.ClassWriterDelegate
    public String getCommonSuperclass(String text, String resultText) {
        Class<?> cls;
        Class<?> secondaryCls;
        try {
            cls = Class.forName(text.replace('/', '.'), false, this.classLoader);
            secondaryCls = Class.forName(resultText.replace('/', '.'), false, this.classLoader);
        } catch (ClassNotFoundException classNotFoundException) {
            if (!TempJarWriter.getWrittenEntries(this.problemCollector).contains(classNotFoundException.getMessage())) {
                TempJarWriter.getWrittenEntries(this.problemCollector).add(classNotFoundException.getMessage());
                ObfuscationLogger.logError("CLASS NOT FOUND: " + classNotFoundException.getMessage());
                ObfuscationLogger.logError("  ADD NEEDED JAR TO THE 'classpath' ELEMENT OF THE CONFIGURATION FILE.");
                return "java/lang/Object";
            }
            return "java/lang/Object";
        } catch (NoClassDefFoundError noClassDefFoundError) {
            if (!TempJarWriter.getWrittenEntries(this.problemCollector).contains(noClassDefFoundError.getMessage())) {
                TempJarWriter.getWrittenEntries(this.problemCollector).add(noClassDefFoundError.getMessage());
                ObfuscationLogger.logError("CLASS NOT FOUND: " + noClassDefFoundError.getMessage());
                ObfuscationLogger.logError("  ADD NEEDED JAR TO THE 'classpath' ELEMENT OF THE CONFIGURATION FILE.");
                return "java/lang/Object";
            }
            return "java/lang/Object";
        } catch (UnsupportedClassVersionError unsupportedClassVersionError) {
            if (!TempJarWriter.isEnabled(this.problemCollector)) {
                TempJarWriter.setEnabled(this.problemCollector, true);
                ObfuscationLogger.logError("SOME CLASS(ES) CANNOT BE READ DUE TO JVM VERSION INCOMPATIBILITY: " + unsupportedClassVersionError.toString());
                ObfuscationLogger.logError("  USE NEWER JVM VERSION TO RUN ALLATORI.");
                return "java/lang/Object";
            }
            return "java/lang/Object";
        } catch (Error error) {
            return "java/lang/Object";
        } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
        }

        if (cls.isAssignableFrom(secondaryCls)) {
            return text;
        }
        if (secondaryCls.isAssignableFrom(cls)) {
            return resultText;
        }
        if (cls.isInterface() || secondaryCls.isInterface()) {
            return "java/lang/Object";
        }
        Class<?> superclass;
        do {
            superclass = cls.getSuperclass();
            cls = superclass;
        } while (!superclass.isAssignableFrom(secondaryCls));
        return cls.getName().replace('.', '/');
    }
}
