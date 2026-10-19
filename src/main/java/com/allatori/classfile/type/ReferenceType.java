package com.allatori.classfile.type;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.naming.ClassName;

public abstract class ReferenceType extends Type {
    public ReferenceType() {
        super(TypeTags.OBJECT, "<null object>");
    }

    public ReferenceType(byte byteValue, String text) {
        super(byteValue, text);
    }

    public ReferenceType mergeTypes(ReferenceType resultReferenceType) throws ClassNotFoundException {
        if (equals(Type.referenceType)) {
            return resultReferenceType;
        }
        if (!resultReferenceType.equals(Type.referenceType) && !equals(resultReferenceType)) {
            if ((this instanceof ClassReferenceType) && (resultReferenceType instanceof ClassReferenceType)) {
                ClassReferenceType classReferenceType = (ClassReferenceType) this;
                ClassReferenceType secondaryClassReferenceType = (ClassReferenceType) resultReferenceType;
                if (classReferenceType.getValueClassReferenceType() == secondaryClassReferenceType.getValueClassReferenceType() && (classReferenceType.getType() instanceof ClassName) && (secondaryClassReferenceType.getType() instanceof ClassName)) {
                    return new ClassReferenceType(((ClassName) classReferenceType.getType()).mergeTypes((ClassName) secondaryClassReferenceType.getType()), classReferenceType.getValueClassReferenceType());
                }
            }
            if ((this instanceof ClassReferenceType) || (resultReferenceType instanceof ClassReferenceType)) {
                return Type.className;
            }
            if ((!(this instanceof ClassName) || !((ClassName) this).checkConditionItem()) && (!(resultReferenceType instanceof ClassName) || !((ClassName) resultReferenceType).checkConditionItem())) {
                ClassName secondaryClassName = (ClassName) this;
                ClassName alternateClassName = (ClassName) resultReferenceType;
                ParsedClassInfo[] parsedClassInfoArray = ClassRepositoryFacade.convertStringToParsedClassInfos(secondaryClassName.getClassName());
                ParsedClassInfo[] secondaryParsedClassInfoArray = ClassRepositoryFacade.convertStringToParsedClassInfos(alternateClassName.getClassName());
                if (parsedClassInfoArray != null && secondaryParsedClassInfoArray != null) {
                    ParsedClassInfo[] c092Arr = new ParsedClassInfo[parsedClassInfoArray.length + 1];
                    ParsedClassInfo[] alternateParsedClassInfoArray = new ParsedClassInfo[secondaryParsedClassInfoArray.length + 1];
                    System.arraycopy(parsedClassInfoArray, 0, c092Arr, 1, parsedClassInfoArray.length);
                    System.arraycopy(secondaryParsedClassInfoArray, 0, alternateParsedClassInfoArray, 1, secondaryParsedClassInfoArray.length);
                    int index = 0;
                    c092Arr[0] = ClassRepositoryFacade.lookupClass(secondaryClassName.getClassName());
                    alternateParsedClassInfoArray[0] = ClassRepositoryFacade.lookupClass(alternateClassName.getClassName());
                    int secondaryIndex = 0;
                    while (index < alternateParsedClassInfoArray.length) {
                        int outputIndex = 0;
                        int alternateIndex = 0;
                        while (outputIndex < c092Arr.length) {
                            if (c092Arr[alternateIndex].equals(alternateParsedClassInfoArray[secondaryIndex])) {
                                return new ClassName(c092Arr[alternateIndex].getInternalClassName());
                            }
                            alternateIndex++;
                            outputIndex = alternateIndex;
                        }
                        secondaryIndex++;
                        index = secondaryIndex;
                    }
                    return null;
                }
                return null;
            }
            return Type.className;
        }
        return this;
    }

