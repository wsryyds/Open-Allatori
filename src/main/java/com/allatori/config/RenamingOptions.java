package com.allatori.config;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.util.Locale;
import com.allatori.classfile.constpool.ReferenceTypeEntry;
import com.allatori.classfile.type.BooleanTypeDescriptor;
import com.allatori.classfile.type.DoubleTypeDescriptor;
import com.allatori.classfile.type.LongTypeDescriptor;
import com.allatori.classfile.type.PrimitiveTypeDescriptor;
import com.allatori.classfile.type.TypeComparator;
import com.allatori.classfile.type.TypeDescriptorWrapper;
import com.allatori.naming.AlphabetNameGenerator;
import com.allatori.naming.AlphabeticNameGenerator;
import com.allatori.naming.PreferredNameGenerator;
import com.allatori.naming.PrefixedNameGenerator;
import com.allatori.naming.ReservedWindowsNameFilter;
import com.allatori.naming.SingleClassNameSource;
import com.allatori.transform.ConfusableNameGenerator;
import com.allatori.transform.DecimalNameGenerator;
import com.allatori.transform.StringTableHolder;
import com.allatori.util.UnusedContextToken;


public class RenamingOptions {
    public String string;
    public String stringValue;
    public String[] strings;
    public String stringEntry;
    public boolean flag;
    public String[] stringsValue;
    public final ObfuscationConfig obfuscationConfig;
    public String[] stringsEntry;
    public boolean flagValue;
    public int value;
    public String[] stringsNode;
    public int valueValue;
    public int valueEntry;
    public boolean flagEntry;
    public String stringNode;
    public int valueNode;

    public boolean isFlagEntry() {
        return this.flagEntry;
    }

    public TypeComparator createSourceFileNameGenerator() {
        return new PrimitiveTypeDescriptor(new AlphabetNameGenerator());
    }

    public void setStringsEntry(String[] secondaryStringsEntry) {
        this.stringsEntry = secondaryStringsEntry;
    }

    public void setStringEntry(String text) {
        this.stringEntry = text;
    }

    public void setStringsNode(String[] secondaryStringsNode) {
        this.stringsNode = secondaryStringsNode;
    }

    public void setValue(int index) {
        this.value = index;
    }

    public void setStrings(String[] secondaryStrings) {
        this.strings = secondaryStrings;
    }

    public void setStringNode(String text) {
        this.stringNode = text;
    }

    public void setValueValue(int index) {
        this.valueValue = index;
    }

    public void setFlagEntry(boolean condition) {
        this.flagEntry = condition;
    }

    public void setValueEntry(int index) {
        this.valueEntry = index;
    }

    public boolean isFlag() {
        return this.flag;
    }

    public boolean isFlagValue() {
        return this.flagValue;
    }

    public void setValueNode(int index) {
        this.valueNode = index;
    }

    public void setFlagValue(boolean condition) {
        this.flagValue = condition;
    }

    public RenamingOptions(ObfuscationConfig secondaryObfuscationConfig, UnusedContextToken unusedContextToken) {
        this(secondaryObfuscationConfig);
    }

    public void setStringsValue(String[] secondaryStringsValue) {
        this.stringsValue = secondaryStringsValue;
    }

    public void setFlag(boolean condition) {
        this.flag = condition;
    }

    public void setStringValue(String text) {
        this.stringValue = text;
    }

