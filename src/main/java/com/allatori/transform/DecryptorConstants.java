package com.allatori.transform;
public interface DecryptorConstants {
    public static final Class THROWABLE = Throwable.class;
    public static final Class classValue = RuntimeException.class;
    public static final Class classValueValue = LinkageError.class;
    public static final Class classValueEntry = ClassCircularityError.class;
    public static final Class classValueNode = ClassFormatError.class;
    public static final Class classValueItem = ExceptionInInitializerError.class;
    public static final Class classValueTable = IncompatibleClassChangeError.class;
    public static final Class classValueList = AbstractMethodError.class;
    public static final Class classValueMap = IllegalAccessError.class;
    public static final Class classValueSource = InstantiationError.class;
    public static final Class classValueTarget = NoSuchFieldError.class;
    public static final Class classValueCurrent = NoSuchMethodError.class;
    public static final Class classValueNext = NoClassDefFoundError.class;
    public static final Class classValueDefault = UnsatisfiedLinkError.class;
    public static final Class classValueData = VerifyError.class;
    public static final Class classValue2 = NullPointerException.class;
    public static final Class classValue3 = ArrayIndexOutOfBoundsException.class;
    public static final Class classValue4 = ArithmeticException.class;
    public static final Class classValue5 = NegativeArraySizeException.class;
    public static final Class classValue6 = ClassCastException.class;
    public static final Class classValue7 = IllegalMonitorStateException.class;
    public static final Class[] classArray = {classValueNext, classValueNode, classValueData, classValueList, classValueItem, classValueMap};
    public static final Class[] classArrayValue = {classValueTarget, classValueMap, classValueCurrent};
    public static final Class[] classArrayEntry = new Class[0];
    public static final Class[] classArrayNode = new Class[0];
    public static final Class[] classArrayItem = {classValue2, classValue3};
}
