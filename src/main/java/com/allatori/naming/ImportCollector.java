package com.allatori.naming;


import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.config.ObfuscationContext;


public class ImportCollector {
    public Vector<ImportTable> imports = new Vector<ImportTable>();
    public boolean dirty = false;
    public final ObfuscationContext programContext;

    public void setDirty(ImportTable secondaryImportTable) {
        this.imports.add(secondaryImportTable);
        this.dirty = true;
    }

    public ImportCollector(ObfuscationContext secondaryProgramContext) {
        this.programContext = secondaryProgramContext;
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        if (!this.dirty) {
            return false;
        }
        for (ImportTable loopImportTable : this.imports) {
            if (loopImportTable.isEnabledValue(secondaryRenamedClassRegistry, secondaryClassFileContext)) {
                return !loopImportTable.isEnabledNode();
            }
        }
        return false;
    }
}
