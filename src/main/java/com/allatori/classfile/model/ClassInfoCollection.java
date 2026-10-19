package com.allatori.classfile.model;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import java.util.Vector;
import com.allatori.bytecode.model.LabelNode;


public class ClassInfoCollection {
    public Vector items;
    public LabelNode labelNode;
    public LabelNode labelNodeValue;
    public Vector itemsValue;
    public LabelNode labelNodeEntry;
    public LabelNode labelNodeNode;
    public LabelNode labelNodeItem;

    public ClassInfoCollection(LabelNode secondaryLabelNode, LabelNode secondaryLabelNodeItem, LabelNode secondaryLabelNodeValue, Vector vector, Vector secondaryItems, LabelNode secondaryLabelNodeEntry, LabelNode secondaryLabelNodeNode) {
        this.labelNode = secondaryLabelNode;
        this.labelNodeItem = secondaryLabelNodeItem;
        this.labelNodeValue = secondaryLabelNodeValue;
        this.itemsValue = vector;
        this.items = secondaryItems;
        this.labelNodeEntry = secondaryLabelNodeEntry;
        this.labelNodeNode = secondaryLabelNodeNode;
    }
}
