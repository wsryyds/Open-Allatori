package com.allatori.analysis.verifier;

import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import com.allatori.bytecode.visitor.MethodVerificationPass;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.parser.ClassFileLookupAdapter;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.naming.NameRegistry;
import com.allatori.transform.ClassProcessingPipeline;
import com.allatori.transform.MethodBytecodeVerifier;
import java.io.IOException;


public class VerificationContext {
    public final String string;
    public ClassFileLookupAdapter verifier;
    public Map<String, MethodVerificationPass> methodScopes = new HashMap<String, MethodVerificationPass>();
    public Map<String, MethodBytecodeVerifier> classScopes = new HashMap<String, MethodBytecodeVerifier>();
    public ClassProcessingPipeline resultCollector;

    public VerificationContext(String text) {
        this.string = text;
        reset();
    }

    public void reset() {
        this.verifier = null;
        this.resultCollector = null;
        this.methodScopes.clear();
        this.classScopes.clear();
    }

    public final String getString() {
        return this.string;
    }

    public String[] getStrings() throws ClassNotFoundException, java.io.IOException {
        ArrayList arrayList = new ArrayList();
        if (this.verifier != null) {
            String[] strings = this.verifier.getStrings();
            int index = 0;
            int secondaryIndex = 0;
            while (index < strings.length) {
                StringBuilder sbAppend = new StringBuilder("Pass 1: ");
                String text = strings[secondaryIndex];
                secondaryIndex++;
                arrayList.add(sbAppend.append(text).toString());
                index = secondaryIndex;
            }
        }
        if (this.resultCollector != null) {
            String[] secondaryTextArray = this.resultCollector.getStrings();
            int outputIndex = 0;
            int alternateIndex = 0;
            while (outputIndex < secondaryTextArray.length) {
                StringBuilder sbInsert = new StringBuilder("Pass 2: ");
                String secondaryText = secondaryTextArray[alternateIndex];
                alternateIndex++;
                arrayList.add(sbInsert.append(secondaryText).toString());
                outputIndex = alternateIndex;
            }
        }
        for (MethodVerificationPass instructionHandlerBase : this.methodScopes.values()) {
            String[] alternateTextArray = instructionHandlerBase.getStrings();
            int auxiliaryIndex = instructionHandlerBase.getValue();
            int additionalIndex = 0;
            int workingIndex = 0;
            while (additionalIndex < alternateTextArray.length) {
                StringBuilder secondarySbAppend = new StringBuilder("Pass 3a, method ").append(auxiliaryIndex).append(" ('").append(ClassRepositoryFacade.lookupClass(this.string).getMethods()[auxiliaryIndex]).append("'): ");
                String alternateText = alternateTextArray[workingIndex];
                workingIndex++;
                arrayList.add(secondarySbAppend.append(alternateText).toString());
                additionalIndex = workingIndex;
            }
        }
        for (MethodBytecodeVerifier methodBytecodeVerifier : this.classScopes.values()) {
            String[] auxiliaryTextArray = methodBytecodeVerifier.getStrings();
            int temporaryIndex = methodBytecodeVerifier.getMethodIndex();
            int candidateIndex = 0;
            int sourceIndex = 0;
            while (candidateIndex < auxiliaryTextArray.length) {
                StringBuilder alternateSbAppend = new StringBuilder("Pass 3b, method ").append(temporaryIndex).append(" ('").append(ClassRepositoryFacade.lookupClass(this.string).getMethods()[temporaryIndex]).append("'): ");
                String auxiliaryText = auxiliaryTextArray[sourceIndex];
                sourceIndex++;
                arrayList.add(alternateSbAppend.append(auxiliaryText).toString());
                candidateIndex = sourceIndex;
            }
        }
        String[] resultTextArray = new String[arrayList.size()];
        int targetIndex = 0;
        int resultIndex = 0;
        while (targetIndex < arrayList.size()) {
            int pendingIndex = resultIndex;
            resultIndex++;
            resultTextArray[pendingIndex] = (String) arrayList.get(pendingIndex);
            targetIndex = resultIndex;
        }
        return resultTextArray;
    }

    public VerificationStatus convertValueToVerificationStatus(int index) throws java.io.IOException {
        String string = Integer.toString(index);
        MethodVerificationPass instructionHandlerBase = this.methodScopes.get(string);
        if (this.methodScopes.get(string) == null) {
            instructionHandlerBase = new MethodVerificationPass(this, index);
            this.methodScopes.put(string, instructionHandlerBase);
        }
        return instructionHandlerBase.getVerificationStatus();
    }

