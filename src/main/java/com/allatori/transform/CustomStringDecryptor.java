package com.allatori.transform;


import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import com.allatori.bytecode.instruction.invoke.InvokeInstructionBase;
import com.allatori.bytecode.support.BytecodeInstructionFactory;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.ObfuscationLogger;


public class CustomStringDecryptor {
    public static String encryptedValuePrefix = "allatori-custom-12321-32123:";

    public static InvokeInstructionBase computeFieldInstructionBase(BytecodeInstructionFactory bytecodeInstructionFactory, int index) {
        String[] decryptorSpec = (String[]) ObfuscationContext.getStringEncryptionPolicyConfig().getStringValueTable().get(Integer.valueOf(index));
        return bytecodeInstructionFactory.createInvokeInstruction(decryptorSpec[2], decryptorSpec[3], Type.classNameEntry, new Type[]{Type.classNameEntry}, (short) 184);
    }

    public static String invokeCustomDecryption(String text, int index, ClassLoader classLoader) {
        String[] decryptorSpec = (String[]) ObfuscationContext.getStringEncryptionPolicyConfig().getStringValueTable().get(Integer.valueOf(index));
        try {
            Class<?> cls = Class.forName(decryptorSpec[0], true, classLoader);
            try {
                Method declaredMethod = cls.getDeclaredMethod(decryptorSpec[1], String.class);
                if (!Modifier.isStatic(declaredMethod.getModifiers()) || !Modifier.isPublic(declaredMethod.getModifiers())) {
                    ObfuscationLogger.logError("Custom string encryption method is not static and public: " + decryptorSpec[0] + "." + decryptorSpec[1] + "()");
                }
                String resultText = (String) declaredMethod.invoke(null, text);
                if (resultText != null) {
                    return resultText;
                }
                ObfuscationLogger.logError("Custom string encryption error: null value is returned by " + decryptorSpec[0] + "." + decryptorSpec[1] + "()");
                throw new NullPointerException();
            } catch (NoSuchMethodException noSuchMethodException) {
                Method secondaryDeclaredMethod = cls.getDeclaredMethod(decryptorSpec[1], String.class, String.class, String.class);
                if (!Modifier.isStatic(secondaryDeclaredMethod.getModifiers()) || !Modifier.isPublic(secondaryDeclaredMethod.getModifiers())) {
                    ObfuscationLogger.logError("Custom string encryption method is not static and public: " + decryptorSpec[0] + "." + decryptorSpec[1] + "()");
                }
                return "" + encryptedValuePrefix + '[' + index + ']' + text;
            }
        } catch (ClassNotFoundException classNotFoundException) {
            ObfuscationLogger.logError("Cannot load custom string encryption class (class not found): " + decryptorSpec[0]);
            return text;
        } catch (NoSuchMethodException secondaryNoSuchMethodException) {
            ObfuscationLogger.logError("Cannot find custom string encryption method: " + decryptorSpec[0] + "." + decryptorSpec[1] + "()");
            return text;
        } catch (Exception exception) {
            ObfuscationLogger.logError("Custom string encryption error: " + exception.getMessage());
            return text;
        }
    }

    public static String invokeCustomDecryptionWithKeyArgs(String text, ClassLoader classLoader, String secondaryText, String alternateText) {
        String substring = text;
        String[] decryptorSpec = null;
        try {
            int index = Integer.parseInt(substring.substring(substring.indexOf(91) + 1, substring.indexOf(93)));
            substring = substring.substring(substring.indexOf(93) + 1);
            String[] secondaryTextArray = (String[]) ObfuscationContext.getStringEncryptionPolicyConfig().getStringValueTable().get(Integer.valueOf(index));
            decryptorSpec = secondaryTextArray;
            String resultText = (String) Class.forName(secondaryTextArray[0], true, classLoader).getDeclaredMethod(decryptorSpec[1], String.class, String.class, String.class).invoke(null, substring, secondaryText, alternateText);
            if (resultText != null) {
                return resultText;
            }
            ObfuscationLogger.logError("Custom string encryption error: null value is returned by " + decryptorSpec[0] + "." + decryptorSpec[1] + "()");
            throw new NullPointerException();
        } catch (ClassNotFoundException classNotFoundException) {
            ObfuscationLogger.logError("Cannot load custom string encryption class (class not found): " + decryptorSpec[0]);
            return substring;
        } catch (NoSuchMethodException noSuchMethodException) {
            ObfuscationLogger.logError("Cannot find custom string encryption method: " + decryptorSpec[0] + "." + decryptorSpec[1] + "()");
            return substring;
        } catch (Exception exception) {
            ObfuscationLogger.logError("Custom string encryption error: " + exception.getMessage());
            return substring;
        }
    }
}
