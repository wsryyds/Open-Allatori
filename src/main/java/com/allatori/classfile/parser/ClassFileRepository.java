package com.allatori.classfile.parser;

import com.allatori.classfile.model.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import com.allatori.analysis.verifier.VerificationPassInterface;
import com.allatori.classfile.model.ParsedClassInfo;


public class ClassFileRepository implements VerificationPassInterface {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    private static ParsedClassInfo computeParsedClassInfo(InputStream inputStream, String text) throws IOException {
        return new ClassFileReader(inputStream, text).parseToClassModel();
    }
    public Map entries = new HashMap();
    public ClassLoader classLoader;

    @Override // com.allatori.analysis.VerificationPassInterface
    public void processParsedClassInfoValue(ParsedClassInfo secondaryParsedClassInfo) {
        this.entries.remove(secondaryParsedClassInfo.getInternalClassName());
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public ClassPathRepository getClassPathRepository() {
        return null;
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public ParsedClassInfo convertClassToParsedClassInfo(Class cls) {
        try {
            return convertStringToParsedClassInfoValue(cls.getName());
        } catch (ClassNotFoundException classNotFoundException) {
            throw ClassFileRepository.<RuntimeException>convertThrowableToRuntimeException(classNotFoundException);
        }
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public void processParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo) {
        this.entries.put(secondaryParsedClassInfo.getInternalClassName(), secondaryParsedClassInfo);
        secondaryParsedClassInfo.setVerificationPassInterface(this);
    }

    public ClassFileRepository(ClassLoader classLoader) {
        this.classLoader = classLoader;
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public void reset() {
        this.entries.clear();
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public ParsedClassInfo convertStringToParsedClassInfo(String text) {
        if (this.entries.containsKey(text)) {
            return (ParsedClassInfo) this.entries.get(text);
        }
        return null;
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public ParsedClassInfo convertStringToParsedClassInfoValue(String text) throws java.lang.ClassNotFoundException {
        String replace = text.replace('.', '/');
        ParsedClassInfo resultParsedClassInfo = convertStringToParsedClassInfo(text);
        if (resultParsedClassInfo != null) {
            return resultParsedClassInfo;
        }
        try {
            InputStream resourceAsStream = this.classLoader.getResourceAsStream("" + replace + ".class");
            if (resourceAsStream == null) {
                throw convertThrowableToRuntimeException(new ClassNotFoundException("" + text + " not found."));
            }
            ParsedClassInfo computedParsedClassInfo = computeParsedClassInfo(resourceAsStream, text);
            processParsedClassInfo(computedParsedClassInfo);
            return computedParsedClassInfo;
        } catch (IOException iOException) {
            throw convertThrowableToRuntimeException(new ClassNotFoundException(iOException.toString()));
        }
    }
}
