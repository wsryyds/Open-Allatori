package com.allatori.analysis.cli;


import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.analysis.verifier.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import com.allatori.analysis.verifier.VerificationContext;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.naming.NameRegistry;
import com.allatori.util.EmptyClass;
import java.io.IOException;

public class ObfuscationVerificationDriver implements EmptyClass {
    public int value = 0;

    public static void main(String[] args) throws java.io.IOException {
        if (args.length != 1) {
            System.out.println("Need exactly one argument: The root class to verify.");
            System.exit(1);
        }
        int lastIndexOf = args[0].lastIndexOf(".class");
        if (lastIndexOf != -1) {
            args[0] = args[0].substring(0, lastIndexOf);
        }
        args[0] = args[0].replace('/', '.');
        ObfuscationVerificationDriver obfuscationVerificationDriver = new ObfuscationVerificationDriver();
        NameRegistry.addListener(obfuscationVerificationDriver);
        NameRegistry.getOrCreateEntry(args[0]);
        NameRegistry.removeListener(obfuscationVerificationDriver);
    }

    @Override // com.allatori.util.EmptyClass
    public void processString(String text) throws java.io.IOException {
        System.gc();
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.value) {
            secondaryIndex++;
            System.out.print(" ");
            index = secondaryIndex;
        }
        System.out.println(text);
        this.value++;
        VerificationContext secondaryVerificationContext = NameRegistry.getOrCreateEntry(text);
        VerificationStatus secondaryVerificationStatus = secondaryVerificationContext.setVerifier();
        if (secondaryVerificationStatus != VerificationStatus.verificationStatusValue) {
            System.out.println("Pass 1:\n" + secondaryVerificationStatus);
        }
        VerificationStatus alternateVerificationStatus = secondaryVerificationContext.setResultCollector();
        if (alternateVerificationStatus != VerificationStatus.verificationStatusValue) {
            System.out.println("Pass 2:\n" + alternateVerificationStatus);
        }
        if (alternateVerificationStatus == VerificationStatus.verificationStatusValue) {
            try {
                ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(secondaryVerificationContext.getString());
                for (int loopIndex = 0; loopIndex < secondaryParsedClassInfo.getMethods().length; loopIndex++) {
                    VerificationStatus auxiliaryVerificationStatus = secondaryVerificationContext.convertValueToVerificationStatus(loopIndex);
                    if (auxiliaryVerificationStatus != VerificationStatus.verificationStatusValue) {
                        System.out.println("" + secondaryVerificationContext.getString() + ", Pass 3a, method " + loopIndex + " ['" + secondaryParsedClassInfo.getMethods()[loopIndex] + "']:\n" + auxiliaryVerificationStatus);
                    }
                    VerificationStatus additionalVerificationStatus = secondaryVerificationContext.convertValueToVerificationStatusValue(loopIndex);
                    if (additionalVerificationStatus != VerificationStatus.verificationStatusValue) {
                        System.out.println("" + secondaryVerificationContext.getString() + ", Pass 3b, method " + loopIndex + " ['" + secondaryParsedClassInfo.getMethods()[loopIndex] + "']:\n" + additionalVerificationStatus);
                    }
                }
            } catch (ClassNotFoundException classNotFoundException) {
                System.err.println("Could not find class " + secondaryVerificationContext.getString() + " in Repository");
            }
        }
        this.value--;
    }
}
