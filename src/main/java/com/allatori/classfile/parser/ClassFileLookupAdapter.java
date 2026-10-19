package com.allatori.classfile.parser;

import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import com.allatori.analysis.verifier.VerificationContext;
import com.allatori.analysis.verifier.ClassNameMismatchException;
import com.allatori.bytecode.visitor.InstructionHandlerBase;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.util.ExceptionStackTraceFormatter;
import com.allatori.util.IOExceptionWithCause;
import java.io.IOException;

public final class ClassFileLookupAdapter extends InstructionHandlerBase {
    public ParsedClassInfo parsedClassInfo;
    public VerificationContext classPathEntry;

    @Override // com.allatori.bytecode.visitor.InstructionHandlerBase
    public String[] getStrings() throws java.io.IOException {
        return super.getStrings();
    }

    public ClassFileLookupAdapter(VerificationContext secondaryClassPathEntry) {
        this.classPathEntry = secondaryClassPathEntry;
    }

    @Override // com.allatori.bytecode.visitor.InstructionHandlerBase
    public VerificationStatus executeVerificationStatus() {
        try {
            ParsedClassInfo loadedParsedClassInfo = loadJavaClass();
            if (loadedParsedClassInfo == null || this.classPathEntry.getString().equals(loadedParsedClassInfo.getInternalClassName())) {
                return loadedParsedClassInfo != null ? VerificationStatus.verificationStatusValue : new VerificationStatus(2, "Repository.lookup() failed. FILE NOT FOUND?");
            }
            throw new ClassNameMismatchException("Wrong name: the internal name of the .class file '" + loadedParsedClassInfo.getInternalClassName() + "' does not match the file's name '" + this.classPathEntry.getString() + "'.");
        } catch (ClassNameMismatchException verifierMarkerA) {
            return new VerificationStatus(2, verifierMarkerA.getMessage());
        } catch (IOExceptionWithCause iOExceptionWithCause) {
            return new VerificationStatus(2, iOExceptionWithCause.getMessage());
        } catch (RuntimeException runtimeException) {
            return new VerificationStatus(2, "Parsing via BCEL did not succeed. " + runtimeException.getClass().getName() + " occured:\n" + ExceptionStackTraceFormatter.convertThrowableToString(runtimeException));
        }
    }

    public ParsedClassInfo loadJavaClass() {
        if (this.parsedClassInfo == null) {
            try {
                this.parsedClassInfo = ClassRepositoryFacade.lookupClass(this.classPathEntry.getString());
                return this.parsedClassInfo;
            } catch (ClassNotFoundException unused) {
            }
        }
        return this.parsedClassInfo;
    }
}
