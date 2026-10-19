package com.allatori.util;
public class ThreadLocalContext extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public Object initialValue() {
        return new Integer(0);
    }
}
