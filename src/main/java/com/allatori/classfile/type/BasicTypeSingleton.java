package com.allatori.classfile.type;
public final class BasicTypeSingleton extends Type {
    public static BasicTypeSingleton basicTypeSingleton = new BasicTypeSingleton();

    public BasicTypeSingleton() {
        super(TypeTags.UNKNOWN, "Long_Upper");
    }

    public static BasicTypeSingleton getBasicTypeSingleton() {
        return basicTypeSingleton;
    }
}
