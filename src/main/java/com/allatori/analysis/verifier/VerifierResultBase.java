package com.allatori.analysis.verifier;
import java.io.InputStream;
import java.io.IOException;


public interface VerifierResultBase {
    public long getValueValue();

    public String getString();

    public InputStream getInputStream()throws java.io.IOException ;

    public long getValue();

    public String getStringValue();
}
