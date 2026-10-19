package com.allatori.config;



import com.allatori.bytecode.model.*;
import com.allatori.classfile.model.*;
import com.allatori.analysis.hierarchy.*;
import com.allatori.analysis.reorder.*;
import com.allatori.analysis.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import com.allatori.analysis.hierarchy.ClassHierarchyContext;
import com.allatori.analysis.reorder.MemberReorderContext;
import com.allatori.analysis.reorder.ReorderContext;
import com.allatori.app.ArchiveContext;
import com.allatori.app.ArchiveWriteContext;
import com.allatori.bytecode.model.LabelRef;
import com.allatori.classfile.model.MemberSignatureRegistry;
import com.allatori.naming.AnnotationRemovalRuleSet;
import com.allatori.naming.ClassNameCollector;
import com.allatori.naming.ClassNameRegistry;
import com.allatori.naming.ImportCollector;
import com.allatori.naming.NameRegistryContext;
import com.allatori.naming.ShuffleRandomizer;
import com.allatori.naming.SynthesizeMemberPolicy;
import com.allatori.util.ConfigurationException;

public class ObfuscationContext {
    public static ObfuscationContext currentSession = null;
    public OutputLogConfig outputLogConfig = new OutputLogConfig(this);
    public ConfigStringEntryTable configStringEntryTable = new ConfigStringEntryTable(this);
    public ClasspathEntryList classpathEntryList = new ClasspathEntryList(this);
    public ObfuscationConfig obfuscationConfig = new ObfuscationConfig(this);
    public MemberReorderContext memberReorderContext = new MemberReorderContext(this);
    public StringEncryptionPolicyConfig stringEncryptionPolicyConfig = new StringEncryptionPolicyConfig(this);
    public ArchiveWriteContext archiveWriteContext = new ArchiveWriteContext(this);
    public ArchiveContext archiveContext = new ArchiveContext(this);
    public NameRegistryContext nameRegistryContext = new NameRegistryContext(this);
    public SynthesizeMemberPolicy synthetizeMemberPolicy = new SynthesizeMemberPolicy(this);
    public ClassNameRegistry classNameRegistry = new ClassNameRegistry(this);
    public MemberSignatureRegistry memberSignatureRegistry = new MemberSignatureRegistry(this);
    public ClassHierarchyContext classHierarchyContext = new ClassHierarchyContext(this);
    public ClassNameCollector classNameCollector = new ClassNameCollector(this);
    public AnnotationRemovalRuleSet annotationRemovalRuleSet = new AnnotationRemovalRuleSet(this);
    public ImportCollector importCollector = new ImportCollector(this);
    public License4JSupportClassNameHolder license4JSupportClassNameHolder = new License4JSupportClassNameHolder(this);
    public ReorderContext reorderContext = new ReorderContext(this);
    public LabelRef labelRef = new LabelRef(this);

    public static ClassNameCollector getClassNameCollector() {
        return currentSession.classNameCollector;
    }

    public static OutputLogConfig getOutputLogConfig() {
        return currentSession.outputLogConfig;
    }

    public static MemberSignatureRegistry getMemberSignatureRegistry() {
        return currentSession.memberSignatureRegistry;
    }

    public static MemberReorderContext getMemberReorderContext() {
        return currentSession.memberReorderContext;
    }

    public static SynthesizeMemberPolicy getSynthetizeMemberPolicy() {
        return currentSession.synthetizeMemberPolicy;
    }

    public static StringEncryptionPolicyConfig getStringEncryptionPolicyConfig() {
        return currentSession.stringEncryptionPolicyConfig;
    }

    public static ReorderContext getReorderContext() {
        return currentSession.reorderContext;
    }

    public static ClassHierarchyContext getClassHierarchyContext() {
        return currentSession.classHierarchyContext;
    }

    public static License4JSupportClassNameHolder getLicense4JSupportClassNameHolder() {
        return currentSession.license4JSupportClassNameHolder;
    }

    public static LabelRef getLabelRef() {
        return currentSession.labelRef;
    }

    public static AnnotationRemovalRuleSet getAnnotationRemovalRuleSet() {
        return currentSession.annotationRemovalRuleSet;
    }

    public static ObfuscationConfig getObfuscationConfig() {
        return currentSession.obfuscationConfig;
    }

    public static ClasspathEntryList getClasspathEntryList() {
        return currentSession.classpathEntryList;
    }

    public static ArchiveWriteContext getArchiveWriteContext() {
        return currentSession.archiveWriteContext;
    }

    public static ConfigStringEntryTable getConfigStringEntryTable() {
        return currentSession.configStringEntryTable;
    }

    public static void processString(String text) throws ConfigurationException {
        initializeFromXmlConfig(text, false);
    }

    public static ArchiveContext getArchiveContext() {
        return currentSession.archiveContext;
    }

    public static ImportCollector getImportCollector() {
        return currentSession.importCollector;
    }

    public static ClassNameRegistry getClassNameRegistry() {
        return currentSession.classNameRegistry;
    }

    public static void resetSession() {
        currentSession = null;
    }

    public static NameRegistryContext getNameRegistryContext() {
        return currentSession.nameRegistryContext;
    }

    public static void initializeFromXmlConfig(String text, boolean condition) throws ConfigurationException {
        currentSession = new ObfuscationContext();
        currentSession.memberReorderContext.setFlag(condition);
        new ConfigXmlFileLoader(text).execute();
        ShuffleRandomizer.reseedRandomizer();
        if (getStringEncryptionPolicyConfig().getEncryptionSeedChar() == 65535) {
            getStringEncryptionPolicyConfig().setEncryptionSeedChar((char) (ShuffleRandomizer.nextInt(125) + 1));
        }
    }
}
