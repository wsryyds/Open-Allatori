package com.allatori.classfile.type;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import java.util.Vector;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.ShuffleRandomizer;
import com.allatori.transform.ConfusableNameGenerator;
import com.allatori.transform.StringTableHolder;


public class PrimitiveTypeDescriptor implements TypeComparator {
    public int value;
    public TypeComparator typeComparator;
    public boolean enabled;
    public boolean enabledValue;
    public Vector items = new Vector();
    public int valueValue = 0;
    public Vector itemsValue = new Vector();

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.valueValue = 0;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        if (this.valueValue < this.items.size()) {
            Vector vector = this.items;
            int index = this.valueValue;
            this.valueValue = index + 1;
            return (String) vector.get(index);
        }
        if (!this.enabledValue && this.items.size() == 104) {
            this.value = 299;
        }
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < this.value) {
            Vector secondaryVector = this.itemsValue;
            secondaryIndex++;
            secondaryVector.add(this.typeComparator.nextName());
            outputIndex = secondaryIndex;
        }
        if (ObfuscationContext.getObfuscationConfig().isFlagItem()) {
            ShuffleRandomizer.shuffleList(this.itemsValue);
        }
        this.items.addAll(this.itemsValue);
        this.itemsValue.clear();
        if (this.enabledValue) {
            StringTableHolder.setCurrentName((String) this.items.get(0));
        }
        if (this.enabled) {
            ConfusableNameGenerator.setNamePrefix((String) this.items.get(0));
        }
        Vector alternateVector = this.items;
        int alternateIndex = this.valueValue;
        this.valueValue = alternateIndex + 1;
        return (String) alternateVector.get(alternateIndex);
    }

    public PrimitiveTypeDescriptor(TypeComparator secondaryTypeComparator) {
        this.value = 26;
        this.enabledValue = false;
        this.enabled = false;
        this.typeComparator = secondaryTypeComparator;
        if (secondaryTypeComparator instanceof StringTableHolder) {
            this.enabledValue = true;
            this.value = 1024;
        }
        if (secondaryTypeComparator instanceof ConfusableNameGenerator) {
            this.enabled = true;
            this.value = 1024;
        }
    }
}
