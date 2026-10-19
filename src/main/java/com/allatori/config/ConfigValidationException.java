package com.allatori.config;

import com.allatori.util.*;
import com.allatori.util.ObfuscationException;

public class ConfigValidationException extends ObfuscationException {
    public ConfigValidationException(String text) {
        super(text);
    }
}