    public VerificationStatus setResultCollector() throws java.io.IOException {
        if (this.resultCollector == null) {
            this.resultCollector = new ClassProcessingPipeline(this);
        }
        return this.resultCollector.getVerificationStatus();
    }

    public VerificationStatus setVerifier() throws java.io.IOException {
        if (this.verifier == null) {
            this.verifier = new ClassFileLookupAdapter(this);
        }
        return this.verifier.getVerificationStatus();
    }

    public VerificationStatus convertValueToVerificationStatusValue(int index) throws java.io.IOException {
        String string = Integer.toString(index);
        MethodBytecodeVerifier methodBytecodeVerifier = this.classScopes.get(string);
        if (this.classScopes.get(string) == null) {
            methodBytecodeVerifier = new MethodBytecodeVerifier(this, index);
            this.classScopes.put(string, methodBytecodeVerifier);
        }
        return methodBytecodeVerifier.getVerificationStatus();
    }

    public static void main(String[] args) throws java.io.IOException {
        int lastIndexOf;
        System.out.println("JustIce by Enver Haase, (C) 2001-2002.\n<http://bcel.sourceforge.net>\n<http://jakarta.apache.org/bcel>\n");
        int index = 0;
        int secondaryIndex = 0;
        while (index < args.length) {
            try {
                if (args[secondaryIndex].endsWith(".class") && (lastIndexOf = args[secondaryIndex].lastIndexOf(".class")) != -1) {
                    args[secondaryIndex] = args[secondaryIndex].substring(0, lastIndexOf);
                }
                int alternateIndex = secondaryIndex;
                args[alternateIndex] = args[secondaryIndex].replace('/', '.');
                System.out.println("Now verifying: " + args[secondaryIndex] + "\n");
                VerificationContext secondaryVerificationContext = NameRegistry.getOrCreateEntry(args[alternateIndex]);
                System.out.println("Pass 1:\n" + secondaryVerificationContext.setVerifier());
                VerificationStatus secondaryVerificationStatus = secondaryVerificationContext.setResultCollector();
                System.out.println("Pass 2:\n" + secondaryVerificationStatus);
                if (secondaryVerificationStatus == VerificationStatus.verificationStatusValue) {
                    ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(args[secondaryIndex]);
                    int outputIndex = 0;
                    int auxiliaryIndex = 0;
                    while (outputIndex < secondaryParsedClassInfo.getMethods().length) {
                        System.out.println("Pass 3a, method number " + auxiliaryIndex + " ['" + secondaryParsedClassInfo.getMethods()[auxiliaryIndex] + "']:\n" + secondaryVerificationContext.convertValueToVerificationStatus(auxiliaryIndex));
                        VerificationStatus alternateVerificationStatus = secondaryVerificationContext.convertValueToVerificationStatusValue(auxiliaryIndex);
                        PrintStream printStream = System.out;
                        StringBuilder sbAppend = new StringBuilder("Pass 3b, method number ").append(auxiliaryIndex).append(" ['").append(secondaryParsedClassInfo.getMethods()[auxiliaryIndex]).append("']:\n");
                        auxiliaryIndex++;
                        printStream.println(sbAppend.append(alternateVerificationStatus).toString());
                        outputIndex = auxiliaryIndex;
                    }
                }
                System.out.println("Warnings:");
                String[] secondaryTextArray = secondaryVerificationContext.getStrings();
                if (secondaryTextArray.length == 0) {
                    System.out.println("<none>");
                }
                int additionalIndex = 0;
                int workingIndex = 0;
                while (additionalIndex < secondaryTextArray.length) {
                    int temporaryIndex = workingIndex;
                    workingIndex++;
                    System.out.println(secondaryTextArray[temporaryIndex]);
                    additionalIndex = workingIndex;
                }
                System.out.println("\n");
                secondaryVerificationContext.reset();
                ClassRepositoryFacade.execute();
                System.gc();
                secondaryIndex++;
                index = secondaryIndex;
            } catch (ClassNotFoundException classNotFoundException) {
                classNotFoundException.printStackTrace();
                secondaryIndex++;
                index = secondaryIndex;
            }
        }
    }
}
