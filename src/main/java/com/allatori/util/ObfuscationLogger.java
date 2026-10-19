package com.allatori.util;
public class ObfuscationLogger {
    public static boolean quietMode = false;

    public static void setQuietMode(boolean condition) {
        quietMode = condition;
    }

    public static boolean isQuietMode() {
        return quietMode;
    }

    public static void logError(String text) {
        MappingLogger.logBuffer.append("[ERROR] " + text + "\n");
        System.out.println("[ERROR] " + text);
    }

    public static void logDebug(String text) {
        if (quietMode) {
            return;
        }
        System.out.println("[DEBUG] " + text);
    }

    public static void logMessage(String text) {
        if (quietMode) {
            return;
        }
        System.out.println("[INFO] " + text);
    }

    public static void logWarning(String text) {
        if (quietMode) {
            return;
        }
        MappingLogger.logBuffer.append("[WARNING] " + text + "\n");
        System.out.println("[WARNING] " + text);
    }

    public static void logMessageToMapping(String text) {
        if (quietMode) {
            return;
        }
        MappingLogger.logBuffer.append("[INFO] " + text + "\n");
        System.out.println("[INFO] " + text);
    }
}
