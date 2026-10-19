package com.allatori.bytecode.support;
public final class BytecodeProcessingException extends RuntimeException {
    public String string;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.string;
    }

    public BytecodeProcessingException() {
    }

    public static void main(String[] args) {
        BytecodeProcessingException bytecodeProcessingException = new BytecodeProcessingException("Oops!");
        bytecodeProcessingException.appendContext("\nFOUND:\n\t", "\nExiting!!\n");
        throw bytecodeProcessingException;
    }

    public BytecodeProcessingException(String text) {
        this(text, "INTERNAL ERROR: " + text);
    }

    private BytecodeProcessingException(String text, String secondaryString) {
        super(secondaryString);
        this.string = secondaryString;
    }

    public void appendContext(String text, String secondaryText) {
        if (text == null) {
            text = "";
        }
        if (this.string == null) {
            this.string = "";
        }
        if (secondaryText == null) {
            secondaryText = "";
        }
        this.string = "" + text + this.string + secondaryText;
    }
}
