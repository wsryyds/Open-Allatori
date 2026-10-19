package com.allatori.classfile.attribute.annotation;
import com.allatori.classfile.attribute.NamedAttributeChain;

public final class TypeReferenceSet {
    public NamedAttributeChain[] elements = new NamedAttributeChain[6];
    public int elementCount;

    public NamedAttributeChain[] toArray() {
        NamedAttributeChain[] c179Arr = new NamedAttributeChain[this.elementCount];
        System.arraycopy(this.elements, 0, c179Arr, 0, this.elementCount);
        return c179Arr;
    }

    public void add(NamedAttributeChain secondaryNamedAttributeChain) {
        if (this.elementCount >= this.elements.length) {
            NamedAttributeChain[] c179Arr = new NamedAttributeChain[this.elements.length + 6];
            System.arraycopy(this.elements, 0, c179Arr, 0, this.elementCount);
            this.elements = c179Arr;
        }
        NamedAttributeChain[] namedAttributeChainArray = this.elements;
        int index = this.elementCount;
        this.elementCount = index + 1;
        namedAttributeChainArray[index] = secondaryNamedAttributeChain;
    }

    public boolean contains(NamedAttributeChain secondaryNamedAttributeChain) {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.elementCount) {
            if (this.elements[secondaryIndex].string.equals(secondaryNamedAttributeChain.string)) {
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return false;
    }

    public void addUniqueFromChain(NamedAttributeChain secondaryNamedAttributeChain) {
        NamedAttributeChain alternateNamedAttributeChain = secondaryNamedAttributeChain;
        NamedAttributeChain auxiliaryNamedAttributeChain = alternateNamedAttributeChain;
        while (alternateNamedAttributeChain != null) {
            if (!contains(auxiliaryNamedAttributeChain)) {
                add(auxiliaryNamedAttributeChain);
            }
            alternateNamedAttributeChain = auxiliaryNamedAttributeChain.namedAttributeChain;
            auxiliaryNamedAttributeChain = alternateNamedAttributeChain;
        }
    }
}
