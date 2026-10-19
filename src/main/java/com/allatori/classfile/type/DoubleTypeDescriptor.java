package com.allatori.classfile.type;
import java.util.Vector;

public class DoubleTypeDescriptor implements TypeComparator {
    public boolean enabled;
    public int value = 0;
    public TypeComparator typeComparator;
    public boolean enabledValue;
    public static Vector items = new Vector();
    public static Vector itemsValue = new Vector();

    public DoubleTypeDescriptor(TypeComparator secondaryTypeComparator, boolean condition, boolean secondaryEnabled) {
        this.typeComparator = secondaryTypeComparator;
        this.enabledValue = condition;
        this.enabled = secondaryEnabled;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.value = 0;
        this.typeComparator.reset();
    }

    public static void setItemsValue() {
        items = new Vector();
        itemsValue = new Vector();
    }

    public static void processString(String text) {
        if (!items.contains(text)) {
            items.add(text);
        }
    }

    public static void processStringValue(String text) {
        if (text.charAt(0) == '<' || "main".equals(text) || itemsValue.contains(text)) {
            return;
        }
        itemsValue.add(text);
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        if (this.enabledValue && this.value < items.size()) {
            Vector vector = items;
            int index = this.value;
            this.value = index + 1;
            return (String) vector.get(index);
        }
        if (!this.enabled || this.value >= itemsValue.size()) {
            return this.typeComparator.nextName();
        }
        Vector secondaryVector = itemsValue;
        int secondaryIndex = this.value;
        this.value = secondaryIndex + 1;
        return (String) secondaryVector.get(secondaryIndex);
    }
}
