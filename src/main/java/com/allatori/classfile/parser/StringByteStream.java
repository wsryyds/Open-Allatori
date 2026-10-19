package com.allatori.classfile.parser;
import java.io.ByteArrayInputStream;

public final class StringByteStream extends ByteArrayInputStream {
    public final String getContent() {
        return new String(this.buf);
    }

    public final int getPosition() {
        return this.pos;
    }

    public final void setPosition(int index) {
        this.pos = index;
    }

    public StringByteStream(String text) {
        super(text.getBytes());
    }

    public final void rewindOneByte() {
        if (this.pos > 0) {
            this.pos--;
        }
    }
}
