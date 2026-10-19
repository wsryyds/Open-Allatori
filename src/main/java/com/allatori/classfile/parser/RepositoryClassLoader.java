package com.allatori.classfile.parser;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.util.*;
import java.io.ByteArrayInputStream;
import java.util.Hashtable;
import com.allatori.analysis.verifier.VerificationPassInterface;
import com.allatori.analysis.verifier.VerificationScope;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.util.BytecodeFormatUtil;


public class RepositoryClassLoader extends ClassLoader {
    public String[] delegatedPackagePrefixes;
    public static final String[] strings = {"java.", "javax.", "sun."};
    public VerificationPassInterface verificationPassInterface;
    public Hashtable loadedClassCache;

    public RepositoryClassLoader() {
        this(strings);
    }

    public ParsedClassInfo convertParsedClassInfoToParsedClassInfo(ParsedClassInfo resultParsedClassInfo) {
        return resultParsedClassInfo;
    }

    public RepositoryClassLoader(String[] secondaryDelegatedPackagePrefixes) {
        this.loadedClassCache = new Hashtable();
        this.verificationPassInterface = VerificationScope.getVerificationScope();
        this.delegatedPackagePrefixes = secondaryDelegatedPackagePrefixes;
    }

    public ParsedClassInfo decodeBcelEncodedClass(String text) {
        String secondaryText = text.substring(text.indexOf("$$BCEL$$") + 8);
        ParsedClassInfo resultParsedClassInfo;
        try {
            byte[] bArrM = BytecodeFormatUtil.computeBytes(secondaryText, true);
            resultParsedClassInfo = new ClassFileReader(new ByteArrayInputStream(bArrM), "foo").parseToClassModel();
        } catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
        ParsedConstantPool secondaryParsedConstantPool = resultParsedClassInfo.getConstantPool();
        ClassConstant classConstantPoolEntry = (ClassConstant) secondaryParsedConstantPool.computeReferenceBase(resultParsedClassInfo.getThisClassIndex(), ConstantPoolTags.CLASS);
        ((Utf8Constant) secondaryParsedConstantPool.computeReferenceBase(classConstantPoolEntry.getValueClassConstantPoolEntry(), ConstantPoolTags.UTF8)).setUtf8Value(text.replace('.', '/'));
        return resultParsedClassInfo;
    }

    public RepositoryClassLoader(ClassLoader classLoader, String[] packagePrefixes) {
        this(packagePrefixes);
        this.verificationPassInterface = new ClassFileRepository(classLoader);
    }

    public RepositoryClassLoader(ClassLoader classLoader) {
        super(classLoader);
        this.loadedClassCache = new Hashtable();
        this.verificationPassInterface = VerificationScope.getVerificationScope();
        this.delegatedPackagePrefixes = strings;
        this.verificationPassInterface = new ClassFileRepository(classLoader);
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String text, boolean condition) throws ClassNotFoundException {
        Class<?> clsLoadClass;
        ParsedClassInfo secondaryParsedClassInfo;
        ParsedClassInfo alternateParsedClassInfo;
        Class<?> cls = (Class) this.loadedClassCache.get(text);
        Class<?> resultCls = cls;
        if (cls == null) {
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= this.delegatedPackagePrefixes.length) {
                    clsLoadClass = resultCls;
                    break;
                }
                if (text.startsWith(this.delegatedPackagePrefixes[secondaryIndex])) {
                    clsLoadClass = getParent().loadClass(text);
                    resultCls = clsLoadClass;
                    break;
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
            if (clsLoadClass == null) {
                if (text.indexOf("$$BCEL$$") >= 0) {
                    secondaryParsedClassInfo = decodeBcelEncodedClass(text);
                    alternateParsedClassInfo = secondaryParsedClassInfo;
                } else {
                    ParsedClassInfo auxiliaryParsedClassInfo = this.verificationPassInterface.convertStringToParsedClassInfoValue(text);
                    if (auxiliaryParsedClassInfo == null) {
                        throw new ClassNotFoundException(text);
                    }
                    secondaryParsedClassInfo = convertParsedClassInfoToParsedClassInfo(auxiliaryParsedClassInfo);
                    alternateParsedClassInfo = secondaryParsedClassInfo;
                }
                if (secondaryParsedClassInfo != null) {
                    byte[] bArrM = alternateParsedClassInfo.getBytes();
                    resultCls = defineClass(text, bArrM, 0, bArrM.length);
                } else {
                    resultCls = Class.forName(text);
                }
            }
            if (condition) {
                resolveClass(resultCls);
            }
        }
        this.loadedClassCache.put(text, resultCls);
        return resultCls;
    }
}
