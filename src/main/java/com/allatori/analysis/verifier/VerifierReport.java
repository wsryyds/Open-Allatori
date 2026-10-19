package com.allatori.analysis.verifier;
import com.allatori.config.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import com.allatori.config.RandomSeedProvider;
import java.io.FileNotFoundException;


public class VerifierReport implements VerifierResultBase {
    public final File file;
    public final RandomSeedProvider randomSeedProvider;

    public VerifierReport(RandomSeedProvider secondaryRandomSeedProvider, File file) {
        this.randomSeedProvider = secondaryRandomSeedProvider;
        this.file = file;
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public long getValue() {
        return this.file.length();
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public String getStringValue() {
        return RandomSeedProvider.getString(this.randomSeedProvider);
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public long getValueValue() {
        return this.file.lastModified();
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public InputStream getInputStream() throws java.io.FileNotFoundException {
        return new FileInputStream(this.file);
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public String getString() {
        try {
            return this.file.getCanonicalPath();
        } catch (IOException unused) {
            return null;
        }
    }
}
