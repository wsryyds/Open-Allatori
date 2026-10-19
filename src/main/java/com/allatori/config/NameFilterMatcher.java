package com.allatori.config;

import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;
import com.allatori.classfile.model.AccessFlags;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.type.Type;
import com.allatori.util.ObfuscationLogger;

public final class NameFilterMatcher {
    private static final int MASK_PUBLIC = 1;
    private static final int MASK_PROTECTED = 2;
    private static final int MASK_PACKAGE = 4;
    private static final int MASK_PRIVATE = 8;
    private static final int MASK_STATIC = 16;
    private static final int MASK_FINAL = 32;
    private static final int MASK_SYNCHRONIZED = 64;
    private static final int MASK_VOLATILE = 128;
    private static final int MASK_TRANSIENT = 256;
    private static final int MASK_NATIVE = 512;
    private static final int MASK_INTERFACE = 1024;
    private static final int MASK_ABSTRACT = 2048;
    private static final int MASK_STRICT = 4096;
    private static final int MASK_ENUM = 8192;
    private static final int MASK_ALL_VISIBILITIES =
            MASK_PUBLIC | MASK_PROTECTED | MASK_PACKAGE | MASK_PRIVATE;

    private NameFilterMatcher() {
    }

    public static String compileNamePatternOrDefault(String text) {
        return compileNamePattern(text);
    }

    public static boolean isAtSignPrefixed(String text) {
        return text.charAt(0) == '@';
    }

    public static String compileWildcardPattern(String text) {
        return text.replaceAll("\\s+", "")
                .replaceAll("\\[", "\\\\[")
                .replaceAll("]", "\\\\]")
                .replaceAll("\\.", "\\\\.")
                .replaceAll("\\*\\*", "%@#")
                .replaceAll("\\*", "[^,]*")
                .replaceAll("\\%\\@\\#", ".*");
    }

    public static String compilePattern(String text) {
        if (text.startsWith("regex:")) {
            return text.substring("regex:".length());
        }
        return text.replaceAll("\\.", "\\\\.").replaceAll("\\*", ".*");
    }

    public static boolean matchesTypeList(Type[] types, String pattern) {
        StringBuilder typeList = new StringBuilder();
        for (Type type : types) {
            if (typeList.length() > 0) {
                typeList.append(',');
            }
            typeList.append(type);
        }
        return typeList.toString().matches(pattern);
    }

    public static boolean classOrAncestorMatches(
            RenamedClassRegistry registry, String className, String ancestorPattern) {
        if (className == null) {
            return false;
        }
        if (className.matches(ancestorPattern)) {
            return true;
        }
        ClassFileContext classFileContext = registry.findClassByName(className);
        if (classFileContext == null) {
            try {
                Class<?> loadedClass = Class.forName(
                        className, false, registry.getObfuscationClassLoader());
                for (Class<?> implementedInterface : loadedClass.getInterfaces()) {
                    if (classOrAncestorMatches(
                            registry, implementedInterface.getName(), ancestorPattern)) {
                        return true;
                    }
                }
                Class<?> superclass = loadedClass.getSuperclass();
                return superclass != null
                        && classOrAncestorMatches(registry, superclass.getName(), ancestorPattern);
            } catch (ClassNotFoundException classNotFoundException) {
                return true;
            } catch (SecurityException securityException) {
                ObfuscationLogger.logError("Cannot read class: " + className);
                throw securityException;
            }
        }
        for (String interfaceName : classFileContext.getInterfaceNames()) {
            if (classOrAncestorMatches(registry, interfaceName, ancestorPattern)) {
                return true;
            }
        }
        return classOrAncestorMatches(
                registry, classFileContext.getSuperClassName(), ancestorPattern);
    }

    public static boolean containsAccessModifier(String text) {
        return text.contains("public")
                || text.contains("protected")
                || text.contains("package")
                || text.contains("private")
                || text.contains("static")
                || text.contains("final")
                || text.contains("synchronized")
                || text.contains("volatile")
                || text.contains("transient")
                || text.contains("native")
                || text.contains("interface")
                || text.contains("abstract")
                || text.contains("strictfp")
                || text.contains("enum");
    }

    public static boolean anyMemberNameMatches(
            MemberReference[] memberReferences, String pattern) {
        if (pattern == null) {
            return true;
        }
        for (MemberReference memberReference : memberReferences) {
            if (memberReference.getRawName().matches(pattern)) {
                return true;
            }
        }
        return false;
    }

