package com.allatori.classfile.parser;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import java.io.DataInputStream;
import com.allatori.bytecode.support.PositionedByteArrayStream;


public final class ClassFileDataReader extends DataInputStream {
    public PositionedByteArrayStream positionedByteArrayStream;

    public ClassFileDataReader(byte[] secondaryBArr) {
        super(new PositionedByteArrayStream(secondaryBArr));
        this.positionedByteArrayStream = (PositionedByteArrayStream) this.in;
    }

    public final int getPosition() {
        return this.positionedByteArrayStream.getValue();
    }

    public final void rewindOneByte() {
        this.positionedByteArrayStream.execute();
    }
}
