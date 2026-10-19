package com.allatori.bytecode.analysis;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.util.MalformedBytecodeException;


public class InstructionPatternMatcher {
    public static final Map<String, String> entries = new HashMap<String, String>();
    public static final int VALUE_32767 = 32767;
    public BytecodeInstructionHandle[] bytecodeInstructionHandles;
    public String string;
    public DoublyLinkedNode doublyLinkedNode;

    public final Iterator convertStringToIterator(String text) {
        return matchInstructionSequence(text, this.doublyLinkedNode.getHead(), null);
    }

    public final Iterator computeIterator(String text, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        return matchInstructionSequence(text, secondaryBytecodeInstructionHandle, null);
    }

    public static final char convertValueToValue(short shortValue) {
        return (char) (shortValue + VALUE_32767);
    }

    public BytecodeInstructionHandle[] extractInstructionRange(int index, int secondaryIndex) {
        BytecodeInstructionHandle[] c323Arr = new BytecodeInstructionHandle[secondaryIndex];
        System.arraycopy(this.bytecodeInstructionHandles, index, c323Arr, 0, secondaryIndex);
        return c323Arr;
    }

    public final DoublyLinkedNode getDoublyLinkedNode() {
        return this.doublyLinkedNode;
    }

    public final Iterator computeIterator(String secondaryText, InstructionSequenceMatcher instructionSequenceMatcher) {
        return matchInstructionSequence(secondaryText, this.doublyLinkedNode.getHead(), instructionSequenceMatcher);
    }

    public InstructionPatternMatcher(DoublyLinkedNode secondaryDoublyLinkedNode) {
        this.doublyLinkedNode = secondaryDoublyLinkedNode;
        setString();
    }

