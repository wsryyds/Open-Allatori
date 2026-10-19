package com.allatori.classfile.parser;

import com.allatori.classfile.model.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import com.allatori.classfile.model.ClassWriterDelegate;
import com.allatori.naming.NameGenerator;
import com.allatori.util.ObfuscationLogger;

public class ReflectionCommonSuperclassFinder extends ClassWriterDelegate {
    public final ClassLoader classLoader;
    public final NameGenerator nameGenerator;

    public ReflectionCommonSuperclassFinder(NameGenerator secondaryNameGenerator, int index, ClassLoader classLoader) {
        super(index);
        this.nameGenerator = secondaryNameGenerator;
        this.classLoader = classLoader;
    }

    @Override // com.allatori.classfile.model.ClassWriterDelegate
    public String getCommonSuperclass(String text, String resultText) {
        Class<?> superclass;
        try {
            Class<?> cls = Class.forName(text.replace('/', '.'), false, this.classLoader);
            Class<?> secondaryCls = Class.forName(resultText.replace('/', '.'), false, this.classLoader);
            if (cls.isAssignableFrom(secondaryCls)) {
                return text;
            }
            if (secondaryCls.isAssignableFrom(cls)) {
                return resultText;
            }
            if (cls.isInterface() || secondaryCls.isInterface()) {
                return "java/lang/Object";
            }
            do {
                superclass = cls.getSuperclass();
                cls = superclass;
            } while (!superclass.isAssignableFrom(secondaryCls));
            return cls.getName().replace('.', '/');
        } catch (ClassNotFoundException classNotFoundException) {
            if (!NameGenerator.getItems(this.nameGenerator).contains(classNotFoundException.getMessage())) {
                NameGenerator.getItems(this.nameGenerator).add(classNotFoundException.getMessage());
                ObfuscationLogger.logError("CLASS NOT FOUND: " + classNotFoundException.getMessage());
                ObfuscationLogger.logError("  ADD NEEDED JAR TO THE 'classpath' ELEMENT OF THE CONFIGURATION FILE.");
                return "java/lang/Object";
            }
            return "java/lang/Object";
        } catch (NoClassDefFoundError noClassDefFoundError) {
            if (!NameGenerator.getItems(this.nameGenerator).contains(noClassDefFoundError.getMessage())) {
                NameGenerator.getItems(this.nameGenerator).add(noClassDefFoundError.getMessage());
                ObfuscationLogger.logError("CLASS NOT FOUND: " + noClassDefFoundError.getMessage());
                ObfuscationLogger.logError("  ADD NEEDED JAR TO THE 'classpath' ELEMENT OF THE CONFIGURATION FILE.");
                return "java/lang/Object";
            }
            return "java/lang/Object";
        } catch (UnsupportedClassVersionError unsupportedClassVersionError) {
            if (!NameGenerator.isEnabled(this.nameGenerator)) {
                NameGenerator.setEnabled(this.nameGenerator, true);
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
    }
}
