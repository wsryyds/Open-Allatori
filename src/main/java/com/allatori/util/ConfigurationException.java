package com.allatori.util;
public class ConfigurationException extends Exception {
    public ConfigurationException(String text) {
        super(text);
    }

    public ConfigurationException(Throwable th) {
        super(th);
    }
}