    public static final String convertStringToStringValue(String text) {
        String lowerCase = text.toLowerCase(Locale.ENGLISH);
        StringBuffer stringBuffer = new StringBuffer();
        int length = text.length();
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            char charAt = lowerCase.charAt(secondaryIndex);
            char character = charAt;
            if (Character.isLetterOrDigit(charAt)) {
                StringBuffer secondaryStringBuffer = new StringBuffer();
                char secondaryCharAt = character;
                while (true) {
                    if ((!Character.isLetterOrDigit(secondaryCharAt) && character != '_') || secondaryIndex >= length) {
                        break;
                    }
                    secondaryIndex++;
                    secondaryStringBuffer.append(character);
                    if (secondaryIndex >= length) {
                        break;
                    }
                    secondaryCharAt = lowerCase.charAt(secondaryIndex);
                    character = secondaryCharAt;
                }
                secondaryIndex--;
                stringBuffer.append(convertStringToStringEntry(secondaryStringBuffer.toString()));
            } else if (!Character.isWhitespace(character)) {
                stringBuffer.append(character);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return stringBuffer.toString();
    }

    public static final String computeString(String text, boolean condition) {
        StringBuffer stringBuffer = new StringBuffer();
        int index = 0;
        int secondaryIndex = 0;
        while (index < text.length()) {
            char charAt = text.charAt(secondaryIndex);
            if (charAt < 32767) {
                stringBuffer.append(charAt);
            } else if (condition) {
                stringBuffer.append(BytecodeConstants.stringsList[charAt - VALUE_32767]);
            } else {
                stringBuffer.append(charAt - VALUE_32767);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return stringBuffer.toString();
    }

    public final void setString() {
        int secondaryIndex = this.doublyLinkedNode.getValueValue();
        char[] characterArray = new char[secondaryIndex];
        this.bytecodeInstructionHandles = this.doublyLinkedNode.getBytecodeInstructionHandles();
        int index = 0;
        int alternateIndex = 0;
        while (index < secondaryIndex) {
            int auxiliaryIndex = alternateIndex;
            char charValue = convertValueToValue(this.bytecodeInstructionHandles[auxiliaryIndex].getInstruction().getOpcode());
            alternateIndex++;
            characterArray[auxiliaryIndex] = charValue;
            index = alternateIndex;
        }
        this.string = new String(characterArray);
    }

    static {
        entries.put("arithmeticinstruction", "(irem|lrem|iand|ior|ineg|isub|lneg|fneg|fmul|ldiv|fadd|lxor|frem|idiv|land|ixor|ishr|fsub|lshl|fdiv|iadd|lor|dmul|lsub|ishl|imul|lmul|lushr|dneg|iushr|lshr|ddiv|drem|dadd|ladd|dsub)");
        entries.put("invokeinstruction", "(invokevirtual|invokeinterface|invokestatic|invokespecial)");
        entries.put("arrayinstruction", "(baload|aastore|saload|caload|fastore|lastore|iaload|castore|iastore|aaload|bastore|sastore|faload|laload|daload|dastore)");
        entries.put("gotoinstruction", "(goto|goto_w)");
        entries.put("conversioninstruction", "(d2l|l2d|i2s|d2i|l2i|i2b|l2f|d2f|f2i|i2d|i2l|f2d|i2c|f2l|i2f)");
        entries.put("localvariableinstruction", "(fstore|iinc|lload|dstore|dload|iload|aload|astore|istore|fload|lstore)");
        entries.put("loadinstruction", "(fload|dload|lload|iload|aload)");
        entries.put("fieldinstruction", "(getfield|putstatic|getstatic|putfield)");
        entries.put("cpinstruction", "(ldc2_w|invokeinterface|multianewarray|putstatic|instanceof|getstatic|checkcast|getfield|invokespecial|ldc_w|invokestatic|invokevirtual|putfield|ldc|new|anewarray)");
        entries.put("stackinstruction", "(dup2|swap|dup2_x2|pop|pop2|dup|dup2_x1|dup_x2|dup_x1)");
        entries.put("branchinstruction", "(ifle|if_acmpne|if_icmpeq|if_acmpeq|ifnonnull|goto_w|iflt|ifnull|if_icmpne|tableswitch|if_icmple|ifeq|if_icmplt|jsr_w|if_icmpgt|ifgt|jsr|goto|ifne|ifge|lookupswitch|if_icmpge)");
        entries.put("returninstruction", "(lreturn|ireturn|freturn|dreturn|areturn|return)");
        entries.put("storeinstruction", "(istore|fstore|dstore|astore|lstore)");
        entries.put("select", "(tableswitch|lookupswitch)");
        entries.put("ifinstruction", "(ifeq|ifgt|if_icmpne|if_icmpeq|ifge|ifnull|ifne|if_icmple|if_icmpge|if_acmpeq|if_icmplt|if_acmpne|ifnonnull|iflt|if_icmpgt|ifle)");
        entries.put("jsrinstruction", "(jsr|jsr_w)");
        entries.put("variablelengthinstruction", "(tableswitch|jsr|goto|lookupswitch)");
        entries.put("unconditionalbranch", "(goto|jsr|jsr_w|athrow|goto_w)");
        entries.put("constantpushinstruction", "(dconst|bipush|sipush|fconst|iconst|lconst)");
        entries.put("typedinstruction", "(imul|lsub|aload|fload|lor|new|aaload|fcmpg|iand|iaload|lrem|idiv|d2l|isub|dcmpg|dastore|ret|f2d|f2i|drem|iinc|i2c|checkcast|frem|lreturn|astore|lushr|daload|dneg|fastore|istore|lshl|ldiv|lstore|areturn|ishr|ldc_w|invokeinterface|aastore|lxor|ishl|l2d|i2f|return|faload|sipush|iushr|caload|instanceof|invokespecial|putfield|fmul|ireturn|laload|d2f|lneg|ixor|i2l|fdiv|lastore|multianewarray|i2b|getstatic|i2d|putstatic|fcmpl|saload|ladd|irem|dload|jsr_w|dconst|dcmpl|fsub|freturn|ldc|aconst_null|castore|lmul|ldc2_w|dadd|iconst|f2l|ddiv|dstore|land|jsr|anewarray|dmul|bipush|dsub|sastore|d2i|i2s|lshr|iadd|l2i|lload|bastore|fstore|fneg|iload|fadd|baload|fconst|ior|ineg|dreturn|l2f|lconst|getfield|invokevirtual|invokestatic|iastore)");
        entries.put("popinstruction", "(fstore|dstore|pop|pop2|astore|putstatic|istore|lstore)");
        entries.put("allocationinstruction", "(multianewarray|new|anewarray|newarray)");
        entries.put("indexedinstruction", "(lload|lstore|fload|ldc2_w|invokeinterface|multianewarray|astore|dload|putstatic|instanceof|getstatic|checkcast|getfield|invokespecial|dstore|istore|iinc|ldc_w|ret|fstore|invokestatic|iload|putfield|invokevirtual|ldc|new|aload|anewarray)");
        entries.put("pushinstruction", "(dup|lload|dup2|bipush|fload|ldc2_w|sipush|lconst|fconst|dload|getstatic|ldc_w|aconst_null|dconst|iload|ldc|iconst|aload)");
        entries.put("stackproducer", "(imul|lsub|aload|fload|lor|new|aaload|fcmpg|iand|iaload|lrem|idiv|d2l|isub|dcmpg|dup|f2d|f2i|drem|i2c|checkcast|frem|lushr|daload|dneg|lshl|ldiv|ishr|ldc_w|invokeinterface|lxor|ishl|l2d|i2f|faload|sipush|iushr|caload|instanceof|invokespecial|fmul|laload|d2f|lneg|ixor|i2l|fdiv|getstatic|i2b|swap|i2d|dup2|fcmpl|saload|ladd|irem|dload|jsr_w|dconst|dcmpl|fsub|ldc|arraylength|aconst_null|tableswitch|lmul|ldc2_w|iconst|dadd|f2l|ddiv|land|jsr|anewarray|dmul|bipush|dsub|d2i|newarray|i2s|lshr|iadd|lload|l2i|fneg|iload|fadd|baload|fconst|lookupswitch|ior|ineg|lconst|l2f|getfield|invokevirtual|invokestatic)");
        entries.put("stackconsumer", "(imul|lsub|lor|iflt|fcmpg|if_icmpgt|iand|ifeq|if_icmplt|lrem|ifnonnull|idiv|d2l|isub|dcmpg|dastore|if_icmpeq|f2d|f2i|drem|i2c|checkcast|frem|lreturn|astore|lushr|pop2|monitorexit|dneg|fastore|istore|lshl|ldiv|lstore|areturn|if_icmpge|ishr|monitorenter|invokeinterface|aastore|lxor|ishl|l2d|i2f|return|iushr|instanceof|invokespecial|fmul|ireturn|d2f|lneg|ixor|pop|i2l|ifnull|fdiv|lastore|i2b|if_acmpeq|ifge|swap|i2d|putstatic|fcmpl|ladd|irem|dcmpl|fsub|freturn|ifgt|castore|lmul|dadd|f2l|ddiv|dstore|land|if_icmpne|if_acmpne|dmul|dsub|sastore|ifle|d2i|i2s|lshr|iadd|l2i|bastore|fstore|fneg|fadd|ior|ineg|ifne|dreturn|l2f|if_icmple|getfield|invokevirtual|invokestatic|iastore)");
        entries.put("exceptionthrower", "(irem|lrem|laload|putstatic|baload|dastore|areturn|getstatic|ldiv|anewarray|iastore|castore|idiv|saload|lastore|fastore|putfield|lreturn|caload|getfield|return|aastore|freturn|newarray|instanceof|multianewarray|athrow|faload|iaload|aaload|dreturn|monitorenter|checkcast|bastore|arraylength|new|invokevirtual|sastore|ldc_w|ireturn|invokespecial|monitorexit|invokeinterface|ldc|invokestatic|daload)");
        entries.put("loadclass", "(multianewarray|invokeinterface|instanceof|invokespecial|putfield|checkcast|putstatic|invokevirtual|new|getstatic|invokestatic|getfield|anewarray)");
        entries.put("instructiontargeter", "(ifle|if_acmpne|if_icmpeq|if_acmpeq|ifnonnull|goto_w|iflt|ifnull|if_icmpne|tableswitch|if_icmple|ifeq|if_icmplt|jsr_w|if_icmpgt|ifgt|jsr|goto|ifne|ifge|lookupswitch|if_icmpge)");
        entries.put("if_icmp", "(if_icmpne|if_icmpeq|if_icmple|if_icmpge|if_icmplt|if_icmpgt)");
        entries.put("if_acmp", "(if_acmpeq|if_acmpne)");
        entries.put("if", "(ifeq|ifne|iflt|ifge|ifgt|ifle)");
        entries.put("iconst", computeString((short) 3, (short) 8, (short) 2));
        entries.put("lconst", new String(new char[]{'(', convertValueToValue((short) 9), '|', convertValueToValue((short) 10), ')'}));
        entries.put("dconst", new String(new char[]{'(', convertValueToValue((short) 14), '|', convertValueToValue((short) 15), ')'}));
        entries.put("fconst", new String(new char[]{'(', convertValueToValue((short) 11), '|', convertValueToValue((short) 12), ')'}));
        entries.put("iload", computeString((short) 26, (short) 29, (short) 21));
        entries.put("dload", computeString((short) 38, (short) 41, (short) 24));
        entries.put("fload", computeString((short) 34, (short) 37, (short) 23));
        entries.put("aload", computeString((short) 42, (short) 45, (short) 25));
        entries.put("istore", computeString((short) 59, (short) 62, (short) 54));
        entries.put("dstore", computeString((short) 71, (short) 74, (short) 57));
        entries.put("fstore", computeString((short) 67, (short) 70, (short) 56));
        entries.put("astore", computeString((short) 75, (short) 78, (short) 58));
        for (String text : entries.keySet()) {
            String secondaryText = (String) entries.get(text);
            if (secondaryText.charAt(1) < 32767) {
                entries.put(text, convertStringToStringValue(secondaryText));
            }
        }
        StringBuffer stringBuffer = new StringBuffer("(");
        short shortValue = 0;
        while (true) {
            short secondaryIndex = shortValue;
            if (shortValue >= 256) {
                stringBuffer.append(')');
                entries.put("instruction", stringBuffer.toString());
                break;
            } else {
                if (BytecodeConstants.shorts[secondaryIndex] != -1) {
                    stringBuffer.append(convertValueToValue(secondaryIndex));
                    if (secondaryIndex < 255) {
                        stringBuffer.append('|');
                    }
                }
                shortValue = (short) (secondaryIndex + 1);
            }
        }
    }

    public static final String convertStringToStringEntry(String text) {
        String resultText = (String) entries.get(text);
        if (resultText != null) {
            return resultText;
        }
        short shortValue = 0;
        while (true) {
            short secondaryIndex = shortValue;
            if (shortValue >= 256) {
                throw new RuntimeException("Instruction unknown: " + text);
            }
            if (text.equals(BytecodeConstants.stringsList[secondaryIndex])) {
                return "" + convertValueToValue(secondaryIndex);
            }
            shortValue = (short) (secondaryIndex + 1);
        }
    }

    public final Iterator matchInstructionSequence(String text, BytecodeInstructionHandle secondaryBytecodeInstructionHandle, InstructionSequenceMatcher instructionSequenceMatcher) {
        int index;
        String secondaryText = convertStringToStringValue(text);
        int secondaryIndex = -1;
        int outputIndex = 0;
        int alternateIndex = 0;
        while (true) {
            if (outputIndex >= this.bytecodeInstructionHandles.length) {
                index = -1;
                break;
            }
            if (this.bytecodeInstructionHandles[alternateIndex] == secondaryBytecodeInstructionHandle) {
                index = alternateIndex;
                secondaryIndex = index;
                break;
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        if (index == -1) {
            throw new MalformedBytecodeException("Instruction handle " + secondaryBytecodeInstructionHandle + " not found in instruction list.");
        }
        Pattern patternCompile = Pattern.compile(secondaryText);
        ArrayList arrayList = new ArrayList();
        Matcher matcher = patternCompile.matcher(this.string);
        int auxiliaryIndex = secondaryIndex;
        while (auxiliaryIndex < this.string.length() && matcher.find(secondaryIndex)) {
            int start = matcher.start();
            int end = matcher.end();
            BytecodeInstructionHandle[] bytecodeInstructionHandleArray = extractInstructionRange(start, (end - start) + 1);
            if (instructionSequenceMatcher == null || instructionSequenceMatcher.matchesSequence(bytecodeInstructionHandleArray)) {
                arrayList.add(bytecodeInstructionHandleArray);
            }
            auxiliaryIndex = end;
            secondaryIndex = auxiliaryIndex;
        }
        return arrayList.iterator();
    }

    public static String computeString(short shortValue, short secondaryShortValue, short alternateShortValue) {
        StringBuffer stringBuffer = new StringBuffer("(");
        short outputShortValue = shortValue;
        short auxiliaryShortValue = outputShortValue;
        while (outputShortValue <= secondaryShortValue) {
            stringBuffer.append(convertValueToValue(auxiliaryShortValue));
            stringBuffer.append('|');
            auxiliaryShortValue = (short) (auxiliaryShortValue + 1);
            outputShortValue = auxiliaryShortValue;
        }
        stringBuffer.append(convertValueToValue(alternateShortValue));
        stringBuffer.append(")");
        return stringBuffer.toString();
    }
}
