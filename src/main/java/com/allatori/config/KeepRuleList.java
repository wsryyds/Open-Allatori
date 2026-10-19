package com.allatori.config;
import java.util.ArrayList;
import java.util.List;

public class KeepRuleList {
    public List items = new ArrayList();

    public void processValue(int index) {
        this.items.add(new Integer(index));
    }

    public boolean checkValue(int index) {
        Integer[] numArr = new Integer[this.items.size()];
        this.items.toArray(numArr);
        for (Integer num : numArr) {
            if (index == num.intValue()) {
                return true;
            }
        }
        return false;
    }
}
