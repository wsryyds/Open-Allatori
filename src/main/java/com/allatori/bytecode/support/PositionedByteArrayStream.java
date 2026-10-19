package com.allatori.bytecode.support;
import java.io.ByteArrayInputStream;

public final class PositionedByteArrayStream extends ByteArrayInputStream {
    public final int getValue() {
        return this.pos;
    }

    public PositionedByteArrayStream(byte[] secondaryBArr) {
        super(secondaryBArr);
    }

    public final void execute() {
        if (this.pos > 0) {
            this.pos--;
        }
    }
}
