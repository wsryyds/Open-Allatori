package com.allatori.bytecode.visitor;

import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import java.util.ArrayList;
import java.util.List;
import com.allatori.classfile.type.VerificationStatus;
import java.io.IOException;


public abstract class InstructionHandlerBase {
    public List items = new ArrayList();
    public VerificationStatus verificationStatus = null;

    public abstract VerificationStatus executeVerificationStatus()throws java.io.IOException ;

    public void processString(String text) {
        this.items.add(text);
    }

    public String[] getStrings() throws java.io.IOException {
        getVerificationStatus();
        return (String[]) this.items.toArray(new String[this.items.size()]);
    }

    public VerificationStatus getVerificationStatus() throws java.io.IOException {
        if (this.verificationStatus == null) {
            this.verificationStatus = executeVerificationStatus();
        }
        return this.verificationStatus;
    }
}
