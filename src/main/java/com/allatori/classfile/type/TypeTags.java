package com.allatori.classfile.type;

/**
 * Type tags shared by {@link Type} and the bytecode verifier.
 *
 * <p>The numeric values line up with the {@code BytecodeConstants.stringsNode} table
 * ({@code "<illegal type>", ..., "boolean", "char", "float", "double", "byte", "short",
 * "int", "long", "void", "array", "object", "unknown", "address"}), so a tag can be
 * turned into a printable name by indexing that table.</p>
 */
public final class TypeTags {
    public static final byte BOOLEAN = 4;
    public static final byte CHAR = 5;
    public static final byte FLOAT = 6;
    public static final byte DOUBLE = 7;
    public static final byte BYTE = 8;
    public static final byte SHORT = 9;
    public static final byte INT = 10;
    public static final byte LONG = 11;
    public static final byte VOID = 12;
    public static final byte ARRAY = 13;
    public static final byte OBJECT = 14;
    public static final byte UNKNOWN = 15;
    public static final byte ADDRESS = 16;

    private TypeTags() {
    }
}
