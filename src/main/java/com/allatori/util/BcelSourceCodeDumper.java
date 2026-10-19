package com.allatori.util;


import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.Locale;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.attribute.ConstantValueAttribute;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.parser.ClassFileReader;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.visitor.AnnotationVisitorBase;
import java.io.IOException;


public class BcelSourceCodeDumper extends AnnotationVisitorBase {
    public PrintWriter outputWriter;
    public ConstantPoolGen constantPoolGen;
    public ParsedClassInfo javaClass;

    public void execute() {
        String text = this.javaClass.getInternalClassName();
        this.outputWriter.println("  public static void main(String[] args) throws Exception {");
        this.outputWriter.println("    " + text + "Creator creator = new " + text + "Creator();");
        this.outputWriter.println("    creator.create(new FileOutputStream(\"" + text + ".class\"));");
        this.outputWriter.println("  }");
    }

    public static String convertTypeToString(Type secondaryType) {
        return convertStringToString(secondaryType.getString());
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitMethod(ParsedMethod secondaryParsedMethod) throws java.io.IOException {
        MethodInfo secondaryMethodInfo = new MethodInfo(secondaryParsedMethod, this.javaClass.getInternalClassName(), this.constantPoolGen);
        Type secondaryType = secondaryMethodInfo.getType();
        Type[] typeArray = secondaryMethodInfo.getTypes();
        this.outputWriter.println("    InstructionList il = new InstructionList();");
        this.outputWriter.println("    MethodGen method = new MethodGen(" + computeString(secondaryParsedMethod.getAccessFlags(), 1) + ", " + convertTypeToString(secondaryType) + ", " + convertTypesToString(typeArray) + ", " + "new String[] { " + BytecodeFormatUtil.formatClassNameList(secondaryMethodInfo.getStrings(), false, true) + " }, \"" + secondaryParsedMethod.getString() + "\", \"" + this.javaClass.getInternalClassName() + "\", il, _cp);");
        this.outputWriter.println();
        new BcelCodePrinter(secondaryMethodInfo, this.outputWriter).generateMethodCode();
        this.outputWriter.println("    method.setMaxStack();");
        this.outputWriter.println("    method.setMaxLocals();");
        this.outputWriter.println("    _cg.addMethod(method.getMethod());");
        this.outputWriter.println("    il.dispose();");
    }

    public BcelSourceCodeDumper(ParsedClassInfo secondaryJavaClass, OutputStream outputStream) {
        this.javaClass = secondaryJavaClass;
        this.outputWriter = new PrintWriter(outputStream);
        this.constantPoolGen = new ConstantPoolGen(this.javaClass.getConstantPool());
    }

    public void dump() throws java.io.IOException {
        visitJavaClass(this.javaClass);
        this.outputWriter.flush();
    }

    public static String convertValueToString(int index) {
        return computeString(index, -1);
    }

    public void executeValue() {
        this.outputWriter.println("  public void create(OutputStream out) throws IOException {");
        if (this.javaClass.getFields().length > 0) {
            this.outputWriter.println("    createFields();");
        }
        ParsedMethod[] parsedMethodArray = this.javaClass.getMethods();
        int index = 0;
        int secondaryIndex = 0;
        while (index < parsedMethodArray.length) {
            PrintWriter printWriter = this.outputWriter;
            StringBuilder sbAppend = new StringBuilder("    createMethod_").append(secondaryIndex);
            secondaryIndex++;
            printWriter.println(sbAppend.append("();").toString());
            index = secondaryIndex;
        }
        this.outputWriter.println("    _cg.getJavaClass().dump(out);");
        this.outputWriter.println("  }");
        this.outputWriter.println();
    }

    public static String convertStringToString(String text) {
        Type secondaryType = Type.convertStringToTypeValue(text);
        byte secondaryIndex = secondaryType.getValue();
        if (secondaryIndex <= 12) {
            return "Type." + BytecodeConstants.stringsNode[secondaryIndex].toUpperCase(Locale.ENGLISH);
        }
        if (secondaryType.toString().equals("java.lang.String")) {
            return "Type.STRING";
        }
        if (secondaryType.toString().equals("java.lang.Object")) {
            return "Type.OBJECT";
        }
        if (secondaryType.toString().equals("java.lang.StringBuffer")) {
            return "Type.STRINGBUFFER";
        }
        if (!(secondaryType instanceof ClassReferenceType)) {
            return "new ObjectType(\"" + BytecodeFormatUtil.formatTypeName(text, false) + "\")";
        }
        ClassReferenceType classReferenceType = (ClassReferenceType) secondaryType;
        return "new ArrayType(" + convertTypeToString(classReferenceType.getType()) + ", " + classReferenceType.getValueClassReferenceType() + ")";
    }

    public static void main(String[] args) throws ClassNotFoundException, java.io.IOException {
        String text = args[0];
        ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(text);
        ParsedClassInfo outputParsedClassInfo = secondaryParsedClassInfo;
        if (secondaryParsedClassInfo == null) {
            outputParsedClassInfo = new ClassFileReader(text).parseToClassModel();
        }
        new BcelSourceCodeDumper(outputParsedClassInfo, System.out).dump();
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitJavaClass(ParsedClassInfo secondaryParsedClassInfo) throws java.io.IOException {
        String text = secondaryParsedClassInfo.getInternalClassName();
        String secondaryText = secondaryParsedClassInfo.getSuperClassName();
        String lengthText = secondaryParsedClassInfo.getPackageName();
        String alternateText = BytecodeFormatUtil.formatClassNameList(secondaryParsedClassInfo.getInterfaceNames(), false, true);
        if (!"".equals(lengthText)) {
            text = text.substring(lengthText.length() + 1);
            this.outputWriter.println("package " + lengthText + ";");
            this.outputWriter.println();
        }
        this.outputWriter.println("import org.apache.bcel.generic.*;");
        this.outputWriter.println("import org.apache.bcel.classfile.*;");
        this.outputWriter.println("import org.apache.bcel.*;");
        this.outputWriter.println("import java.io.*;");
        this.outputWriter.println();
        this.outputWriter.println("public class " + text + "Creator implements Constants {");
        this.outputWriter.println("  private InstructionFactory _factory;");
        this.outputWriter.println("  private ConstantPoolGen    _cp;");
        this.outputWriter.println("  private ClassGen           _cg;");
        this.outputWriter.println();
        this.outputWriter.println("  public " + text + "Creator() {");
        this.outputWriter.println("    _cg = new ClassGen(\"" + ("".equals(lengthText) ? text : "" + lengthText + "." + text) + "\", \"" + secondaryText + "\", " + "\"" + secondaryParsedClassInfo.getSourceFile() + "\", " + computeString(secondaryParsedClassInfo.getAccessFlags(), 0) + ", " + "new String[] { " + alternateText + " });");
        this.outputWriter.println();
        this.outputWriter.println("    _cp = _cg.getConstantPool();");
        this.outputWriter.println("    _factory = new InstructionFactory(_cg, _cp);");
        this.outputWriter.println("  }");
        this.outputWriter.println();
        executeValue();
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryParsedClassInfo.getFields();
        if (constantPoolNameAndTypeArray.length > 0) {
            int index = 0;
            this.outputWriter.println("  private void createFields() {");
            this.outputWriter.println("    FieldGen field;");
            int secondaryIndex = 0;
            while (index < constantPoolNameAndTypeArray.length) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                constantPoolNameAndTypeArray[alternateIndex].writeTo(this);
                index = secondaryIndex;
            }
            this.outputWriter.println("  }");
            this.outputWriter.println();
        }
        ParsedMethod[] parsedMethodArray = secondaryParsedClassInfo.getMethods();
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < parsedMethodArray.length) {
            int additionalIndex = auxiliaryIndex;
            this.outputWriter.println("  private void createMethod_" + additionalIndex + "() {");
            parsedMethodArray[additionalIndex].writeTo(this);
            auxiliaryIndex++;
            this.outputWriter.println("  }");
            this.outputWriter.println();
            outputIndex = auxiliaryIndex;
        }
        execute();
        this.outputWriter.println("}");
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitField(ConstantPoolNameAndType constantPoolNameAndType) {
        this.outputWriter.println();
        this.outputWriter.println("    field = new FieldGen(" + convertValueToString(constantPoolNameAndType.getAccessFlags()) + ", " + convertStringToString(constantPoolNameAndType.getStringValue()) + ", \"" + constantPoolNameAndType.getString() + "\", _cp);");
        ConstantValueAttribute constantValueAttribute = constantPoolNameAndType.getConstantValueAttribute();
        if (constantValueAttribute != null) {
            this.outputWriter.println("    field.setInitValue(" + constantValueAttribute.toString() + ")");
        }
        this.outputWriter.println("    _cg.addField(field.getField());");
    }

    public static String computeString(int index, int secondaryIndex) {
        if (index == 0) {
            return "0";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int alternateIndex = 0;
        int outputIndex = 1;
        int auxiliaryIndex = 1;
        while (outputIndex <= 16384) {
            if ((index & auxiliaryIndex) != 0) {
                if (auxiliaryIndex == 32 && secondaryIndex == 0) {
                    stringBuffer.append("ACC_SUPER | ");
                } else if (auxiliaryIndex == 64 && secondaryIndex == 1) {
                    stringBuffer.append("ACC_BRIDGE | ");
                } else if (auxiliaryIndex == 128 && secondaryIndex == 1) {
                    stringBuffer.append("ACC_VARARGS | ");
                } else {
                    stringBuffer.append("ACC_").append(BytecodeConstants.strings[alternateIndex].toUpperCase(Locale.ENGLISH)).append(" | ");
                }
            }
            alternateIndex++;
            auxiliaryIndex <<= 1;
            outputIndex = auxiliaryIndex;
        }
        String string = stringBuffer.toString();
        return string.substring(0, string.length() - 3);
    }

    public static String convertTypesToString(Type[] c411Arr) {
        if (c411Arr.length == 0) {
            return "Type.NO_ARGS";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int index = 0;
        int secondaryIndex = 0;
        while (index < c411Arr.length) {
            int alternateIndex = secondaryIndex;
            stringBuffer.append(convertTypeToString(c411Arr[alternateIndex]));
            if (alternateIndex < c411Arr.length - 1) {
                stringBuffer.append(", ");
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return "new Type[] { " + stringBuffer.toString() + " }";
    }
}
