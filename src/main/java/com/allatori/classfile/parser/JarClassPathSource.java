package com.allatori.classfile.parser;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import com.allatori.analysis.verifier.VerifierResultBase;


public class JarClassPathSource extends AbstractClassPathSource {
    public ZipFile zipFile;

    public static ZipFile getZipFile(JarClassPathSource secondaryJarClassPathSource) {
        return secondaryJarClassPathSource.zipFile;
    }

    public JarClassPathSource(ZipFile zipFile) {
        super(null);
        this.zipFile = zipFile;
    }

    @Override // com.allatori.classfile.parser.AbstractClassPathSource
    public URL findResourceUrl(String text) {
        if (this.zipFile.getEntry(text) == null) {
            return null;
        }
        try {
            return new URL("jar:file:" + this.zipFile.getName() + "!/" + text);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    @Override // com.allatori.classfile.parser.AbstractClassPathSource
    public InputStream openClassStream(String text) {
        ZipEntry entry = this.zipFile.getEntry(text);
        if (entry == null) {
            return null;
        }
        try {
            return this.zipFile.getInputStream(entry);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.allatori.classfile.parser.AbstractClassPathSource
    public VerifierResultBase findClassEntry(String text, String secondaryText) {
        ZipEntry entry = this.zipFile.getEntry("" + text.replace('.', '/') + secondaryText);
        if (entry == null) {
            return null;
        }
        return new ZipEntryClassSource(this, entry);
    }
}
