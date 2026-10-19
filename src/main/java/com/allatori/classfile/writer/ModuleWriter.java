package com.allatori.classfile.writer;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.visitor.ModuleVisitor;

public final class ModuleWriter extends ModuleVisitor {
    public int moduleFlags;
    public int value;
    public final ClassFileByteBuffer classFileByteBuffer;
    public final int valueValue;
    public int valueEntry;
    public final ClassFileByteBuffer classFileByteBufferValue;
    public final ClassFileByteBuffer classFileByteBufferEntry;
    public int valueNode;
    public final int valueItem;
    public final ClassFileConstantPoolBuilder classFileConstantPoolBuilder;
    public int valueTable;
    public int valueList;
    public int valueMap;
    public final ClassFileByteBuffer classFileByteBufferNode;
    public final int valueSource;
    public final ClassFileByteBuffer classFileByteBufferItem;
    public final ClassFileByteBuffer classFileByteBufferTable;

    @Override // com.allatori.classfile.visitor.ModuleVisitor
    public void setValueMap(String text) {
        this.valueMap = this.classFileConstantPoolBuilder.newClassConstant(text).valueNode;
    }

    public ModuleWriter(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, int index, int secondaryValueValue, int secondaryValueItem) {
        super(OpcodeCategoryTable.VALUE_589824);
        this.classFileConstantPoolBuilder = secondaryClassFileConstantPoolBuilder;
        this.valueSource = index;
        this.valueValue = secondaryValueValue;
        this.valueItem = secondaryValueItem;
        this.classFileByteBufferTable = new ClassFileByteBuffer();
        this.classFileByteBufferItem = new ClassFileByteBuffer();
        this.classFileByteBuffer = new ClassFileByteBuffer();
        this.classFileByteBufferValue = new ClassFileByteBuffer();
        this.classFileByteBufferNode = new ClassFileByteBuffer();
        this.classFileByteBufferEntry = new ClassFileByteBuffer();
    }

    public int getValue() {
        return 1 + (this.moduleFlags > 0 ? 1 : 0) + (this.valueMap > 0 ? 1 : 0);
    }

    @Override // com.allatori.classfile.visitor.ModuleVisitor
    public void processStringVoid(String text) {
        this.classFileByteBufferValue.writeU2(this.classFileConstantPoolBuilder.newClassConstant(text).valueNode);
        this.valueList++;
    }

    @Override // com.allatori.classfile.visitor.ModuleVisitor
    public void processString(String text, int index, String secondaryText) {
        this.classFileByteBufferTable.writeU2(this.classFileConstantPoolBuilder.convertStringToMappingLogEntryItem(text).valueNode).writeU2(index).writeU2(secondaryText == null ? 0 : this.classFileConstantPoolBuilder.newUtf8Constant(secondaryText));
        this.valueNode++;
    }

    @Override // com.allatori.classfile.visitor.ModuleVisitor
    public void execute() {
    }

    @Override // com.allatori.classfile.visitor.ModuleVisitor
    public void processString(String text) {
        this.classFileByteBufferEntry.writeU2(this.classFileConstantPoolBuilder.convertStringToMappingLogEntryValue(text).valueNode);
        this.moduleFlags++;
    }

    @Override // com.allatori.classfile.visitor.ModuleVisitor
    public void processString(String alternateText, int secondaryIndex, String... values) {
        ModuleWriter outputModuleWriter;
        this.classFileByteBufferItem.writeU2(this.classFileConstantPoolBuilder.convertStringToMappingLogEntryValue(alternateText).valueNode).writeU2(secondaryIndex);
        if (values == null) {
            outputModuleWriter = this;
            outputModuleWriter.classFileByteBufferItem.writeU2(0);
        } else {
            this.classFileByteBufferItem.writeU2(values.length);
            int length = values.length;
            int outputIndex = 0;
            int alternateIndex = 0;
            while (outputIndex < length) {
                String auxiliaryText = values[alternateIndex];
                alternateIndex++;
                this.classFileByteBufferItem.writeU2(this.classFileConstantPoolBuilder.convertStringToMappingLogEntryItem(auxiliaryText).valueNode);
                outputIndex = alternateIndex;
            }
            outputModuleWriter = this;
        }
        outputModuleWriter.valueTable++;
    }

