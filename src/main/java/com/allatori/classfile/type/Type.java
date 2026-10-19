package com.allatori.classfile.type;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import com.allatori.analysis.verifier.VerificationThreadLocal;
import com.allatori.naming.ClassName;
import com.allatori.util.BytecodeFormatUtil;
import com.allatori.util.IOExceptionWithCause;


public abstract class Type implements Serializable {
    public String string;
    public byte value;
    public static final BasicType basicType = new BasicType(TypeTags.VOID);
    public static final BasicType basicTypeValue = new BasicType(TypeTags.BOOLEAN);
    public static final BasicType basicTypeEntry = new BasicType(TypeTags.INT);
    public static final BasicType basicTypeNode = new BasicType(TypeTags.SHORT);
    public static final BasicType basicTypeItem = new BasicType(TypeTags.BYTE);
    public static final BasicType basicTypeTable = new BasicType(TypeTags.LONG);
    public static final BasicType basicTypeList = new BasicType(TypeTags.DOUBLE);
    public static final BasicType basicTypeMap = new BasicType(TypeTags.FLOAT);
    public static final BasicType basicTypeSource = new BasicType(TypeTags.CHAR);
    public static final ClassName className = new ClassName("java.lang.Object");
    public static final ClassName classNameValue = new ClassName("java.lang.Class");
    public static final ClassName classNameEntry = new ClassName("java.lang.String");
    public static final ClassName classNameNode = new ClassName("java.lang.StringBuffer");
    public static final ClassName classNameItem = new ClassName("java.lang.Throwable");
    public static final Type[] types = new Type[0];
    public static final ReferenceType referenceType = new VoidType();
    public static final Type type = new ByteType(TypeTags.UNKNOWN, "<unknown object>");
    public static ThreadLocal threadLocal = new VerificationThreadLocal();

    public int hashCode() {
        return this.value ^ this.string.hashCode();
    }

    public byte getValue() {
        return this.value;
    }

    public static int computeValue(int index, int secondaryIndex) {
        return (secondaryIndex << 2) | index;
    }

    public Type(byte secondaryValue, String text) {
        this.value = secondaryValue;
        this.string = text;
    }

    public static int convertThreadLocalToValue(ThreadLocal threadLocal) {
        return ((Integer) threadLocal.get()).intValue();
    }

    public static int convertValueToValue(int index) {
        return index & 3;
    }

    public static int convertStringToValue(String text) {
        return convertValueToValue(convertStringToValueEntry(text.substring(text.lastIndexOf(41) + 1)));
    }

    public String toString() {
        return (equals(referenceType) || this.value >= 15) ? this.string : BytecodeFormatUtil.formatTypeName(this.string, false);
    }

    public String getString() {
        return this.string;
    }

    public static int convertValueToValueValue(int index) {
        return index >> 2;
    }

    public static void processThreadLocal(ThreadLocal threadLocal, int index) {
        threadLocal.set(new Integer(index));
    }

