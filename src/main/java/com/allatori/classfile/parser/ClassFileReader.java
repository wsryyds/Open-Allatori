package com.allatori.classfile.parser;

import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.util.*;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.util.IOExceptionWithCause;


public final class ClassFileReader {
    public boolean enabled;
    public int superClassNameIndex;
    public int minorVersion;
    public String entryName;
    public String archiveFileName;
    public DataInputStream inputStream;
    public ParsedConstantPool constantPool;
    public ClassFileAttribute[] attributes;
    public ConstantPoolNameAndType[] fields;
    public ParsedMethod[] methods;
    public boolean enabledValue;
    public int accessFlags;
    public int thisClassNameIndex;
    public int majorVersion;
    public int[] interfaceNameIndices;

    public ClassFileReader(String text, String secondaryEntryName) {
        this.enabled = true;
        this.enabledValue = true;
        this.archiveFileName = text;
        this.entryName = secondaryEntryName;
    }

    public final void readVersions() throws java.io.IOException {
        this.minorVersion = this.inputStream.readUnsignedShort();
        this.majorVersion = this.inputStream.readUnsignedShort();
    }

    public final void readConstantPool() throws java.io.IOException {
        this.constantPool = new ParsedConstantPool(this.inputStream);
    }

    public ClassFileReader(String text) {
        this.enabled = false;
        this.entryName = text;
        this.enabledValue = true;
    }

    public ClassFileReader(InputStream inputStream, String alternateEntryName) {
        this.entryName = alternateEntryName;
        this.enabledValue = false;
        String name = inputStream.getClass().getName();
        this.enabled = name.startsWith("java.util.zip.") || name.startsWith("java.util.jar.");
        if (inputStream instanceof DataInputStream) {
            this.inputStream = (DataInputStream) inputStream;
        } else {
            this.inputStream = new DataInputStream(new BufferedInputStream(inputStream, 8192));
        }
    }

    public final void readMethods() throws IOException {
        int unsignedShort = this.inputStream.readUnsignedShort();
        this.methods = new ParsedMethod[unsignedShort];
        int index = 0;
        int secondaryIndex = 0;
        while (index < unsignedShort) {
            ParsedMethod[] c003Arr = this.methods;
            int alternateIndex = secondaryIndex;
            ParsedMethod secondaryParsedMethod = new ParsedMethod(this.inputStream, this.constantPool);
            secondaryIndex++;
            c003Arr[alternateIndex] = secondaryParsedMethod;
            index = secondaryIndex;
        }
    }

    public final void readAttributes() throws IOException {
        int unsignedShort = this.inputStream.readUnsignedShort();
        this.attributes = new ClassFileAttribute[unsignedShort];
        int index = 0;
        int secondaryIndex = 0;
        while (index < unsignedShort) {
            ClassFileAttribute[] c349Arr = this.attributes;
            int alternateIndex = secondaryIndex;
            ClassFileAttribute classFileAttribute = ClassFileAttribute.readAttribute(this.inputStream, this.constantPool);
            secondaryIndex++;
            c349Arr[alternateIndex] = classFileAttribute;
            index = secondaryIndex;
        }
    }

    public ParsedClassInfo parseToClassModel() throws java.io.IOException {
        ClassFileReader secondaryClassFileParser;
        ZipFile zipFile = null;
        try {
            if (!this.enabledValue) {
                secondaryClassFileParser = this;
            } else if (this.enabled) {
                ZipFile secondaryZipFile = new ZipFile(this.archiveFileName);
                zipFile = secondaryZipFile;
                ZipEntry entry = secondaryZipFile.getEntry(this.entryName);
                secondaryClassFileParser = this;
                this.inputStream = new DataInputStream(new BufferedInputStream(zipFile.getInputStream(entry), 8192));
            } else {
                this.inputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(this.entryName), 8192));
                secondaryClassFileParser = this;
            }
            secondaryClassFileParser.checkMagic();
            readVersions();
            readConstantPool();
            readTypeInfo();
            readInterfaces();
            readFields();
            readMethods();
            readAttributes();
            if (this.enabledValue) {
                ZipFile alternateZipFile = zipFile;
                this.inputStream.close();
                if (alternateZipFile != null) {
                    zipFile.close();
                }
            }
            return new ParsedClassInfo(this.thisClassNameIndex, this.superClassNameIndex, this.entryName, this.majorVersion, this.minorVersion, this.accessFlags, this.constantPool, this.interfaceNameIndices, this.fields, this.methods, this.attributes, this.enabled ? ParsedClassInfo.PARSE_KIND_ARCHIVE : ParsedClassInfo.PARSE_KIND_STREAM);
        } catch (Throwable th) {
            if (this.enabledValue) {
                ZipFile auxiliaryZipFile = zipFile;
                this.inputStream.close();
                if (auxiliaryZipFile != null) {
                    zipFile.close();
                }
            }
            throw th;
        }
    }

    public final void readInterfaces() throws IOException {
        int unsignedShort = this.inputStream.readUnsignedShort();
        this.interfaceNameIndices = new int[unsignedShort];
        int index = 0;
        int secondaryIndex = 0;
        while (index < unsignedShort) {
            int[] valueArray = this.interfaceNameIndices;
            int alternateIndex = secondaryIndex;
            int readUnsignedShort = this.inputStream.readUnsignedShort();
            secondaryIndex++;
            valueArray[alternateIndex] = readUnsignedShort;
            index = secondaryIndex;
        }
    }

    public final void checkMagic() throws java.io.IOException {
        if (this.inputStream.readInt() != -889275714) {
            throw new IOExceptionWithCause("" + this.entryName + " is not a Java .class file");
        }
    }

    public final void readFields() throws IOException {
        int unsignedShort = this.inputStream.readUnsignedShort();
        this.fields = new ConstantPoolNameAndType[unsignedShort];
        int index = 0;
        int secondaryIndex = 0;
        while (index < unsignedShort) {
            ConstantPoolNameAndType[] c099Arr = this.fields;
            int alternateIndex = secondaryIndex;
            ConstantPoolNameAndType constantPoolNameAndType = new ConstantPoolNameAndType(this.inputStream, this.constantPool);
            secondaryIndex++;
            c099Arr[alternateIndex] = constantPoolNameAndType;
            index = secondaryIndex;
        }
    }

    public final void readTypeInfo() throws java.io.IOException {
        this.accessFlags = this.inputStream.readUnsignedShort();
        if ((this.accessFlags & 512) != 0) {
            this.accessFlags |= 1024;
        }
        if ((this.accessFlags & 1024) != 0 && (this.accessFlags & 16) != 0) {
            throw new IOExceptionWithCause("Class can't be both final and abstract");
        }
        this.thisClassNameIndex = this.inputStream.readUnsignedShort();
        this.superClassNameIndex = this.inputStream.readUnsignedShort();
    }
}
