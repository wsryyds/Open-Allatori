package com.allatori.config;


import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.util.*;
import com.allatori.analysis.verifier.VerificationPass;
import com.allatori.analysis.verifier.VerifierPassBase;
import com.allatori.util.ConfigurationException;

public class PropertyRegistry {
    public static Object[][] objects = {new Object[]{"string-encryption", VerificationPass.class}, new Object[]{"", ""}, new Object[]{"", ""}};
    public static String string = "enable";
    public static String stringValue = "disable";
    public static String stringEntry = "maximum";

    public static VerifierPassBase convertStringToVerifierPassBase(String text) throws ConfigurationException {
        int length = objects.length - 1;
        int index = length;
        while (length >= 0) {
            if (!text.equals(objects[index][0])) {
                index--;
                length = index;
            } else {
                try {
                    return (VerifierPassBase) ((Class) objects[index][1]).newInstance();
                } catch (Exception unused) {
                    throw new ConfigurationException("Cannot instantiate property class");
                }
            }
        }
        throw new ConfigurationException("Unknown property");
    }
}
