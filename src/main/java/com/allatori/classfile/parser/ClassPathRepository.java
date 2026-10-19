package com.allatori.classfile.parser;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.config.*;
import com.allatori.util.*;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import java.util.zip.ZipFile;
import com.allatori.analysis.verifier.VerifierResultBase;
import com.allatori.config.RandomSeedProvider;
import com.allatori.util.JarArchiveFilenameFilter;


public class ClassPathRepository implements Serializable {
    public AbstractClassPathSource[] classPathEntries;
    public String string;
    public static final ClassPathRepository classPathRepository = new ClassPathRepository();

    public VerifierResultBase convertStringToVerifierResultBase(String text) throws java.io.IOException {
        return findClassPathEntry(text, ".class");
    }

    public String computeString(String text, String secondaryText) throws java.io.IOException {
        return findClassPathEntry(text, secondaryText).getString();
    }

    public InputStream convertStringToInputStream(String text) throws java.io.IOException {
        return computeInputStream(text.replace('.', '/'), ".class");
    }

    public byte[] convertStringToBytes(String text) throws java.io.IOException {
        return computeBytes(text, ".class");
    }

    public ClassPathRepository() {
        this(buildDefaultClassPath());
    }

    public int hashCode() {
        return this.string.hashCode();
    }

    public InputStream convertStringToInputStreamValue(String text) {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.classPathEntries.length) {
            InputStream inputStreamM = this.classPathEntries[secondaryIndex].openClassStream(text);
            if (inputStreamM != null) {
                return inputStreamM;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return null;
    }

    public URL convertStringToUrl(String text) {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.classPathEntries.length) {
            URL urlM = this.classPathEntries[secondaryIndex].findResourceUrl(text);
            if (urlM != null) {
                return urlM;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return null;
    }

    public String convertStringToString(String text) throws java.io.IOException {
        int lastIndexOf = text.lastIndexOf(46);
        String substring = "";
        if (lastIndexOf > 0) {
            substring = text.substring(lastIndexOf);
            text = text.substring(0, lastIndexOf);
        }
        return computeString(text, substring);
    }

    public ClassPathRepository(String text) {
        this.string = text;
        ArrayList arrayList = new ArrayList();
        StringTokenizer stringTokenizer = new StringTokenizer(text, System.getProperty("path.separator"));
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (!nextToken.equals("")) {
                File file = new File(nextToken);
                try {
                    if (file.exists()) {
                        if (file.isDirectory()) {
                            arrayList.add(new RandomSeedProvider(nextToken));
                        } else {
                            arrayList.add(new JarClassPathSource(new ZipFile(file)));
                        }
                    }
                } catch (IOException iOException) {
                    System.err.println("CLASSPATH component " + file + ": " + iOException);
                }
            }
        }
        this.classPathEntries = new AbstractClassPathSource[arrayList.size()];
        arrayList.toArray(this.classPathEntries);
    }

    public static final String buildDefaultClassPath() {
        String property = System.getProperty("java.class.path");
        String secondaryProperty = System.getProperty("sun.boot.class.path");
        String alternateProperty = System.getProperty("java.ext.dirs");
        ArrayList arrayList = new ArrayList();
        processString(property, arrayList);
        processString(secondaryProperty, arrayList);
        ArrayList secondaryArrayList = new ArrayList();
        processString(alternateProperty, secondaryArrayList);
        Iterator iterator = secondaryArrayList.iterator();
        while (iterator.hasNext()) {
            File file = new File((String) iterator.next());
            String[] list = file.list(new JarArchiveFilenameFilter());
            if (list != null) {
                int index = 0;
                int secondaryIndex = 0;
                while (index < list.length) {
                    StringBuilder sbAppend = new StringBuilder(file.getPath()).append(File.separatorChar);
                    String text = list[secondaryIndex];
                    secondaryIndex++;
                    arrayList.add(sbAppend.append(text).toString());
                    index = secondaryIndex;
                }
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator currentIterator = arrayList.iterator();
        while (true) {
            while (currentIterator.hasNext()) {
                stringBuffer.append((String) currentIterator.next());
                if (currentIterator.hasNext()) {
                    stringBuffer.append(File.pathSeparatorChar);
                }
            }
            return stringBuffer.toString().intern();
        }
    }

    public InputStream computeInputStream(String text, String secondaryText) throws java.io.IOException {
        InputStream inputStream;
        InputStream resourceAsStream = null;
        try {
            resourceAsStream = getClass().getClassLoader().getResourceAsStream("" + text + secondaryText);
            inputStream = resourceAsStream;
        } catch (Exception unused) {
            inputStream = resourceAsStream;
        }
        return inputStream != null ? resourceAsStream : findClassPathEntry(text, secondaryText).getInputStream();
    }

    public VerifierResultBase findClassPathEntry(String text, String secondaryText) throws IOException {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.classPathEntries.length) {
            VerifierResultBase verifierResultBase = this.classPathEntries[secondaryIndex].findClassEntry(text, secondaryText);
            if (verifierResultBase != null) {
                return verifierResultBase;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        throw new IOException("Couldn't find: " + text + secondaryText);
    }

    public boolean equals(Object objectValue) {
        if (objectValue instanceof ClassPathRepository) {
            return this.string.equals(((ClassPathRepository) objectValue).string);
        }
        return false;
    }

    public static final void processString(String text, List list) {
        if (text == null) {
            return;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(text, File.pathSeparator);
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (new File(nextToken).exists()) {
                list.add(nextToken);
            }
        }
    }

    public byte[] computeBytes(String text, String secondaryText) throws java.io.IOException {
        DataInputStream dataInputStream = null;
        try {
            InputStream inputStreamM = computeInputStream(text, secondaryText);
            if (inputStreamM == null) {
                throw new IOException("Couldn't find: " + text + secondaryText);
            }
            dataInputStream = new DataInputStream(inputStreamM);
            byte[] resultBArr = new byte[inputStreamM.available()];
            dataInputStream.readFully(resultBArr);
            if (dataInputStream != null) {
                dataInputStream.close();
            }
            return resultBArr;
        } catch (Throwable th) {
            if (dataInputStream != null) {
                dataInputStream.close();
            }
            throw th;
        }
    }
}
