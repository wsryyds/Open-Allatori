package com.allatori.analysis.verifier;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class VerificationType {
    public static final int BYTE = 3;
    public final int descriptorStart;
    public static final int DOUBLE = 8;
    public static final int SHORT = 4;
    public static final int LONG = 7;
    public static final int ARRAY = 9;
    public static final int CHAR = 2;
    public final int typeTag;
    public final String descriptorSource;
    public static final int BOOLEAN = 1;
    public static final int OBJECT_NAME = 12;
    public final int descriptorEndExclusive;
    public static final int OBJECT_DESCRIPTOR = 10;
    public static final int FLOAT = 6;
    public static final int METHOD_DESCRIPTOR = 11;
    public static final int VOID = 0;
    public static final int INT = 5;
    public static final String PRIMITIVE_DESCRIPTOR_BY_TAG = "VZCBSIFJD";
    public static final VerificationType VOID_TYPE = new VerificationType(0, "VZCBSIFJD", 0, 1);
    public static final VerificationType BOOLEAN_TYPE = new VerificationType(1, "VZCBSIFJD", 1, 2);
    public static final VerificationType CHAR_TYPE = new VerificationType(2, "VZCBSIFJD", 2, 3);
    public static final VerificationType BYTE_TYPE = new VerificationType(3, "VZCBSIFJD", 3, 4);
    public static final VerificationType SHORT_TYPE = new VerificationType(4, "VZCBSIFJD", 4, 5);
    public static final VerificationType INT_TYPE = new VerificationType(5, "VZCBSIFJD", 5, 6);
    public static final VerificationType FLOAT_TYPE = new VerificationType(6, "VZCBSIFJD", 6, 7);
    public static final VerificationType LONG_TYPE = new VerificationType(7, "VZCBSIFJD", 7, 8);
    public static final VerificationType DOUBLE_TYPE = new VerificationType(8, "VZCBSIFJD", 8, 9);

    public VerificationType(int index, String text, int secondaryValue, int secondaryValueEntry) {
        this.typeTag = index;
        this.descriptorSource = text;
        this.descriptorStart = secondaryValue;
        this.descriptorEndExclusive = secondaryValueEntry;
    }

    public static VerificationType fromMethod(Method method) {
        return parseDescriptor(buildMethodDescriptor(method));
    }

    public int getParameterSlotSummary() {
        return computeParameterSlotSummary(getDescriptor());
    }

    public static VerificationType fromDescriptor(String text) {
        return resolveType(text, findParameterListEnd(text), text.length());
    }

    public VerificationType[] getParameterTypes() {
        return parseParameterTypes(getDescriptor());
    }

    public static VerificationType fromMethodReturnType(Method method) {
        return fromClass(method.getReturnType());
    }

    public static VerificationType fromConstructor(Constructor constructor) {
        return parseDescriptor(buildConstructorDescriptor(constructor));
    }

    public VerificationType getElementType() {
        return resolveType(this.descriptorSource, this.descriptorStart + getArrayDimensions(), this.descriptorEndExclusive);
    }

    public static String descriptorOf(Class cls) {
        StringBuilder sb = new StringBuilder();
        appendClassDescriptor(cls, sb);
        return sb.toString();
    }

    public VerificationType resolveType() {
        return fromDescriptor(getDescriptor());
    }

    public static VerificationType fromParameterTypes(VerificationType secondaryVerifierErrorCodes, VerificationType... c539Arr) {
        return parseDescriptor(buildMethodDescriptor(secondaryVerifierErrorCodes, c539Arr));
    }

    public static String wrapInObjectDescriptor(String text) {
        return "L" + text + ";";
    }

    public int getComparableTypeTag() {
        if (this.typeTag == 12) {
            return 10;
        }
        return this.typeTag;
    }

    public String getDescriptorSlice() {
        return this.descriptorSource.substring(this.descriptorStart, this.descriptorEndExclusive);
    }

    public static VerificationType parseDescriptor(String text) {
        return resolveType(text, 0, text.length());
    }

    public int getParameterCount() {
        return countMethodParameters(getDescriptor());
    }

    public static String getInternalName(Class cls) {
        return cls.getName().replace('.', '/');
    }

    public static VerificationType fromMethodDescriptor(String text) {
        return new VerificationType(11, text, 0, text.length());
    }

    public static VerificationType fromFieldDescriptor(String text) {
        return new VerificationType(text.charAt(0) == '[' ? 9 : 12, text, 0, text.length());
    }

    public static String invalidDescriptorMessage(String text) {
        return "Invalid descriptor: " + text;
    }

    public static int findParameterListEnd(String text) {
        int secondaryIndex = 1;
        while (true) {
            String secondaryText = text;
            while (secondaryText.charAt(secondaryIndex) != ')') {
                while (text.charAt(secondaryIndex) == '[') {
                    secondaryIndex++;
                }
                char charAt = text.charAt(secondaryIndex);
                secondaryIndex++;
                if (charAt == 'L') {
                    secondaryText = text;
                    secondaryIndex = Math.max(secondaryIndex, secondaryText.indexOf(59, secondaryIndex) + 1);
                }
            }
            return secondaryIndex + 1;
        }
    }

    public static String buildConstructorDescriptor(Constructor constructor) {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        int length = parameterTypes.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            appendClassDescriptor(parameterTypes[alternateIndex], sb);
            index = secondaryIndex;
        }
        return sb.append(")V").toString();
    }

    public static VerificationType[] fromMethodParameters(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        VerificationType[] c539Arr = new VerificationType[parameterTypes.length];
        int length = parameterTypes.length - 1;
        int index = length;
        while (length >= 0) {
            int secondaryIndex = index;
            index--;
            c539Arr[secondaryIndex] = fromClass(parameterTypes[secondaryIndex]);
            length = index;
        }
        return c539Arr;
    }

    public static void appendClassDescriptor(Class cls, StringBuilder sb) {
        char character;
        Class secondaryCls = cls;
        Class componentType = secondaryCls;
        while (secondaryCls.isArray()) {
            sb.append('[');
            componentType = componentType.getComponentType();
            secondaryCls = componentType;
        }
        if (!componentType.isPrimitive()) {
            sb.append('L').append(getInternalName(componentType)).append(';');
            return;
        }
        if (componentType == Integer.TYPE) {
            character = 'I';
        } else if (componentType == Void.TYPE) {
            character = 'V';
        } else if (componentType == Boolean.TYPE) {
            character = 'Z';
        } else if (componentType == Byte.TYPE) {
            character = 'B';
        } else if (componentType == Character.TYPE) {
            character = 'C';
        } else if (componentType == Short.TYPE) {
            character = 'S';
        } else if (componentType == Double.TYPE) {
            character = 'D';
        } else if (componentType == Float.TYPE) {
            character = 'F';
        } else {
            if (componentType != Long.TYPE) {
                throw new AssertionError();
            }
            character = 'J';
        }
        sb.append(character);
    }

    public static String buildMethodDescriptor(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        Class<?>[] parameterTypes = method.getParameterTypes();
        int length = parameterTypes.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            appendClassDescriptor(parameterTypes[alternateIndex], sb);
            index = secondaryIndex;
        }
        sb.append(')');
        appendClassDescriptor(method.getReturnType(), sb);
        return sb.toString();
    }

    public void appendDescriptor(StringBuilder sb) {
        if (this.typeTag == 10) {
            sb.append((CharSequence) this.descriptorSource, this.descriptorStart - 1, this.descriptorEndExclusive + 1);
        } else if (this.typeTag == 12) {
            sb.append('L').append((CharSequence) this.descriptorSource, this.descriptorStart, this.descriptorEndExclusive).append(';');
        } else {
            sb.append((CharSequence) this.descriptorSource, this.descriptorStart, this.descriptorEndExclusive);
        }
    }

    public static VerificationType fromClass(Class cls) {
        if (!cls.isPrimitive()) {
            return parseDescriptor(descriptorOf(cls));
        }
        if (cls == Integer.TYPE) {
            return INT_TYPE;
        }
        if (cls == Void.TYPE) {
            return VOID_TYPE;
        }
        if (cls == Boolean.TYPE) {
            return BOOLEAN_TYPE;
        }
        if (cls == Byte.TYPE) {
            return BYTE_TYPE;
        }
        if (cls == Character.TYPE) {
            return CHAR_TYPE;
        }
        if (cls == Short.TYPE) {
            return SHORT_TYPE;
        }
        if (cls == Double.TYPE) {
            return DOUBLE_TYPE;
        }
        if (cls == Float.TYPE) {
            return FLOAT_TYPE;
        }
        if (cls == Long.TYPE) {
            return LONG_TYPE;
        }
        throw new AssertionError();
    }

    public static String buildMethodDescriptor(VerificationType secondaryVerifierErrorCodes, VerificationType... c539Arr) {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        int length = c539Arr.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c539Arr[alternateIndex].appendDescriptor(sb);
            index = secondaryIndex;
        }
        sb.append(')');
        secondaryVerifierErrorCodes.appendDescriptor(sb);
        return sb.toString();
    }

    public static VerificationType[] parseParameterTypes(String text) {
        VerificationType[] c539Arr = new VerificationType[countMethodParameters(text)];
        int secondaryIndex = 1;
        int index = 0;
        while (text.charAt(secondaryIndex) != ')') {
            int alternateIndex = secondaryIndex;
            while (text.charAt(secondaryIndex) == '[') {
                secondaryIndex++;
            }
            char charAt = text.charAt(secondaryIndex);
            secondaryIndex++;
            if (charAt == 'L') {
                secondaryIndex = Math.max(secondaryIndex, text.indexOf(59, secondaryIndex) + 1);
            }
            int auxiliaryIndex = index;
            index++;
            c539Arr[auxiliaryIndex] = resolveType(text, alternateIndex, secondaryIndex);
        }
        return c539Arr;
    }

    public static VerificationType resolveType(String text, int index, int secondaryIndex) {
        switch (text.charAt(index)) {
            case '(':
                return new VerificationType(11, text, index, secondaryIndex);
            case 'B':
                VerificationType resultVerifierErrorCodes = BYTE_TYPE;
                
                return resultVerifierErrorCodes;
            case 'C':
                return CHAR_TYPE;
            case 'D':
                return DOUBLE_TYPE;
            case 'F':
                return FLOAT_TYPE;
            case 'I':
                return INT_TYPE;
            case 'J':
                return LONG_TYPE;
            case 'L':
                return new VerificationType(10, text, index + 1, secondaryIndex - 1);
            case 'S':
                return SHORT_TYPE;
            case 'V':
                return VOID_TYPE;
            case 'Z':
                return BOOLEAN_TYPE;
            case '[':
                return new VerificationType(9, text, index, secondaryIndex);
            default:
                throw new IllegalArgumentException(invalidDescriptorMessage(text));
        }
    }

    public String getJavaTypeName() {
        switch (this.typeTag) {
            case 0:
                
                return "void";
            case 1:
                return "boolean";
            case 2:
                return "char";
            case 3:
                return "byte";
            case 4:
                return "short";
            case 5:
                return "int";
            case 6:
                return "float";
            case 7:
                return "long";
            case 8:
                return "double";
            case 9:
                StringBuilder sb = new StringBuilder(getElementType().getJavaTypeName());
                int outputIndex = getArrayDimensions();
                int index = outputIndex;
                while (outputIndex > 0) {
                    index--;
                    sb.append("[]");
                    outputIndex = index;
                }
                return sb.toString();
            case 10:
            case 12:
                return this.descriptorSource.substring(this.descriptorStart, this.descriptorEndExclusive).replace('/', '.');
            case 11:
            default:
                throw new AssertionError();
        }
    }

    public String getDescriptor() {
        if (this.typeTag == 10) {
            return this.descriptorSource.substring(this.descriptorStart - 1, this.descriptorEndExclusive + 1);
        }
        return this.typeTag == 12 ? wrapInObjectDescriptor(this.descriptorSource.substring(this.descriptorStart, this.descriptorEndExclusive)) : this.descriptorSource.substring(this.descriptorStart, this.descriptorEndExclusive);
    }

    public int hashCode() {
        int index = 13 * (this.typeTag == (12) ? 10 : this.typeTag);
        if (this.typeTag >= 9) {
            int secondaryIndex = this.descriptorStart;
            int alternateIndex = this.descriptorEndExclusive;
            while (secondaryIndex < alternateIndex) {
                char charAt = this.descriptorSource.charAt(secondaryIndex);
                secondaryIndex++;
                index = 17 * (index + charAt);
            }
        }
        return index;
    }

    public static int computeParameterSlotSummary(String text) {
        int index = 1;
        int secondaryIndex = 1;
        char charAt = text.charAt(1);
        while (true) {
            char character = charAt;
            if (charAt == ')') {
                break;
            }
            if (character == 'J' || character == 'D') {
                secondaryIndex++;
                index += 2;
            } else {
                while (text.charAt(secondaryIndex) == '[') {
                    secondaryIndex++;
                }
                char secondaryCharAt = text.charAt(secondaryIndex);
                secondaryIndex++;
                if (secondaryCharAt == 'L') {
                    secondaryIndex = Math.max(secondaryIndex, text.indexOf(59, secondaryIndex) + 1);
                }
                index++;
            }
            charAt = text.charAt(secondaryIndex);
        }
        char alternateCharAt = text.charAt(secondaryIndex + 1);
        if (alternateCharAt == 'V') {
            return index << 2;
        }
        return (index << 2) | ((alternateCharAt == 'J' || alternateCharAt == 'D') ? 2 : 1);
    }

    public int adjustOpcodeForType(int index) {
        if (index == 46 || index == 79) {
            switch (this.typeTag) {
                case 0:
                case 11:
                    throw new UnsupportedOperationException();
                case 1:
                case 3:
                    
                    return index + 5;
                case 2:
                    return index + 6;
                case 4:
                    return index + 7;
                case 5:
                    return index;
                case 6:
                    return index + 2;
                case 7:
                    return index + 1;
                case 8:
                    return index + 3;
                case 9:
                case 10:
                case 12:
                    return index + 4;
                default:
                    throw new AssertionError();
            }
        }
        switch (this.typeTag) {
            case 0:
                
                if (index != 172) {
                    throw new UnsupportedOperationException();
                }
                return 177;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return index;
            case 6:
                return index + 2;
            case 7:
                return index + 1;
            case 8:
                return index + 3;
            case 9:
            case 10:
            case 12:
                if (index == 21 || index == 54 || index == 172) {
                    return index + 4;
                }
                throw new UnsupportedOperationException();
            case 11:
                throw new UnsupportedOperationException();
            default:
                throw new AssertionError();
        }
    }

    public int getStackSize() {
        switch (this.typeTag) {
            case 0:
                
                return 0;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            case 12:
                return 1;
            case 7:
            case 8:
                return 2;
            case 11:
            default:
                throw new AssertionError();
        }
    }

    public static int countMethodParameters(String text) {
        int index = 0;
        int secondaryIndex = 1;
        while (text.charAt(secondaryIndex) != ')') {
            while (text.charAt(secondaryIndex) == '[') {
                secondaryIndex++;
            }
            char charAt = text.charAt(secondaryIndex);
            secondaryIndex++;
            if (charAt == 'L') {
                secondaryIndex = Math.max(secondaryIndex, text.indexOf(59, secondaryIndex) + 1);
            }
            index++;
        }
        return index;
    }

    public boolean equals(Object objectValue) {
        if (this == objectValue) {
            return true;
        }
        if (!(objectValue instanceof VerificationType)) {
            return false;
        }
        VerificationType secondaryVerifierErrorCodes = (VerificationType) objectValue;
        if ((this.typeTag == 12 ? 10 : this.typeTag) != (secondaryVerifierErrorCodes.typeTag == 12 ? 10 : secondaryVerifierErrorCodes.typeTag)) {
            return false;
        }
        int index = this.descriptorStart;
        int secondaryIndex = this.descriptorEndExclusive;
        int alternateIndex = secondaryVerifierErrorCodes.descriptorStart;
        if (secondaryIndex - index != secondaryVerifierErrorCodes.descriptorEndExclusive - alternateIndex) {
            return false;
        }
        int auxiliaryIndex = index;
        int additionalIndex = alternateIndex;
        int outputIndex = auxiliaryIndex;
        while (outputIndex < secondaryIndex) {
            if (this.descriptorSource.charAt(auxiliaryIndex) != secondaryVerifierErrorCodes.descriptorSource.charAt(additionalIndex)) {
                return false;
            }
            auxiliaryIndex++;
            outputIndex = auxiliaryIndex;
            additionalIndex++;
        }
        return true;
    }

    public int getArrayDimensions() {
        int index = 1;
        while (this.descriptorSource.charAt(this.descriptorStart + index) == (91)) {
            index++;
        }
        return index;
    }
}