    public RenamingOptions(ObfuscationConfig secondaryObfuscationConfig) {
        int index = 0;
        this.obfuscationConfig = secondaryObfuscationConfig;
        this.valueNode = 1;
        this.valueValue = 2;
        this.flag = false;
        this.value = 2;
        this.valueEntry = 2;
        this.flagEntry = false;
        this.flagValue = false;
        this.string = null;
        this.stringNode = null;
        this.stringValue = null;
        this.stringEntry = null;
        this.stringsValue = null;
        this.stringsNode = null;
        this.strings = null;
        this.stringsEntry = null;
        int secondaryIndex = 0;
        while (index < 8) {
            this.string = this.string == null ? "" + ((char) (RenamingOptions.class.getName().charAt(secondaryIndex + 4) - ' ')) : "" + this.string + ((char) (RenamingOptions.class.getName().charAt(secondaryIndex + 4) - ' '));
            secondaryIndex++;
            index = secondaryIndex;
        }
        int outputIndex = 2;
        int alternateIndex = 2;
        while (outputIndex < 7) {
            if (alternateIndex == 2) {
                this.string += ((char) ((this.string.charAt(0) + (alternateIndex << 5)) - 9));
            } else if (alternateIndex > 4) {
                this.string += ((char) (this.string.charAt(0) + (alternateIndex << 1) + 2));
            } else {
                this.string += ((char) (this.string.charAt(0) + alternateIndex));
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        this.string = null;
    }

    public String getString() {
        if (this.valueEntry == 5) {
            return StringTableHolder.getCurrentName();
        }
        return this.valueEntry == 9 ? ConfusableNameGenerator.getNamePrefix() : ObfuscationConfig.getAccessFlagConstants2(this.obfuscationConfig).getString();
    }

    public TypeComparator createFieldNameGenerator() {
        TypeComparator outputTypeComparator;
        if (this.value == 1) {
            outputTypeComparator = new AlphabetNameGenerator();
        } else if (this.value == 8) {
            outputTypeComparator = new AlphabeticNameGenerator();
        } else if (this.value == 3) {
            outputTypeComparator = new ReferenceTypeEntry();
        } else if (this.value == 5) {
            outputTypeComparator = new StringTableHolder();
        } else if (this.value == 9) {
            outputTypeComparator = new ConfusableNameGenerator();
        } else if (this.value == 6) {
            outputTypeComparator = new DecimalNameGenerator();
        } else {
            outputTypeComparator = this.value == 7 ? new BooleanTypeDescriptor(this.stringsValue) : new LongTypeDescriptor();
        }
        if (this.flagEntry) {
            outputTypeComparator = new DoubleTypeDescriptor(outputTypeComparator, true, false);
        }
        TypeComparator resultTypeComparator = new PrimitiveTypeDescriptor(outputTypeComparator);
        if (this.string != null) {
            resultTypeComparator = new PreferredNameGenerator(this.string, resultTypeComparator);
        }
        if (this.stringNode != null) {
            resultTypeComparator = new PrefixedNameGenerator(this.stringNode, resultTypeComparator);
        }
        return resultTypeComparator;
    }

    public TypeComparator createClassNameGenerator() {
        TypeComparator outputTypeComparator;
        String lowerCase;
        if (this.valueValue == 1) {
            outputTypeComparator = new AlphabetNameGenerator();
        } else if (this.valueValue == 8) {
            outputTypeComparator = new AlphabeticNameGenerator();
        } else if (this.valueValue == 4) {
            outputTypeComparator = new ReservedWindowsNameFilter();
        } else if (this.valueValue == 5) {
            outputTypeComparator = new StringTableHolder();
        } else if (this.valueValue == 9) {
            outputTypeComparator = new ConfusableNameGenerator();
        } else if (this.valueValue == 6) {
            outputTypeComparator = new DecimalNameGenerator();
        } else {
            outputTypeComparator = this.valueValue == 7 ? new BooleanTypeDescriptor(this.strings) : new LongTypeDescriptor();
        }
        if (this.valueValue != 1 && this.valueValue != 8 && this.valueValue != 6 && this.valueValue != 9 && this.valueValue != 7 && ObfuscationContext.getConfigStringEntryTable().getEncodedStringEntries().size() > 0 && ((lowerCase = System.getProperty("os.name").toLowerCase(Locale.ENGLISH)) == null || lowerCase.indexOf("win") >= 0 || lowerCase.indexOf("mac") >= 0)) {
            outputTypeComparator = new AlphabetNameGenerator();
        }
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry()) {
            outputTypeComparator = new TypeDescriptorWrapper(outputTypeComparator);
        }
        TypeComparator resultTypeComparator = new PrimitiveTypeDescriptor(outputTypeComparator);
        if (this.stringEntry != null) {
            resultTypeComparator = new PrefixedNameGenerator(this.stringEntry, resultTypeComparator);
        }
        return resultTypeComparator;
    }

    public TypeComparator createPackageNameGenerator() {
        TypeComparator outputTypeComparator;
        if (this.valueNode == 6) {
            outputTypeComparator = new DecimalNameGenerator();
        } else if (this.valueNode == 7) {
            outputTypeComparator = new BooleanTypeDescriptor(this.stringsEntry);
        } else {
            outputTypeComparator = this.valueNode == 8 ? new AlphabeticNameGenerator() : new AlphabetNameGenerator();
        }
        return new PrimitiveTypeDescriptor(outputTypeComparator);
    }

    public TypeComparator getTypeComparator() {
        if (ObfuscationConfig.getAccessFlagConstants2(this.obfuscationConfig).getValue() == 2) {
            return new AlphabetNameGenerator();
        }
        return ObfuscationConfig.getAccessFlagConstants2(this.obfuscationConfig).getValue() == 1 ? new SingleClassNameSource(ObfuscationConfig.getAccessFlagConstants2(this.obfuscationConfig).getString()) : new AlphabetNameGenerator();
    }

    public void setString(String text) {
        if (this.string == null) {
            this.string = text;
        } else {
            this.string = "" + this.string + this.string.substring(8, 9) + text;
        }
    }

    public TypeComparator createMethodNameGenerator() {
        TypeComparator outputTypeComparator;
        if (this.valueEntry == 1) {
            outputTypeComparator = new AlphabetNameGenerator();
        } else if (this.valueEntry == 8) {
            outputTypeComparator = new AlphabeticNameGenerator();
        } else if (this.valueEntry == 3) {
            outputTypeComparator = new ReferenceTypeEntry();
        } else if (this.valueEntry == 5) {
            outputTypeComparator = new StringTableHolder();
        } else if (this.valueEntry == 9) {
            outputTypeComparator = new ConfusableNameGenerator();
        } else if (this.valueEntry == 6) {
            outputTypeComparator = new DecimalNameGenerator();
        } else {
            outputTypeComparator = this.valueEntry == 7 ? new BooleanTypeDescriptor(this.stringsNode) : new LongTypeDescriptor();
        }
        if (this.flagValue) {
            outputTypeComparator = new DoubleTypeDescriptor(outputTypeComparator, false, true);
        }
        TypeComparator resultTypeComparator = new PrimitiveTypeDescriptor(outputTypeComparator);
        if (this.string != null) {
            resultTypeComparator = new PreferredNameGenerator(this.string, resultTypeComparator);
        }
        if (this.stringValue != null) {
            resultTypeComparator = new PrefixedNameGenerator(this.stringValue, resultTypeComparator);
        }
        return resultTypeComparator;
    }
}
