package com.allatori.util;


import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.classfile.model.FieldGen;

public interface EmptyMarker {
    public void processFieldGen(FieldGen fieldGen);
}
