package com.allatori.config;


import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.Attributes;
import org.xml.sax.Locator;
import org.xml.sax.helpers.DefaultHandler;
import com.allatori.bytecode.model.LocalVariableEntry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.model.NameGenerationConfig;
import com.allatori.naming.ImportTable;
import com.allatori.transform.ConfusableNameGenerator;
import com.allatori.transform.StringEncryptionPolicy;
import com.allatori.transform.StringTableHolder;
import com.allatori.util.ConfigurationException;
import com.allatori.util.FileIoUtil;
import com.allatori.util.JarEntryRecord;
import com.allatori.util.ObfuscationLogger;
import com.allatori.util.UnusedPlaceholder;


public class ObfuscationConfigXmlParser extends DefaultHandler {
    public boolean enabled;
    public Locator locator;
    public ImportTable importTable;
    public String string;
    public int value;
    public boolean enabledValue;
    public String stringValue;
    public final ConfigXmlFileLoader errorReporter;

    public void processString(String text) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Invalid '" + text + "' attribute. " + getString());
    }

    public void processString(String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText, String workingText, String temporaryText, String candidateText, String sourceText, String targetText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' should have one of the following values: '" + secondaryText + "', '" + alternateText + "', '" + auxiliaryText + "', '" + additionalText + "', '" + workingText + "', '" + temporaryText + "', '" + candidateText + "', '" + sourceText + "' or '" + targetText + "'. " + getString());
    }

    public void processString(String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText, String workingText, String temporaryText, String candidateText, String sourceText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' should have one of the following values: '" + secondaryText + "', '" + alternateText + "', '" + auxiliaryText + "', '" + additionalText + "', '" + workingText + "', '" + temporaryText + "', '" + candidateText + "' or '" + sourceText + "'. " + getString());
    }

    public ObfuscationConfigXmlParser(ConfigXmlFileLoader secondaryConfigXmlFileLoader, UnusedPlaceholder unusedPlaceholder) {
        this(secondaryConfigXmlFileLoader);
    }

    public void processString(String text, String secondaryText, String alternateText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' should have one of the following values: '" + secondaryText + "' or '" + alternateText + "'. " + getString());
    }

    public void processString(String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText, String workingText, String temporaryText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' should have one of the following values: '" + secondaryText + "', '" + alternateText + "', '" + auxiliaryText + "', '" + additionalText + "', '" + workingText + "' or '" + temporaryText + "'. " + getString());
    }

    public void processString(String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' should have one of the following values: '" + secondaryText + "', '" + alternateText + "', '" + auxiliaryText + "' or '" + additionalText + "'. " + getString());
    }

    public void processString(String text, String secondaryText, String alternateText, String auxiliaryText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' should have one of the following values: '" + secondaryText + "', '" + alternateText + "' or '" + auxiliaryText + "'. " + getString());
    }

    public void processString(String text, String secondaryText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Either '" + text + "' or '" + secondaryText + "' attribute should be defined. " + getString());
    }

    public void handlePropertyElement(org.xml.sax.Attributes attributes) throws ConfigParseException {
        String text = getAttributeValue(attributes, "name", true, null, true);
        String lengthText = getAttributeValue(attributes, "value", true, null, true);
        String secondaryText = getAttributeValue(attributes, "apply2class", false, "private+ class *", true);
        String alternateText = getAttributeValue(attributes, "apply2method", false, "private+ *(**)", true);
        if ("string-encryption".equals(text)) {
            int index = 1;
            if ("enable".equals(lengthText)) {
                index = 1;
            } else if ("disable".equals(lengthText)) {
                index = 0;
            } else if ("maximum".equals(lengthText)) {
                index = 2;
            } else if ("maximum-with-warnings".equals(lengthText)) {
                index = 3;
            } else {
                processString("value", "enable", "disable", "maximum");
            }
            ImportTable parsedImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
            parsedImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
            ObfuscationContext.getStringEncryptionPolicyConfig().processConstantPoolIndex(new ConstantPoolIndex(index, parsedImportTable));
        } else if ("member-reorder".equals(text)) {
            int outputIndex = 1;
            if ("enable".equals(lengthText)) {
                outputIndex = 1;
            } else if ("disable".equals(lengthText)) {
                outputIndex = 0;
            } else if ("random".equals(lengthText)) {
                outputIndex = 1;
            } else if ("alphabetical".equals(lengthText)) {
                outputIndex = 100;
            } else if ("reverse-alphabetical".equals(lengthText)) {
                outputIndex = 101;
            } else {
                processString("value", "enable", "disable", "random", "alphabetical", "reverse-alphabetical");
            }
            ImportTable secondaryImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
            ObfuscationContext.getStringEncryptionPolicyConfig().processConstantPoolIndexEntry(new ConstantPoolIndex(outputIndex, secondaryImportTable));
        } else if ("control-flow-obfuscation".equals(text)) {
            int secondaryIndex = 1;
            if ("enable".equals(lengthText)) {
                secondaryIndex = 1;
            } else if ("disable".equals(lengthText)) {
                secondaryIndex = 0;
            } else {
                processString("value", "enable", "disable");
            }
            ImportTable alternateImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
            alternateImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
            ObfuscationContext.getStringEncryptionPolicyConfig().processConstantPoolIndexNode(new ConstantPoolIndex(secondaryIndex, alternateImportTable));
        } else if ("local-variables-naming".equals(text)) {
            int alternateIndex = 6;
            if (lengthText.contains(":")) {
                ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig().setString(lengthText.substring(lengthText.indexOf(58) + 1));
                lengthText = lengthText.substring(0, lengthText.indexOf(58));
            }
            if ("single-name".equals(lengthText)) {
                alternateIndex = 1;
            } else if ("abc".equals(lengthText)) {
                alternateIndex = 2;
            } else if ("keep".equals(lengthText)) {
                alternateIndex = 3;
            } else if ("remove".equals(lengthText)) {
                alternateIndex = 4;
            } else if ("keep-parameters".equals(lengthText)) {
                alternateIndex = 5;
            } else if ("optimize".equals(lengthText)) {
                alternateIndex = 6;
            } else {
                processString("value", "single-name", "abc", "keep", "remove", "keep-parameters", "optimize");
            }
            if ("private+ class *".equals(secondaryText) && "private+ *(**)".equals(alternateText)) {
                ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig().setValue(alternateIndex);
            }
            ImportTable auxiliaryImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
            auxiliaryImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
            ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig().processConstantPoolIndex(new ConstantPoolIndex(alternateIndex, auxiliaryImportTable));
        } else if ("packages-naming".equals(text)) {
            if ("abc".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueNode(1);
            } else if ("ABC".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueNode(8);
            } else if ("123".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueNode(6);
            } else if ("keep".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagTable(true);
            } else if (lengthText.startsWith("custom(")) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueNode(7);
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setStringsEntry(splitCommaList(lengthText));
            } else {
                processString("value", "abc", "ABC", "123", "keep", "custom(filename.txt)");
            }
        } else if ("classes-naming".equals(text)) {
            int auxiliaryIndex = -1;
            if (lengthText.indexOf(40) > 0 && !lengthText.startsWith("custom(")) {
                try {
                    auxiliaryIndex = Integer.valueOf(lengthText.substring(lengthText.indexOf(40) + 1, lengthText.indexOf(41)));
                } catch (Exception unused) {
                }
                lengthText = lengthText.substring(0, lengthText.indexOf(40));
            }
            if ("abc".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueValue(1);
                return;
            }
            if ("ABC".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueValue(8);
                return;
            }
            if ("compact".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueValue(2);
                return;
            }
            if ("windows".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueValue(4);
                return;
            }
            if ("iii".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueValue(5);
                if (auxiliaryIndex > 0) {
                    StringTableHolder.updateMaxLength(auxiliaryIndex);
                    return;
                }
            } else if ("lll".equals(lengthText) || "ll1".equals(lengthText) || "l1l".equals(lengthText) || "l11".equals(lengthText) || "1ll".equals(lengthText) || "1l1".equals(lengthText) || "11l".equals(lengthText) || "111".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueValue(9);
                if (auxiliaryIndex > 0) {
                    ConfusableNameGenerator.setValueValue(auxiliaryIndex);
                    return;
                }
            } else if ("123".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueValue(6);
                return;
            } else if (lengthText.startsWith("custom(")) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueValue(7);
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setStrings(splitCommaList(lengthText));
                return;
            } else if ("unique".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setFlag(true);
                return;
            } else if ("keep-$-sign".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagMap(true);
                return;
            } else {
                processString("value", "abc", "ABC", "compact", "windows", "iii", "lll", "123", "unique", "keep-$-sign", "custom(filename.txt)");
                return;
            }
        } else if ("fields-naming".equals(text)) {
            int additionalIndex = -1;
            if (lengthText.indexOf(40) > 0 && !lengthText.startsWith("custom(")) {
                try {
                    additionalIndex = Integer.valueOf(lengthText.substring(lengthText.indexOf(40) + 1, lengthText.indexOf(41)));
                } catch (Exception secondaryUnused) {
                }
                lengthText = lengthText.substring(0, lengthText.indexOf(40));
            }
            if ("abc".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValue(1);
                return;
            }
            if ("ABC".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValue(8);
                return;
            }
            if ("compact".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValue(2);
                return;
            }
            if ("keywords".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValue(3);
                return;
            }
            if ("iii".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValue(5);
                if (additionalIndex > 0) {
                    StringTableHolder.updateMaxLength(additionalIndex);
                    return;
                }
            } else if ("lll".equals(lengthText) || "ll1".equals(lengthText) || "l1l".equals(lengthText) || "l11".equals(lengthText) || "1ll".equals(lengthText) || "1l1".equals(lengthText) || "11l".equals(lengthText) || "111".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValue(9);
                if (additionalIndex > 0) {
                    ConfusableNameGenerator.setValueValue(additionalIndex);
                    return;
                }
            } else if ("123".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValue(6);
                return;
            } else if ("real".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setFlagEntry(true);
                return;
            } else if ("unique".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagNode(true);
                return;
            } else if (lengthText.startsWith("custom(")) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValue(7);
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setStringsValue(splitCommaList(lengthText));
                return;
            } else {
                processString("value", "abc", "ABC", "compact", "keywords", "iii", "lll", "123", "real", "unique", "custom(filename.txt)");
                return;
            }
        } else if ("methods-naming".equals(text)) {
            int workingIndex = -1;
            if (lengthText.indexOf(40) > 0 && !lengthText.startsWith("custom(")) {
                try {
                    workingIndex = Integer.valueOf(lengthText.substring(lengthText.indexOf(40) + 1, lengthText.indexOf(41)));
                } catch (Exception alternateUnused) {
                }
                lengthText = lengthText.substring(0, lengthText.indexOf(40));
            }
            if ("abc".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueEntry(1);
                return;
            }
            if ("ABC".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueEntry(8);
                return;
            }
            if ("compact".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueEntry(2);
                return;
            }
            if ("keywords".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueEntry(3);
                return;
            }
            if ("iii".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueEntry(5);
                if (workingIndex > 0) {
                    StringTableHolder.updateMaxLength(workingIndex);
                    return;
                }
            } else if ("lll".equals(lengthText) || "ll1".equals(lengthText) || "l1l".equals(lengthText) || "l11".equals(lengthText) || "1ll".equals(lengthText) || "1l1".equals(lengthText) || "11l".equals(lengthText) || "111".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueEntry(9);
                if (workingIndex > 0) {
                    ConfusableNameGenerator.setValueValue(workingIndex);
                    return;
                }
            } else if ("123".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueEntry(6);
                return;
            } else if ("real".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setFlagValue(true);
                return;
            } else if ("unique".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagEntry(true);
                return;
            } else if (lengthText.startsWith("custom(")) {
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setValueEntry(7);
                ObfuscationContext.getObfuscationConfig().getNamingConfig().setStringsNode(splitCommaList(lengthText));
                return;
            } else {
                processString("value", "abc", "ABC", "compact", "keywords", "iii", "lll", "123", "real", "unique", "custom(filename.txt)");
                return;
            }
        } else if ("default-package".equals(text)) {
            String auxiliaryText = getAttributeValue(attributes, "value", true, null, false);
            while (auxiliaryText.endsWith(".")) {
                auxiliaryText = auxiliaryText.substring(0, auxiliaryText.length() - 1);
            }
            ObfuscationContext.getObfuscationConfig().setDefaultPackage(auxiliaryText);
            return;
        } else if ("force-default-package".equals(text)) {
            if ("enable".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagValue(true);
                return;
            }
            if ("disable".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagValue(false);
                return;
            }
            processString("value", "enable", "disable");
            return;
        } else if ("line-numbers".equals(text)) {
            if ("keep".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getLevelConfig().setSourceFileMode(2);
                return;
            }
            if ("remove".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getLevelConfig().setSourceFileMode(3);
                return;
            }
            if ("obfuscate".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().getLevelConfig().setSourceFileMode(1);
                return;
            }
            processString("value", "keep", "remove", "obfuscate");
            return;
        } else if ("log-file".equals(text)) {
            if (lengthText.length() == 0) {
                processString("value");
            }
            if (!new File(lengthText).isAbsolute()) {
                try {
                    String parent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getCanonicalFile().getParent();
                    if (parent != null) {
                        lengthText = new File("" + parent + File.separator + lengthText).getCanonicalPath();
                    }
                } catch (Exception auxiliaryUnused) {
                    String secondaryParent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getAbsoluteFile().getParent();
                    if (secondaryParent != null) {
                        lengthText = new File("" + secondaryParent + File.separator + lengthText).getAbsolutePath();
                    }
                }
            }
            ObfuscationContext.getOutputLogConfig().setLogFileName(lengthText);
            return;
        } else if ("random-seed".equals(text)) {
            ObfuscationContext.getStringEncryptionPolicyConfig().setString(lengthText);
            return;
        } else if ("incremental-obfuscation".equals(text)) {
            if (lengthText.length() == 0) {
                processString("value");
            }
            if (!new File(lengthText).isAbsolute()) {
                try {
                    String alternateParent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getCanonicalFile().getParent();
                    if (alternateParent != null) {
                        lengthText = new File("" + alternateParent + File.separator + lengthText).getCanonicalPath();
                    }
                } catch (Exception additionalUnused) {
                    String auxiliaryParent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getAbsoluteFile().getParent();
                    if (auxiliaryParent != null) {
                        lengthText = new File("" + auxiliaryParent + File.separator + lengthText).getAbsolutePath();
                    }
                }
            }
            if (!new File(lengthText).exists()) {
                throw new ConfigParseException(this.errorReporter, "Cannot find file '" + lengthText + "'. " + getString());
            }
            ObfuscationContext.getObfuscationConfig().setIncrementalMapFile(lengthText);
            return;
        } else if ("string-encryption-type".equals(text)) {
            if ("fast".equals(lengthText)) {
                ImportTable additionalImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                additionalImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
                ObfuscationContext.getStringEncryptionPolicyConfig().processConstantPoolIndexValue(new ConstantPoolIndex(0, additionalImportTable));
                return;
            }
            if ("strong".equals(lengthText)) {
                ImportTable workingImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                workingImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
                ObfuscationContext.getStringEncryptionPolicyConfig().processConstantPoolIndexValue(new ConstantPoolIndex(1, workingImportTable));
                return;
            }
            if (lengthText.startsWith("custom(")) {
                int temporaryIndex = 1000 + this.locator.getLineNumber();
                try {
                    String additionalText = lengthText.substring(7, lengthText.indexOf(44)).trim();
                    String workingText = additionalText.substring(0, additionalText.lastIndexOf(46));
                    String temporaryText = additionalText.substring(additionalText.lastIndexOf(46) + 1);
                    String candidateText = lengthText.substring(lengthText.indexOf(44) + 1, lengthText.length() - 1).trim();
                    String sourceText = candidateText.substring(0, candidateText.lastIndexOf(46));
                    String targetText = candidateText.substring(candidateText.lastIndexOf(46) + 1);
                    ObfuscationContext.getStringEncryptionPolicyConfig().getStringValueTable().put(temporaryIndex, new String[]{workingText, temporaryText, sourceText, targetText});
                } catch (Exception workingUnused) {
                    processString("value", "fast", "strong", "custom(ClassName.methodName, ClassName2.methodName2)");
                }
                ImportTable temporaryImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                temporaryImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
                ObfuscationContext.getStringEncryptionPolicyConfig().processConstantPoolIndexValue(new ConstantPoolIndex(temporaryIndex, temporaryImportTable));
                return;
            }
            processString("value", "fast", "strong", "custom(ClassName.methodName, ClassName2.methodName2)");
            return;
        } else if ("finalize".equals(text)) {
            if ("enable".equals(lengthText)) {
                ObfuscationContext.getStringEncryptionPolicyConfig().setFlag(true);
                return;
            }
            if ("disable".equals(lengthText)) {
                ObfuscationContext.getStringEncryptionPolicyConfig().setFlag(false);
                return;
            }
            processString("value", "enable", "disable");
            return;
        } else if ("anti-jd".equals(text) || "extensive-flow-obfuscation".equals(text)) {
            int candidateIndex = 1;
            if ("disable".equals(lengthText)) {
                candidateIndex = 0;
            } else if ("normal".equals(lengthText)) {
                candidateIndex = 1;
            } else if ("maximum".equals(lengthText)) {
                candidateIndex = 2;
            } else {
                processString("value", "disable", "normal", "maximum");
            }
            ImportTable candidateImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
            candidateImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
            ObfuscationContext.getNameRegistryContext().processConstantPoolIndex(new ConstantPoolIndex(candidateIndex, candidateImportTable));
            return;
        } else if ("unique-renaming".equals(text)) {
            if ("enable".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagEntry(true);
            } else if ("disable".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagEntry(false);
            } else {
                processString("value", "enable", "disable");
            }
            ImportTable sourceImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
            sourceImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
            ObfuscationContext.getObfuscationConfig().processConstantPoolIndex(new ConstantPoolIndex(ObfuscationContext.getObfuscationConfig().isFlagEntry() ? 1 : 0, sourceImportTable));
            return;
        } else if ("randomize-names".equals(text)) {
            if ("enable".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagItem(true);
                return;
            }
            if ("disable".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlagItem(false);
                return;
            }
            processString("value", "enable", "disable");
            return;
        } else if ("string-encryption-seed".equals(text)) {
            if (lengthText.length() == 0) {
                processStringValue("value");
                return;
            }
            ObfuscationContext.getStringEncryptionPolicyConfig().setEncryptionSeedChar(lengthText.charAt(0));
            return;
        } else if ("string-encryption-version".equals(text)) {
            if ("v3".equals(lengthText)) {
                ObfuscationContext.getStringEncryptionPolicyConfig().setStringEncryptionLevel(0);
            } else if ("v4".equals(lengthText) || "v4-per-jar".equals(lengthText)) {
                ObfuscationContext.getStringEncryptionPolicyConfig().setStringEncryptionLevel(1);
                ObfuscationContext.getStringEncryptionPolicyConfig().setFlagTable(false);
                ObfuscationContext.getStringEncryptionPolicyConfig().setFlagList(false);
            } else if ("v4-global".equals(lengthText)) {
                ObfuscationContext.getStringEncryptionPolicyConfig().setStringEncryptionLevel(1);
                ObfuscationContext.getStringEncryptionPolicyConfig().setFlagTable(true);
            } else if ("v4-per-package".equals(lengthText)) {
                ObfuscationContext.getStringEncryptionPolicyConfig().setStringEncryptionLevel(1);
                ObfuscationContext.getStringEncryptionPolicyConfig().setFlagList(true);
            } else {
                processString("value", "v3", "v4");
            }
            String resultText = getAttributeValue(attributes, "add", false, "", true);
            String pendingText = getAttributeValue(attributes, "noadd", false, "", true);
            ObfuscationContext.getStringEncryptionPolicyConfig().setStringEntry(resultText);
            ObfuscationContext.getStringEncryptionPolicyConfig().setStringNode(pendingText);
            return;
        } else if ("version-marker".equals(text)) {
            if (lengthText.length() == 0) {
                processStringValue("value");
                return;
            }
            ObfuscationContext.getObfuscationConfig().getNamingConfig().setString(lengthText);
            return;
        } else if ("fields-naming-prefix".equals(text)) {
            ObfuscationContext.getObfuscationConfig().getNamingConfig().setStringNode(lengthText);
            return;
        } else if ("methods-naming-prefix".equals(text)) {
            ObfuscationContext.getObfuscationConfig().getNamingConfig().setStringValue(lengthText);
            return;
        } else if ("classes-naming-prefix".equals(text)) {
            ObfuscationContext.getObfuscationConfig().getNamingConfig().setStringEntry(lengthText);
            return;
        } else if ("string-encryption-ignored-strings".equals(text)) {
            if (lengthText.length() == 0) {
                processString("value");
            }
            if (!new File(lengthText).isAbsolute()) {
                try {
                    String additionalParent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getCanonicalFile().getParent();
                    if (additionalParent != null) {
                        lengthText = new File("" + additionalParent + File.separator + lengthText).getCanonicalPath();
                    }
                } catch (Exception temporaryUnused) {
                    String workingParent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getAbsoluteFile().getParent();
                    if (workingParent != null) {
                        lengthText = new File("" + workingParent + File.separator + lengthText).getAbsolutePath();
                    }
                }
            }
            if (!new File(lengthText).exists()) {
                throw new ConfigParseException(this.errorReporter, "Cannot find file '" + lengthText + "'. " + getString());
            }
            ObfuscationContext.getStringEncryptionPolicyConfig().setRandomSeed(lengthText);
            return;
        } else if ("output-jar-comment".equals(text)) {
            if (!"disable".equals(lengthText) && !"false".equals(lengthText)) {
                if (!"enable".equals(lengthText) && !"true".equals(lengthText)) {
                    ObfuscationContext.getStringEncryptionPolicyConfig().setStringValue(lengthText);
                    return;
                }
                ObfuscationContext.getStringEncryptionPolicyConfig().setFlagItem(true);
                return;
            }
            ObfuscationContext.getStringEncryptionPolicyConfig().setFlagItem(false);
            return;
        } else if ("skip-renaming".equals(text)) {
            if ("enable".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlag(true);
                return;
            }
            if ("disable".equals(lengthText)) {
                ObfuscationContext.getObfuscationConfig().setFlag(false);
                return;
            }
            processString("value", "enable", "disable");
            return;
        } else if (!"android-detection".equals(text)) {
            if ("generics".equals(text)) {
                int sourceIndex = 0;
                if ("remove".equals(lengthText)) {
                    sourceIndex = 1;
                } else if ("keep".equals(lengthText)) {
                    sourceIndex = 0;
                } else {
                    processString("value", "remove", "keep");
                }
                ImportTable targetImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                ObfuscationContext.getStringEncryptionPolicyConfig().processConstantPoolIndexItem(new ConstantPoolIndex(sourceIndex, targetImportTable));
                return;
            }
            if ("inner-classes".equals(text)) {
                int targetIndex = 0;
                if ("remove".equals(lengthText)) {
                    targetIndex = 1;
                } else if ("keep".equals(lengthText)) {
                    targetIndex = 0;
                } else {
                    processString("value", "remove", "keep");
                }
                ImportTable resultImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                ObfuscationContext.getStringEncryptionPolicyConfig().processConstantPoolIndexResult(new ConstantPoolIndex(targetIndex, resultImportTable));
                return;
            }
            if ("throws-clause".equals(text)) {
                int resultIndex = 0;
                if ("remove".equals(lengthText)) {
                    resultIndex = 1;
                } else if ("keep".equals(lengthText)) {
                    resultIndex = 0;
                } else {
                    processString("value", "remove", "keep");
                }
                ImportTable pendingImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                pendingImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
                ObfuscationContext.getStringEncryptionPolicyConfig().processConstantPoolIndexSource(new ConstantPoolIndex(resultIndex, pendingImportTable));
                return;
            }
            if ("synthetize-fields".equals(text)) {
                int pendingIndex = 1;
                if ("disable".equals(lengthText) || "none".equals(lengthText)) {
                    pendingIndex = 0;
                    lengthText = "private+";
                } else if ("enable".equals(lengthText) || "all".equals(lengthText)) {
                    lengthText = "private+";
                }
                if ("private".equals(lengthText) || "package".equals(lengthText) || "protected".equals(lengthText) || "public".equals(lengthText)) {
                    lengthText = "" + lengthText + " *";
                }
                ImportTable processedImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                try {
                    processedImportTable.processMemberNameTemplate(new MemberNameTemplate(lengthText, false, false));
                } catch (ConfigurationException candidateUnused) {
                    throw new ConfigParseException(this.errorReporter, "Invalid 'synthetize-fields' property. " + getString());
                }
                ObfuscationContext.getSynthetizeMemberPolicy().processConstantPoolIndexValue(new ConstantPoolIndex(pendingIndex, processedImportTable));
                return;
            }
            if ("synthetize-methods".equals(text)) {
                int processedIndex = 1;
                if ("disable".equals(lengthText) || "none".equals(lengthText)) {
                    processedIndex = 0;
                    lengthText = "private+";
                } else if ("enable".equals(lengthText) || "all".equals(lengthText)) {
                    lengthText = "private+";
                }
                if (lengthText.indexOf(40) == -1) {
                    lengthText = "" + lengthText + " *(**)";
                }
                ImportTable resolvedImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                try {
                    resolvedImportTable.processStringEncryptionPolicy(new StringEncryptionPolicy(lengthText, false, false));
                } catch (ConfigurationException sourceUnused) {
                    throw new ConfigParseException(this.errorReporter, "Invalid 'synthetize-methods' property. " + getString());
                }
                ObfuscationContext.getSynthetizeMemberPolicy().processConstantPoolIndex(new ConstantPoolIndex(processedIndex, resolvedImportTable));
                return;
            }
            if ("set-fields-to-public".equals(text)) {
                int resolvedIndex = 1;
                if ("disable".equals(lengthText) || "none".equals(lengthText)) {
                    resolvedIndex = 0;
                    lengthText = "private+";
                } else if ("enable".equals(lengthText) || "all".equals(lengthText)) {
                    lengthText = "private+";
                }
                if (lengthText.indexOf(32) == -1) {
                    lengthText = "" + lengthText + " *";
                }
                ImportTable fallbackImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                try {
                    fallbackImportTable.processMemberNameTemplate(new MemberNameTemplate(lengthText, false, false));
                } catch (ConfigurationException targetUnused) {
                    throw new ConfigParseException(this.errorReporter, "Invalid 'set-fields-to-public' property. " + getString());
                }
                ObfuscationContext.getClassNameRegistry().registerClassName(new ConstantPoolIndex(resolvedIndex, fallbackImportTable));
                return;
            }
            if ("set-methods-to-public".equals(text)) {
                int fallbackIndex = 1;
                if ("disable".equals(lengthText) || "none".equals(lengthText)) {
                    fallbackIndex = 0;
                    lengthText = "private+";
                } else if ("enable".equals(lengthText) || "all".equals(lengthText)) {
                    lengthText = "private+";
                }
                if (lengthText.indexOf(40) == -1) {
                    lengthText = "" + lengthText + " *(**)";
                }
                ImportTable backupImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                try {
                    backupImportTable.processStringEncryptionPolicy(new StringEncryptionPolicy(lengthText, false, false));
                } catch (ConfigurationException resultUnused) {
                    throw new ConfigParseException(this.errorReporter, "Invalid 'set-methods-to-public' property. " + getString());
                }
                ObfuscationContext.getClassNameRegistry().registerIndex(new ConstantPoolIndex(fallbackIndex, backupImportTable));
                return;
            }
            if ("remove-calls".equals(text)) {
                if (lengthText.length() < 3 || !lengthText.contains(".") || lengthText.startsWith(".") || lengthText.endsWith(".")) {
                    processString("value");
                }
                String processedText = lengthText.substring(0, lengthText.lastIndexOf(46));
                String resolvedText = lengthText.substring(lengthText.lastIndexOf(46) + 1);
                ImportTable spareImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                spareImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
                ObfuscationContext.getMemberSignatureRegistry().addMemberSignature(new ConstantPoolIndex(555, spareImportTable), processedText, resolvedText);
                return;
            }
            if ("remove-methods".equals(text)) {
                if (lengthText.length() < 3 || !lengthText.contains(".") || lengthText.startsWith(".") || lengthText.endsWith(".")) {
                    processString("value");
                }
                int indexOf = lengthText.lastIndexOf(40);
                String fallbackText = "(**)";
                if (indexOf > 0) {
                    fallbackText = lengthText.substring(indexOf);
                    lengthText = lengthText.substring(0, indexOf);
                }
                if (!lengthText.startsWith("class ")) {
                    lengthText = "class " + lengthText;
                }
                String backupText = lengthText.substring(0, lengthText.lastIndexOf(46));
                String spareText = lengthText.substring(lengthText.lastIndexOf(46) + 1);
                ImportTable finalImportTable = parseClassScopeFilter(backupText, null, null, null, "value");
                finalImportTable.processStringEncryptionPolicy(parseMethodScopeFilter("" + spareText + fallbackText, null, "value", null));
                ObfuscationContext.getClassHierarchyContext().processConstantPoolIndexValue(new ConstantPoolIndex(1, finalImportTable));
                return;
            }
            if ("remove-fields".equals(text)) {
                if (lengthText.length() < 3 || !lengthText.contains(".") || lengthText.startsWith(".") || lengthText.endsWith(".")) {
                    processString("value");
                }
                if (!lengthText.startsWith("class ")) {
                    lengthText = "class " + lengthText;
                }
                String finalText = lengthText.substring(0, lengthText.lastIndexOf(46));
                String outerText = lengthText.substring(lengthText.lastIndexOf(46) + 1);
                ImportTable outerImportTable = parseClassScopeFilter(finalText, null, null, null, "value");
                outerImportTable.processMemberNameTemplate(computeMemberNameTemplate(outerText, null, null));
                ObfuscationContext.getClassNameCollector().processConstantPoolIndex(new ConstantPoolIndex(1, outerImportTable));
                return;
            }
            if ("remove-annotations".equals(text)) {
                if (lengthText.length() < 1 || lengthText.startsWith(".") || lengthText.endsWith(".")) {
                    processString("value");
                }
                ImportTable innerImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                ObfuscationContext.getAnnotationRemovalRuleSet().addAnnotationRemovalRule(new ConstantPoolIndex(555, innerImportTable), lengthText);
                return;
            }
            if ("remove-toString".equals(text)) {
                int backupIndex = 0;
                if ("enable".equals(lengthText)) {
                    backupIndex = 1;
                } else if ("disable".equals(lengthText)) {
                    backupIndex = 0;
                } else {
                    processString("value", "enable", "disable");
                }
                ImportTable parentImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                ObfuscationContext.getClassHierarchyContext().processConstantPoolIndex(new ConstantPoolIndex(backupIndex, parentImportTable));
                return;
            }
            if ("keep-package-names".equals(text)) {
                if ("enable".equals(lengthText)) {
                    ObfuscationContext.getObfuscationConfig().setFlagTable(true);
                    return;
                }
                if ("disable".equals(lengthText)) {
                    ObfuscationContext.getObfuscationConfig().setFlagTable(false);
                    return;
                }
                processString("value", "enable", "disable");
                return;
            }
            if ("compatible-renaming".equals(text)) {
                if ("enable".equals(lengthText)) {
                    ObfuscationContext.getObfuscationConfig().setFlagList(true);
                    return;
                }
                if ("disable".equals(lengthText)) {
                    ObfuscationContext.getObfuscationConfig().setFlagList(false);
                    return;
                }
                processString("value", "enable", "disable");
                return;
            }
            if ("java6".equals(text)) {
                if ("enable".equals(lengthText)) {
                    ObfuscationContext.getStringEncryptionPolicyConfig().setFlagMap(true);
                    return;
                }
                if ("disable".equals(lengthText)) {
                    ObfuscationContext.getStringEncryptionPolicyConfig().setFlagMap(false);
                    return;
                }
                processString("value", "enable", "disable");
                return;
            }
            if ("update-resource-names".equals(text)) {
                if ("enable".equals(lengthText)) {
                    ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().setFlag(true);
                    return;
                }
                if ("disable".equals(lengthText)) {
                    ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().setFlag(false);
                    return;
                }
                processString("value", "enable", "disable");
                return;
            }
            if ("update-resource-contents".equals(text)) {
                String innerText = getAttributeValue(attributes, "apply2file", false, "*", true);
                if ("enable".equals(lengthText)) {
                    ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().addEncodingRule(innerText, true, "UTF-8");
                    return;
                }
                if ("disable".equals(lengthText)) {
                    ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().addEncodingRule(innerText, false, "UTF-8");
                    return;
                }
                if (lengthText.startsWith("enable:")) {
                    String parentText = lengthText.substring("enable:".length());
                    try {
                        Charset.forName(parentText);
                    } catch (Exception pendingUnused) {
                        throw new ConfigParseException(this.errorReporter, "Invalid encoding '" + parentText + "'. " + getString());
                    }
                    ObfuscationContext.getObfuscationConfig().getResourceFilterConfig().addEncodingRule(innerText, true, parentText);
                    return;
                }
                processString("value", "enable", "enable:ENCODING", "disable");
                return;
            }
            if ("com-license4j-support".equals(text)) {
                if (lengthText != null && lengthText.length() > 0) {
                    ObfuscationContext.getLicense4JSupportClassNameHolder().setSupportClassName(lengthText);
                    return;
                }
                processString("value");
                return;
            }
            if ("output-jar-compression-level".equals(text)) {
                try {
                    int spareIndex = Integer.valueOf(lengthText);
                    if (spareIndex < -1 || spareIndex > 9) {
                        processString("value");
                        return;
                    }
                    ObfuscationContext.getOutputLogConfig().setCompressionLevel(spareIndex);
                    return;
                } catch (Exception processedUnused) {
                    processString("value");
                    return;
                }
            }
            if ("output-jar-duplicate-name-entries".equals(text)) {
                if ("keep".equals(lengthText)) {
                    ObfuscationContext.getOutputLogConfig().setKeepDuplicateEntries(true);
                    return;
                }
                if ("remove".equals(lengthText)) {
                    ObfuscationContext.getOutputLogConfig().setKeepDuplicateEntries(false);
                    return;
                }
                processString("value", "remove", "keep");
                return;
            }
            if ("test".equals(text)) {
                int finalIndex = 0;
                if ("enable".equals(lengthText)) {
                    finalIndex = 1;
                } else if ("disable".equals(lengthText)) {
                    finalIndex = 0;
                } else {
                    processString("value", "enable", "disable");
                }
                ImportTable childImportTable = parseClassScopeFilter(secondaryText, null, null, null, "apply2class");
                childImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(alternateText, null, "apply2method", null));
                ObfuscationContext.getReorderContext().processConstantPoolIndex(new ConstantPoolIndex(finalIndex, childImportTable));
                return;
            }
            if ("test-string".equals(text)) {
                if (lengthText != null && lengthText.length() > 0) {
                    ObfuscationContext.getReorderContext().setString(lengthText);
                    return;
                }
                processString("value");
                return;
            }
            throw new ConfigParseException(this.errorReporter, "Unknown property '" + text + "'. " + getString());
        } else if ("disable".equals(lengthText) || "false".equals(lengthText)) {
            ObfuscationContext.getStringEncryptionPolicyConfig().setFlagNode(false);
            return;
        }
    }

    public void processString(String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText, String workingText, String temporaryText, String candidateText, String sourceText, String targetText, String resultText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' should have one of the following values: '" + secondaryText + "', '" + alternateText + "', '" + auxiliaryText + "', '" + additionalText + "', '" + workingText + "', '" + temporaryText + "', '" + candidateText + "', '" + sourceText + "', '" + targetText + "' or '" + resultText + "'. " + getString());
    }

    public void processStringValue(String text) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' cannot have zero length. " + getString());
    }

    public void processString(String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText, String workingText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' should have one of the following values: '" + secondaryText + "', '" + alternateText + "', '" + auxiliaryText + "', '" + additionalText + "' or '" + workingText + "'. " + getString());
    }

    public String getString() {
        return "[Line: " + this.locator.getLineNumber() + "]";
    }

    public void processString(String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText, String workingText, String temporaryText, String candidateText) throws ConfigParseException {
        throw new ConfigParseException(this.errorReporter, "Attribute '" + text + "' should have one of the following values: '" + secondaryText + "', '" + alternateText + "', '" + auxiliaryText + "', '" + additionalText + "', '" + workingText + "', '" + temporaryText + "' or '" + candidateText + "'. " + getString());
    }

    public ObfuscationConfigXmlParser(ConfigXmlFileLoader secondaryErrorReporter) {
        this.errorReporter = secondaryErrorReporter;
        this.value = -1;
        this.enabledValue = false;
        this.string = "";
        this.stringValue = "";
        this.locator = new XmlLocatorBridge(this);
        this.enabled = true;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        if (locator != null) {
            this.locator = locator;
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String text, String secondaryText, String alternateText) {
        if ("jars".equals(alternateText) || "input".equals(alternateText) || "classpath".equals(alternateText) || "class".equals(alternateText)) {
            this.value = -1;
        } else if ("ignore-classes".equals(alternateText)) {
            this.enabledValue = false;
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String text, String secondaryText, String alternateText, Attributes attributes) throws ConfigParseException {
        if ("config".equals(alternateText) || "keep-names".equals(alternateText)) {
            return;
        }
        if ("ignore-classes".equals(alternateText)) {
            this.enabledValue = true;
            return;
        }
        if ("jars".equals(alternateText) || "input".equals(alternateText)) {
            this.value = 1;
            this.string = getAttributeValue(attributes, "basedir", false, "", true);
            this.string = convertStringToString(this.string);
            if (!"".equals(this.string) && !checkString(this.string)) {
                throw new ConfigParseException(this.errorReporter, "Invalid base directory '" + this.string + "'. " + getString());
            }
            String auxiliaryText = getAttributeValue(attributes, "single-jar", false, null, true);
            String absolutePath = auxiliaryText;
            if (auxiliaryText != null && !new File(absolutePath).isAbsolute()) {
                try {
                    absolutePath = new File("" + this.string + File.separator + absolutePath).getCanonicalPath();
                } catch (Exception exception) {
                    absolutePath = new File("" + this.string + File.separator + absolutePath).getAbsolutePath();
                }
            }
            ObfuscationContext.getConfigStringEntryTable().setString(absolutePath);
            return;
        }
        if ("jar".equals(alternateText) && this.value == 1) {
            processStringItem(getAttributeValue(attributes, "in", true, "", true), getAttributeValue(attributes, "out", !ObfuscationContext.getMemberReorderContext().isFlag(), "", true));
            return;
        }
        if ("nested".equals(alternateText) && this.value == 1) {
            processStringResult(getAttributeValue(attributes, "in", true, "", true));
            return;
        }
        if ("dir".equals(alternateText) && this.value == 1) {
            processStringSource(getAttributeValue(attributes, "in", true, "", true), getAttributeValue(attributes, "out", !ObfuscationContext.getMemberReorderContext().isFlag(), "", true));
            return;
        }
        if ("jar".equals(alternateText) && this.value == 2) {
            String[] arrSplit = getAttributeValue(attributes, "name", true, "", true).split(File.pathSeparator);
            int index = 0;
            int secondaryIndex = 0;
            while (index < arrSplit.length) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                processStringEntry(arrSplit[alternateIndex]);
                index = secondaryIndex;
            }
            return;
        }
        if ("classpath".equals(alternateText)) {
            this.value = 2;
            this.stringValue = getAttributeValue(attributes, "basedir", false, "", true);
            this.stringValue = convertStringToString(this.stringValue);
            if (!"".equals(this.stringValue) && !checkString(this.stringValue)) {
                throw new ConfigParseException(this.errorReporter, "Invalid base directory '" + this.stringValue + "'. " + getString());
            }
            return;
        }
        if ("class".equals(alternateText)) {
            this.value = 3;
            this.importTable = parseClassScopeFilter(getAttributeValue(attributes, "template", false, null, true), getAttributeValue(attributes, "access", false, null, true), getAttributeValue(attributes, "ignore", false, null, true), getAttributeValue(attributes, "stop", false, null, true), "template");
            if (this.enabledValue) {
                ObfuscationContext.getImportCollector().setDirty(this.importTable);
                return;
            } else {
                ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().processImportTable(this.importTable);
                return;
            }
        }
        if ("field".equals(alternateText)) {
            MemberNameTemplate memberNameTemplate = computeMemberNameTemplate(getAttributeValue(attributes, "template", false, null, true), getAttributeValue(attributes, "access", false, null, true), getAttributeValue(attributes, "stop", false, null, true));
            if (this.value != 3) {
                ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().processMemberNameTemplate(memberNameTemplate);
                return;
            } else {
                if (this.importTable == null) {
                    throw new ConfigParseException(this.errorReporter, "Error in configuration. " + getString());
                }
                this.importTable.processMemberNameTemplate(memberNameTemplate);
                return;
            }
        }
        if ("method".equals(alternateText)) {
            String additionalText = getAttributeValue(attributes, "template", false, null, true);
            String workingText = getAttributeValue(attributes, "access", false, null, true);
            String temporaryText = getAttributeValue(attributes, "parameters", false, null, true);
            StringEncryptionPolicy stringEncryptionPolicy = parseMethodScopeFilter(additionalText, workingText, "template", getAttributeValue(attributes, "stop", false, null, true));
            if (this.value != 3) {
                ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().processStringEncryptionPolicy(stringEncryptionPolicy);
                if ("keep".equals(temporaryText)) {
                    try {
                        ImportTable secondaryImportTable = new ImportTable("class *", false, false);
                        secondaryImportTable.processStringEncryptionPolicy(stringEncryptionPolicy);
                        NameGenerationConfig secondaryAccessFlagConstants = ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
                        ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
                        secondaryAccessFlagConstants.processConstantPoolIndex(new ConstantPoolIndex(5, secondaryImportTable));
                        return;
                    } catch (ConfigurationException configurationException) {
                        return;
                    }
                }
                return;
            }
            if (this.importTable == null) {
                throw new ConfigParseException(this.errorReporter, "Error in configuration. " + getString());
            }
            this.importTable.processStringEncryptionPolicy(stringEncryptionPolicy);
            if ("keep".equals(temporaryText)) {
                ImportTable alternateImportTable = this.importTable.setString();
                alternateImportTable.processStringEncryptionPolicy(stringEncryptionPolicy);
                NameGenerationConfig alternateAccessFlagConstants = ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
                ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
                alternateAccessFlagConstants.processConstantPoolIndex(new ConstantPoolIndex(5, alternateImportTable));
                return;
            }
            return;
        }
        if ("watermark".equals(alternateText)) {
            String candidateText = getAttributeValue(attributes, "key", true, null, false);
            if ("".equals(candidateText)) {
                processStringValue("key");
            }
            ObfuscationContext.getMemberReorderContext().setStringValue(candidateText);
            if (!ObfuscationContext.getMemberReorderContext().isFlag()) {
                String sourceText = getAttributeValue(attributes, "value", true, null, false);
                if ("".equals(sourceText)) {
                    processStringValue("value");
                }
                ObfuscationContext.getMemberReorderContext().setString(sourceText);
                return;
            }
            return;
        }
        if ("property".equals(alternateText)) {
            handlePropertyElement(attributes);
            return;
        }
        if ("trial".equals(alternateText)) {
            String targetText = getAttributeValue(attributes, "class", true, null, true);
            String resultText = getAttributeValue(attributes, "method", true, null, true);
            ObfuscationContext.getArchiveWriteContext().setEntryName(targetText);
            ObfuscationContext.getArchiveWriteContext().setName(resultText);
            ImportTable parsedImportTable = parseClassScopeFilter(getAttributeValue(attributes, "add2class", false, "private+ class *", true), null, null, null, "add2class");
            ObfuscationContext.getArchiveWriteContext().processConstantPoolIndex(new ConstantPoolIndex(1, parsedImportTable));
            parsedImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(getAttributeValue(attributes, "add2method", false, "private+ <init>(**)", true), null, "add2method", null));
            String pendingText = getAttributeValue(attributes, "passthis", false, "no", true);
            if ("yes".equals(pendingText) || "true".equals(pendingText)) {
                ObfuscationContext.getArchiveWriteContext().setIsDirectory(true);
                return;
            } else {
                ObfuscationContext.getArchiveWriteContext().setIsDirectory(false);
                return;
            }
        }
        if (!"expiry".equals(alternateText)) {
            throw new ConfigParseException(this.errorReporter, "Unknown tag '" + alternateText + "'. " + getString());
        }
        Matcher matcher = Pattern.compile("(\\d{4}).(\\d{2}).(\\d{2})").matcher(getAttributeValue(attributes, "date", true, null, true));
        if (!matcher.matches()) {
            throw new ConfigParseException(this.errorReporter, "Date format is yyyy-mm-dd. " + getString());
        }
        try {
            Calendar calendar = Calendar.getInstance();
            int parsedIndex = Integer.parseInt(matcher.group(1));
            int auxiliaryIndex = Integer.parseInt(matcher.group(2));
            int additionalIndex = Integer.parseInt(matcher.group(3));
            if (auxiliaryIndex > 12 || additionalIndex > 31) {
                throw new Exception();
            }
            calendar.set(parsedIndex, auxiliaryIndex - 1, additionalIndex, 0, 0, 0);
            Date time = calendar.getTime();
            ObfuscationContext.getArchiveContext().setTimestamp(time);
            ObfuscationLogger.logMessage("Expiry date set to " + new SimpleDateFormat("MMMMM dd, yyyy").format(time));
        } catch (Exception secondaryException) {
            throw new ConfigParseException(this.errorReporter, "Date format is yyyy-mm-dd. " + getString());
        }
        ObfuscationContext.getArchiveContext().setName(getAttributeValue(attributes, "string", true, null, true));
        ImportTable auxiliaryImportTable = parseClassScopeFilter(getAttributeValue(attributes, "add2class", false, "private+ class *", true), null, null, null, "add2class");
        ObfuscationContext.getArchiveContext().processConstantPoolIndex(new ConstantPoolIndex(1, auxiliaryImportTable));
        String processedText = getAttributeValue(attributes, "add2method", false, "no input value", true);
        if (!"no input value".equals(processedText)) {
            auxiliaryImportTable.processStringEncryptionPolicy(parseMethodScopeFilter(processedText, null, "add2method", null));
        } else {
            auxiliaryImportTable.processStringEncryptionPolicy(parseMethodScopeFilter("private+ <init>(**)", null, "add2method", null));
            auxiliaryImportTable.processStringEncryptionPolicy(parseMethodScopeFilter("public static void main(**)", null, "add2method", null));
        }
    }

    public String getAttributeValue(Attributes attributes, String text, boolean condition, String resultText, boolean secondaryCondition) throws ConfigParseException {
        String value = attributes.getValue(text);
        String string = value;
        if (value == null && condition) {
            throw new ConfigParseException(this.errorReporter, "Missing '" + text + "' attribute. " + getString());
        }
        if (string == null) {
            return resultText;
        }
        while (string.contains("${System.getProperty(")) {
            int indexOf = string.indexOf("${System.getProperty(");
            if (indexOf >= 0) {
                int secondaryIndexOf = string.indexOf(")}", indexOf);
                if (secondaryIndexOf < indexOf) {
                    throw new ConfigParseException(this.errorReporter, "Invalid '" + text + "' attribute. " + getString());
                }
                String substring = string.substring(indexOf + 21, secondaryIndexOf);
                String property = System.getProperty(substring);
                if (property == null) {
                    throw new ConfigParseException(this.errorReporter, "Missing system property '" + substring + "'. " + getString());
                }
                string = "" + string.substring(0, indexOf) + property + string.substring(secondaryIndexOf + 2);
            }
        }
        while (string.contains("${System.getenv(")) {
            int alternateIndexOf = string.indexOf("${System.getenv(");
            if (alternateIndexOf >= 0) {
                int auxiliaryIndexOf = string.indexOf(")}", alternateIndexOf);
                if (auxiliaryIndexOf < alternateIndexOf) {
                    throw new ConfigParseException(this.errorReporter, "Invalid '" + text + "' attribute. " + getString());
                }
                String secondarySubstring = string.substring(alternateIndexOf + 16, auxiliaryIndexOf);
                String secondaryText = System.getenv(secondarySubstring);
                if (secondaryText == null) {
                    throw new ConfigParseException(this.errorReporter, "Missing environment variable '" + secondarySubstring + "'. " + getString());
                }
                string = "" + string.substring(0, alternateIndexOf) + secondaryText + string.substring(auxiliaryIndexOf + 2);
            }
        }
        return secondaryCondition ? string.trim() : string;
    }

    public String[] splitCommaList(String text) throws ConfigParseException {
        String substring = text.substring("custom(".length(), text.length() - 1);
        File file = new File(substring);
        File secondaryFile = file;
        if (!file.isAbsolute()) {
            try {
                String parent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getCanonicalFile().getParent();
                if (parent != null) {
                    substring = new File("" + parent + File.separator + substring).getCanonicalPath();
                }
            } catch (Exception exception) {
                String secondaryParent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getAbsoluteFile().getParent();
                if (secondaryParent != null) {
                    substring = new File("" + secondaryParent + File.separator + substring).getAbsolutePath();
                }
            }
            secondaryFile = new File(substring);
        }
        if (!secondaryFile.exists()) {
            throw new ConfigParseException(this.errorReporter, "Cannot find file '" + substring + "'. " + getString());
        }
        String[] lines;
        try {
            lines = FileIoUtil.computeStrings(secondaryFile, "UTF-8", true);
        } catch (Exception secondaryException) {
            throw new ConfigParseException(this.errorReporter, "" + secondaryException.getMessage() + " " + getString());
        }
        if (lines != null && lines.length != 0) {
            return lines;
        }
        throw new ConfigParseException(this.errorReporter, "File '" + substring + "' is empty. " + getString());
    }

    public void processStringEntry(String text) throws ConfigParseException {
        String substring;
        if (this.stringValue.length() > 0 && !new File(text).isAbsolute()) {
            try {
                text = new File("" + this.stringValue + File.separator + text).getCanonicalPath();
                substring = text;
            } catch (Exception exception) {
                text = new File("" + this.stringValue + File.separator + text).getAbsolutePath();
                substring = text;
            }
        } else {
            substring = text;
        }
        while (substring.endsWith(File.separator)) {
            String lengthText = text;
            substring = lengthText.substring(0, lengthText.length() - File.separator.length());
            text = substring;
        }
        if (text.indexOf(42) == -1) {
            ObfuscationContext.getClasspathEntryList().processString(text);
            return;
        }
        String secondarySubstring = ".";
        String secondaryText = text;
        String alternateSubstring = secondaryText;
        if (secondaryText.indexOf(File.separator) >= 0 || text.indexOf(47) >= 0) {
            String alternateText = text;
            int lastIndexOf = alternateText.lastIndexOf(File.separator);
            if (alternateText.lastIndexOf(47) > lastIndexOf) {
                lastIndexOf = text.lastIndexOf(47);
            }
            String auxiliaryText = text;
            secondarySubstring = auxiliaryText.substring(0, lastIndexOf);
            alternateSubstring = auxiliaryText.substring(lastIndexOf + 1);
        }
        boolean condition = false;
        if (secondarySubstring.endsWith("**")) {
            String additionalText = secondarySubstring;
            secondarySubstring = additionalText.substring(0, additionalText.length() - 2);
            condition = true;
        }
        File file = new File(secondarySubstring);
        if (!file.isDirectory()) {
            throw new ConfigParseException(this.errorReporter, "Cannot find directory '" + secondarySubstring + "'. " + getString());
        }
        processFile(file, alternateSubstring.replaceAll("\\.", "\\\\.").replaceAll("\\*", ".*"), condition);
    }

    public void setEnabled(String text, String secondaryText) throws IOException {
        Pattern patternCompile = Pattern.compile(secondaryText.replaceAll("\\.", "\\\\.").replaceAll("\\*", "(.*)"));
        String string = "" + convertStringToString("allatori-tmp-nested") + File.separator;
        File file = new File(string);
        if (this.enabled) {
            this.enabled = false;
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                int length = fileArrListFiles.length;
                int index = 0;
                int secondaryIndex = 0;
                while (index < length) {
                    File secondaryFile = fileArrListFiles[secondaryIndex];
                    secondaryIndex++;
                    secondaryFile.delete();
                    index = secondaryIndex;
                }
            } else {
                new File(string).mkdirs();
            }
        }
        JarFile jarFile = new JarFile(text);
        Enumeration<JarEntry> enumerationEntries = jarFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            JarEntry jarEntryNextElement = enumerationEntries.nextElement();
            if (!jarEntryNextElement.isDirectory() && patternCompile.matcher(jarEntryNextElement.getName()).matches()) {
                String name = new File(jarEntryNextElement.getName()).getName();
                byte[] secondaryBArr = new byte[262144];
                FileOutputStream fileOutputStream = new FileOutputStream("" + string + name);
                InputStream inputStream = jarFile.getInputStream(jarEntryNextElement);
                while (true) {
                    int readIndex = inputStream.read(secondaryBArr);
                    if (readIndex <= 0) {
                        break;
                    }
                    inputStream = inputStream;
                    fileOutputStream.write(secondaryBArr, 0, readIndex);
                }
                fileOutputStream.close();
                inputStream.close();
                ObfuscationContext.getConfigStringEntryTable().processJarEntryRecord(new JarEntryRecord("" + string + name, "" + string + name + ".obf", text, jarEntryNextElement.getName()));
            }
        }
        jarFile.close();
    }

    public MemberNameTemplate computeMemberNameTemplate(String text, String secondaryText, String alternateText) throws ConfigParseException {
        processStringNode(text, secondaryText);
        boolean condition = false;
        if ("yes".equals(alternateText) || "true".equals(alternateText)) {
            condition = true;
        }
        boolean outputCondition = false;
        if (text != null) {
            if (text.startsWith("!")) {
                outputCondition = true;
                text = text.substring(1).trim();
            } else if (text.startsWith("not")) {
                outputCondition = true;
                text = text.substring(3).trim();
            }
        }
        try {
            return new MemberNameTemplate(computeString(text, secondaryText, " *"), condition, outputCondition);
        } catch (ConfigurationException unused) {
            if (text != null) {
                processString("template");
                return null;
            }
            processString("access");
            return null;
        }
    }

    public void processStringItem(String text, String secondaryText) throws ConfigParseException {
        if (this.string.length() > 0) {
            try {
                if (text != null && !new File(text).isAbsolute()) {
                    text = new File("" + this.string + File.separator + text).getCanonicalPath();
                }
                if (secondaryText != null && !new File(secondaryText).isAbsolute()) {
                    secondaryText = new File("" + this.string + File.separator + secondaryText).getCanonicalPath();
                }
            } catch (Exception exception) {
                if (text != null && !new File(text).isAbsolute()) {
                    text = new File("" + this.string + File.separator + text).getAbsolutePath();
                }
                if (secondaryText != null && !new File(secondaryText).isAbsolute()) {
                    secondaryText = new File("" + this.string + File.separator + secondaryText).getAbsolutePath();
                }
            }
        }
        if (text != null && text.indexOf("*") != -1) {
            String substring = ".";
            String alternateText = text;
            String secondarySubstring = alternateText;
            if (alternateText.indexOf(File.separator) >= 0 || secondarySubstring.indexOf(47) >= 0) {
                int lastIndexOf = secondarySubstring.lastIndexOf(File.separator);
                if (secondarySubstring.lastIndexOf(47) > lastIndexOf) {
                    lastIndexOf = secondarySubstring.lastIndexOf(47);
                }
                substring = secondarySubstring.substring(0, lastIndexOf);
                secondarySubstring = secondarySubstring.substring(lastIndexOf + 1);
            }
            File file = new File(substring);
            if (!file.isDirectory()) {
                throw new ConfigParseException(this.errorReporter, "Cannot find directory '" + substring + "'. " + getString());
            }
            Pattern patternCompile = Pattern.compile(secondarySubstring.replaceAll("\\.", "\\\\.").replaceAll("\\*", "(.*)"));
            File[] fileArrListFiles = file.listFiles();
            int length = fileArrListFiles.length - 1;
            int index = length;
            while (length >= 0) {
                File secondaryFile = fileArrListFiles[index];
                if (!secondaryFile.isDirectory()) {
                    Matcher matcher = patternCompile.matcher(secondaryFile.getName());
                    if (matcher.matches()) {
                        String group = matcher.group(1);
                        String absolutePath = secondaryFile.getAbsolutePath();
                        String replaceFirst = null;
                        if (secondaryText != null) {
                            replaceFirst = secondaryText.replaceFirst("\\*", group);
                        }
                        ObfuscationContext.getConfigStringEntryTable().processLocalVariableEntry(new LocalVariableEntry(absolutePath, replaceFirst));
                    }
                }
                index--;
                length = index;
            }
            return;
        }
        if (!new File(text).exists()) {
            throw new ConfigParseException(this.errorReporter, "Cannot find file '" + text + "'. " + getString());
        }
        ObfuscationContext.getConfigStringEntryTable().processLocalVariableEntry(new LocalVariableEntry(text, secondaryText));
    }

    public void processStringNode(String text, String secondaryText) throws ConfigParseException {
        if (text != null || secondaryText != null) {
            return;
        }
        processString("template", "access");
    }

    public String convertStringToString(String text) {
        if ("".equals(text) || !new File(text).isAbsolute()) {
            try {
                String parent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getCanonicalFile().getParent();
                if (parent != null) {
                    return new File("" + parent + File.separator + text).getCanonicalPath();
                }
            } catch (Exception exception) {
                String secondaryParent = new File(ConfigXmlFileLoader.getString(this.errorReporter)).getAbsoluteFile().getParent();
                if (secondaryParent != null) {
                    return new File("" + secondaryParent + File.separator + text).getAbsolutePath();
                }
            }
        }
        return text;
    }

    public StringEncryptionPolicy parseMethodScopeFilter(String text, String secondaryText, String alternateText, String auxiliaryText) throws ConfigParseException {
        processStringNode(text, secondaryText);
        boolean condition = false;
        if ("yes".equals(auxiliaryText) || "true".equals(auxiliaryText)) {
            condition = true;
        }
        boolean outputCondition = false;
        if (text != null) {
            if (text.startsWith("!")) {
                outputCondition = true;
                text = text.substring(1).trim();
            } else if (text.startsWith("not")) {
                outputCondition = true;
                text = text.substring(3).trim();
            }
        }
        try {
            return new StringEncryptionPolicy(computeString(text, secondaryText, " *(**)"), condition, outputCondition);
        } catch (ConfigurationException unused) {
            if (text == null) {
                processString("access");
                return null;
            }
            processString(alternateText);
            return null;
        }
    }

    public void processStringResult(String text) throws ConfigParseException {
        if (ObfuscationContext.getConfigStringEntryTable().getPairEntries().size() == 0) {
            throw new ConfigParseException(this.errorReporter, "Cannot find parent jar. " + getString());
        }
        LocalVariableEntry localVariableEntry = (LocalVariableEntry) ObfuscationContext.getConfigStringEntryTable().getPairEntries().lastElement();
        if (text.startsWith("/")) {
            text = text.substring(1);
        }
        try {
            setEnabled(localVariableEntry.stringValue, text);
        } catch (Exception exception) {
            throw new ConfigParseException(this.errorReporter, "" + exception.getMessage() + " " + getString());
        }
    }

    public String computeString(String text, String secondaryText, String alternateText) throws ConfigParseException {
        String string = text;
        if (text == null) {
            if (!NameFilterMatcher.isVisibilityModifier(secondaryText)) {
                processString("access");
            }
            string = "" + secondaryText + alternateText;
        }
        return string;
    }

    public boolean checkString(String text) {
        return text.length() > 0 && new File(text).isDirectory();
    }

    public void processFile(File file, String text, boolean condition) {
        File[] fileArrListFiles = file.listFiles();
        int length = fileArrListFiles.length - 1;
        int index = length;
        while (length >= 0) {
            File secondaryFile = fileArrListFiles[index];
            if (!secondaryFile.isDirectory() && secondaryFile.getName().matches(text)) {
                ObfuscationContext.getClasspathEntryList().processString(secondaryFile.getAbsolutePath());
            }
            if (condition && secondaryFile.isDirectory()) {
                processFile(secondaryFile, text, condition);
            }
            index--;
            length = index;
        }
    }

    public ImportTable parseClassScopeFilter(String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText) throws ConfigParseException {
        processStringNode(text, secondaryText);
        boolean condition = false;
        boolean outputCondition = false;
        if (alternateText != null) {
            if ("yes".equals(alternateText) || "true".equals(alternateText)) {
                condition = true;
            } else if ("keep-if-members-match".equals(alternateText)) {
                outputCondition = true;
            } else if (!"no".equals(alternateText) && !"false".equals(alternateText)) {
                processString("ignore", "true", "false", "yes", "no", "keep-if-members-match");
            }
        }
        boolean secondaryCondition = false;
        if ("yes".equals(auxiliaryText) || "true".equals(auxiliaryText)) {
            secondaryCondition = true;
        }
        boolean alternateCondition = false;
        if (text != null) {
            if (text.startsWith("!")) {
                alternateCondition = true;
                text = text.substring(1).trim();
            } else if (text.startsWith("not")) {
                alternateCondition = true;
                text = text.substring(3).trim();
            }
        }
        try {
            return new ImportTable(computeString(text, secondaryText, " class *"), condition, secondaryCondition, outputCondition, alternateCondition);
        } catch (ConfigurationException unused) {
            if (text != null) {
                processString(additionalText);
                return null;
            }
            processString("access");
            return null;
        }
    }

    public void processStringSource(String text, String secondaryText) throws ConfigParseException {
        if (this.string.length() > 0) {
            try {
                if (text != null && !new File(text).isAbsolute()) {
                    text = new File("" + this.string + File.separator + text).getCanonicalPath();
                }
                if (secondaryText != null && !new File(secondaryText).isAbsolute()) {
                    secondaryText = new File("" + this.string + File.separator + secondaryText).getCanonicalPath();
                }
            } catch (Exception unused) {
                if (text != null && !new File(text).isAbsolute()) {
                    text = new File("" + this.string + File.separator + text).getAbsolutePath();
                }
                if (secondaryText != null && !new File(secondaryText).isAbsolute()) {
                    secondaryText = new File("" + this.string + File.separator + secondaryText).getAbsolutePath();
                }
            }
        }
        if (!new File(text).exists()) {
            throw new ConfigParseException(this.errorReporter, "Cannot find directory '" + text + "'. " + getString());
        }
        if (!new File(text).isDirectory()) {
            throw new ConfigParseException(this.errorReporter, "Cannot find directory '" + text + "'. " + getString());
        }
        ObfuscationContext.getConfigStringEntryTable().processDirectoryInOutPair(new DirectoryInOutPair(text, secondaryText));
    }
}
