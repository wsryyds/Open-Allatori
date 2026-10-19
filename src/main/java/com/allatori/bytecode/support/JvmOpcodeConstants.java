package com.allatori.bytecode.support;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;

public final class JvmOpcodeConstants {
    public static final int EXTENDED_CONDITIONAL_BRANCH = 220;
    public static final String CONSTANT_VALUE = "ConstantValue";
    public static final String CODE = "Code";
    public static final String STACK_MAP_TABLE = "StackMapTable";
    public static final String EXCEPTIONS = "Exceptions";
    public static final String INNER_CLASSES = "InnerClasses";
    public static final String ENCLOSING_METHOD = "EnclosingMethod";
    public static final String SYNTHETIC = "Synthetic";
    public static final String SIGNATURE = "Signature";
    public static final String SOURCE_FILE = "SourceFile";
    public static final String SOURCE_DEBUG_EXTENSION = "SourceDebugExtension";
    public static final String LINE_NUMBER_TABLE = "LineNumberTable";
    public static final String LOCAL_VARIABLE_TABLE = "LocalVariableTable";
    public static final String LOCAL_VARIABLE_TYPE_TABLE = "LocalVariableTypeTable";
    public static final String DEPRECATED = "Deprecated";
    public static final String RUNTIME_VISIBLE_ANNOTATIONS = "RuntimeVisibleAnnotations";
    public static final String RUNTIME_INVISIBLE_ANNOTATIONS = "RuntimeInvisibleAnnotations";
    public static final String RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS = "RuntimeVisibleParameterAnnotations";
    public static final String RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS = "RuntimeInvisibleParameterAnnotations";
    public static final String RUNTIME_VISIBLE_TYPE_ANNOTATIONS = "RuntimeVisibleTypeAnnotations";
    public static final String RUNTIME_INVISIBLE_TYPE_ANNOTATIONS = "RuntimeInvisibleTypeAnnotations";
    public static final String ANNOTATION_DEFAULT = "AnnotationDefault";
    public static final String BOOTSTRAP_METHODS = "BootstrapMethods";
    public static final String METHOD_PARAMETERS = "MethodParameters";
    public static final String MODULE = "Module";
    public static final String MODULE_PACKAGES = "ModulePackages";
    public static final String MODULE_MAIN_CLASS = "ModuleMainClass";
    public static final String NEST_HOST = "NestHost";
    public static final String NEST_MEMBERS = "NestMembers";
    public static final String PERMITTED_SUBCLASSES = "PermittedSubclasses";
    public static final String RECORD = "Record";

    public static String convertStringToString(String text) {
        return "" + text + ".class";
    }

    public static String convertStringToStringValue(String text) {
        return "org/objectweb/asm/util/Trace" + text + "Visitor(\\$.*)?";
    }

    public static String convertStringToStringEntry(String text) {
        return "org/objectweb/asm/util/Check" + text + "Adapter(\\$.*)?";
    }

    public static boolean checkString(String text) {
        if (text.startsWith("org/objectweb/asm/")) {
            return text.contains("Test$") || Pattern.matches(convertStringToStringValue("(Annotation|Class|Field|Method|Module|RecordComponent|Signature)"), text) || Pattern.matches(convertStringToStringEntry("(Annotation|Class|Field|Method|Module|RecordComponent|Signature)"), text);
        }
        return false;
    }

    public static void processObject(Object objectValue) {
        Class<?> cls = objectValue.getClass();
        String replace = cls.getName().replace('.', '/');
        if (!checkString(replace)) {
            processInputStream(cls.getClassLoader().getResourceAsStream(convertStringToString(replace)));
        }
    }

    public static void processInputStream(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalStateException("Bytecode not available, can't check class version");
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            try {
                dataInputStream.readInt();
                int unsignedShort = dataInputStream.readUnsignedShort();
                dataInputStream.close();
                if (unsignedShort != 65535) {
                    throw new IllegalStateException("ASM10_EXPERIMENTAL can only be used by classes compiled with --enable-preview");
                }
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                    throw th;
                } catch (Throwable throwable) {
                    throw th;
                }
            }
        } catch (IOException iOException) {
            throw new IllegalStateException("I/O error, can't check class version", iOException);
        }
    }
}
