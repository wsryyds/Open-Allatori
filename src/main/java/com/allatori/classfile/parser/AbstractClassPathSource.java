package com.allatori.classfile.parser;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.util.*;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URL;
import com.allatori.analysis.verifier.VerifierResultBase;
import com.allatori.util.JarArchiveFilenameFilter;


public abstract class AbstractClassPathSource implements Serializable {
    public abstract InputStream openClassStream(String text);

    public abstract URL findResourceUrl(String text);

    public AbstractClassPathSource(JarArchiveFilenameFilter jarArchiveFilenameFilter) {
        this();
    }

    public AbstractClassPathSource() {
    }

    public abstract VerifierResultBase findClassEntry(String text, String secondaryText);
}