    public boolean isAssignmentCompatible(Type secondaryType) throws ClassNotFoundException {
        if (!(secondaryType instanceof ReferenceType)) {
            return false;
        }
        ReferenceType secondaryReferenceType = (ReferenceType) secondaryType;
        if (equals(Type.referenceType)) {
            return true;
        }
        if ((this instanceof ClassName) && ((ClassName) this).checkConditionValue()) {
            if ((secondaryReferenceType instanceof ClassName) && ((ClassName) secondaryReferenceType).checkConditionValue() && (equals(secondaryReferenceType) || ClassRepositoryFacade.isSubclassOf(((ClassName) this).getClassName(), ((ClassName) secondaryReferenceType).getClassName()))) {
                return true;
            }
            if ((secondaryReferenceType instanceof ClassName) && ((ClassName) secondaryReferenceType).checkCondition() && ClassRepositoryFacade.checkString(((ClassName) this).getClassName(), ((ClassName) secondaryReferenceType).getClassName())) {
                return true;
            }
        }
        if ((this instanceof ClassName) && ((ClassName) this).checkCondition()) {
            if ((secondaryReferenceType instanceof ClassName) && ((ClassName) secondaryReferenceType).checkConditionValue() && secondaryReferenceType.equals(Type.className)) {
                return true;
            }
            if ((secondaryReferenceType instanceof ClassName) && ((ClassName) secondaryReferenceType).checkCondition() && (equals(secondaryReferenceType) || ClassRepositoryFacade.checkString(((ClassName) this).getClassName(), ((ClassName) secondaryReferenceType).getClassName()))) {
                return true;
            }
        }
        if (!(this instanceof ClassReferenceType)) {
            return false;
        }
        if ((secondaryReferenceType instanceof ClassName) && ((ClassName) secondaryReferenceType).checkConditionValue() && secondaryReferenceType.equals(Type.className)) {
            return true;
        }
        if (secondaryReferenceType instanceof ClassReferenceType) {
            Type alternateType = ((ClassReferenceType) this).getTypeValue();
            Type auxiliaryType = ((ClassReferenceType) secondaryReferenceType).getTypeValue();
            if ((alternateType instanceof BasicType) && (auxiliaryType instanceof BasicType) && alternateType.equals(auxiliaryType)) {
                return true;
            }
            if ((auxiliaryType instanceof ReferenceType) && (alternateType instanceof ReferenceType) && ((ReferenceType) alternateType).isAssignmentCompatible(auxiliaryType)) {
                return true;
            }
        }
        if (!(secondaryReferenceType instanceof ClassName) || !((ClassName) secondaryReferenceType).checkCondition()) {
            return false;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < BytecodeConstants.stringsEntry.length) {
            if (secondaryReferenceType.equals(new ClassName(BytecodeConstants.stringsEntry[secondaryIndex]))) {
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return false;
    }

    public ReferenceType mergeNonNullTypes(ReferenceType resultReferenceType) throws ClassNotFoundException {
        if (equals(Type.referenceType)) {
            return resultReferenceType;
        }
        if (!resultReferenceType.equals(Type.referenceType) && !equals(resultReferenceType)) {
            if ((this instanceof ClassReferenceType) || (resultReferenceType instanceof ClassReferenceType)) {
                return Type.className;
            }
            if (((this instanceof ClassName) && ((ClassName) this).checkConditionItem()) || ((resultReferenceType instanceof ClassName) && ((ClassName) resultReferenceType).checkConditionItem())) {
                return Type.className;
            }
            ClassName secondaryClassName = (ClassName) this;
            ClassName alternateClassName = (ClassName) resultReferenceType;
            ParsedClassInfo[] parsedClassInfoArray = ClassRepositoryFacade.convertStringToParsedClassInfos(secondaryClassName.getClassName());
            ParsedClassInfo[] secondaryParsedClassInfoArray = ClassRepositoryFacade.convertStringToParsedClassInfos(alternateClassName.getClassName());
            if (parsedClassInfoArray != null && secondaryParsedClassInfoArray != null) {
                ParsedClassInfo[] c092Arr = new ParsedClassInfo[parsedClassInfoArray.length + 1];
                ParsedClassInfo[] alternateParsedClassInfoArray = new ParsedClassInfo[secondaryParsedClassInfoArray.length + 1];
                System.arraycopy(parsedClassInfoArray, 0, c092Arr, 1, parsedClassInfoArray.length);
                System.arraycopy(secondaryParsedClassInfoArray, 0, alternateParsedClassInfoArray, 1, secondaryParsedClassInfoArray.length);
                int index = 0;
                c092Arr[0] = ClassRepositoryFacade.lookupClass(secondaryClassName.getClassName());
                alternateParsedClassInfoArray[0] = ClassRepositoryFacade.lookupClass(alternateClassName.getClassName());
                int secondaryIndex = 0;
                while (index < alternateParsedClassInfoArray.length) {
                    int outputIndex = 0;
                    int alternateIndex = 0;
                    while (outputIndex < c092Arr.length) {
                        if (c092Arr[alternateIndex].equals(alternateParsedClassInfoArray[secondaryIndex])) {
                            return new ClassName(c092Arr[alternateIndex].getInternalClassName());
                        }
                        alternateIndex++;
                        outputIndex = alternateIndex;
                    }
                    secondaryIndex++;
                    index = secondaryIndex;
                }
                return null;
            }
            return null;
        }
        return this;
    }

    public boolean isSubclassOf(Type secondaryType) throws ClassNotFoundException {
        if (equals(Type.referenceType)) {
            return true;
        }
        return isAssignmentCompatible(secondaryType);
    }
}
