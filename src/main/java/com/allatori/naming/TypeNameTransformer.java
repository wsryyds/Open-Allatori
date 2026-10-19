package com.allatori.naming;


import com.allatori.bytecode.model.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.bytecode.model.LabelNode;
import com.allatori.classfile.model.AccessFlags;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;

public class TypeNameTransformer {
    public static Type computeType(Type secondaryType, LabelNode secondaryLabelNode) {
        return computeTypeValue(secondaryType, secondaryLabelNode);
    }

    public static boolean checkAccessFlags(AccessFlags secondaryAccessFlags) {
        return isTypeRenameable(secondaryAccessFlags);
    }

    public static void processAccessFlags(AccessFlags secondaryAccessFlags) {
        secondaryAccessFlags.setPrivate(false);
        secondaryAccessFlags.setProtected(false);
        secondaryAccessFlags.setPublic(true);
    }

    public static String convertStringToString(String text) {
        return convertStringToStringEntry(text);
    }

    public static void processAccessFlagsValue(AccessFlags secondaryAccessFlags) {
        processAccessFlags(secondaryAccessFlags);
    }

    public static String convertStringToStringValue(String text) {
        return extractPackageName(text);
    }

    public static boolean isTypeRenameable(AccessFlags secondaryAccessFlags) {
        return (secondaryAccessFlags.isPublic() || secondaryAccessFlags.isProtected() || secondaryAccessFlags.isPrivate()) ? false : true;
    }

    public static String extractPackageName(String text) {
        int lastIndexOf = text.lastIndexOf(46);
        return lastIndexOf == -1 ? "" : text.substring(0, lastIndexOf);
    }

    public static Type computeTypeValue(Type secondaryType, LabelNode secondaryLabelNode) {
        String text;
        String secondaryText;
        Type resultType = null;
        if (secondaryType instanceof ClassName) {
            String alternateText = ((ClassName) secondaryType).getClassName();
            String auxiliaryText = secondaryLabelNode.convertStringToString(alternateText);
            if (auxiliaryText != null && !auxiliaryText.equals(alternateText)) {
                resultType = new ClassName(auxiliaryText);
            }
        } else if (secondaryType instanceof ClassReferenceType) {
            ClassReferenceType classReferenceType = (ClassReferenceType) secondaryType;
            Type alternateType = classReferenceType.getType();
            if ((alternateType instanceof ClassName) && (secondaryText = secondaryLabelNode.convertStringToString((text = ((ClassName) alternateType).getClassName()))) != null && !secondaryText.equals(text)) {
                resultType = new ClassReferenceType(secondaryText, classReferenceType.getValueClassReferenceType());
            }
        }
        return resultType;
    }

    public static String convertStringToStringEntry(String text) {
        if (!ObfuscationContext.getObfuscationConfig().isFlagList() && !ObfuscationContext.getObfuscationConfig().isFlagEntry()) {
            return text;
        }
        return text.substring(0, text.lastIndexOf(41));
    }
}