    @Override // com.allatori.classfile.visitor.ModuleVisitor
    public void processString(String text, String... values) {
        this.classFileByteBufferNode.writeU2(this.classFileConstantPoolBuilder.newClassConstant(text).valueNode);
        this.classFileByteBufferNode.writeU2(values.length);
        int length = values.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            String secondaryText = values[secondaryIndex];
            secondaryIndex++;
            this.classFileByteBufferNode.writeU2(this.classFileConstantPoolBuilder.newClassConstant(secondaryText).valueNode);
            index = secondaryIndex;
        }
        this.valueEntry++;
    }

    @Override // com.allatori.classfile.visitor.ModuleVisitor
    public void processStringValue(String text, int index, String... values) {
        ModuleWriter outputModuleWriter;
        this.classFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.convertStringToMappingLogEntryValue(text).valueNode).writeU2(index);
        if (values == null) {
            outputModuleWriter = this;
            outputModuleWriter.classFileByteBuffer.writeU2(0);
        } else {
            this.classFileByteBuffer.writeU2(values.length);
            int length = values.length;
            int outputIndex = 0;
            int secondaryIndex = 0;
            while (outputIndex < length) {
                String secondaryText = values[secondaryIndex];
                secondaryIndex++;
                this.classFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.convertStringToMappingLogEntryItem(secondaryText).valueNode);
                outputIndex = secondaryIndex;
            }
            outputModuleWriter = this;
        }
        outputModuleWriter.value++;
    }

    public void processClassFileByteBuffer(ClassFileByteBuffer secondaryClassFileByteBuffer) {
        secondaryClassFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.newUtf8Constant("Module")).writeU4(16 + this.classFileByteBufferTable.length + this.classFileByteBufferItem.length + this.classFileByteBuffer.length + this.classFileByteBufferValue.length + this.classFileByteBufferNode.length).writeU2(this.valueSource).writeU2(this.valueValue).writeU2(this.valueItem).writeU2(this.valueNode).writeRawBytes(this.classFileByteBufferTable.buffer, 0, this.classFileByteBufferTable.length).writeU2(this.valueTable).writeRawBytes(this.classFileByteBufferItem.buffer, 0, this.classFileByteBufferItem.length).writeU2(this.value).writeRawBytes(this.classFileByteBuffer.buffer, 0, this.classFileByteBuffer.length).writeU2(this.valueList).writeRawBytes(this.classFileByteBufferValue.buffer, 0, this.classFileByteBufferValue.length).writeU2(this.valueEntry).writeRawBytes(this.classFileByteBufferNode.buffer, 0, this.classFileByteBufferNode.length);
        if (this.moduleFlags > 0) {
            secondaryClassFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.newUtf8Constant("ModulePackages")).writeU4(2 + this.classFileByteBufferEntry.length).writeU2(this.moduleFlags).writeRawBytes(this.classFileByteBufferEntry.buffer, 0, this.classFileByteBufferEntry.length);
        }
        if (this.valueMap > 0) {
            secondaryClassFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.newUtf8Constant("ModuleMainClass")).writeU4(2).writeU2(this.valueMap);
        }
    }

    public int getValueValue() {
        this.classFileConstantPoolBuilder.newUtf8Constant("Module");
        int index = 22 + this.classFileByteBufferTable.length + this.classFileByteBufferItem.length + this.classFileByteBuffer.length + this.classFileByteBufferValue.length + this.classFileByteBufferNode.length;
        if (this.moduleFlags > 0) {
            this.classFileConstantPoolBuilder.newUtf8Constant("ModulePackages");
            index += 8 + this.classFileByteBufferEntry.length;
        }
        if (this.valueMap > 0) {
            ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder = this.classFileConstantPoolBuilder;
            index += 8;
            secondaryClassFileConstantPoolBuilder.newUtf8Constant("ModuleMainClass");
        }
        return index;
    }
}
