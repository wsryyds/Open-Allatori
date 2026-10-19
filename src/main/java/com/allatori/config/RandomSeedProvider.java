package com.allatori.config;



import com.allatori.classfile.parser.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.classfile.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import com.allatori.analysis.verifier.VerifierReport;
import com.allatori.analysis.verifier.VerifierResultBase;
import com.allatori.classfile.parser.AbstractClassPathSource;


public class RandomSeedProvider extends AbstractClassPathSource {
    public String string;

    public static String getString(RandomSeedProvider secondaryRandomSeedProvider) {
        return secondaryRandomSeedProvider.string;
    }

    @Override // com.allatori.classfile.parser.AbstractClassPathSource
    public VerifierResultBase findClassEntry(String text, String secondaryText) {
        File file = new File("" + this.string + File.separatorChar + text.replace('.', File.separatorChar) + secondaryText);
        if (file.exists()) {
            return new VerifierReport(this, file);
        }
        return null;
    }

    public RandomSeedProvider(String text) {
        super(null);
        this.string = text;
    }

    @Override // com.allatori.classfile.parser.AbstractClassPathSource
    public InputStream openClassStream(String text) {
        File file = new File("" + this.string + File.separatorChar + text.replace('/', File.separatorChar));
        try {
            if (file.exists()) {
                return new FileInputStream(file);
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // com.allatori.classfile.parser.AbstractClassPathSource
    public URL findResourceUrl(String text) {
        File file = new File("" + this.string + File.separatorChar + text.replace('/', File.separatorChar));
        try {
            if (file.exists()) {
                return file.toURL();
            }
            return null;
        } catch (MalformedURLException unused) {
            return null;
        }
    }
}
