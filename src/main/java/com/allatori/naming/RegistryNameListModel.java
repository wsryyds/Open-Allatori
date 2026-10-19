package com.allatori.naming;


import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.util.*;
import java.util.ArrayList;
import java.util.TreeSet;
import javax.swing.ListModel;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;
import com.allatori.analysis.verifier.VerificationContext;
import com.allatori.util.EmptyClass;


public class RegistryNameListModel implements EmptyClass, ListModel {
    public ArrayList listeners = new ArrayList();
    public TreeSet sortedNames = new TreeSet();

    public RegistryNameListModel() {
        NameRegistry.addListener(this);
        processString(null);
    }

    public synchronized void removeListDataListener(ListDataListener listDataListener) {
        this.listeners.remove(listDataListener);
    }

    public synchronized void addListDataListener(ListDataListener listDataListener) {
        this.listeners.add(listDataListener);
    }

    public synchronized int getSize() {
        return this.sortedNames.size();
    }

    public synchronized Object getElementAt(int index) {
        return this.sortedNames.toArray()[index];
    }

    @Override // com.allatori.util.EmptyClass
    public synchronized void processString(String text) {
        int size = this.listeners.size();
        VerificationContext[] contexts = NameRegistry.getEntries();
        int length = contexts.length;
        int index = 0;
        this.sortedNames.clear();
        int secondaryIndex = 0;
        while (index < length) {
            TreeSet treeSet = this.sortedNames;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            treeSet.add(contexts[alternateIndex].getString());
            index = secondaryIndex;
        }
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < size) {
            ListDataEvent listDataEvent = new ListDataEvent(this, 0, 0, length - 1);
            ListDataListener listDataListener = (ListDataListener) this.listeners.get(auxiliaryIndex);
            auxiliaryIndex++;
            listDataListener.contentsChanged(listDataEvent);
            outputIndex = auxiliaryIndex;
        }
    }
}
