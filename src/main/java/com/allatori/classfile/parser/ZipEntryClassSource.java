package com.allatori.classfile.parser;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import com.allatori.analysis.verifier.VerifierResultBase;
import java.io.IOException;


public class ZipEntryClassSource implements VerifierResultBase {
    public final JarClassPathSource jarClassPathSource;
    public final ZipEntry zipEntry;

    public ZipEntryClassSource(JarClassPathSource secondaryJarClassPathSource, ZipEntry zipEntry) {
        this.jarClassPathSource = secondaryJarClassPathSource;
        this.zipEntry = zipEntry;
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public long getValue() {
        return this.zipEntry.getSize();
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public String getString() {
        return this.zipEntry.toString();
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public InputStream getInputStream() throws java.io.IOException {
        return JarClassPathSource.getZipFile(this.jarClassPathSource).getInputStream(this.zipEntry);
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public String getStringValue() {
        return JarClassPathSource.getZipFile(this.jarClassPathSource).getName();
    }

    @Override // com.allatori.analysis.VerifierResultBase
    public long getValueValue() {
        return this.zipEntry.getTime();
    }
}
