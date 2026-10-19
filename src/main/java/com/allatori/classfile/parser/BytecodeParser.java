package com.allatori.classfile.parser;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.writer.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import com.allatori.analysis.verifier.VerificationType;
import com.allatori.bytecode.model.InstructionNode;
import com.allatori.bytecode.model.InvokeDynamicCallSite;
import com.allatori.bytecode.model.LinkedListNode;
import com.allatori.bytecode.support.InstructionStreamReader;
import com.allatori.bytecode.support.JvmOpcodeConstants;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.classfile.attribute.NamedAttributeChain;
import com.allatori.classfile.model.ClassFileParseState;
import com.allatori.classfile.type.TypePath;
import com.allatori.classfile.visitor.AbstractClassVisitor;
import com.allatori.classfile.visitor.AsmAnnotationVisitor;
import com.allatori.classfile.visitor.FieldVisitorBase;
import com.allatori.classfile.visitor.MethodVisitorBase;
import com.allatori.classfile.visitor.ModuleVisitor;
import com.allatori.classfile.writer.MethodWriter;


public class BytecodeParser {
    public final int value;
    public final InvokeDynamicCallSite[] invokeDynamicCallSites;
    public final int valueValue;
    public final int[] ints;
    public final String[] strings;
    public final int[] intsValue;
    public final byte[] rawClassBytes;

    @Deprecated
    public final byte[] bytes;

    public InstructionNode setValueItem(int index, InstructionNode[] c093Arr) {
        InstructionNode computedInstructionNode = computeInstructionNode(index, c093Arr);
        computedInstructionNode.valueItem = (short) (computedInstructionNode.valueItem & (-2));
        return computedInstructionNode;
    }

    public short convertValueToValue(int index) {
        byte[] secondaryBArr = this.rawClassBytes;
        return (short) (((secondaryBArr[index] & 255) << 8) | (secondaryBArr[index + 1] & 255));
    }

    public static String convertStringToString(String text) {
        return "" + text + ".class";
    }

    public int readUnsignedByte(int index) {
        return this.rawClassBytes[index] & 255;
    }

    public int getValue() {
        return this.intsValue.length;
    }

    public BytecodeParser(byte[] secondaryBArr, int index, int secondaryIndex) {
        this(secondaryBArr, index, true);
    }

    public void processValue(int index) {
    }

    public int convertValueToValueValue(int index) {
        return this.intsValue[index];
    }

    public int getValueValue() {
        return this.value;
    }

    public static String convertValueToString(short shortValue) {
        return "Unsupported class file major version " + ((int) shortValue);
    }

    public String computeString(int index, char[] characterArray) {
        return computeStringEntry(index, characterArray);
    }

