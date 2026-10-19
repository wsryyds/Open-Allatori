package com.allatori.classfile.constpool;

/**
 * JVM constant pool entry tags, as defined by JVMS 4.4.
 *
 * <p>These values are the {@code tag} byte stored in front of every constant pool entry. They are
 * distinct from the type tags used by {@code BasicType}/{@code ByteType} and from the internal
 * attribute identifiers, so keep the two families separate.</p>
 */
public final class ConstantPoolTags {
    public static final byte UTF8 = 1;
    public static final byte INTEGER = 3;
    public static final byte FLOAT = 4;
    public static final byte LONG = 5;
    public static final byte DOUBLE = 6;
    public static final byte CLASS = 7;
    public static final byte STRING = 8;
    public static final byte FIELD_REF = 9;
    public static final byte METHOD_REF = 10;
    public static final byte INTERFACE_METHOD_REF = 11;
    public static final byte NAME_AND_TYPE = 12;
    public static final byte METHOD_HANDLE = 15;
    public static final byte METHOD_TYPE = 16;
    public static final byte INVOKE_DYNAMIC = 18;

    private ConstantPoolTags() {
    }
}
