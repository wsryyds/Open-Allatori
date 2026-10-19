package com.allatori.analysis.verifier;

import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import java.io.Serializable;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.parser.ClassPathRepository;
import java.io.IOException;


public interface VerificationPassInterface extends Serializable {
    public ParsedClassInfo convertStringToParsedClassInfo(String text);

    public void processParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo);

    public ParsedClassInfo convertClassToParsedClassInfo(Class cls)throws java.io.IOException ;

    public ClassPathRepository getClassPathRepository();

    public void processParsedClassInfoValue(ParsedClassInfo secondaryParsedClassInfo);

    public void reset();

    public ParsedClassInfo convertStringToParsedClassInfoValue(String text) throws java.lang.ClassNotFoundException;
}
