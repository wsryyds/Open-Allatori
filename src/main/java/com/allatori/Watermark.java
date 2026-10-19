package com.allatori;


import com.allatori.app.*;
import com.allatori.config.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import com.allatori.app.ObfuscatorBranding;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.config.ObfuscationContext;
import com.allatori.transform.StringDecryptorBootstrap;
import com.allatori.util.ObfuscationLogger;

public class Watermark extends StringDecryptorBootstrap {
    public static void execute() {
        System.out.println("" + ObfuscatorBranding.getString() + " " + ObfuscatorBranding.getStringEntry());
        System.out.println("Usage:");
        System.out.println("com.allatori.Watermark -add <config file>");
        System.out.println("or");
        System.out.println("com.allatori.Watermark -extract <config file>");
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            execute();
            System.exit(0);
        }
        boolean condition = false;
        if ("-add".equals(args[0])) {
            condition = false;
        } else if ("-extract".equals(args[0])) {
            condition = true;
        } else {
            execute();
            System.exit(0);
        }
        if (!checkString(args[1], condition)) {
            System.exit(-1);
        }
        try {
            RenamedClassRegistry secondaryRenamedClassRegistry = Obfuscate.getRenamedClassRegistry();
            if (!ObfuscationContext.getMemberReorderContext().isFlag()) {
                if (ObfuscationContext.getMemberReorderContext().getStringValue() == null) {
                    ObfuscationLogger.logError("Configuration error. Watermark key is not set.");
                    System.exit(0);
                }
                if (ObfuscationContext.getMemberReorderContext().getString() == null) {
                    ObfuscationLogger.logError("Configuration error. Watermark value is not set.");
                    System.exit(0);
                }
                writeDecryptor(secondaryRenamedClassRegistry);
                embedDecryptor(secondaryRenamedClassRegistry);
                ObfuscationContext.resetSession();
                return;
            }
            if (ObfuscationContext.getMemberReorderContext().getStringValue() == null) {
                ObfuscationLogger.logError("Configuration error. Watermark key is not set.");
                System.exit(0);
            }
            System.out.println("Extracted watermark: \"" + readDecryptor(secondaryRenamedClassRegistry) + "\"");
            ObfuscationContext.resetSession();
        } catch (Exception exception) {
            ObfuscationLogger.logError(exception.getMessage());
            ObfuscationContext.resetSession();
        }
    }
}
