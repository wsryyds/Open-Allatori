package com.allatori.analysis.verifier;

import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.parser.ClassFileReader;
import com.allatori.classfile.parser.ClassPathRepository;


public class VerificationScope implements VerificationPassInterface {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }
    public ClassPathRepository methodInfo;
    public Map instructionMap = new HashMap();
    public static final String methodName = ClassPathRepository.buildDefaultClassPath();
    public static Map entries = new HashMap();

    @Override // com.allatori.analysis.VerificationPassInterface
    public void reset() {
        this.instructionMap.clear();
    }

    public static VerificationScope getVerificationScope() {
        return convertClassPathRepositoryToVerificationScope(ClassPathRepository.classPathRepository);
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public ClassPathRepository getClassPathRepository() {
        return this.methodInfo;
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public void processParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo) {
        this.instructionMap.put(secondaryParsedClassInfo.getInternalClassName(), new SoftReference(secondaryParsedClassInfo));
        secondaryParsedClassInfo.setVerificationPassInterface(this);
    }

    public VerificationScope(ClassPathRepository secondaryMethodInfo) {
        this.methodInfo = null;
        this.methodInfo = secondaryMethodInfo;
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public void processParsedClassInfoValue(ParsedClassInfo secondaryParsedClassInfo) {
        this.instructionMap.remove(secondaryParsedClassInfo.getInternalClassName());
    }

    public static VerificationScope convertClassPathRepositoryToVerificationScope(ClassPathRepository secondaryClassPathRepository) {
        VerificationScope verificationScope = (VerificationScope) entries.get(secondaryClassPathRepository);
        VerificationScope resultVerificationScope = verificationScope;
        if (verificationScope == null) {
            resultVerificationScope = new VerificationScope(secondaryClassPathRepository);
            entries.put(secondaryClassPathRepository, resultVerificationScope);
        }
        return resultVerificationScope;
    }

    private static ParsedClassInfo computeParsedClassInfo(InputStream inputStream, String text) throws IOException {
        return new ClassFileReader(inputStream, text).parseToClassModel();
    }

    public ParsedClassInfo computeParsedClassInfoValue(InputStream inputStream, String text) {
        if (inputStream != null) {
            try {
                ParsedClassInfo computedParsedClassInfo = computeParsedClassInfo(inputStream, text);
                processParsedClassInfo(computedParsedClassInfo);
                return computedParsedClassInfo;
            } catch (IOException iOException) {
                throw convertThrowableToRuntimeException(new ClassNotFoundException("Exception while looking for class " + text + ": " + iOException.toString()));
            }
        }
        throw convertThrowableToRuntimeException(new ClassNotFoundException("SyntheticRepository could not load " + text));
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public ParsedClassInfo convertStringToParsedClassInfoValue(String text) throws java.lang.ClassNotFoundException {
        if (text == null || text.equals("")) {
            throw new IllegalArgumentException("Invalid class name " + text);
        }
        String replace = text.replace('/', '.');
        ParsedClassInfo resultParsedClassInfo = convertStringToParsedClassInfo(replace);
        if (resultParsedClassInfo != null) {
            return resultParsedClassInfo;
        }
        try {
            return computeParsedClassInfoValue(this.methodInfo.convertStringToInputStream(replace), replace);
        } catch (java.io.IOException iOException) {
            throw VerificationScope.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public ParsedClassInfo convertClassToParsedClassInfo(Class cls) {
        String name = cls.getName();
        ParsedClassInfo resultParsedClassInfo = convertStringToParsedClassInfo(name);
        if (resultParsedClassInfo != null) {
            return resultParsedClassInfo;
        }
        String substring = name;
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf > 0) {
            substring = substring.substring(lastIndexOf + 1);
        }
        return computeParsedClassInfoValue(cls.getResourceAsStream(substring + ".class"), name);
    }

    @Override // com.allatori.analysis.VerificationPassInterface
    public ParsedClassInfo convertStringToParsedClassInfo(String text) {
        SoftReference softReference = (SoftReference) this.instructionMap.get(text);
        if (softReference == null) {
            return null;
        }
        return (ParsedClassInfo) softReference.get();
    }
}
