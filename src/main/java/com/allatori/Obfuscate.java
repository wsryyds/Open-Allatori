package com.allatori;


import com.allatori.app.*;
import com.allatori.config.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.io.File;
import com.allatori.app.JarOutputWriter;
import com.allatori.app.ObfuscatorBranding;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.config.ObfuscationContext;
import com.allatori.transform.StringDecryptorBootstrap;
import com.allatori.transform.StringEncryptionException;
import com.allatori.util.MappingLogger;
import com.allatori.util.ObfuscationLogger;
import java.io.IOException;


public class Obfuscate extends StringDecryptorBootstrap {
    public static void processFile(File file) throws Exception {
        processString(file.getPath());
        executeValue();
        ObfuscationContext.resetSession();
    }

    public static void execute() {
        System.out.println("" + ObfuscatorBranding.getString() + " " + ObfuscatorBranding.getStringEntry() + ObfuscatorBranding.wsr());
        System.out.println("Usage:");
        System.out.println("com.allatori.Obfuscate <config file>");
    }

    public static void processRenamedClassRegistryVoid(RenamedClassRegistry secondaryRenamedClassRegistry) throws java.io.IOException {
        new JarOutputWriter(secondaryRenamedClassRegistry).writeClasses();
    }

    public static void main(String[] args) {
        if (args.length > 1 && "-silent".equals(args[1])) {
            ObfuscationLogger.setQuietMode(true);
        }
        if (args.length != 1 && !ObfuscationLogger.isQuietMode()) {
            execute();
            System.exit(0);
        }
        if (!isDecryptorPresent(args[0])) {
            System.exit(-1);
        }
        try {
            executeValue();
            ObfuscationContext.resetSession();
        } catch (Exception exception) {
            ObfuscationLogger.logError(exception.getMessage());
            System.out.println("############### EXCEPTION (" + ObfuscatorBranding.getStringEntry() + ObfuscatorBranding.wsr() + ") ###############");
            exception.printStackTrace();
            System.out.println("#################################################");
            System.exit(-1);
        }
    }

    public static void executeValue() throws StringEncryptionException, java.io.IOException {
        RenamedClassRegistry secondaryRenamedClassRegistry = getRenamedClassRegistry();
        processRenamedClassRegistryVoid(secondaryRenamedClassRegistry);
        if (ObfuscationContext.getMemberReorderContext().getStringValue() != null && ObfuscationContext.getMemberReorderContext().getString() != null) {
            writeDecryptor(secondaryRenamedClassRegistry);
        }
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagMap()) {
            processRenamedClassRegistry(secondaryRenamedClassRegistry);
        }
        embedDecryptor(secondaryRenamedClassRegistry);
        ObfuscationLogger.logMessage("Obfuscation completed. Writing log file...");
        MappingLogger.execute();
    }
}