    public static boolean matchesAccessFlags(AccessFlags accessFlags, int accessMask) {
        if (accessFlags.isPublic()) {
            if ((accessMask & MASK_PUBLIC) == 0) {
                return false;
            }
        } else if (accessFlags.isProtected()) {
            if ((accessMask & MASK_PROTECTED) == 0) {
                return false;
            }
        } else if (accessFlags.isPrivate()) {
            if ((accessMask & MASK_PRIVATE) == 0) {
                return false;
            }
        } else if ((accessMask & MASK_PACKAGE) == 0) {
            return false;
        }
        if ((accessMask & MASK_STATIC) > 0 && !accessFlags.isStatic()) {
            return false;
        }
        if ((accessMask & MASK_FINAL) > 0 && !accessFlags.isFinal()) {
            return false;
        }
        if ((accessMask & MASK_SYNCHRONIZED) > 0 && !accessFlags.isSynchronizedOrSuper()) {
            return false;
        }
        if ((accessMask & MASK_VOLATILE) > 0 && !accessFlags.isVolatileOrBridge()) {
            return false;
        }
        if ((accessMask & MASK_TRANSIENT) > 0 && !accessFlags.isTransientOrVarargs()) {
            return false;
        }
        if ((accessMask & MASK_NATIVE) > 0 && !accessFlags.isNative()) {
            return false;
        }
        if ((accessMask & MASK_INTERFACE) > 0 && !accessFlags.isInterface()) {
            return false;
        }
        if ((accessMask & MASK_ABSTRACT) > 0 && !accessFlags.isAbstract()) {
            return false;
        }
        if ((accessMask & MASK_STRICT) > 0 && !accessFlags.isStrict()) {
            return false;
        }
        return (accessMask & MASK_ENUM) <= 0 || accessFlags.isEnum();
    }

    public static boolean isVisibilityModifier(String text) {
        return text.equals("public")
                || text.equals("protected")
                || text.equals("package")
                || text.equals("private")
                || text.equals("protected+")
                || text.equals("package+")
                || text.equals("private+");
    }

    public static boolean anyAnnotationMatches(
            ClassFileAnnotation[] annotations, String pattern) {
        if (pattern == null) {
            return true;
        }
        for (ClassFileAnnotation annotation : annotations) {
            if (annotation.getString().matches(pattern)) {
                return true;
            }
        }
        return false;
    }

    public static String[] compilePatternList(String text) {
        if (text == null) {
            return new String[0];
        }
        String[] patterns = text.split("\\s*,\\s*");
        for (int index = 0; index < patterns.length; index++) {
            String escapedPattern = patterns[index].replaceAll("\\$", "\\\\\\$");
            patterns[index] = compilePattern(escapedPattern);
        }
        return patterns;
    }

    public static String compileNamePattern(String text) {
        if (text == null) {
            return ".*";
        }
        return compilePattern(text.trim().replaceAll("\\$", "\\\\\\$"));
    }

    public static int parseAccessFlagMask(String text) {
        String maskText = text.trim();
        int accessMask = 0;
        if (maskText.contains("public")) {
            accessMask |= MASK_PUBLIC;
        }
        if (maskText.contains("protected")) {
            accessMask |= MASK_PROTECTED;
        }
        if (maskText.contains("package")) {
            accessMask |= MASK_PACKAGE;
        }
        if (maskText.contains("private")) {
            accessMask |= MASK_PRIVATE;
        }
        if (maskText.contains("protected+")) {
            accessMask |= MASK_PUBLIC | MASK_PROTECTED;
        }
        if (maskText.contains("package+")) {
            accessMask |= MASK_PUBLIC | MASK_PROTECTED | MASK_PACKAGE;
        }
        if (maskText.contains("private+")) {
            accessMask |= MASK_ALL_VISIBILITIES;
        }
        if (accessMask == 0) {
            accessMask = MASK_ALL_VISIBILITIES;
        }
        if (maskText.contains("static")) {
            accessMask |= MASK_STATIC;
        }
        if (maskText.contains("final")) {
            accessMask |= MASK_FINAL;
        }
        if (maskText.contains("synchronized")) {
            accessMask |= MASK_SYNCHRONIZED;
        }
        if (maskText.contains("volatile")) {
            accessMask |= MASK_VOLATILE;
        }
        if (maskText.contains("transient")) {
            accessMask |= MASK_TRANSIENT;
        }
        if (maskText.contains("native")) {
            accessMask |= MASK_NATIVE;
        }
        if (maskText.contains("interface")) {
            accessMask |= MASK_INTERFACE;
        }
        if (maskText.contains("abstract")) {
            accessMask |= MASK_ABSTRACT;
        }
        if (maskText.contains("strictfp")) {
            accessMask |= MASK_STRICT;
        }
        if (maskText.contains("enum")) {
            accessMask |= MASK_ENUM;
        }
        return accessMask;
    }

    public static boolean allPatternsMatch(String[] values, String[] patterns) {
        for (String pattern : patterns) {
            boolean matched = false;
            for (String value : values) {
                if (value.matches(pattern)) {
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                return false;
            }
        }
        return true;
    }
}
