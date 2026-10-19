package com.allatori.classfile.parser;

import com.allatori.classfile.model.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import java.io.IOException;
import com.allatori.analysis.verifier.VerificationPassInterface;
import com.allatori.analysis.verifier.VerificationScope;
import com.allatori.analysis.verifier.VerifierResultBase;
import com.allatori.classfile.model.ParsedClassInfo;


public abstract class ClassRepositoryFacade {
    public static VerificationPassInterface verificationPassInterface = VerificationScope.getVerificationScope();

    public static ParsedClassInfo convertParsedClassInfoToParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo) {
        ParsedClassInfo resultParsedClassInfo = verificationPassInterface.convertStringToParsedClassInfo(secondaryParsedClassInfo.getInternalClassName());
        verificationPassInterface.processParsedClassInfo(secondaryParsedClassInfo);
        return resultParsedClassInfo;
    }

    public static ParsedClassInfo[] convertStringToParsedClassInfos(String text) throws ClassNotFoundException {
        return convertParsedClassInfoToParsedClassInfos(lookupClass(text));
    }

    public static boolean checkString(String text, ParsedClassInfo secondaryParsedClassInfo) throws ClassNotFoundException {
        return checkParsedClassInfoValue(lookupClass(text), secondaryParsedClassInfo);
    }

    public static ParsedClassInfo[] convertStringToParsedClassInfosValue(String text) throws ClassNotFoundException {
        return convertParsedClassInfoToParsedClassInfosValue(lookupClass(text));
    }

    public static VerificationPassInterface getRepository() {
        return verificationPassInterface;
    }

    public static void execute() {
        verificationPassInterface.reset();
    }

    public static ParsedClassInfo lookupLoadedClass(Class cls) throws java.io.IOException {
        return verificationPassInterface.convertClassToParsedClassInfo(cls);
    }

    public static void processString(String text) {
        verificationPassInterface.processParsedClassInfoValue(verificationPassInterface.convertStringToParsedClassInfo(text));
    }

    public static ParsedClassInfo lookupClass(String text) throws java.lang.ClassNotFoundException {
        return verificationPassInterface.convertStringToParsedClassInfoValue(text);
    }

    public static void setVerificationPassInterface(VerificationPassInterface secondaryVerificationPassInterface) {
        verificationPassInterface = secondaryVerificationPassInterface;
    }

    public static void processParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo) {
        verificationPassInterface.processParsedClassInfoValue(secondaryParsedClassInfo);
    }

    public static boolean checkParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo, ParsedClassInfo alternateParsedClassInfo) throws ClassNotFoundException {
        return secondaryParsedClassInfo.checkParsedClassInfo(alternateParsedClassInfo);
    }

    public static boolean isSubclassOf(String text, String secondaryText) throws ClassNotFoundException {
        return checkParsedClassInfoValue(lookupClass(text), lookupClass(secondaryText));
    }

    public static boolean checkString(String secondaryText, String alternateText) throws ClassNotFoundException {
        return checkParsedClassInfo(lookupClass(secondaryText), lookupClass(alternateText));
    }

    public static boolean checkParsedClassInfoValue(ParsedClassInfo secondaryParsedClassInfo, ParsedClassInfo alternateParsedClassInfo) throws ClassNotFoundException {
        return secondaryParsedClassInfo.checkParsedClassInfoValue(alternateParsedClassInfo);
    }

    public static boolean checkParsedClassInfo(ParsedClassInfo auxiliaryParsedClassInfo, String text) throws ClassNotFoundException {
        return checkParsedClassInfoValue(auxiliaryParsedClassInfo, lookupClass(text));
    }

    public static boolean checkStringValue(String text, ParsedClassInfo secondaryParsedClassInfo) throws ClassNotFoundException {
        return checkParsedClassInfo(lookupClass(text), secondaryParsedClassInfo);
    }

    public static ParsedClassInfo[] convertParsedClassInfoToParsedClassInfos(ParsedClassInfo secondaryParsedClassInfo) throws ClassNotFoundException {
        return secondaryParsedClassInfo.getParsedClassInfosValue();
    }

    public static boolean checkParsedClassInfoEntry(ParsedClassInfo secondaryParsedClassInfo, String text) throws ClassNotFoundException {
        return checkParsedClassInfo(secondaryParsedClassInfo, lookupClass(text));
    }

    public static ParsedClassInfo[] convertParsedClassInfoToParsedClassInfosValue(ParsedClassInfo secondaryParsedClassInfo) throws ClassNotFoundException {
        return secondaryParsedClassInfo.getParsedClassInfosEntry();
    }

    public static VerifierResultBase convertStringToVerifierResultBase(String text) {
        try {
            ClassPathRepository secondaryClassPathRepository = verificationPassInterface.getClassPathRepository();
            if (secondaryClassPathRepository == null) {
                return null;
            }
            return secondaryClassPathRepository.convertStringToVerifierResultBase(text);
        } catch (IOException iOException) {
            return null;
        }
    }
}
