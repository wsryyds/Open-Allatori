package com.allatori.classfile.model;
import com.allatori.config.*;
import com.allatori.config.ConfigMarker;

public class LocalVariableConsistencyException extends ConfigMarker {
    public LocalVariableConsistencyException(String text) {
        super(text);
    }

    public LocalVariableConsistencyException() {
    }
}
