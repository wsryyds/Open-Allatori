package com.allatori.classfile.attribute;

/**
 * Class file attribute tags, in the same order as {@code BytecodeConstants.stringsMap}.
 *
 * <p>{@link ClassFileAttribute#readAttribute} maps an attribute name to one of these indices and
 * each concrete attribute passes its own tag to the base constructor, so the values double as the
 * dispatch table index. Keep the order in sync with {@code stringsMap}.</p>
 */
public final class AttributeTags {
    public static final byte SOURCE_FILE = 0;
    public static final byte CONSTANT_VALUE = 1;
    public static final byte CODE = 2;
    public static final byte EXCEPTIONS = 3;
    public static final byte LINE_NUMBER_TABLE = 4;
    public static final byte LOCAL_VARIABLE_TABLE = 5;
    public static final byte INNER_CLASSES = 6;
    public static final byte SYNTHETIC = 7;
    public static final byte DEPRECATED = 8;
    public static final byte PMG_CLASS = 9;
    public static final byte SIGNATURE = 10;
    public static final byte STACK_MAP = 11;
    public static final byte RUNTIME_VISIBLE_ANNOTATIONS = 12;
    public static final byte RUNTIME_INVISIBLE_ANNOTATIONS = 13;
    public static final byte RUNTIME_VISIBLE_PARAMETER_ANNOTATIONS = 14;
    public static final byte RUNTIME_INVISIBLE_PARAMETER_ANNOTATIONS = 15;
    public static final byte ANNOTATION_DEFAULT = 16;
    public static final byte LOCAL_VARIABLE_TYPE_TABLE = 17;
    public static final byte ENCLOSING_METHOD = 18;
    public static final byte STACK_MAP_TABLE = 19;
    public static final byte BOOTSTRAP_METHODS = 20;
    public static final byte METHOD_PARAMETERS = 21;
    public static final byte NEST_HOST = 22;
    public static final byte NEST_MEMBERS = 23;

    private AttributeTags() {
    }
}