   public int computeValue(AsmAnnotationVisitor annotationVisitorBase, int resultIndex, String text, char[] charArray) {
      resultIndex = resultIndex;
      if (annotationVisitorBase == null) {
         switch (this.rawClassBytes[resultIndex] & 0xFF) {
            case 64:

               return this.computeValue(null, resultIndex + 3, true, charArray);
            case 91:
               return this.computeValue(null, resultIndex + 1, false, charArray);
            case 101:
               return resultIndex + 5;
            default:
               return resultIndex + 3;
         }
      } else {
         int secondaryIndex = this.rawClassBytes[resultIndex] & 255;
         resultIndex++;
         switch (secondaryIndex) {
            case 64:

               return this.computeValue(annotationVisitorBase.computeAnnotationVisitorBase2(text, this.computeStringResult(resultIndex, charArray)), resultIndex + 2, true, charArray);
            case 65:
            case 69:
            case 71:
            case 72:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 100:
            case 102:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            default:
               throw new IllegalArgumentException();
            case 66:
               int alternateIndex = this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(resultIndex)]);
               resultIndex += 2;
               annotationVisitorBase.visit(text, (byte)alternateIndex);
               return resultIndex;
            case 67:
               int auxiliaryIndex = this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(resultIndex)]);
               resultIndex += 2;
               annotationVisitorBase.visit(text, (char)auxiliaryIndex);
               return resultIndex;
            case 68:
            case 70:
            case 73:
            case 74:
               int readIndex = this.readUnsignedShort(resultIndex);
               resultIndex += 2;
               annotationVisitorBase.visit(text, this.computeObject(readIndex, charArray));
               return resultIndex;
            case 83:
               int additionalIndex = this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(resultIndex)]);
               resultIndex += 2;
               annotationVisitorBase.visit(text, (short)additionalIndex);
               return resultIndex;
            case 90:
               annotationVisitorBase.visit(text, this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(resultIndex)]) == 0 ? Boolean.FALSE : Boolean.TRUE);
               return resultIndex + 2;
            case 91:
               int workingIndex = resultIndex + 2;
               int temporaryIndex = this.readUnsignedShort(resultIndex);
               if (temporaryIndex == 0) {
                  return this.computeValue(annotationVisitorBase.convertStringToAnnotationVisitorBase2(text), workingIndex - 2, false, charArray);
               } else {
                  switch (this.rawClassBytes[workingIndex] & 0xFF) {
                     case 66:

                        byte[] byteArray = new byte[temporaryIndex];

                        int candidateIndex;
                        for (int outputIndex = candidateIndex = 0; outputIndex < temporaryIndex; outputIndex = ++candidateIndex) {
                           byte sourceIndex = (byte)this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(workingIndex + 1)]);
                           workingIndex += 3;
                           byteArray[candidateIndex] = sourceIndex;
                        }

                        annotationVisitorBase.visit(text, byteArray);
                        return workingIndex;
                     case 67:
                        char[] secondaryCharArray = new char[temporaryIndex];

                        int targetIndex;
                        for (int loopIndex = targetIndex = 0; loopIndex < temporaryIndex; loopIndex = ++targetIndex) {
                           char charValue = (char)this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(workingIndex + 1)]);
                           workingIndex += 3;
                           secondaryCharArray[targetIndex] = charValue;
                        }

                        annotationVisitorBase.visit(text, secondaryCharArray);
                        return workingIndex;
                     case 68:
                        double[] doubleArray = new double[temporaryIndex];

                        int pendingIndex;
                        for (int processedIndex = pendingIndex = 0; processedIndex < temporaryIndex; processedIndex = ++pendingIndex) {
                           double doubleValue = Double.longBitsToDouble(this.convertValueToValueEntry(this.intsValue[this.readUnsignedShort(workingIndex + 1)]));
                           workingIndex += 3;
                           doubleArray[pendingIndex] = doubleValue;
                        }

                        annotationVisitorBase.visit(text, doubleArray);
                        return workingIndex;
                     case 69:
                     case 71:
                     case 72:
                     case 75:
                     case 76:
                     case 77:
                     case 78:
                     case 79:
                     case 80:
                     case 81:
                     case 82:
                     case 84:
                     case 85:
                     case 86:
                     case 87:
                     case 88:
                     case 89:
                     default:
                        return this.computeValue(annotationVisitorBase.convertStringToAnnotationVisitorBase2(text), workingIndex - 2, false, charArray);
                     case 70:
                        float[] floatArray = new float[temporaryIndex];

                        int resolvedIndex;
                        for (int fallbackIndex = resolvedIndex = 0; fallbackIndex < temporaryIndex; fallbackIndex = ++resolvedIndex) {
                           float secondaryFloatValue = Float.intBitsToFloat(this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(workingIndex + 1)]));
                           workingIndex += 3;
                           floatArray[resolvedIndex] = secondaryFloatValue;
                        }

                        annotationVisitorBase.visit(text, floatArray);
                        return workingIndex;
                     case 73:
                        int[] intArray = new int[temporaryIndex];

                        int backupIndex;
                        for (int spareIndex = backupIndex = 0; spareIndex < temporaryIndex; spareIndex = ++backupIndex) {
                           int finalIndex = this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(workingIndex + 1)]);
                           workingIndex += 3;
                           intArray[backupIndex] = finalIndex;
                        }

                        annotationVisitorBase.visit(text, intArray);
                        return workingIndex;
                     case 74:
                        long[] longArray = new long[temporaryIndex];

                        int outerIndex;
                        for (int innerIndex = outerIndex = 0; innerIndex < temporaryIndex; innerIndex = ++outerIndex) {
                           long parentIndex = this.convertValueToValueEntry(this.intsValue[this.readUnsignedShort(workingIndex + 1)]);
                           workingIndex += 3;
                           longArray[outerIndex] = parentIndex;
                        }

                        annotationVisitorBase.visit(text, longArray);
                        return workingIndex;
                     case 83:
                        short[] shortArray = new short[temporaryIndex];

                        int childIndex;
                        for (int originalIndex = childIndex = 0; originalIndex < temporaryIndex; originalIndex = ++childIndex) {
                           short replacementIndex = (short)this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(workingIndex + 1)]);
                           workingIndex += 3;
                           shortArray[childIndex] = replacementIndex;
                        }

                        annotationVisitorBase.visit(text, shortArray);
                        return workingIndex;
                     case 90:
                        boolean[] booleanArray = new boolean[temporaryIndex];

                        int primaryIndex;
                        for (int supportingIndex = primaryIndex = 0; supportingIndex < temporaryIndex; workingIndex += 3) {
                           booleanArray[primaryIndex] = this.convertValueToValueItem(this.intsValue[this.readUnsignedShort(workingIndex + 1)]) != 0;
                           supportingIndex = ++primaryIndex;
                        }

                        annotationVisitorBase.visit(text, booleanArray);
                        return workingIndex;
                  }
               }
            case 99:
               int deferredIndex = resultIndex + 2;
               annotationVisitorBase.visit(text, VerificationType.parseDescriptor(this.computeStringResult(resultIndex, charArray)));
               return deferredIndex;
            case 101:
               String computedText = this.computeStringResult(resultIndex, charArray);
               int selectedIndex = resultIndex + 2;
               resultIndex += 4;
               annotationVisitorBase.processString(text, computedText, this.computeStringResult(selectedIndex, charArray));
               return resultIndex;
            case 115:
               int lookupIndex = resultIndex + 2;
               annotationVisitorBase.visit(text, this.computeStringResult(resultIndex, charArray));
               return lookupIndex;
         }
      }
   }

    public long convertValueToValueEntry(int index) {
        return ((long) convertValueToValueItem(index) << 32) | (convertValueToValueItem(index + 4) & 0xffffffffL);
    }

    public String getString() {
        return computeStringItem(this.valueValue + 2, new char[this.value]);
    }

    public void processAbstractClassVisitor(AbstractClassVisitor secondaryAbstractClassVisitor, int index) {
        setNamedAttributeChain(secondaryAbstractClassVisitor, new NamedAttributeChain[0], index);
    }

    public int readUnsignedShort(int index) {
        byte[] secondaryBArr = this.rawClassBytes;
        return ((secondaryBArr[index] & 255) << 8) | (secondaryBArr[index + 1] & 255);
    }

    public BytecodeParser(String text) {
        this(computeBytes(ClassLoader.getSystemResourceAsStream(convertStringToString(text.replace('.', '/'))), true));
    }

    public BytecodeParser(InputStream inputStream) {
        this(computeBytes(inputStream, false));
    }

    public String computeStringValue(int index, char[] characterArray) {
        return computeStringEntry(index, characterArray);
    }

    public BytecodeParser(byte[] secondaryBArr) {
        this(secondaryBArr, 0, secondaryBArr.length);
    }

    public String computeStringEntry(int index, char[] characterArray) {
        return computeStringResult(this.intsValue[readUnsignedShort(index)], characterArray);
    }

    public int convertValueToValueItem(int index) {
        byte[] secondaryBArr = this.rawClassBytes;
        return ((secondaryBArr[index] & 255) << 24) | ((secondaryBArr[index + 1] & 255) << 16) | ((secondaryBArr[index + 2] & 255) << 8) | (secondaryBArr[index + 3] & 255);
    }

    public String computeStringItem(int index, char[] characterArray) {
        return computeStringEntry(index, characterArray);
    }

    public String getStringValue() {
        return computeStringItem(this.valueValue + 4, new char[this.value]);
    }

    public int getValueEntry() {
        return readUnsignedShort(this.valueValue);
    }

    public byte[] computeBytes(int index, int secondaryIndex) {
        byte[] resultBArr = new byte[secondaryIndex];
        System.arraycopy(this.rawClassBytes, index, resultBArr, 0, secondaryIndex);
        return resultBArr;
    }

    public String[] getStrings() {
        int index = this.valueValue + 6;
        int secondaryIndex = index;
        int readIndex = readUnsignedShort(index);
        String[] names = new String[readIndex];
        if (readIndex > 0) {
            char[] characterArray = new char[this.value];
            int outputIndex = 0;
            int alternateIndex = 0;
            while (outputIndex < readIndex) {
                secondaryIndex += 2;
                names[alternateIndex] = computeStringItem(secondaryIndex, characterArray);
                alternateIndex++;
                outputIndex = alternateIndex;
            }
        }
        return names;
    }

    public void setNamedAttributeChain(AbstractClassVisitor secondaryAbstractClassVisitor, NamedAttributeChain[] c179Arr, int index) {
        ClassFileParseState secondaryParsedClassInfo = new ClassFileParseState();
        secondaryParsedClassInfo.namedAttributeChains = c179Arr;
        secondaryParsedClassInfo.valueList = index;
        secondaryParsedClassInfo.chars = new char[this.value];
        char[] characterArray = secondaryParsedClassInfo.chars;
        int secondaryIndex = this.valueValue;
        int readIndex = readUnsignedShort(secondaryIndex);
        String text = computeStringItem(secondaryIndex + 2, characterArray);
        String computedText = computeStringItem(secondaryIndex + 4, characterArray);
        String[] interfaceNames = new String[readUnsignedShort(secondaryIndex + 6)];
        int alternateIndex = secondaryIndex + 8;
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < interfaceNames.length) {
            String secondaryText = computeStringItem(alternateIndex, characterArray);
            alternateIndex += 2;
            interfaceNames[auxiliaryIndex] = secondaryText;
            auxiliaryIndex++;
            outputIndex = auxiliaryIndex;
        }
        int additionalIndex = 0;
        int workingIndex = 0;
        String alternateText = null;
        String auxiliaryText = null;
        String additionalText = null;
        int temporaryIndex = 0;
        int candidateIndex = 0;
        int sourceIndex = 0;
        int targetIndex = 0;
        int resultIndex = 0;
        int pendingIndex = 0;
        String workingText = null;
        String temporaryText = null;
        int processedIndex = 0;
        int resolvedIndex = 0;
        int fallbackIndex = 0;
        NamedAttributeChain secondaryNamedAttributeChain = null;
        int backupIndex = getValueItem();
        int spareIndex = backupIndex;
        int finalIndex = readUnsignedShort(backupIndex - 2);
        int outerIndex = finalIndex;
        while (finalIndex > 0) {
            String candidateText = computeStringResult(spareIndex, characterArray);
            int innerIndex = spareIndex;
            int parentIndex = spareIndex + 6;
            int childIndex = convertValueToValueItem(innerIndex + 2);
            if ("SourceFile".equals(candidateText)) {
                auxiliaryText = computeStringResult(parentIndex, characterArray);
            } else if ("InnerClasses".equals(candidateText)) {
                additionalIndex = parentIndex;
            } else if ("EnclosingMethod".equals(candidateText)) {
                workingIndex = parentIndex;
            } else if ("NestHost".equals(candidateText)) {
                temporaryText = computeStringItem(parentIndex, characterArray);
            } else if ("NestMembers".equals(candidateText)) {
                processedIndex = parentIndex;
            } else if ("PermittedSubclasses".equals(candidateText)) {
                resolvedIndex = parentIndex;
            } else if ("Signature".equals(candidateText)) {
                alternateText = computeStringResult(parentIndex, characterArray);
            } else if ("RuntimeVisibleAnnotations".equals(candidateText)) {
                temporaryIndex = parentIndex;
            } else if ("RuntimeVisibleTypeAnnotations".equals(candidateText)) {
                sourceIndex = parentIndex;
            } else if ("Deprecated".equals(candidateText)) {
                readIndex |= OpcodeCategoryTable.VALUE_131072;
            } else if ("Synthetic".equals(candidateText)) {
                readIndex |= 4096;
            } else if ("SourceDebugExtension".equals(candidateText)) {
                if (childIndex > this.rawClassBytes.length - parentIndex) {
                    throw new IllegalArgumentException();
                }
                additionalText = computeString(parentIndex, childIndex, new char[childIndex]);
            } else if ("RuntimeInvisibleAnnotations".equals(candidateText)) {
                candidateIndex = parentIndex;
            } else if ("RuntimeInvisibleTypeAnnotations".equals(candidateText)) {
                targetIndex = parentIndex;
            } else if ("Record".equals(candidateText)) {
                fallbackIndex = parentIndex;
                readIndex |= 65536;
            } else if ("Module".equals(candidateText)) {
                resultIndex = parentIndex;
            } else if ("ModuleMainClass".equals(candidateText)) {
                workingText = computeStringItem(parentIndex, characterArray);
            } else if ("ModulePackages".equals(candidateText)) {
                pendingIndex = parentIndex;
            } else if (!"BootstrapMethods".equals(candidateText)) {
                NamedAttributeChain computedNamedAttributeChain = computeNamedAttributeChain(c179Arr, candidateText, parentIndex, childIndex, characterArray, -1, null);
                computedNamedAttributeChain.namedAttributeChain = secondaryNamedAttributeChain;
                secondaryNamedAttributeChain = computedNamedAttributeChain;
            }
            outerIndex--;
            spareIndex = parentIndex + childIndex;
            finalIndex = outerIndex;
        }
        secondaryAbstractClassVisitor.beginClass(convertValueToValueItem(this.intsValue[1] - 7), readIndex, text, alternateText, computedText, interfaceNames);
        if ((index & 2) == 0 && (auxiliaryText != null || additionalText != null)) {
            secondaryAbstractClassVisitor.setSourceFile(auxiliaryText, additionalText);
        }
        if (resultIndex != 0) {
            processAbstractClassVisitor(secondaryAbstractClassVisitor, secondaryParsedClassInfo, resultIndex, pendingIndex, workingText);
        }
        if (temporaryText != null) {
            secondaryAbstractClassVisitor.setNestHost(temporaryText);
        }
        if (workingIndex != 0) {
            String sourceText = computeStringItem(workingIndex, characterArray);
            int originalIndex = readUnsignedShort(workingIndex + 2);
            secondaryAbstractClassVisitor.setEnclosingMethod(sourceText, originalIndex == 0 ? null : computeStringResult(this.intsValue[originalIndex], characterArray), originalIndex == 0 ? null : computeStringResult(this.intsValue[originalIndex] + 2, characterArray));
        }
        if (temporaryIndex != 0) {
            int replacementIndex = readUnsignedShort(temporaryIndex);
            int primaryIndex = temporaryIndex + 2;
            while (true) {
                int supportingIndex = primaryIndex;
                int deferredIndex = replacementIndex;
                replacementIndex--;
                if (deferredIndex <= 0) {
                    break;
                } else {
                    primaryIndex = computeValue(secondaryAbstractClassVisitor.addAnnotation(computeStringResult(supportingIndex, characterArray), true), supportingIndex + 2, true, characterArray);
                }
            }
        }
        if (candidateIndex != 0) {
            int selectedIndex = readUnsignedShort(candidateIndex);
            int lookupIndex = candidateIndex + 2;
            while (true) {
                int savedIndex = lookupIndex;
                int secondaryAlternateIndex = selectedIndex;
                selectedIndex--;
                if (secondaryAlternateIndex <= 0) {
                    break;
                } else {
                    lookupIndex = computeValue(secondaryAbstractClassVisitor.addAnnotation(computeStringResult(savedIndex, characterArray), false), savedIndex + 2, true, characterArray);
                }
            }
        }
        if (sourceIndex != 0) {
            int readOutputIndex = readUnsignedShort(sourceIndex);
            int outputSecondaryIndex = sourceIndex + 2;
            while (true) {
                int secondaryAuxiliaryIndex = outputSecondaryIndex;
                int secondaryAdditionalIndex = readOutputIndex;
                readOutputIndex--;
                if (secondaryAdditionalIndex <= 0) {
                    break;
                }
                int secondaryWorkingIndex = setTypePath(secondaryParsedClassInfo, secondaryAuxiliaryIndex);
                outputSecondaryIndex = computeValue(secondaryAbstractClassVisitor.addTypeAnnotation(secondaryParsedClassInfo.valueTable, secondaryParsedClassInfo.typePath, computeStringResult(secondaryWorkingIndex, characterArray), true), secondaryWorkingIndex + 2, true, characterArray);
            }
        }
        if (targetIndex != 0) {
            int readSecondaryIndex = readUnsignedShort(targetIndex);
            int outputAlternateIndex = targetIndex + 2;
            while (true) {
                int secondaryTemporaryIndex = outputAlternateIndex;
                int secondaryCandidateIndex = readSecondaryIndex;
                readSecondaryIndex--;
                if (secondaryCandidateIndex <= 0) {
                    break;
                }
                int secondarySourceIndex = setTypePath(secondaryParsedClassInfo, secondaryTemporaryIndex);
                outputAlternateIndex = computeValue(secondaryAbstractClassVisitor.addTypeAnnotation(secondaryParsedClassInfo.valueTable, secondaryParsedClassInfo.typePath, computeStringResult(secondarySourceIndex, characterArray), false), secondarySourceIndex + 2, true, characterArray);
            }
        }
        NamedAttributeChain alternateNamedAttributeChain = secondaryNamedAttributeChain;
        while (alternateNamedAttributeChain != null) {
            NamedAttributeChain auxiliaryNamedAttributeChain = secondaryNamedAttributeChain;
            NamedAttributeChain additionalNamedAttributeChain = auxiliaryNamedAttributeChain.namedAttributeChain;
            auxiliaryNamedAttributeChain.namedAttributeChain = null;
            alternateNamedAttributeChain = additionalNamedAttributeChain;
            secondaryAbstractClassVisitor.addTypeReference(secondaryNamedAttributeChain);
            secondaryNamedAttributeChain = alternateNamedAttributeChain;
        }
        if (processedIndex != 0) {
            int readAlternateIndex = readUnsignedShort(processedIndex);
            int outputAuxiliaryIndex = processedIndex + 2;
            while (true) {
                int secondaryTargetIndex = readAlternateIndex;
                readAlternateIndex--;
                if (secondaryTargetIndex <= 0) {
                    break;
                }
                int secondaryResultIndex = outputAuxiliaryIndex;
                outputAuxiliaryIndex += 2;
                secondaryAbstractClassVisitor.addNestMember(computeStringItem(secondaryResultIndex, characterArray));
            }
        }
        if (resolvedIndex != 0) {
            int readAuxiliaryIndex = readUnsignedShort(resolvedIndex);
            int outputAdditionalIndex = resolvedIndex + 2;
            while (true) {
                int secondaryPendingIndex = readAuxiliaryIndex;
                readAuxiliaryIndex--;
                if (secondaryPendingIndex <= 0) {
                    break;
                }
                int secondaryProcessedIndex = outputAdditionalIndex;
                outputAdditionalIndex += 2;
                secondaryAbstractClassVisitor.addPermittedSubclass(computeStringItem(secondaryProcessedIndex, characterArray));
            }
        }
        if (additionalIndex != 0) {
            int readAdditionalIndex = readUnsignedShort(additionalIndex);
            int secondaryResolvedIndex = additionalIndex + 2;
            while (true) {
                int secondaryFallbackIndex = readAdditionalIndex;
                readAdditionalIndex--;
                if (secondaryFallbackIndex <= 0) {
                    break;
                }
                String targetText = computeStringItem(secondaryResolvedIndex, characterArray);
                String resultText = computeStringItem(secondaryResolvedIndex + 2, characterArray);
                String pendingText = computeStringResult(secondaryResolvedIndex + 4, characterArray);
                int secondaryBackupIndex = secondaryResolvedIndex;
                secondaryResolvedIndex += 8;
                secondaryAbstractClassVisitor.addInnerClass(targetText, resultText, pendingText, readUnsignedShort(secondaryBackupIndex + 6));
            }
        }
        if (fallbackIndex != 0) {
            int secondarySpareIndex = fallbackIndex;
            int secondaryFinalIndex = fallbackIndex + 2;
            int readWorkingIndex = readUnsignedShort(secondarySpareIndex);
            while (true) {
                int secondaryOuterIndex = readWorkingIndex;
                readWorkingIndex--;
                if (secondaryOuterIndex <= 0) {
                    break;
                } else {
                    secondaryFinalIndex = setNamedAttributeChain(secondaryAbstractClassVisitor, secondaryParsedClassInfo, secondaryFinalIndex);
                }
            }
        }
        int secondaryInnerIndex = alternateIndex;
        int secondaryParentIndex = alternateIndex + 2;
        int readTemporaryIndex = readUnsignedShort(secondaryInnerIndex);
        while (true) {
            int secondaryChildIndex = readTemporaryIndex;
            readTemporaryIndex--;
            if (secondaryChildIndex <= 0) {
                break;
            } else {
                secondaryParentIndex = setNamedAttributeChainEntry(secondaryAbstractClassVisitor, secondaryParsedClassInfo, secondaryParentIndex);
            }
        }
        int secondaryOriginalIndex = secondaryParentIndex;
        int secondaryReplacementIndex = secondaryParentIndex + 2;
        int readCandidateIndex = readUnsignedShort(secondaryOriginalIndex);
        while (true) {
            int secondaryPrimaryIndex = readCandidateIndex;
            readCandidateIndex--;
            if (secondaryPrimaryIndex <= 0) {
                secondaryAbstractClassVisitor.execute();
                return;
            }
            secondaryReplacementIndex = setNamedAttributeChainValue(secondaryAbstractClassVisitor, secondaryParsedClassInfo, secondaryReplacementIndex);
        }
    }

    public static byte[] computeBytes(InputStream inputStream, boolean condition) {
        if (inputStream == null) {
            throw BytecodeParser.<RuntimeException>sneakyThrow(new IOException("Class not found"));
        }
        int bufferSize = convertInputStreamToValue(inputStream);
        // Keep the restored reader's cleanup on a read failure, but do not
        // retry a failed close or silently discard its exception.
        try (InputStream closeableInput = condition ? inputStream : null;
                ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[bufferSize];
            int reads = 0;
            int length;
            while ((length = inputStream.read(buffer, 0, bufferSize)) != -1) {
                reads++;
                output.write(buffer, 0, length);
            }
            output.flush();
            return reads == 1 ? buffer : output.toByteArray();
        } catch (Throwable failure) {
            throw BytecodeParser.<RuntimeException>sneakyThrow(failure);
        }
    }

    public static int convertInputStreamToValue(InputStream inputStream) {
        try {
            int available = inputStream.available();
            if (available < 256) {
                return 4096;
            }
            return Math.min(available, 1048576);
        } catch (IOException iOException) {
            throw BytecodeParser.<RuntimeException>sneakyThrow(iOException);
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }


    public BytecodeParser(byte[] alternateBArr, int alternateIndex, boolean condition) {
        int auxiliaryIndex;
        this.rawClassBytes = alternateBArr;
        this.bytes = alternateBArr;
        if (condition && convertValueToValue(alternateIndex + 6) > 71) {
            throw new IllegalArgumentException(convertValueToString(convertValueToValue(alternateIndex + 6)));
        }
        int readIndex = readUnsignedShort(alternateIndex + 8);
        this.intsValue = new int[readIndex];
        this.strings = new String[readIndex];
        int additionalIndex = 1;
        int indexValueValue = alternateIndex + 10;
        int secondaryValue = 0;
        boolean secondaryCondition = false;
        boolean outputCondition = false;
        while (additionalIndex < readIndex) {
            this.intsValue[additionalIndex] = indexValueValue + 1;
            additionalIndex++;
            switch (alternateBArr[indexValueValue]) {
                case 1:
                    int workingIndex = 3 + readUnsignedShort(indexValueValue + 1);
                    auxiliaryIndex = workingIndex;
                    if (workingIndex > secondaryValue) {
                        secondaryValue = auxiliaryIndex;
                    }
                    break;
                case 2:
                case 13:
                case 14:
                default:
                    throw new IllegalArgumentException();
                case 3:
                case 4:
                case 9:
                case 10:
                case 11:
                case 12:
                    auxiliaryIndex = 5;
                    break;
                case 5:
                case 6:
                    additionalIndex++;
                    auxiliaryIndex = 9;
                    break;
                case 7:
                case 8:
                case 16:
                case 19:
                case 20:
                    auxiliaryIndex = 3;
                    break;
                case 15:
                    auxiliaryIndex = 4;
                    break;
                case 17:
                    auxiliaryIndex = 5;
                    secondaryCondition = true;
                    outputCondition = true;
                    break;
                case 18:
                    auxiliaryIndex = 5;
                    secondaryCondition = true;
                    break;
            }
            indexValueValue += auxiliaryIndex;
        }
        boolean alternateCondition = outputCondition;
        this.value = secondaryValue;
        this.valueValue = indexValueValue;
        this.invokeDynamicCallSites = alternateCondition ? new InvokeDynamicCallSite[readIndex] : null;
        this.ints = secondaryCondition ? convertValueToInts(secondaryValue) : null;
    }

    public void processAbstractClassVisitor(AbstractClassVisitor secondaryAbstractClassVisitor, ClassFileParseState secondaryParsedClassInfo, int index, int secondaryIndex, String text) {
        char[] characterArray = secondaryParsedClassInfo.chars;
        String computedText = computeString(index, characterArray);
        int readIndex = readUnsignedShort(index + 2);
        int alternateIndex = index + 4;
        int auxiliaryIndex = index + 6;
        ModuleVisitor moduleVisitor = secondaryAbstractClassVisitor.setModuleWriter(computedText, readIndex, computeStringResult(alternateIndex, characterArray));
        if (moduleVisitor == null) {
            return;
        }
        if (text != null) {
            moduleVisitor.setValueMap(text);
        }
        if (secondaryIndex != 0) {
            int outputIndex = readUnsignedShort(secondaryIndex);
            int additionalIndex = secondaryIndex + 2;
            while (true) {
                int workingIndex = outputIndex;
                outputIndex--;
                if (workingIndex <= 0) {
                    break;
                }
                int temporaryIndex = additionalIndex;
                additionalIndex += 2;
                moduleVisitor.processString(computeStringValue(temporaryIndex, characterArray));
            }
        }
        int candidateIndex = auxiliaryIndex + 2;
        int sourceIndex = readUnsignedShort(auxiliaryIndex);
        int targetIndex = sourceIndex;
        while (true) {
            sourceIndex--;
            if (targetIndex <= 0) {
                break;
            }
            String secondaryText = computeString(candidateIndex, characterArray);
            int resultIndex = readUnsignedShort(candidateIndex + 2);
            int pendingIndex = candidateIndex + 4;
            candidateIndex += 6;
            String alternateText = computeStringResult(pendingIndex, characterArray);
            targetIndex = sourceIndex;
            moduleVisitor.processString(secondaryText, resultIndex, alternateText);
        }
        int processedIndex = candidateIndex;
        int resolvedIndex = candidateIndex + 2;
        int fallbackIndex = readUnsignedShort(processedIndex);
        while (true) {
            int backupIndex = fallbackIndex;
            fallbackIndex--;
            if (backupIndex <= 0) {
                break;
            }
            String auxiliaryText = computeStringValue(resolvedIndex, characterArray);
            int spareIndex = readUnsignedShort(resolvedIndex + 2);
            int finalIndex = resolvedIndex;
            resolvedIndex += 6;
            int outerIndex = readUnsignedShort(finalIndex + 4);
            String[] moduleNames = null;
            if (outerIndex != 0) {
                moduleNames = new String[outerIndex];
                int innerIndex = 0;
                int parentIndex = 0;
                while (innerIndex < outerIndex) {
                    String additionalText = computeString(resolvedIndex, characterArray);
                    resolvedIndex += 2;
                    moduleNames[parentIndex] = additionalText;
                    parentIndex++;
                    innerIndex = parentIndex;
                }
            }
            moduleVisitor.processString(auxiliaryText, spareIndex, moduleNames);
        }
        int childIndex = resolvedIndex;
        int originalIndex = resolvedIndex + 2;
        int replacementIndex = readUnsignedShort(childIndex);
        while (true) {
            int primaryIndex = replacementIndex;
            replacementIndex--;
            if (primaryIndex <= 0) {
                break;
            }
            String workingText = computeStringValue(originalIndex, characterArray);
            int supportingIndex = readUnsignedShort(originalIndex + 2);
            int deferredIndex = originalIndex;
            originalIndex += 6;
            int selectedIndex = readUnsignedShort(deferredIndex + 4);
            String[] secondaryTextArray = null;
            if (selectedIndex != 0) {
                secondaryTextArray = new String[selectedIndex];
                int lookupIndex = 0;
                int savedIndex = 0;
                while (lookupIndex < selectedIndex) {
                    String temporaryText = computeString(originalIndex, characterArray);
                    originalIndex += 2;
                    secondaryTextArray[savedIndex] = temporaryText;
                    savedIndex++;
                    lookupIndex = savedIndex;
                }
            }
            moduleVisitor.processStringValue(workingText, supportingIndex, secondaryTextArray);
        }
        int secondaryAlternateIndex = originalIndex;
        int outputSecondaryIndex = originalIndex + 2;
        int readOutputIndex = readUnsignedShort(secondaryAlternateIndex);
        while (true) {
            int secondaryAuxiliaryIndex = readOutputIndex;
            readOutputIndex--;
            if (secondaryAuxiliaryIndex <= 0) {
                break;
            }
            int secondaryAdditionalIndex = outputSecondaryIndex;
            outputSecondaryIndex += 2;
            moduleVisitor.processStringVoid(computeStringItem(secondaryAdditionalIndex, characterArray));
        }
        int secondaryWorkingIndex = outputSecondaryIndex;
        int secondaryTemporaryIndex = outputSecondaryIndex + 2;
        int readSecondaryIndex = readUnsignedShort(secondaryWorkingIndex);
        while (readSecondaryIndex-- > 0) {
                String candidateText = computeStringItem(secondaryTemporaryIndex, characterArray);
                int secondaryCandidateIndex = secondaryTemporaryIndex;
                secondaryTemporaryIndex += 4;
                int readAlternateIndex = readUnsignedShort(secondaryCandidateIndex + 2);
                String[] alternateTextArray = new String[readAlternateIndex];
                int outputAlternateIndex = 0;
                int secondarySourceIndex = 0;
                while (outputAlternateIndex < readAlternateIndex) {
                    String sourceText = computeStringItem(secondaryTemporaryIndex, characterArray);
                    secondaryTemporaryIndex += 2;
                    alternateTextArray[secondarySourceIndex] = sourceText;
                    secondarySourceIndex++;
                    outputAlternateIndex = secondarySourceIndex;
                }
                moduleVisitor.processString(candidateText, alternateTextArray);
        }
        moduleVisitor.execute();
        return;
    }

    public int setNamedAttributeChain(AbstractClassVisitor alternateAbstractClassVisitor, ClassFileParseState alternateParsedClassInfo, int secondarySupportingIndex) {
        char[] secondaryCharacterArray = alternateParsedClassInfo.chars;
        String processedText = computeStringResult(secondarySupportingIndex, secondaryCharacterArray);
        int secondaryDeferredIndex = secondarySupportingIndex + 2;
        int secondarySelectedIndex = secondarySupportingIndex + 4;
        String resolvedText = computeStringResult(secondaryDeferredIndex, secondaryCharacterArray);
        String fallbackText = null;
        int secondaryLookupIndex = 0;
        int secondarySavedIndex = 0;
        int alternateSecondaryIndex = 0;
        int alternateAuxiliaryIndex = 0;
        NamedAttributeChain workingNamedAttributeChain = null;
        int resultSecondaryIndex = secondarySelectedIndex + 2;
        int readSourceIndex = readUnsignedShort(secondarySelectedIndex);
        while (true) {
            int alternateAdditionalIndex = readSourceIndex;
            readSourceIndex--;
            if (alternateAdditionalIndex <= 0) {
                break;
            }
            String backupText = computeStringResult(resultSecondaryIndex, secondaryCharacterArray);
            int alternateWorkingIndex = resultSecondaryIndex;
            int alternateTemporaryIndex = resultSecondaryIndex + 6;
            int alternateCandidateIndex = convertValueToValueItem(alternateWorkingIndex + 2);
            if ("Signature".equals(backupText)) {
                fallbackText = computeStringResult(alternateTemporaryIndex, secondaryCharacterArray);
            } else if ("RuntimeVisibleAnnotations".equals(backupText)) {
                secondaryLookupIndex = alternateTemporaryIndex;
            } else if ("RuntimeVisibleTypeAnnotations".equals(backupText)) {
                alternateSecondaryIndex = alternateTemporaryIndex;
            } else if ("RuntimeInvisibleAnnotations".equals(backupText)) {
                secondarySavedIndex = alternateTemporaryIndex;
            } else if ("RuntimeInvisibleTypeAnnotations".equals(backupText)) {
                alternateAuxiliaryIndex = alternateTemporaryIndex;
            } else {
                NamedAttributeChain temporaryNamedAttributeChain = computeNamedAttributeChain(alternateParsedClassInfo.namedAttributeChains, backupText, alternateTemporaryIndex, alternateCandidateIndex, secondaryCharacterArray, -1, null);
                temporaryNamedAttributeChain.namedAttributeChain = workingNamedAttributeChain;
                workingNamedAttributeChain = temporaryNamedAttributeChain;
            }
            resultSecondaryIndex = alternateTemporaryIndex + alternateCandidateIndex;
        }
        FieldVisitorBase secondaryFieldVisitorBase = alternateAbstractClassVisitor.addRecordComponent(processedText, resolvedText, fallbackText);
        if (secondaryFieldVisitorBase == null) {
            return resultSecondaryIndex;
        }
        if (secondaryLookupIndex != 0) {
            int readTargetIndex = readUnsignedShort(secondaryLookupIndex);
            int outputWorkingIndex = secondaryLookupIndex + 2;
            while (true) {
                int alternateSourceIndex = outputWorkingIndex;
                int alternateTargetIndex = readTargetIndex;
                readTargetIndex--;
                if (alternateTargetIndex <= 0) {
                    break;
                }
                outputWorkingIndex = computeValue(secondaryFieldVisitorBase.setAnnotationWriterNode(computeStringResult(alternateSourceIndex, secondaryCharacterArray), true), alternateSourceIndex + 2, true, secondaryCharacterArray);
            }
        }
        if (secondarySavedIndex != 0) {
            int readResultIndex = readUnsignedShort(secondarySavedIndex);
            int outputTemporaryIndex = secondarySavedIndex + 2;
            while (true) {
                int alternateResultIndex = outputTemporaryIndex;
                int alternatePendingIndex = readResultIndex;
                readResultIndex--;
                if (alternatePendingIndex <= 0) {
                    break;
                }
                outputTemporaryIndex = computeValue(secondaryFieldVisitorBase.setAnnotationWriterNode(computeStringResult(alternateResultIndex, secondaryCharacterArray), false), alternateResultIndex + 2, true, secondaryCharacterArray);
            }
        }
        if (alternateSecondaryIndex != 0) {
            int readPendingIndex = readUnsignedShort(alternateSecondaryIndex);
            int outputCandidateIndex = alternateSecondaryIndex + 2;
            while (true) {
                int alternateProcessedIndex = outputCandidateIndex;
                int alternateResolvedIndex = readPendingIndex;
                readPendingIndex--;
                if (alternateResolvedIndex <= 0) {
                    break;
                }
                int alternateFallbackIndex = setTypePath(alternateParsedClassInfo, alternateProcessedIndex);
                outputCandidateIndex = computeValue(secondaryFieldVisitorBase.visitTypeAnnotation(alternateParsedClassInfo.valueTable, alternateParsedClassInfo.typePath, computeStringResult(alternateFallbackIndex, secondaryCharacterArray), true), alternateFallbackIndex + 2, true, secondaryCharacterArray);
            }
        }
        if (alternateAuxiliaryIndex != 0) {
            int readProcessedIndex = readUnsignedShort(alternateAuxiliaryIndex);
            int outputSourceIndex = alternateAuxiliaryIndex + 2;
            while (true) {
                int alternateBackupIndex = outputSourceIndex;
                int alternateSpareIndex = readProcessedIndex;
                readProcessedIndex--;
                if (alternateSpareIndex <= 0) {
                    break;
                }
                int alternateFinalIndex = setTypePath(alternateParsedClassInfo, alternateBackupIndex);
                outputSourceIndex = computeValue(secondaryFieldVisitorBase.visitTypeAnnotation(alternateParsedClassInfo.valueTable, alternateParsedClassInfo.typePath, computeStringResult(alternateFinalIndex, secondaryCharacterArray), false), alternateFinalIndex + 2, true, secondaryCharacterArray);
            }
        }
        NamedAttributeChain candidateNamedAttributeChain = workingNamedAttributeChain;
        while (candidateNamedAttributeChain != null) {
            NamedAttributeChain sourceNamedAttributeChain = workingNamedAttributeChain;
            NamedAttributeChain targetNamedAttributeChain = sourceNamedAttributeChain.namedAttributeChain;
            sourceNamedAttributeChain.namedAttributeChain = null;
            candidateNamedAttributeChain = targetNamedAttributeChain;
            secondaryFieldVisitorBase.visitAttribute(workingNamedAttributeChain);
            workingNamedAttributeChain = candidateNamedAttributeChain;
        }
        secondaryFieldVisitorBase.visitEnd();
        return resultSecondaryIndex;
    }

    public int setNamedAttributeChainValue(AbstractClassVisitor secondaryAbstractClassVisitor, ClassFileParseState secondaryParsedClassInfo, int index) {
        char[] characterArray = secondaryParsedClassInfo.chars;
        secondaryParsedClassInfo.valueValue = readUnsignedShort(index);
        secondaryParsedClassInfo.string = computeStringResult(index + 2, characterArray);
        int secondaryIndex = index + 6;
        secondaryParsedClassInfo.stringValue = computeStringResult(index + 4, characterArray);
        int alternateIndex = 0;
        int auxiliaryIndex = 0;
        String[] exceptionNames = null;
        boolean condition = false;
        int additionalIndex = 0;
        int workingIndex = 0;
        int temporaryIndex = 0;
        int candidateIndex = 0;
        int sourceIndex = 0;
        int targetIndex = 0;
        int resultIndex = 0;
        int pendingIndex = 0;
        int processedIndex = 0;
        NamedAttributeChain secondaryNamedAttributeChain = null;
        int resolvedIndex = secondaryIndex + 2;
        int readIndex = readUnsignedShort(secondaryIndex);
        while (true) {
            int fallbackIndex = readIndex;
            readIndex--;
            if (fallbackIndex <= 0) {
                break;
            }
            String text = computeStringResult(resolvedIndex, characterArray);
            int backupIndex = resolvedIndex;
            int spareIndex = resolvedIndex + 6;
            int finalIndex = convertValueToValueItem(backupIndex + 2);
            if ("Code".equals(text)) {
                if ((secondaryParsedClassInfo.valueList & 1) == 0) {
                    alternateIndex = spareIndex;
                }
            } else if ("Exceptions".equals(text)) {
                auxiliaryIndex = spareIndex;
                exceptionNames = new String[readUnsignedShort(auxiliaryIndex)];
                int outerIndex = auxiliaryIndex + 2;
                int outputIndex = 0;
                int innerIndex = 0;
                while (outputIndex < exceptionNames.length) {
                    String computedText = computeStringItem(outerIndex, characterArray);
                    outerIndex += 2;
                    exceptionNames[innerIndex] = computedText;
                    innerIndex++;
                    outputIndex = innerIndex;
                }
            } else if ("Signature".equals(text)) {
                additionalIndex = readUnsignedShort(spareIndex);
            } else if ("Deprecated".equals(text)) {
                secondaryParsedClassInfo.valueValue |= OpcodeCategoryTable.VALUE_131072;
            } else if ("RuntimeVisibleAnnotations".equals(text)) {
                workingIndex = spareIndex;
            } else if ("RuntimeVisibleTypeAnnotations".equals(text)) {
                targetIndex = spareIndex;
            } else if ("AnnotationDefault".equals(text)) {
                pendingIndex = spareIndex;
            } else if ("Synthetic".equals(text)) {
                condition = true;
                secondaryParsedClassInfo.valueValue |= 4096;
            } else if ("RuntimeInvisibleAnnotations".equals(text)) {
                temporaryIndex = spareIndex;
            } else if ("RuntimeInvisibleTypeAnnotations".equals(text)) {
                resultIndex = spareIndex;
            } else if ("RuntimeVisibleParameterAnnotations".equals(text)) {
                candidateIndex = spareIndex;
            } else if ("RuntimeInvisibleParameterAnnotations".equals(text)) {
                sourceIndex = spareIndex;
            } else if ("MethodParameters".equals(text)) {
                processedIndex = spareIndex;
            } else {
                NamedAttributeChain computedNamedAttributeChain = computeNamedAttributeChain(secondaryParsedClassInfo.namedAttributeChains, text, spareIndex, finalIndex, characterArray, -1, null);
                computedNamedAttributeChain.namedAttributeChain = secondaryNamedAttributeChain;
                secondaryNamedAttributeChain = computedNamedAttributeChain;
            }
            resolvedIndex = spareIndex + finalIndex;
        }
        MethodVisitorBase secondaryMethodVisitorBase = secondaryAbstractClassVisitor.addMethod(secondaryParsedClassInfo.valueValue, secondaryParsedClassInfo.string, secondaryParsedClassInfo.stringValue, additionalIndex == 0 ? null : computeStringNode(additionalIndex, characterArray), exceptionNames);
        if (secondaryMethodVisitorBase == null) {
            return resolvedIndex;
        }
        if (secondaryMethodVisitorBase instanceof MethodWriter) {
            MethodWriter methodWriter = (MethodWriter) secondaryMethodVisitorBase;
            if (methodWriter.checkClassFileParser(this, condition, (secondaryParsedClassInfo.valueValue & OpcodeCategoryTable.VALUE_131072) != 0, readUnsignedShort(index + 4), additionalIndex, auxiliaryIndex)) {
                int parentIndex = resolvedIndex;
                methodWriter.setValueCurrent(index, parentIndex - index);
                return parentIndex;
            }
        }
        if (processedIndex != 0 && (secondaryParsedClassInfo.valueList & 2) == 0) {
            int childIndex = readUnsignedByte(processedIndex);
            int originalIndex = processedIndex + 1;
            while (true) {
                int replacementIndex = childIndex;
                childIndex--;
                if (replacementIndex <= 0) {
                    break;
                }
                String secondaryText = computeStringResult(originalIndex, characterArray);
                int primaryIndex = originalIndex;
                originalIndex += 4;
                secondaryMethodVisitorBase.setClassFileByteBuffer(secondaryText, readUnsignedShort(primaryIndex + 2));
            }
        }
        if (pendingIndex != 0) {
            AsmAnnotationVisitor annotationVisitorBase = secondaryMethodVisitorBase.getAnnotationVisitorBase2();
            computeValue(annotationVisitorBase, pendingIndex, null, characterArray);
            if (annotationVisitorBase != null) {
                annotationVisitorBase.visitEnd();
            }
        }
        if (workingIndex != 0) {
            int supportingIndex = readUnsignedShort(workingIndex);
            int deferredIndex = workingIndex + 2;
            while (true) {
                int selectedIndex = deferredIndex;
                int lookupIndex = supportingIndex;
                supportingIndex--;
                if (lookupIndex <= 0) {
                    break;
                }
                deferredIndex = computeValue(secondaryMethodVisitorBase.setAnnotationWriterNode(computeStringResult(selectedIndex, characterArray), true), selectedIndex + 2, true, characterArray);
            }
        }
        if (temporaryIndex != 0) {
            int savedIndex = readUnsignedShort(temporaryIndex);
            int outputSecondaryIndex = temporaryIndex + 2;
            while (true) {
                int secondaryAlternateIndex = outputSecondaryIndex;
                int secondaryAuxiliaryIndex = savedIndex;
                savedIndex--;
                if (secondaryAuxiliaryIndex <= 0) {
                    break;
                }
                outputSecondaryIndex = computeValue(secondaryMethodVisitorBase.setAnnotationWriterNode(computeStringResult(secondaryAlternateIndex, characterArray), false), secondaryAlternateIndex + 2, true, characterArray);
            }
        }
        if (targetIndex != 0) {
            int readOutputIndex = readUnsignedShort(targetIndex);
            int outputAlternateIndex = targetIndex + 2;
            while (true) {
                int secondaryAdditionalIndex = outputAlternateIndex;
                int secondaryWorkingIndex = readOutputIndex;
                readOutputIndex--;
                if (secondaryWorkingIndex <= 0) {
                    break;
                }
                int secondaryTemporaryIndex = setTypePath(secondaryParsedClassInfo, secondaryAdditionalIndex);
                outputAlternateIndex = computeValue(secondaryMethodVisitorBase.setAnnotationWriterItem(secondaryParsedClassInfo.valueTable, secondaryParsedClassInfo.typePath, computeStringResult(secondaryTemporaryIndex, characterArray), true), secondaryTemporaryIndex + 2, true, characterArray);
            }
        }
        if (resultIndex != 0) {
            int readSecondaryIndex = readUnsignedShort(resultIndex);
            int outputAuxiliaryIndex = resultIndex + 2;
            while (true) {
                int secondaryCandidateIndex = outputAuxiliaryIndex;
                int secondarySourceIndex = readSecondaryIndex;
                readSecondaryIndex--;
                if (secondarySourceIndex <= 0) {
                    break;
                }
                int secondaryTargetIndex = setTypePath(secondaryParsedClassInfo, secondaryCandidateIndex);
                outputAuxiliaryIndex = computeValue(secondaryMethodVisitorBase.setAnnotationWriterItem(secondaryParsedClassInfo.valueTable, secondaryParsedClassInfo.typePath, computeStringResult(secondaryTargetIndex, characterArray), false), secondaryTargetIndex + 2, true, characterArray);
            }
        }
        if (candidateIndex != 0) {
            processMethodVisitorBase(secondaryMethodVisitorBase, secondaryParsedClassInfo, candidateIndex, true);
        }
        if (sourceIndex != 0) {
            processMethodVisitorBase(secondaryMethodVisitorBase, secondaryParsedClassInfo, sourceIndex, false);
        }
        NamedAttributeChain alternateNamedAttributeChain = secondaryNamedAttributeChain;
        while (alternateNamedAttributeChain != null) {
            NamedAttributeChain auxiliaryNamedAttributeChain = secondaryNamedAttributeChain;
            NamedAttributeChain additionalNamedAttributeChain = auxiliaryNamedAttributeChain.namedAttributeChain;
            auxiliaryNamedAttributeChain.namedAttributeChain = null;
            alternateNamedAttributeChain = additionalNamedAttributeChain;
            secondaryMethodVisitorBase.setNamedAttributeChainValue(secondaryNamedAttributeChain);
            secondaryNamedAttributeChain = alternateNamedAttributeChain;
        }
        if (alternateIndex != 0) {
            secondaryMethodVisitorBase.execute();
            setNamedAttributeChain(secondaryMethodVisitorBase, secondaryParsedClassInfo, alternateIndex);
        }
        secondaryMethodVisitorBase.executeValue();
        return resolvedIndex;
    }

    
    
    public void setNamedAttributeChain(MethodVisitorBase secondaryMethodVisitorBase, ClassFileParseState auxiliaryParsedClassInfo, int alternateOuterIndex) {
        int outputTargetIndex;
        int alternateInnerIndex;
        byte[] secondaryBArr = this.rawClassBytes;
        char[] alternateCharacterArray = auxiliaryParsedClassInfo.chars;
        int readResolvedIndex = readUnsignedShort(alternateOuterIndex);
        int readFallbackIndex = readUnsignedShort(alternateOuterIndex + 2);
        int codeStart = alternateOuterIndex + 8;
        int alternateParentIndex = convertValueToValueItem(alternateOuterIndex + 4);
        if (alternateParentIndex > this.rawClassBytes.length - codeStart) {
            throw new IllegalArgumentException();
        }
        int codeEnd = codeStart + alternateParentIndex;
        InstructionNode[] c093Arr = new InstructionNode[alternateParentIndex + 1];
        auxiliaryParsedClassInfo.instructionNodesValue = c093Arr;
        int alternateChildIndex = codeStart;
        while (alternateChildIndex < codeEnd) {
            // 字节码 95:iload_0 / 96:iload 10 / 98:isub —— 当前偏移减循环起始偏移(=参数 i+8)，即代码数组内的相对偏移
            int alternateOriginalIndex = alternateChildIndex - codeStart;
            switch (secondaryBArr[alternateChildIndex] & 255) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                case 76:
                case 77:
                case 78:
                case 79:
                case 80:
                case 81:
                case 82:
                case 83:
                case 84:
                case 85:
                case 86:
                case 87:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                case 105:
                case 106:
                case 107:
                case 108:
                case 109:
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                case 115:
                case 116:
                case 117:
                case 118:
                case 119:
                case 120:
                case 121:
                case 122:
                case 123:
                case 124:
                case 125:
                case 126:
                case 127:
                case 128:
                case 129:
                case 130:
                case 131:
                case 133:
                case 134:
                case 135:
                case 136:
                case 137:
                case 138:
                case 139:
                case 140:
                case 141:
                case 142:
                case 143:
                case 144:
                case 145:
                case 146:
                case 147:
                case 148:
                case 149:
                case 150:
                case 151:
                case 152:
                case 172:
                case 173:
                case 174:
                case 175:
                case 176:
                case 177:
                case 190:
                case 191:
                case 194:
                case 195:
                    alternateChildIndex++;
                    break;
                case 16:
                case 18:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 169:
                case 188:
                    alternateChildIndex += 2;
                    break;
                case 17:
                case 19:
                case 20:
                case 132:
                case 178:
                case 179:
                case 180:
                case 181:
                case 182:
                case 183:
                case 184:
                case 187:
                case 189:
                case 192:
                case 193:
                    alternateChildIndex += 3;
                    break;
                case 153:
                case 154:
                case 155:
                case 156:
                case 157:
                case 158:
                case 159:
                case 160:
                case 161:
                case 162:
                case 163:
                case 164:
                case 165:
                case 166:
                case 167:
                case 168:
                case 198:
                case 199:
                    int alternateReplacementIndex = convertValueToValue(alternateChildIndex + 1);
                    alternateChildIndex += 3;
                    setValueItem(alternateOriginalIndex + alternateReplacementIndex, c093Arr);
                    break;
                case 170:
                    int alternatePrimaryIndex = alternateChildIndex + (4 - (alternateOriginalIndex & 3));
                    setValueItem(alternateOriginalIndex + convertValueToValueItem(alternatePrimaryIndex), c093Arr);
                    int alternateSupportingIndex = convertValueToValueItem(alternatePrimaryIndex + 8) - convertValueToValueItem(alternatePrimaryIndex + 4);
                    alternateChildIndex = alternatePrimaryIndex + 12;
                    int outputResultIndex = alternateSupportingIndex + 1;
                    while (true) {
                        int alternateDeferredIndex = outputResultIndex;
                        outputResultIndex--;
                        if (alternateDeferredIndex <= 0) {
                            break;
                        }
                        int alternateSelectedIndex = convertValueToValueItem(alternateChildIndex);
                        alternateChildIndex += 4;
                        setValueItem(alternateOriginalIndex + alternateSelectedIndex, c093Arr);
                    }
                    break;
                case 171:
                    int alternateLookupIndex = alternateChildIndex + (4 - (alternateOriginalIndex & 3));
                    setValueItem(alternateOriginalIndex + convertValueToValueItem(alternateLookupIndex), c093Arr);
                    alternateChildIndex = alternateLookupIndex + 8;
                    int outputPendingIndex = convertValueToValueItem(alternateLookupIndex + 4);
                    while (true) {
                        int alternateSavedIndex = outputPendingIndex;
                        outputPendingIndex--;
                        if (alternateSavedIndex <= 0) {
                            break;
                        }
                        int auxiliarySecondaryIndex = convertValueToValueItem(alternateChildIndex + 4);
                        alternateChildIndex += 8;
                        setValueItem(alternateOriginalIndex + auxiliarySecondaryIndex, c093Arr);
                    }
                    break;
                case 185:
                case 186:
                    alternateChildIndex += 5;
                    break;
                case 196:
                    switch (secondaryBArr[alternateChildIndex + 1] & 255) {
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 169:
                            alternateChildIndex += 4;
                            break;
                        case 132:
                            alternateChildIndex += 6;
                            break;
                        default:
                            throw new IllegalArgumentException();
                    }
                    break;
                case 197:
                    alternateChildIndex += 4;
                    break;
                case 200:
                case 201:
                case JvmOpcodeConstants.EXTENDED_CONDITIONAL_BRANCH:
                    int auxiliaryAlternateIndex = convertValueToValueItem(alternateChildIndex + 1);
                    alternateChildIndex += 5;
                    setValueItem(alternateOriginalIndex + auxiliaryAlternateIndex, c093Arr);
                    break;
                case 202:
                case 203:
                case 204:
                case 205:
                case 206:
                case 207:
                case 208:
                case 209:
                case 210:
                case 211:
                case 212:
                case 213:
                case 214:
                case 215:
                case 216:
                case 217:
                case 218:
                case 219:
                    int readBackupIndex = readUnsignedShort(alternateChildIndex + 1);
                    alternateChildIndex += 3;
                    setValueItem(alternateOriginalIndex + readBackupIndex, c093Arr);
                    break;
                default:
                    throw new IllegalArgumentException();
            }
                                                                }
        int auxiliaryAdditionalIndex = alternateChildIndex;
        int auxiliaryWorkingIndex = alternateChildIndex + 2;
        int readSpareIndex = readUnsignedShort(auxiliaryAdditionalIndex);
        int outputProcessedIndex = readSpareIndex;
        while (true) {
            readSpareIndex--;
            if (outputProcessedIndex > 0) {
                InstructionNode secondaryInstructionNode = setValueItem(readUnsignedShort(auxiliaryWorkingIndex), c093Arr);
                InstructionNode alternateInstructionNode = setValueItem(readUnsignedShort(auxiliaryWorkingIndex + 2), c093Arr);
                InstructionNode auxiliaryInstructionNode = setValueItem(readUnsignedShort(auxiliaryWorkingIndex + 4), c093Arr);
                int auxiliaryTemporaryIndex = this.intsValue[readUnsignedShort(auxiliaryWorkingIndex + 6)];
                auxiliaryWorkingIndex += 8;
                outputProcessedIndex = readSpareIndex;
                secondaryMethodVisitorBase.setExceptionHandler(secondaryInstructionNode, alternateInstructionNode, auxiliaryInstructionNode, computeStringResult(auxiliaryTemporaryIndex, alternateCharacterArray));
            } else {
                int auxiliaryCandidateIndex = 0;
                int outputResolvedIndex = 0;
                boolean condition = true;
                int auxiliarySourceIndex = 0;
                int auxiliaryTargetIndex = 0;
                int[] valueArray = null;
                int[] secondaryValueArray = null;
                NamedAttributeChain resultNamedAttributeChain = null;
                int auxiliaryResultIndex = auxiliaryWorkingIndex;
                int auxiliaryPendingIndex = auxiliaryWorkingIndex + 2;
                int readFinalIndex = readUnsignedShort(auxiliaryResultIndex);
while (readFinalIndex-- > 0) {
                        String spareText = computeStringResult(auxiliaryPendingIndex, alternateCharacterArray);
                        int auxiliaryProcessedIndex = auxiliaryPendingIndex;
                        int auxiliaryResolvedIndex = auxiliaryPendingIndex + 6;
                        int auxiliaryFallbackIndex = convertValueToValueItem(auxiliaryProcessedIndex + 2);
                        if ("LocalVariableTable".equals(spareText)) {
                            if ((auxiliaryParsedClassInfo.valueList & 2) == 0) {
                                auxiliarySourceIndex = auxiliaryResolvedIndex;
                                int auxiliaryBackupIndex = auxiliaryResolvedIndex + 2;
                                int readOuterIndex = readUnsignedShort(auxiliaryResolvedIndex);
                                while (readOuterIndex-- > 0) {
                                        int readInnerIndex = readUnsignedShort(auxiliaryBackupIndex);
                                        setValueItemValue(readInnerIndex, c093Arr);
                                        int readParentIndex = readUnsignedShort(auxiliaryBackupIndex + 2);
                                        auxiliaryBackupIndex += 10;
                                        setValueItemValue(readInnerIndex + readParentIndex, c093Arr);
                                }
                            }
                        } else if ("LocalVariableTypeTable".equals(spareText)) {
                            auxiliaryTargetIndex = auxiliaryResolvedIndex;
                        } else if ("LineNumberTable".equals(spareText)) {
                            if ((auxiliaryParsedClassInfo.valueList & 2) == 0) {
                                int auxiliarySpareIndex = auxiliaryResolvedIndex + 2;
                                int readChildIndex = readUnsignedShort(auxiliaryResolvedIndex);
                                while (readChildIndex-- > 0) {
                                        int readOriginalIndex = readUnsignedShort(auxiliarySpareIndex);
                                        int auxiliaryFinalIndex = auxiliarySpareIndex;
                                        auxiliarySpareIndex += 4;
                                        int readReplacementIndex = readUnsignedShort(auxiliaryFinalIndex + 2);
                                        setValueItemValue(readOriginalIndex, c093Arr);
                                        c093Arr[readOriginalIndex].setIntsValue(readReplacementIndex);
                                }
                            }
                        } else if ("RuntimeVisibleTypeAnnotations".equals(spareText)) {
                            valueArray = computeInts(secondaryMethodVisitorBase, auxiliaryParsedClassInfo, auxiliaryResolvedIndex, true);
                        } else if ("RuntimeInvisibleTypeAnnotations".equals(spareText)) {
                            secondaryValueArray = computeInts(secondaryMethodVisitorBase, auxiliaryParsedClassInfo, auxiliaryResolvedIndex, false);
                        } else if ("StackMapTable".equals(spareText)) {
                            if ((auxiliaryParsedClassInfo.valueList & 4) == 0) {
                                auxiliaryCandidateIndex = auxiliaryResolvedIndex + 2;
                                outputResolvedIndex = auxiliaryResolvedIndex + auxiliaryFallbackIndex;
                            }
                        } else if (!"StackMap".equals(spareText)) {
                            NamedAttributeChain pendingNamedAttributeChain = computeNamedAttributeChain(auxiliaryParsedClassInfo.namedAttributeChains, spareText, auxiliaryResolvedIndex, auxiliaryFallbackIndex, alternateCharacterArray, alternateOuterIndex, c093Arr);
                            pendingNamedAttributeChain.namedAttributeChain = resultNamedAttributeChain;
                            resultNamedAttributeChain = pendingNamedAttributeChain;
                        } else if ((auxiliaryParsedClassInfo.valueList & 4) == 0) {
                            auxiliaryCandidateIndex = auxiliaryResolvedIndex + 2;
                            outputResolvedIndex = auxiliaryResolvedIndex + auxiliaryFallbackIndex;
                            condition = false;
                        }
                        auxiliaryPendingIndex = auxiliaryResolvedIndex + auxiliaryFallbackIndex;
}

                    boolean secondaryCondition = (auxiliaryParsedClassInfo.valueList & 8) != 0;
                    if (auxiliaryCandidateIndex != 0) {
                        auxiliaryParsedClassInfo.valueNode = -1;
                        auxiliaryParsedClassInfo.value = 0;
                        auxiliaryParsedClassInfo.valueEntry = 0;
                        auxiliaryParsedClassInfo.valueMap = 0;
                        auxiliaryParsedClassInfo.objects = new Object[readFallbackIndex];
                        auxiliaryParsedClassInfo.valueItem = 0;
                        auxiliaryParsedClassInfo.objectsValue = new Object[readResolvedIndex];
                        if (secondaryCondition) {
                            setValueEntry(auxiliaryParsedClassInfo);
                        }
                        int outputFallbackIndex = auxiliaryCandidateIndex;
                        int auxiliaryOuterIndex = outputFallbackIndex;
                        while (outputFallbackIndex < outputResolvedIndex - 2) {
                            if (secondaryBArr[auxiliaryOuterIndex] == 8 && (alternateInnerIndex = readUnsignedShort(auxiliaryOuterIndex + 1)) >= 0 && alternateInnerIndex < alternateParentIndex && (secondaryBArr[codeStart + alternateInnerIndex] & 255) == 187) {
                                setValueItem(alternateInnerIndex, c093Arr);
                            }
                            auxiliaryOuterIndex++;
                            outputFallbackIndex = auxiliaryOuterIndex;
                        }
                    }
                    if (secondaryCondition && (auxiliaryParsedClassInfo.valueList & 256) != 0) {
                        secondaryMethodVisitorBase.setMaxLocals(-1, readFallbackIndex, null, 0, null);
                    }
                    int auxiliaryInnerIndex = 0;
                    int computedIndex = computeValue(valueArray, 0);
                    int auxiliaryParentIndex = 0;
                    int computedOutputIndex = computeValue(secondaryValueArray, 0);
                    boolean alternateCondition = false;
                    int auxiliaryChildIndex = (auxiliaryParsedClassInfo.valueList & 256) == 0 ? 33 : 0;
                    int auxiliaryOriginalIndex = codeStart;
                    while (auxiliaryOriginalIndex < codeEnd) {
                        int auxiliaryReplacementIndex = auxiliaryOriginalIndex - codeStart;
                        processValue(auxiliaryReplacementIndex);
                        InstructionNode additionalInstructionNode = c093Arr[auxiliaryReplacementIndex];
                        if (additionalInstructionNode != null) {
                            additionalInstructionNode.processMethodVisitorBase(secondaryMethodVisitorBase, (auxiliaryParsedClassInfo.valueList & 2) == 0);
                        }
                        int auxiliaryPrimaryIndex = auxiliaryCandidateIndex;
                        while (auxiliaryPrimaryIndex != 0 && (auxiliaryParsedClassInfo.valueNode == auxiliaryReplacementIndex || auxiliaryParsedClassInfo.valueNode == -1)) {
                            if (auxiliaryParsedClassInfo.valueNode != -1) {
                                if (!condition || secondaryCondition) {
                                    secondaryMethodVisitorBase.setMaxLocals(-1, auxiliaryParsedClassInfo.valueEntry, auxiliaryParsedClassInfo.objects, auxiliaryParsedClassInfo.valueItem, auxiliaryParsedClassInfo.objectsValue);
                                } else {
                                    secondaryMethodVisitorBase.setMaxLocals(auxiliaryParsedClassInfo.value, auxiliaryParsedClassInfo.valueMap, auxiliaryParsedClassInfo.objects, auxiliaryParsedClassInfo.valueItem, auxiliaryParsedClassInfo.objectsValue);
                                }
                                alternateCondition = false;
                            }
                            if (auxiliaryCandidateIndex < outputResolvedIndex) {
                                auxiliaryPrimaryIndex = setValueItem(auxiliaryCandidateIndex, condition, secondaryCondition, auxiliaryParsedClassInfo);
                                auxiliaryCandidateIndex = auxiliaryPrimaryIndex;
                            } else {
                                auxiliaryPrimaryIndex = 0;
                                auxiliaryCandidateIndex = 0;
                            }
                        }
                        if (alternateCondition) {
                            if ((auxiliaryParsedClassInfo.valueList & 8) != 0) {
                                secondaryMethodVisitorBase.setMaxLocals(256, 0, null, 0, null);
                            }
                            alternateCondition = false;
                        }
                        int auxiliarySupportingIndex = secondaryBArr[auxiliaryOriginalIndex] & 255;
                        switch (auxiliarySupportingIndex) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 79:
                            case 80:
                            case 81:
                            case 82:
                            case 83:
                            case 84:
                            case 85:
                            case 86:
                            case 87:
                            case 88:
                            case 89:
                            case 90:
                            case 91:
                            case 92:
                            case 93:
                            case 94:
                            case 95:
                            case 96:
                            case 97:
                            case 98:
                            case 99:
                            case 100:
                            case 101:
                            case 102:
                            case 103:
                            case 104:
                            case 105:
                            case 106:
                            case 107:
                            case 108:
                            case 109:
                            case 110:
                            case 111:
                            case 112:
                            case 113:
                            case 114:
                            case 115:
                            case 116:
                            case 117:
                            case 118:
                            case 119:
                            case 120:
                            case 121:
                            case 122:
                            case 123:
                            case 124:
                            case 125:
                            case 126:
                            case 127:
                            case 128:
                            case 129:
                            case 130:
                            case 131:
                            case 133:
                            case 134:
                            case 135:
                            case 136:
                            case 137:
                            case 138:
                            case 139:
                            case 140:
                            case 141:
                            case 142:
                            case 143:
                            case 144:
                            case 145:
                            case 146:
                            case 147:
                            case 148:
                            case 149:
                            case 150:
                            case 151:
                            case 152:
                            case 172:
                            case 173:
                            case 174:
                            case 175:
                            case 176:
                            case 177:
                            case 190:
                            case 191:
                            case 194:
                            case 195:
                                auxiliaryOriginalIndex++;
                                secondaryMethodVisitorBase.setCurrentStackSize(auxiliarySupportingIndex);
                                break;
                            case 16:
                            case 188:
                                int auxiliaryDeferredIndex = auxiliaryOriginalIndex + 1;
                                auxiliaryOriginalIndex += 2;
                                secondaryMethodVisitorBase.setCurrentStackSize(auxiliarySupportingIndex, secondaryBArr[auxiliaryDeferredIndex]);
                                break;
                            case 17:
                                int auxiliarySelectedIndex = auxiliaryOriginalIndex;
                                auxiliaryOriginalIndex += 3;
                                secondaryMethodVisitorBase.setCurrentStackSize(auxiliarySupportingIndex, convertValueToValue(auxiliarySelectedIndex + 1));
                                break;
                            case 18:
                                int auxiliaryLookupIndex = secondaryBArr[auxiliaryOriginalIndex + 1] & 255;
                                auxiliaryOriginalIndex += 2;
                                secondaryMethodVisitorBase.setCurrentStackSize(computeObject(auxiliaryLookupIndex, alternateCharacterArray));
                                break;
                            case 19:
                            case 20:
                                int readPrimaryIndex = readUnsignedShort(auxiliaryOriginalIndex + 1);
                                auxiliaryOriginalIndex += 3;
                                secondaryMethodVisitorBase.setCurrentStackSize(computeObject(readPrimaryIndex, alternateCharacterArray));
                                break;
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                            case 58:
                            case 169:
                                byte byteValue = secondaryBArr[auxiliaryOriginalIndex + 1];
                                auxiliaryOriginalIndex += 2;
                                secondaryMethodVisitorBase.setMaxLocals(auxiliarySupportingIndex, byteValue & 255);
                                break;
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                                int auxiliarySavedIndex = auxiliarySupportingIndex - 26;
                                auxiliaryOriginalIndex++;
                                secondaryMethodVisitorBase.setMaxLocals(21 + (auxiliarySavedIndex >> 2), auxiliarySavedIndex & 3);
                                break;
                            case 59:
                            case 60:
                            case 61:
                            case 62:
                            case 63:
                            case 64:
                            case 65:
                            case 66:
                            case 67:
                            case 68:
                            case 69:
                            case 70:
                            case 71:
                            case 72:
                            case 73:
                            case 74:
                            case 75:
                            case 76:
                            case 77:
                            case 78:
                                int additionalSecondaryIndex = auxiliarySupportingIndex - 59;
                                auxiliaryOriginalIndex++;
                                secondaryMethodVisitorBase.setMaxLocals(54 + (additionalSecondaryIndex >> 2), additionalSecondaryIndex & 3);
                                break;
                            case 132:
                                int additionalAlternateIndex = secondaryBArr[auxiliaryOriginalIndex + 1] & 255;
                                int additionalAuxiliaryIndex = auxiliaryOriginalIndex + 2;
                                auxiliaryOriginalIndex += 3;
                                secondaryMethodVisitorBase.setMaxLocalsVoid(additionalAlternateIndex, secondaryBArr[additionalAuxiliaryIndex]);
                                break;
                            case 153:
                            case 154:
                            case 155:
                            case 156:
                            case 157:
                            case 158:
                            case 159:
                            case 160:
                            case 161:
                            case 162:
                            case 163:
                            case 164:
                            case 165:
                            case 166:
                            case 167:
                            case 168:
                            case 198:
                            case 199:
                                int additionalWorkingIndex = auxiliaryReplacementIndex + convertValueToValue(auxiliaryOriginalIndex + 1);
                                auxiliaryOriginalIndex += 3;
                                secondaryMethodVisitorBase.setValueItem(auxiliarySupportingIndex, c093Arr[additionalWorkingIndex]);
                                break;
                            case 170:
                                int additionalTemporaryIndex = auxiliaryOriginalIndex + (4 - (auxiliaryReplacementIndex & 3));
                                InstructionNode workingInstructionNode = c093Arr[auxiliaryReplacementIndex + convertValueToValueItem(additionalTemporaryIndex)];
                                int additionalCandidateIndex = convertValueToValueItem(additionalTemporaryIndex + 4);
                                auxiliaryOriginalIndex = additionalTemporaryIndex + 12;
                                int additionalSourceIndex = convertValueToValueItem(additionalTemporaryIndex + 8);
                                InstructionNode[] instructionNodeArray = new InstructionNode[(additionalSourceIndex - additionalCandidateIndex) + 1];
                                int outputBackupIndex = 0;
                                int additionalTargetIndex = 0;
                                while (outputBackupIndex < instructionNodeArray.length) {
                                    InstructionNode temporaryInstructionNode = c093Arr[auxiliaryReplacementIndex + convertValueToValueItem(auxiliaryOriginalIndex)];
                                    auxiliaryOriginalIndex += 4;
                                    instructionNodeArray[additionalTargetIndex] = temporaryInstructionNode;
                                    additionalTargetIndex++;
                                    outputBackupIndex = additionalTargetIndex;
                                }
                                secondaryMethodVisitorBase.setValueItem(additionalCandidateIndex, additionalSourceIndex, workingInstructionNode, instructionNodeArray);
                                break;
                            case 171:
                                int additionalResultIndex = auxiliaryOriginalIndex + (4 - (auxiliaryReplacementIndex & 3));
                                InstructionNode candidateInstructionNode = c093Arr[auxiliaryReplacementIndex + convertValueToValueItem(additionalResultIndex)];
                                auxiliaryOriginalIndex = additionalResultIndex + 8;
                                int additionalPendingIndex = convertValueToValueItem(additionalResultIndex + 4);
                                int[] alternateValueArray = new int[additionalPendingIndex];
                                InstructionNode[] secondaryInstructionNodeArray = new InstructionNode[additionalPendingIndex];
                                int outputSpareIndex = 0;
                                int additionalProcessedIndex = 0;
                                while (outputSpareIndex < additionalPendingIndex) {
                                    int additionalResolvedIndex = additionalProcessedIndex;
                                    alternateValueArray[additionalResolvedIndex] = convertValueToValueItem(auxiliaryOriginalIndex);
                                    InstructionNode sourceInstructionNode = c093Arr[auxiliaryReplacementIndex + convertValueToValueItem(auxiliaryOriginalIndex + 4)];
                                    auxiliaryOriginalIndex += 8;
                                    secondaryInstructionNodeArray[additionalResolvedIndex] = sourceInstructionNode;
                                    additionalProcessedIndex++;
                                    outputSpareIndex = additionalProcessedIndex;
                                }
                                secondaryMethodVisitorBase.setValueItem(candidateInstructionNode, alternateValueArray, secondaryInstructionNodeArray);
                                break;
                            case 178:
                            case 179:
                            case 180:
                            case 181:
                            case 182:
                            case 183:
                            case 184:
                            case 185:
                                int additionalFallbackIndex = this.intsValue[readUnsignedShort(auxiliaryOriginalIndex + 1)];
                                int additionalBackupIndex = this.intsValue[readUnsignedShort(additionalFallbackIndex + 2)];
                                String finalText = computeStringItem(additionalFallbackIndex, alternateCharacterArray);
                                String outerText = computeStringResult(additionalBackupIndex, alternateCharacterArray);
                                String innerText = computeStringResult(additionalBackupIndex + 2, alternateCharacterArray);
                                if (auxiliarySupportingIndex < 182) {
                                    outputTargetIndex = auxiliarySupportingIndex;
                                    secondaryMethodVisitorBase.setCurrentStackSize(auxiliarySupportingIndex, finalText, outerText, innerText);
                                } else {
                                    outputTargetIndex = auxiliarySupportingIndex;
                                    secondaryMethodVisitorBase.setCurrentStackSize(auxiliarySupportingIndex, finalText, outerText, innerText, secondaryBArr[additionalFallbackIndex - 1] == 11);
                                }
                                auxiliaryOriginalIndex = outputTargetIndex != 185 ? auxiliaryOriginalIndex + 3 : auxiliaryOriginalIndex + 5;
                                break;
                            case 186:
                                int additionalSpareIndex = this.intsValue[readUnsignedShort(auxiliaryOriginalIndex + 1)];
                                int additionalFinalIndex = this.intsValue[readUnsignedShort(additionalSpareIndex + 2)];
                                String parentText = computeStringResult(additionalFinalIndex, alternateCharacterArray);
                                String childText = computeStringResult(additionalFinalIndex + 2, alternateCharacterArray);
                                int additionalOuterIndex = this.ints[readUnsignedShort(additionalSpareIndex)];
                                InstructionStreamReader instructionStreamReader = (InstructionStreamReader) computeObject(readUnsignedShort(additionalOuterIndex), alternateCharacterArray);
                                Object[] objArr = new Object[readUnsignedShort(additionalOuterIndex + 2)];
                                int additionalInnerIndex = additionalOuterIndex + 4;
                                int outputFinalIndex = 0;
                                int additionalParentIndex = 0;
                                while (outputFinalIndex < objArr.length) {
                                    Object objM = computeObject(readUnsignedShort(additionalInnerIndex), alternateCharacterArray);
                                    additionalInnerIndex += 2;
                                    objArr[additionalParentIndex] = objM;
                                    additionalParentIndex++;
                                    outputFinalIndex = additionalParentIndex;
                                }
                                auxiliaryOriginalIndex += 5;
                                secondaryMethodVisitorBase.setCurrentStackSize(parentText, childText, instructionStreamReader, objArr);
                                break;
                            case 187:
                            case 189:
                            case 192:
                            case 193:
                                int additionalChildIndex = auxiliaryOriginalIndex + 1;
                                auxiliaryOriginalIndex += 3;
                                secondaryMethodVisitorBase.setCurrentStackSize(auxiliarySupportingIndex, computeStringItem(additionalChildIndex, alternateCharacterArray));
                                break;
                            case 196:
                                int additionalOriginalIndex = secondaryBArr[auxiliaryOriginalIndex + 1] & 255;
                                if (additionalOriginalIndex != 132) {
                                    int additionalReplacementIndex = auxiliaryOriginalIndex;
                                    auxiliaryOriginalIndex += 4;
                                    secondaryMethodVisitorBase.setMaxLocals(additionalOriginalIndex, readUnsignedShort(additionalReplacementIndex + 2));
                                } else {
                                    int readSupportingIndex = readUnsignedShort(auxiliaryOriginalIndex + 2);
                                    int additionalPrimaryIndex = auxiliaryOriginalIndex;
                                    auxiliaryOriginalIndex += 6;
                                    secondaryMethodVisitorBase.setMaxLocalsVoid(readSupportingIndex, convertValueToValue(additionalPrimaryIndex + 4));
                                }
                                break;
                            case 197:
                                String replacementText = computeStringItem(auxiliaryOriginalIndex + 1, alternateCharacterArray);
                                byte secondaryByteValue = secondaryBArr[auxiliaryOriginalIndex + 3];
                                auxiliaryOriginalIndex += 4;
                                secondaryMethodVisitorBase.setValueItem(replacementText, secondaryByteValue & 255);
                                break;
                            case 200:
                            case 201:
                                int additionalSupportingIndex = auxiliaryReplacementIndex + convertValueToValueItem(auxiliaryOriginalIndex + 1);
                                auxiliaryOriginalIndex += 5;
                                secondaryMethodVisitorBase.setValueItem(auxiliarySupportingIndex - auxiliaryChildIndex, c093Arr[additionalSupportingIndex]);
                                break;
                            case 202:
                            case 203:
                            case 204:
                            case 205:
                            case 206:
                            case 207:
                            case 208:
                            case 209:
                            case 210:
                            case 211:
                            case 212:
                            case 213:
                            case 214:
                            case 215:
                            case 216:
                            case 217:
                            case 218:
                            case 219:
                                int additionalDeferredIndex = auxiliarySupportingIndex < 218 ? auxiliarySupportingIndex - 49 : auxiliarySupportingIndex - 20;
                                InstructionNode targetInstructionNode = c093Arr[auxiliaryReplacementIndex + readUnsignedShort(auxiliaryOriginalIndex + 1)];
                                if (additionalDeferredIndex != 167 && additionalDeferredIndex != 168) {
                                    secondaryMethodVisitorBase.setValueItem(additionalDeferredIndex < 167 ? ((additionalDeferredIndex + 1) ^ 1) - 1 : additionalDeferredIndex ^ 1, setValueItem(auxiliaryReplacementIndex + 3, c093Arr));
                                    secondaryMethodVisitorBase.setValueItem(200, targetInstructionNode);
                                    alternateCondition = true;
                                } else {
                                    secondaryMethodVisitorBase.setValueItem(additionalDeferredIndex + 33, targetInstructionNode);
                                }
                                auxiliaryOriginalIndex += 3;
                                break;
                            case JvmOpcodeConstants.EXTENDED_CONDITIONAL_BRANCH:
                                InstructionNode resultInstructionNode = c093Arr[auxiliaryReplacementIndex + convertValueToValueItem(auxiliaryOriginalIndex + 1)];
                                auxiliaryOriginalIndex += 5;
                                secondaryMethodVisitorBase.setValueItem(200, resultInstructionNode);
                                alternateCondition = true;
                                break;
                            default:
                                throw new AssertionError();
                        }
                        while (valueArray != null && auxiliaryInnerIndex < valueArray.length && computedIndex <= auxiliaryReplacementIndex) {
                            if (computedIndex == auxiliaryReplacementIndex) {
                                int additionalSelectedIndex = setTypePath(auxiliaryParsedClassInfo, valueArray[auxiliaryInnerIndex]);
                                computeValue(secondaryMethodVisitorBase.computeAnnotationVisitorBase2(auxiliaryParsedClassInfo.valueTable, auxiliaryParsedClassInfo.typePath, computeStringResult(additionalSelectedIndex, alternateCharacterArray), true), additionalSelectedIndex + 2, true, alternateCharacterArray);
                            }
                            auxiliaryInnerIndex++;
                            computedIndex = computeValue(valueArray, auxiliaryInnerIndex);
                            valueArray = valueArray;
                        }
                        while (secondaryValueArray != null && auxiliaryParentIndex < secondaryValueArray.length && computedOutputIndex <= auxiliaryReplacementIndex) {
                            if (computedOutputIndex == auxiliaryReplacementIndex) {
                                int additionalLookupIndex = setTypePath(auxiliaryParsedClassInfo, secondaryValueArray[auxiliaryParentIndex]);
                                computeValue(secondaryMethodVisitorBase.computeAnnotationVisitorBase2(auxiliaryParsedClassInfo.valueTable, auxiliaryParsedClassInfo.typePath, computeStringResult(additionalLookupIndex, alternateCharacterArray), false), additionalLookupIndex + 2, true, alternateCharacterArray);
                            }
                            auxiliaryParentIndex++;
                            computedOutputIndex = computeValue(secondaryValueArray, auxiliaryParentIndex);
                        }
                    }
                    if (c093Arr[alternateParentIndex] != null) {
                        secondaryMethodVisitorBase.processInstructionNode(c093Arr[alternateParentIndex]);
                    }
                    if (auxiliarySourceIndex != 0 && (auxiliaryParsedClassInfo.valueList & 2) == 0) {
                        int[] outputValueArray = null;
                        if (auxiliaryTargetIndex != 0) {
                            outputValueArray = new int[readUnsignedShort(auxiliaryTargetIndex) * 3];
                            int additionalSavedIndex = auxiliaryTargetIndex + 2;
                            int length = outputValueArray.length;
                            int workingSecondaryIndex = length;
                            while (length > 0) {
                                int workingAlternateIndex = workingSecondaryIndex - 1;
                                int workingAuxiliaryIndex = workingAlternateIndex - 1;
                                outputValueArray[workingAlternateIndex] = additionalSavedIndex + 6;
                                workingSecondaryIndex = workingAuxiliaryIndex - 1;
                                outputValueArray[workingAuxiliaryIndex] = readUnsignedShort(additionalSavedIndex + 8);
                                int readDeferredIndex = readUnsignedShort(additionalSavedIndex);
                                additionalSavedIndex += 10;
                                outputValueArray[workingSecondaryIndex] = readDeferredIndex;
                                length = workingSecondaryIndex;
                            }
                        }
                        int readSelectedIndex = readUnsignedShort(auxiliarySourceIndex);
                        int workingAdditionalIndex = auxiliarySourceIndex + 2;
                        while (readSelectedIndex-- > 0) {
                                int readLookupIndex = readUnsignedShort(workingAdditionalIndex);
                                int readSavedIndex = readUnsignedShort(workingAdditionalIndex + 2);
                                String primaryText = computeStringResult(workingAdditionalIndex + 4, alternateCharacterArray);
                                String supportingText = computeStringResult(workingAdditionalIndex + 6, alternateCharacterArray);
                                int workingTemporaryIndex = workingAdditionalIndex;
                                workingAdditionalIndex += 10;
                                int secondaryReadIndex = readUnsignedShort(workingTemporaryIndex + 8);
                                String deferredText = null;
                                if (outputValueArray != null) {
                                    int outputOuterIndex = 0;
                                    int workingCandidateIndex = 0;
                                    while (outputOuterIndex < outputValueArray.length) {
                                        if (outputValueArray[workingCandidateIndex] == readLookupIndex && outputValueArray[workingCandidateIndex + 1] == secondaryReadIndex) {
                                            deferredText = computeStringResult(outputValueArray[workingCandidateIndex + 2], alternateCharacterArray);
                                            break;
                                        } else {
                                            workingCandidateIndex += 3;
                                            outputOuterIndex = workingCandidateIndex;
                                        }
                                    }
                                }
                                secondaryMethodVisitorBase.setMaxLocals(primaryText, supportingText, deferredText, c093Arr[readLookupIndex], c093Arr[readLookupIndex + readSavedIndex], secondaryReadIndex);
                        }
                    }
                    if (valueArray != null) {
                        int[] auxiliaryValueArray = valueArray;
                        int secondaryLength = auxiliaryValueArray.length;
                        int outputInnerIndex = 0;
                        int workingSourceIndex = 0;
                        while (outputInnerIndex < secondaryLength) {
                            int workingTargetIndex = auxiliaryValueArray[workingSourceIndex];
                            int alternateReadIndex = readUnsignedByte(workingTargetIndex);
                            if (alternateReadIndex == 64 || alternateReadIndex == 65) {
                                int workingResultIndex = setTypePath(auxiliaryParsedClassInfo, workingTargetIndex);
                                computeValue(secondaryMethodVisitorBase.computeAnnotationVisitorBase2(auxiliaryParsedClassInfo.valueTable, auxiliaryParsedClassInfo.typePath, auxiliaryParsedClassInfo.instructionNodesEntry, auxiliaryParsedClassInfo.instructionNodes, auxiliaryParsedClassInfo.ints, computeStringResult(workingResultIndex, alternateCharacterArray), true), workingResultIndex + 2, true, alternateCharacterArray);
                            }
                            workingSourceIndex++;
                            outputInnerIndex = workingSourceIndex;
                        }
                    }
                    if (secondaryValueArray != null) {
                        int[] additionalValueArray = secondaryValueArray;
                        int alternateLength = additionalValueArray.length;
                        int outputParentIndex = 0;
                        int workingPendingIndex = 0;
                        while (outputParentIndex < alternateLength) {
                            int workingProcessedIndex = additionalValueArray[workingPendingIndex];
                            int auxiliaryReadIndex = readUnsignedByte(workingProcessedIndex);
                            if (auxiliaryReadIndex == 64 || auxiliaryReadIndex == 65) {
                                int workingResolvedIndex = setTypePath(auxiliaryParsedClassInfo, workingProcessedIndex);
                                computeValue(secondaryMethodVisitorBase.computeAnnotationVisitorBase2(auxiliaryParsedClassInfo.valueTable, auxiliaryParsedClassInfo.typePath, auxiliaryParsedClassInfo.instructionNodesEntry, auxiliaryParsedClassInfo.instructionNodes, auxiliaryParsedClassInfo.ints, computeStringResult(workingResolvedIndex, alternateCharacterArray), false), workingResolvedIndex + 2, true, alternateCharacterArray);
                            }
                            workingPendingIndex++;
                            outputParentIndex = workingPendingIndex;
                        }
                    }
                    NamedAttributeChain processedNamedAttributeChain = resultNamedAttributeChain;
                    while (processedNamedAttributeChain != null) {
                        NamedAttributeChain resolvedNamedAttributeChain = resultNamedAttributeChain;
                        NamedAttributeChain fallbackNamedAttributeChain = resolvedNamedAttributeChain.namedAttributeChain;
                        resolvedNamedAttributeChain.namedAttributeChain = null;
                        processedNamedAttributeChain = fallbackNamedAttributeChain;
                        secondaryMethodVisitorBase.setNamedAttributeChainValue(resultNamedAttributeChain);
                        resultNamedAttributeChain = processedNamedAttributeChain;
                    }
                    secondaryMethodVisitorBase.setMaxLocalsValue(readResolvedIndex, readFallbackIndex);
                    return;

            }
        }
    }

    public int setNamedAttributeChainEntry(AbstractClassVisitor secondaryAbstractClassVisitor, ClassFileParseState secondaryParsedClassInfo, int index) {
        char[] characterArray = secondaryParsedClassInfo.chars;
        int readIndex = readUnsignedShort(index);
        String text = computeStringResult(index + 2, characterArray);
        int secondaryIndex = index + 4;
        int alternateIndex = index + 6;
        String computedText = computeStringResult(secondaryIndex, characterArray);
        Object objM = null;
        String secondaryText = null;
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        int workingIndex = 0;
        int temporaryIndex = 0;
        NamedAttributeChain secondaryNamedAttributeChain = null;
        int resultIndex = alternateIndex + 2;
        int outputIndex = readUnsignedShort(alternateIndex);
        while (true) {
            int candidateIndex = outputIndex;
            outputIndex--;
            if (candidateIndex <= 0) {
                break;
            }
            String alternateText = computeStringResult(resultIndex, characterArray);
            int sourceIndex = resultIndex;
            int targetIndex = resultIndex + 6;
            int pendingIndex = convertValueToValueItem(sourceIndex + 2);
            if ("ConstantValue".equals(alternateText)) {
                int processedIndex = readUnsignedShort(targetIndex);
                objM = processedIndex == 0 ? null : computeObject(processedIndex, characterArray);
            } else if ("Signature".equals(alternateText)) {
                secondaryText = computeStringResult(targetIndex, characterArray);
            } else if ("Deprecated".equals(alternateText)) {
                readIndex |= OpcodeCategoryTable.VALUE_131072;
            } else if ("Synthetic".equals(alternateText)) {
                readIndex |= 4096;
            } else if ("RuntimeVisibleAnnotations".equals(alternateText)) {
                auxiliaryIndex = targetIndex;
            } else if ("RuntimeVisibleTypeAnnotations".equals(alternateText)) {
                workingIndex = targetIndex;
            } else if ("RuntimeInvisibleAnnotations".equals(alternateText)) {
                additionalIndex = targetIndex;
            } else if ("RuntimeInvisibleTypeAnnotations".equals(alternateText)) {
                temporaryIndex = targetIndex;
            } else {
                NamedAttributeChain computedNamedAttributeChain = computeNamedAttributeChain(secondaryParsedClassInfo.namedAttributeChains, alternateText, targetIndex, pendingIndex, characterArray, -1, null);
                computedNamedAttributeChain.namedAttributeChain = secondaryNamedAttributeChain;
                secondaryNamedAttributeChain = computedNamedAttributeChain;
            }
            resultIndex = targetIndex + pendingIndex;
        }
        LinkedListNode linkedListNode = secondaryAbstractClassVisitor.addField(readIndex, text, computedText, secondaryText, objM);
        if (linkedListNode == null) {
            return resultIndex;
        }
        if (auxiliaryIndex != 0) {
            int resolvedIndex = readUnsignedShort(auxiliaryIndex);
            int fallbackIndex = auxiliaryIndex + 2;
            while (true) {
                int backupIndex = fallbackIndex;
                int spareIndex = resolvedIndex;
                resolvedIndex--;
                if (spareIndex <= 0) {
                    break;
                }
                fallbackIndex = computeValue(linkedListNode.setAnnotationWriterValue(computeStringResult(backupIndex, characterArray), true), backupIndex + 2, true, characterArray);
            }
        }
        if (additionalIndex != 0) {
            int finalIndex = readUnsignedShort(additionalIndex);
            int outerIndex = additionalIndex + 2;
            while (true) {
                int innerIndex = outerIndex;
                int parentIndex = finalIndex;
                finalIndex--;
                if (parentIndex <= 0) {
                    break;
                }
                outerIndex = computeValue(linkedListNode.setAnnotationWriterValue(computeStringResult(innerIndex, characterArray), false), innerIndex + 2, true, characterArray);
            }
        }
        if (workingIndex != 0) {
            int childIndex = readUnsignedShort(workingIndex);
            int originalIndex = workingIndex + 2;
            while (true) {
                int replacementIndex = originalIndex;
                int primaryIndex = childIndex;
                childIndex--;
                if (primaryIndex <= 0) {
                    break;
                }
                int supportingIndex = setTypePath(secondaryParsedClassInfo, replacementIndex);
                originalIndex = computeValue(linkedListNode.setAnnotationWriterNode(secondaryParsedClassInfo.valueTable, secondaryParsedClassInfo.typePath, computeStringResult(supportingIndex, characterArray), true), supportingIndex + 2, true, characterArray);
            }
        }
        if (temporaryIndex != 0) {
            int deferredIndex = readUnsignedShort(temporaryIndex);
            int selectedIndex = temporaryIndex + 2;
            while (true) {
                int lookupIndex = selectedIndex;
                int savedIndex = deferredIndex;
                deferredIndex--;
                if (savedIndex <= 0) {
                    break;
                }
                int secondaryAlternateIndex = setTypePath(secondaryParsedClassInfo, lookupIndex);
                selectedIndex = computeValue(linkedListNode.setAnnotationWriterNode(secondaryParsedClassInfo.valueTable, secondaryParsedClassInfo.typePath, computeStringResult(secondaryAlternateIndex, characterArray), false), secondaryAlternateIndex + 2, true, characterArray);
            }
        }
        NamedAttributeChain alternateNamedAttributeChain = secondaryNamedAttributeChain;
        while (alternateNamedAttributeChain != null) {
            NamedAttributeChain auxiliaryNamedAttributeChain = secondaryNamedAttributeChain;
            NamedAttributeChain additionalNamedAttributeChain = auxiliaryNamedAttributeChain.namedAttributeChain;
            auxiliaryNamedAttributeChain.namedAttributeChain = null;
            alternateNamedAttributeChain = additionalNamedAttributeChain;
            linkedListNode.setNamedAttributeChain(secondaryNamedAttributeChain);
            secondaryNamedAttributeChain = alternateNamedAttributeChain;
        }
        linkedListNode.execute();
        return resultIndex;
    }

    public int[] computeInts(MethodVisitorBase secondaryMethodVisitorBase, ClassFileParseState secondaryParsedClassInfo, int index, boolean condition) {
        int secondaryIndex;
        int alternateIndex;
        char[] characterArray = secondaryParsedClassInfo.chars;
        int[] valueArray = new int[readUnsignedShort(index)];
        int outputIndex = index + 2;
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < valueArray.length) {
            int workingIndex = outputIndex;
            valueArray[additionalIndex] = workingIndex;
            int temporaryIndex = convertValueToValueItem(workingIndex);
            switch (temporaryIndex >>> 24) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 19:
                case 20:
                case 21:
                case 22:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                default:
                    throw new IllegalArgumentException();
                case 16:
                case 17:
                case 18:
                case 23:
                case 66:
                case 67:
                case 68:
                case 69:
                case 70:
                    secondaryIndex = outputIndex + 3;
                    break;
                case 64:
                case 65:
                    int candidateIndex = outputIndex;
                    secondaryIndex = outputIndex + 3;
                    int readIndex = readUnsignedShort(candidateIndex + 1);
                    while (readIndex-- > 0) {
                            int sourceIndex = readUnsignedShort(secondaryIndex);
                            int targetIndex = secondaryIndex;
                            secondaryIndex += 6;
                            int resultIndex = readUnsignedShort(targetIndex + 2);
                            setValueItem(sourceIndex, secondaryParsedClassInfo.instructionNodesValue);
                            setValueItem(sourceIndex + resultIndex, secondaryParsedClassInfo.instructionNodesValue);
                    }
                    break;
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                    secondaryIndex = outputIndex + 4;
                    break;
            }
            int pendingIndex = readUnsignedByte(secondaryIndex);
            if ((temporaryIndex >>> 24) == 66) {
                TypePath secondaryTypePath = pendingIndex == 0 ? null : new TypePath(this.rawClassBytes, secondaryIndex);
                int processedIndex = secondaryIndex + 1 + (2 * pendingIndex);
                alternateIndex = computeValue(secondaryMethodVisitorBase.computeAnnotationVisitorBase2AnnotationVisitorBase2(temporaryIndex & (-256), secondaryTypePath, computeStringResult(processedIndex, characterArray), condition), processedIndex + 2, true, characterArray);
            } else {
                alternateIndex = computeValue(null, secondaryIndex + 3 + (2 * pendingIndex), true, characterArray);
            }
            outputIndex = alternateIndex;
            additionalIndex++;
            auxiliaryIndex = additionalIndex;
        }
        return valueArray;
    }

    public final String computeStringNode(int index, char[] characterArray) {
        String text = this.strings[index];
        if (text != null) {
            return text;
        }
        int secondaryIndex = this.intsValue[index];
        String[] strings = this.strings;
        String computedText = computeString(secondaryIndex + 2, readUnsignedShort(secondaryIndex), characterArray);
        strings[index] = computedText;
        return computedText;
    }

    public InstructionNode computeInstructionNode(int index, InstructionNode[] c093Arr) {
        if (c093Arr[index] == null) {
            c093Arr[index] = new InstructionNode();
        }
        return c093Arr[index];
    }

    public int computeValue(AsmAnnotationVisitor secondaryAnnotationVisitorBase, int index, boolean condition, char[] characterArray) {
        int savedIndex = index + 2;
        int readOutputIndex = readUnsignedShort(index);
        if (!condition) {
            while (true) {
                int secondaryAlternateIndex = readOutputIndex;
                readOutputIndex--;
                if (secondaryAlternateIndex <= 0) {
                    break;
                }
                savedIndex = computeValue(secondaryAnnotationVisitorBase, savedIndex, null, characterArray);
            }
        } else {
            while (true) {
                int secondaryAuxiliaryIndex = readOutputIndex;
                readOutputIndex--;
                if (secondaryAuxiliaryIndex <= 0) {
                    break;
                }
                savedIndex = computeValue(secondaryAnnotationVisitorBase, savedIndex + 2, computeStringResult(savedIndex, characterArray), characterArray);
            }
        }
        if (secondaryAnnotationVisitorBase != null) {
            secondaryAnnotationVisitorBase.visitEnd();
        }
        return savedIndex;
    }

    public String computeStringResult(int index, char[] characterArray) {
        int readIndex = readUnsignedShort(index);
        if (index == 0 || readIndex == 0) {
            return null;
        }
        return computeStringNode(readIndex, characterArray);
    }

    public int[] convertValueToInts(int index) {
        char[] characterArray = new char[index];
        int secondaryIndex = getValueItem();
        int alternateIndex = secondaryIndex;
        int readIndex = readUnsignedShort(secondaryIndex - 2);
        int auxiliaryIndex = readIndex;
        while (readIndex > 0) {
            String text = computeStringResult(alternateIndex, characterArray);
            int additionalIndex = alternateIndex;
            int workingIndex = alternateIndex + 6;
            int temporaryIndex = convertValueToValueItem(additionalIndex + 2);
            if ("BootstrapMethods".equals(text)) {
                int[] valueArray = new int[readUnsignedShort(workingIndex)];
                int outputIndex = workingIndex + 2;
                int candidateIndex = 0;
                int sourceIndex = 0;
                while (candidateIndex < valueArray.length) {
                    int targetIndex = outputIndex;
                    valueArray[sourceIndex] = targetIndex;
                    sourceIndex++;
                    outputIndex = targetIndex + 4 + (readUnsignedShort(outputIndex + 2) * 2);
                    candidateIndex = sourceIndex;
                }
                return valueArray;
            }
            auxiliaryIndex--;
            alternateIndex = workingIndex + temporaryIndex;
            readIndex = auxiliaryIndex;
        }
        throw new IllegalArgumentException();
    }

    public void setValueEntry(ClassFileParseState secondaryParsedClassInfo) {
        String text = secondaryParsedClassInfo.stringValue;
        Object[] objArr = secondaryParsedClassInfo.objects;
        int index = 0;
        if ((secondaryParsedClassInfo.valueValue & 8) == 0) {
            if ("<init>".equals(secondaryParsedClassInfo.string)) {
                index = 0 + 1;
                objArr[0] = OpcodeCategoryTable.VALUE_6Node;
            } else {
                index = 0 + 1;
                objArr[0] = computeStringItem(this.valueValue + 2, secondaryParsedClassInfo.chars);
            }
        }
        int secondaryIndex = 1;
        while (true) {
            int alternateIndex = secondaryIndex;
            char charAt = text.charAt(secondaryIndex);
            secondaryIndex++;
            switch (charAt) {
                case 'B':
                case 'C':
                case 'I':
                case 'S':
                case 'Z':
                    objArr[index] = OpcodeCategoryTable.VALUE_1Item;
                    index++;
                    break;
                case 'D':
                    objArr[index] = OpcodeCategoryTable.VALUE_3Node;
                    index++;
                    break;
                case 'E':
                case 'G':
                case 'H':
                case 'K':
                case 'M':
                case 'N':
                case 'O':
                case 'P':
                case 'Q':
                case 'R':
                case 'T':
                case 'U':
                case 'V':
                case 'W':
                case 'X':
                case 'Y':
                default:
                    secondaryParsedClassInfo.valueEntry = index;
                    return;
                case 'F':
                    objArr[index] = OpcodeCategoryTable.VALUE_2Item;
                    index++;
                    break;
                case 'J':
                    objArr[index] = OpcodeCategoryTable.VALUE_4Table;
                    index++;
                    break;
                case 'L':
                    while (text.charAt(secondaryIndex) != ';') {
                        secondaryIndex++;
                    }
                    int auxiliaryIndex = index;
                    index++;
                    String substring = text.substring(alternateIndex + 1, secondaryIndex);
                    secondaryIndex++;
                    objArr[auxiliaryIndex] = substring;
                    break;
                case '[':
                    while (text.charAt(secondaryIndex) == '[') {
                        secondaryIndex++;
                    }
                    if (text.charAt(secondaryIndex) == 'L') {
                        do {
                            secondaryIndex++;
                        } while (text.charAt(secondaryIndex) != ';');
                    }
                    int additionalIndex = index;
                    secondaryIndex++;
                    index++;
                    objArr[additionalIndex] = text.substring(alternateIndex, secondaryIndex);
                    break;
            }
        }
    }

    public NamedAttributeChain computeNamedAttributeChain(NamedAttributeChain[] c179Arr, String text, int index, int secondaryIndex, char[] characterArray, int alternateIndex, InstructionNode[] c093Arr) {
        if (secondaryIndex > this.rawClassBytes.length - index) {
            throw new IllegalArgumentException();
        }
        int length = c179Arr.length;
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < length) {
            NamedAttributeChain secondaryNamedAttributeChain = c179Arr[auxiliaryIndex];
            if (secondaryNamedAttributeChain.string.equals(text)) {
                return secondaryNamedAttributeChain.setClassFileByteBuffer(this, index, secondaryIndex, characterArray, alternateIndex, c093Arr);
            }
            auxiliaryIndex++;
            outputIndex = auxiliaryIndex;
        }
        return new NamedAttributeChain(text).setClassFileByteBuffer(this, index, secondaryIndex, null, -1, null);
    }

    public int computeValue(int index, Object[] objArr, int secondaryIndex, char[] characterArray, InstructionNode[] c093Arr) {
        int alternateIndex = this.rawClassBytes[index] & 255;
        int resultIndex = index + 1;
        switch (alternateIndex) {
            case 0:
                objArr[secondaryIndex] = OpcodeCategoryTable.VALUE_0Entry;
                return resultIndex;
            case 1:
                objArr[secondaryIndex] = OpcodeCategoryTable.VALUE_1Item;
                return resultIndex;
            case 2:
                objArr[secondaryIndex] = OpcodeCategoryTable.VALUE_2Item;
                return resultIndex;
            case 3:
                objArr[secondaryIndex] = OpcodeCategoryTable.VALUE_3Node;
                return resultIndex;
            case 4:
                objArr[secondaryIndex] = OpcodeCategoryTable.VALUE_4Table;
                return resultIndex;
            case 5:
                objArr[secondaryIndex] = OpcodeCategoryTable.VALUE_5Node;
                return resultIndex;
            case 6:
                objArr[secondaryIndex] = OpcodeCategoryTable.VALUE_6Node;
                return resultIndex;
            case 7:
                String text = computeStringItem(resultIndex, characterArray);
                int auxiliaryIndex = resultIndex + 2;
                objArr[secondaryIndex] = text;
                return auxiliaryIndex;
            case 8:
                InstructionNode secondaryInstructionNode = setValueItem(readUnsignedShort(resultIndex), c093Arr);
                int additionalIndex = resultIndex + 2;
                objArr[secondaryIndex] = secondaryInstructionNode;
                return additionalIndex;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final int getValueItem() {
        int secondaryIndex = this.valueValue + 8 + (readUnsignedShort(this.valueValue + 6) * 2);
        int outputIndex = secondaryIndex + 2;
        int readIndex = readUnsignedShort(secondaryIndex);
        while (true) {
            int index = readIndex;
            readIndex--;
            if (index <= 0) {
                break;
            }
            int alternateIndex = outputIndex;
            outputIndex += 8;
            int auxiliaryIndex = readUnsignedShort(alternateIndex + 6);
            while (auxiliaryIndex-- > 0) {
                    int additionalIndex = outputIndex;
                    outputIndex = additionalIndex + 6 + convertValueToValueItem(additionalIndex + 2);
            }
        }
        int workingIndex = outputIndex;
        int temporaryIndex = outputIndex + 2;
        int candidateIndex = readUnsignedShort(workingIndex);
        while (true) {
            int sourceIndex = candidateIndex;
            candidateIndex--;
            if (sourceIndex <= 0) {
                return temporaryIndex + 2;
            }
            int targetIndex = temporaryIndex;
            temporaryIndex += 8;
            int resultIndex = readUnsignedShort(targetIndex + 6);
            while (resultIndex-- > 0) {
                    int pendingIndex = temporaryIndex;
                    temporaryIndex = pendingIndex + 6 + convertValueToValueItem(pendingIndex + 2);
            }
        }
    }

    public void processMethodVisitorBase(MethodVisitorBase secondaryMethodVisitorBase, ClassFileParseState secondaryParsedClassInfo, int index, boolean condition) {
        int secondaryIndex = this.rawClassBytes[index] & 255;
        int alternateIndex = index + 1;
        secondaryMethodVisitorBase.setValueSource(secondaryIndex, condition);
        char[] characterArray = secondaryParsedClassInfo.chars;
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < secondaryIndex) {
            int additionalIndex = alternateIndex;
            alternateIndex += 2;
            int readIndex = readUnsignedShort(additionalIndex);
            while (true) {
                int workingIndex = readIndex;
                readIndex--;
                if (workingIndex <= 0) {
                    break;
                }
                alternateIndex = computeValue(secondaryMethodVisitorBase.setAnnotationWriters(auxiliaryIndex, computeStringResult(alternateIndex, characterArray), condition), alternateIndex + 2, true, characterArray);
            }
            auxiliaryIndex++;
            outputIndex = auxiliaryIndex;
        }
    }

    public void setValueItemValue(int index, InstructionNode[] c093Arr) {
        if (c093Arr[index] == null) {
            InstructionNode computedInstructionNode = computeInstructionNode(index, c093Arr);
            computedInstructionNode.valueItem = (short) (computedInstructionNode.valueItem | 1);
        }
    }

    public String computeString(int index, int secondaryIndex, char[] characterArray) {
        int alternateIndex = index;
        int auxiliaryIndex = index + secondaryIndex;
        int outputIndex = 0;
        byte[] secondaryBArr = this.rawClassBytes;
        while (alternateIndex < auxiliaryIndex) {
            byte byteValue = secondaryBArr[alternateIndex];
            alternateIndex++;
            if ((byteValue & 128) == 0) {
                int additionalIndex = outputIndex;
                outputIndex++;
                characterArray[additionalIndex] = (char) (byteValue & 127);
            } else if ((byteValue & 224) == 192) {
                int workingIndex = outputIndex;
                outputIndex++;
                int temporaryIndex = secondaryBArr[alternateIndex] & 63;
                alternateIndex++;
                characterArray[workingIndex] = (char) (((byteValue & 31) << 6) + temporaryIndex);
            } else {
                int candidateIndex = outputIndex;
                outputIndex++;
                int sourceIndex = secondaryBArr[alternateIndex] & 63;
                int targetIndex = alternateIndex + 1;
                int resultIndex = ((byteValue & 15) << 12) + (sourceIndex << 6);
                int pendingIndex = secondaryBArr[targetIndex] & 63;
                alternateIndex = targetIndex + 1;
                characterArray[candidateIndex] = (char) (resultIndex + pendingIndex);
            }
        }
        return new String(characterArray, 0, outputIndex);
    }

    public int setValueItem(int index, boolean condition, boolean secondaryCondition, ClassFileParseState secondaryParsedClassInfo) {
        int secondaryIndex;
        ClassFileParseState outputParsedClassInfo;
        int outputIndex;
        ClassFileParseState alternateParsedClassInfo;
        int alternateIndex = index;
        char[] characterArray = secondaryParsedClassInfo.chars;
        InstructionNode[] c093Arr = secondaryParsedClassInfo.instructionNodesValue;
        if (condition) {
            outputParsedClassInfo = secondaryParsedClassInfo;
            int auxiliaryIndex = this.rawClassBytes[alternateIndex] & 255;
            alternateIndex++;
            secondaryIndex = auxiliaryIndex;
        } else {
            secondaryIndex = 255;
            outputParsedClassInfo = secondaryParsedClassInfo;
            outputParsedClassInfo.valueNode = -1;
        }
        outputParsedClassInfo.valueMap = 0;
        if (secondaryIndex < 64) {
            outputIndex = secondaryIndex;
            alternateParsedClassInfo = secondaryParsedClassInfo;
            secondaryParsedClassInfo.value = 3;
            secondaryParsedClassInfo.valueItem = 0;
        } else if (secondaryIndex < 128) {
            outputIndex = secondaryIndex - 64;
            alternateParsedClassInfo = secondaryParsedClassInfo;
            alternateIndex = computeValue(alternateIndex, secondaryParsedClassInfo.objectsValue, 0, characterArray, c093Arr);
            secondaryParsedClassInfo.value = 4;
            secondaryParsedClassInfo.valueItem = 1;
        } else {
            if (secondaryIndex < 247) {
                throw new IllegalArgumentException();
            }
            int additionalIndex = alternateIndex;
            alternateIndex += 2;
            outputIndex = readUnsignedShort(additionalIndex);
            if (secondaryIndex == 247) {
                alternateParsedClassInfo = secondaryParsedClassInfo;
                alternateIndex = computeValue(alternateIndex, secondaryParsedClassInfo.objectsValue, 0, characterArray, c093Arr);
                secondaryParsedClassInfo.value = 4;
                secondaryParsedClassInfo.valueItem = 1;
            } else if (secondaryIndex >= 248 && secondaryIndex < 251) {
                alternateParsedClassInfo = secondaryParsedClassInfo;
                secondaryParsedClassInfo.value = 2;
                secondaryParsedClassInfo.valueMap = 251 - secondaryIndex;
                secondaryParsedClassInfo.valueEntry -= secondaryParsedClassInfo.valueMap;
                secondaryParsedClassInfo.valueItem = 0;
            } else if (secondaryIndex == 251) {
                alternateParsedClassInfo = secondaryParsedClassInfo;
                secondaryParsedClassInfo.value = 3;
                secondaryParsedClassInfo.valueItem = 0;
            } else if (secondaryIndex < 255) {
                int workingIndex = secondaryCondition ? secondaryParsedClassInfo.valueEntry : 0;
                int temporaryIndex = secondaryIndex - 251;
                int candidateIndex = temporaryIndex;
                while (temporaryIndex > 0) {
                    candidateIndex--;
                    int computedIndex = computeValue(alternateIndex, secondaryParsedClassInfo.objects, workingIndex, characterArray, c093Arr);
                    workingIndex++;
                    alternateIndex = computedIndex;
                    temporaryIndex = candidateIndex;
                }
                alternateParsedClassInfo = secondaryParsedClassInfo;
                secondaryParsedClassInfo.value = 1;
                secondaryParsedClassInfo.valueMap = secondaryIndex - 251;
                secondaryParsedClassInfo.valueEntry += secondaryParsedClassInfo.valueMap;
                secondaryParsedClassInfo.valueItem = 0;
            } else {
                int readIndex = readUnsignedShort(alternateIndex);
                int sourceIndex = 0;
                int targetIndex = alternateIndex + 2;
                secondaryParsedClassInfo.value = 0;
                secondaryParsedClassInfo.valueMap = readIndex;
                secondaryParsedClassInfo.valueEntry = readIndex;
                int resultIndex = 0;
                while (sourceIndex < readIndex) {
                    int pendingIndex = resultIndex;
                    resultIndex++;
                    targetIndex = computeValue(targetIndex, secondaryParsedClassInfo.objects, pendingIndex, characterArray, c093Arr);
                    sourceIndex = resultIndex;
                }
                int readValueItem = readUnsignedShort(targetIndex);
                int processedIndex = 0;
                alternateIndex = targetIndex + 2;
                secondaryParsedClassInfo.valueItem = readValueItem;
                int resolvedIndex = 0;
                while (processedIndex < readValueItem) {
                    int fallbackIndex = resolvedIndex;
                    resolvedIndex++;
                    alternateIndex = computeValue(alternateIndex, secondaryParsedClassInfo.objectsValue, fallbackIndex, characterArray, c093Arr);
                    processedIndex = resolvedIndex;
                }
                alternateParsedClassInfo = secondaryParsedClassInfo;
            }
        }
        alternateParsedClassInfo.valueNode += outputIndex + 1;
        int backupIndex = alternateIndex;
        setValueItem(secondaryParsedClassInfo.valueNode, c093Arr);
        return backupIndex;
    }

    public int computeValue(int[] valueArray, int index) {
        if (valueArray != null && index < valueArray.length && readUnsignedByte(valueArray[index]) >= 67) {
            return readUnsignedShort(valueArray[index] + 1);
        }
        return -1;
    }

    public int setTypePath(ClassFileParseState secondaryParsedClassInfo, int index) {
        int secondaryIndex;
        int secondaryValueTable;
        int alternateIndex = convertValueToValueItem(index);
        switch (alternateIndex >>> 24) {
            case 0:
            case 1:
            case 22:
                secondaryIndex = index + 2;
                secondaryValueTable = alternateIndex & OpcodeCategoryTable.VALUE_N65536;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            default:
                throw new IllegalArgumentException();
            case 16:
            case 17:
            case 18:
            case 23:
            case 66:
                secondaryIndex = index + 3;
                secondaryValueTable = alternateIndex & (-256);
                break;
            case 19:
            case 20:
            case 21:
                secondaryIndex = index + 1;
                secondaryValueTable = alternateIndex & (-16777216);
                break;
            case 64:
            case 65:
                secondaryValueTable = alternateIndex & (-16777216);
                secondaryIndex = index + 3;
                int readIndex = readUnsignedShort(index + 1);
                secondaryParsedClassInfo.instructionNodesEntry = new InstructionNode[readIndex];
                secondaryParsedClassInfo.instructionNodes = new InstructionNode[readIndex];
                int outputIndex = 0;
                secondaryParsedClassInfo.ints = new int[readIndex];
                int auxiliaryIndex = 0;
                while (outputIndex < readIndex) {
                    int additionalIndex = readUnsignedShort(secondaryIndex);
                    int workingIndex = readUnsignedShort(secondaryIndex + 2);
                    int temporaryIndex = secondaryIndex;
                    secondaryIndex += 6;
                    int candidateIndex = readUnsignedShort(temporaryIndex + 4);
                    secondaryParsedClassInfo.instructionNodesEntry[auxiliaryIndex] = setValueItem(additionalIndex, secondaryParsedClassInfo.instructionNodesValue);
                    secondaryParsedClassInfo.instructionNodes[auxiliaryIndex] = setValueItem(additionalIndex + workingIndex, secondaryParsedClassInfo.instructionNodesValue);
                    int sourceIndex = auxiliaryIndex;
                    auxiliaryIndex++;
                    secondaryParsedClassInfo.ints[sourceIndex] = candidateIndex;
                    outputIndex = auxiliaryIndex;
                }
                break;
            case 67:
            case 68:
            case 69:
            case 70:
                secondaryIndex = index + 3;
                secondaryValueTable = alternateIndex & (-16777216);
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                secondaryIndex = index + 4;
                secondaryValueTable = alternateIndex & (-16776961);
                break;
        }
        secondaryParsedClassInfo.valueTable = secondaryValueTable;
        int targetIndex = readUnsignedByte(secondaryIndex);
        secondaryParsedClassInfo.typePath = targetIndex == 0 ? null : new TypePath(this.rawClassBytes, secondaryIndex);
        return secondaryIndex + 1 + (2 * targetIndex);
    }

    public Object computeObject(int index, char[] characterArray) {
        int secondaryIndex = this.intsValue[index];
        switch (this.rawClassBytes[secondaryIndex - 1]) {
            case 3:
                return Integer.valueOf(convertValueToValueItem(secondaryIndex));
            case 4:
                return Float.valueOf(Float.intBitsToFloat(convertValueToValueItem(secondaryIndex)));
            case 5:
                return Long.valueOf(convertValueToValueEntry(secondaryIndex));
            case 6:
                return Double.valueOf(Double.longBitsToDouble(convertValueToValueEntry(secondaryIndex)));
            case 7:
                return VerificationType.fromFieldDescriptor(computeStringResult(secondaryIndex, characterArray));
            case 8:
                return computeStringResult(secondaryIndex, characterArray);
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            default:
                throw new IllegalArgumentException();
            case 15:
                int readIndex = readUnsignedByte(secondaryIndex);
                int alternateIndex = this.intsValue[readUnsignedShort(secondaryIndex + 1)];
                int auxiliaryIndex = this.intsValue[readUnsignedShort(alternateIndex + 2)];
                return new InstructionStreamReader(readIndex, computeStringItem(alternateIndex, characterArray), computeStringResult(auxiliaryIndex, characterArray), computeStringResult(auxiliaryIndex + 2, characterArray), this.rawClassBytes[alternateIndex - 1] == 11);
            case 16:
                return VerificationType.fromMethodDescriptor(computeStringResult(secondaryIndex, characterArray));
            case 17:
                return computeInvokeDynamicCallSite(index, characterArray);
        }
    }

    public InvokeDynamicCallSite computeInvokeDynamicCallSite(int index, char[] characterArray) {
        InvokeDynamicCallSite invokeDynamicCallSite = this.invokeDynamicCallSites[index];
        if (invokeDynamicCallSite != null) {
            return invokeDynamicCallSite;
        }
        int secondaryIndex = this.intsValue[index];
        int alternateIndex = this.intsValue[readUnsignedShort(secondaryIndex + 2)];
        String text = computeStringResult(alternateIndex, characterArray);
        String computedText = computeStringResult(alternateIndex + 2, characterArray);
        int auxiliaryIndex = this.ints[readUnsignedShort(secondaryIndex)];
        InstructionStreamReader instructionStreamReader = (InstructionStreamReader) computeObject(readUnsignedShort(auxiliaryIndex), characterArray);
        Object[] objArr = new Object[readUnsignedShort(auxiliaryIndex + 2)];
        int additionalIndex = auxiliaryIndex + 4;
        int outputIndex = 0;
        int workingIndex = 0;
        while (outputIndex < objArr.length) {
            Object objM = computeObject(readUnsignedShort(additionalIndex), characterArray);
            additionalIndex += 2;
            objArr[workingIndex] = objM;
            workingIndex++;
            outputIndex = workingIndex;
        }
        InvokeDynamicCallSite[] c512Arr = this.invokeDynamicCallSites;
        InvokeDynamicCallSite resultInvokeDynamicCallSite = new InvokeDynamicCallSite(text, computedText, instructionStreamReader, objArr);
        c512Arr[index] = resultInvokeDynamicCallSite;
        return resultInvokeDynamicCallSite;
    }
}