    public static int convertStringToValueValue(String text) {
        int resultIndex = 0;
        try {
            if (text.charAt(0) != '(') {
                throw new IOExceptionWithCause("Invalid method signature: " + text);
            }
            int secondaryIndex = 1;
            while (text.charAt(secondaryIndex) != ')') {
                int alternateIndex = convertStringToValueEntry(text.substring(secondaryIndex));
                resultIndex += convertValueToValue(alternateIndex);
                secondaryIndex += convertValueToValueValue(alternateIndex);
            }
            return resultIndex;
        } catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
            throw new IOExceptionWithCause("Invalid method signature: " + text, stringIndexOutOfBoundsException);
        }
    }

    public static Type[] convertStringToTypes(String text) {
        ArrayList arrayList = new ArrayList();
        try {
            if (text.charAt(0) != '(') {
                throw new IOExceptionWithCause("Invalid method signature: " + text);
            }
            for (int loopIndex = 1; text.charAt(loopIndex) != ')'; loopIndex += convertThreadLocalToValue(threadLocal)) {
                arrayList.add(convertStringToTypeValue(text.substring(loopIndex)));
            }
            Type[] c411Arr = new Type[arrayList.size()];
            arrayList.toArray(c411Arr);
            return c411Arr;
        } catch (StringIndexOutOfBoundsException unused) {
            throw new IOExceptionWithCause("Invalid method signature: " + text);
        }
    }

    public static String computeString(Type secondaryType, Type[] c411Arr) {
        StringBuffer stringBuffer = new StringBuffer("(");
        int length = c411Arr == null ? 0 : c411Arr.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            stringBuffer.append(c411Arr[alternateIndex].getString());
            index = secondaryIndex;
        }
        stringBuffer.append(')');
        stringBuffer.append(secondaryType.getString());
        return stringBuffer.toString();
    }

    public static Type[] convertClassArrayToTypes(Class[] clsArr) {
        Type[] c411Arr = new Type[clsArr.length];
        int index = 0;
        int secondaryIndex = 0;
        while (index < c411Arr.length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c411Arr[alternateIndex] = getBasicTypeSource(clsArr[alternateIndex]);
            index = secondaryIndex;
        }
        return c411Arr;
    }

    public int getValueValue() {
        switch (this.value) {
            case 7:
            case 11:
                
                return 2;
            case 12:
                return 0;
            default:
                return 1;
        }
    }

    public boolean equals(Object objectValue) {
        if (!(objectValue instanceof Type)) {
            return false;
        }
        Type secondaryType = (Type) objectValue;
        return this.value == secondaryType.value && this.string.equals(secondaryType.string);
    }

    public static Type getBasicTypeSource(Class cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Class must not be null");
        }
        if (cls.isArray()) {
            return convertStringToTypeValue(cls.getName());
        }
        if (!cls.isPrimitive()) {
            return new ClassName(cls.getName());
        }
        if (cls == Integer.TYPE) {
            return basicTypeEntry;
        }
        if (cls == Void.TYPE) {
            return basicType;
        }
        if (cls == Double.TYPE) {
            return basicTypeList;
        }
        if (cls == Float.TYPE) {
            return basicTypeMap;
        }
        if (cls == Boolean.TYPE) {
            return basicTypeValue;
        }
        if (cls == Byte.TYPE) {
            return basicTypeItem;
        }
        if (cls == Short.TYPE) {
            return basicTypeNode;
        }
        if (cls == Byte.TYPE) {
            return basicTypeItem;
        }
        if (cls == Long.TYPE) {
            return basicTypeTable;
        }
        if (cls == Character.TYPE) {
            return basicTypeSource;
        }
        throw new IllegalStateException("Ooops, what primitive type is " + cls);
    }

    public static Type convertStringToType(String text) {
        try {
            return convertStringToTypeValue(text.substring(text.lastIndexOf(41) + 1));
        } catch (StringIndexOutOfBoundsException unused) {
            throw new IOExceptionWithCause("Invalid method signature: " + text);
        }
    }

    public static String convertMethodToString(Method method) {
        StringBuffer stringBuffer = new StringBuffer("(");
        Class<?>[] parameterTypes = method.getParameterTypes();
        int index = 0;
        int secondaryIndex = 0;
        while (index < parameterTypes.length) {
            Class<?> cls = parameterTypes[secondaryIndex];
            secondaryIndex++;
            stringBuffer.append(getBasicTypeSource(cls).getString());
            index = secondaryIndex;
        }
        stringBuffer.append(")");
        stringBuffer.append(getBasicTypeSource(method.getReturnType()).getString());
        return stringBuffer.toString();
    }

    public static int convertStringToValueEntry(String text) {
        byte secondaryIndex = BytecodeFormatUtil.getPrimitiveTypeCode(text);
        if (secondaryIndex <= 12) {
            return computeValue(BasicType.getBasicType(secondaryIndex).getValueValue(), 1);
        }
        if (secondaryIndex == 13) {
            int index = 0;
            do {
                index++;
            } while (text.charAt(index) == '[');
            return computeValue(1, index + convertValueToValueValue(convertStringToValueEntry(text.substring(index))));
        }
        int indexOf = text.indexOf(59);
        if (indexOf < 0) {
            throw new IOExceptionWithCause("Invalid signature: " + text);
        }
        return computeValue(1, indexOf + 1);
    }

    public static final Type convertStringToTypeValue(String text) {
        byte secondaryIndex = BytecodeFormatUtil.getPrimitiveTypeCode(text);
        if (secondaryIndex <= 12) {
            processThreadLocal(threadLocal, 1);
            return BasicType.getBasicType(secondaryIndex);
        }
        if (secondaryIndex != 13) {
            int indexOf = text.indexOf(59);
            if (indexOf < 0) {
                throw new IOExceptionWithCause("Invalid signature: " + text);
            }
            processThreadLocal(threadLocal, indexOf + 1);
            return new ClassName(text.substring(1, indexOf).replace('/', '.'));
        }
        int index = 0;
        do {
            index++;
        } while (text.charAt(index) == '[');
        Type secondaryType = convertStringToTypeValue(text.substring(index));
        processThreadLocal(threadLocal, convertThreadLocalToValue(threadLocal) + index);
        return new ClassReferenceType(secondaryType, index);
    }
}
