package com.allatori.classfile.constpool;
import com.allatori.config.*;
import com.allatori.config.PropertyEntryNode;

public class ClassEntry {
    public final String className;

    public ClassEntry(String text) {
        this.className = text;
    }

    public void processPropertyEntryNode(PropertyEntryNode propertyEntryNode) {
        computeValue(this.className, 0, propertyEntryNode);
    }

    public void processPropertyEntryNodeValue(PropertyEntryNode propertyEntryNode) {
        int index;
        char charAt;
        String text = this.className;
        int length = text.length();
        if (text.charAt(0) != '<') {
            index = 0;
        } else {
            index = 2;
            do {
                int indexOf = text.indexOf(58, index);
                propertyEntryNode.processStringEntry(text.substring(index - 1, indexOf));
                int secondaryIndex = indexOf + 1;
                int alternateIndex = secondaryIndex;
                char secondaryCharAt = text.charAt(secondaryIndex);
                if (secondaryCharAt == 'L' || secondaryCharAt == '[' || secondaryCharAt == 'T') {
                    alternateIndex = computeValue(text, alternateIndex, propertyEntryNode.end());
                }
                String secondaryText = text;
                while (true) {
                    charAt = secondaryText.charAt(alternateIndex);
                    index = alternateIndex + 1;
                    if (charAt != ':') {
                        break;
                    }
                    secondaryText = text;
                    alternateIndex = computeValue(secondaryText, index, propertyEntryNode.next());
                }
            } while (charAt != '>');
        }
        if (text.charAt(index) != '(') {
            int computedIndex = computeValue(text, index, propertyEntryNode.or());
            while (true) {
                int auxiliaryIndex = computedIndex;
                if (computedIndex >= length) {
                    return;
                } else {
                    computedIndex = computeValue(text, auxiliaryIndex, propertyEntryNode.and());
                }
            }
        } else {
            String alternateText = text;
            int additionalIndex = index + 1;
            while (alternateText.charAt(additionalIndex) != ')') {
                alternateText = text;
                additionalIndex = computeValue(alternateText, additionalIndex, propertyEntryNode.setEnabled());
            }
            int outputIndex = computeValue(text, additionalIndex + 1, propertyEntryNode.getPropertyEntryNodeValue());
            while (true) {
                int workingIndex = outputIndex;
                if (outputIndex >= length) {
                    return;
                } else {
                    outputIndex = computeValue(text, workingIndex + 1, propertyEntryNode.getPropertyEntryNode());
                }
            }
        }
    }

    public static int computeValue(String text, int index, PropertyEntryNode propertyEntryNode) {
        char charAt;
        char secondaryCharAt = text.charAt(index);
        int resultIndex = index + 1;
        switch (secondaryCharAt) {
            case 'B':
            case 'C':
            case 'D':
            case 'F':
            case 'I':
            case 'J':
            case 'S':
            case 'V':
            case 'Z':
                
                propertyEntryNode.setSeparator(secondaryCharAt);
                return resultIndex;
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
            case 'U':
            case 'W':
            case 'X':
            case 'Y':
            default:
                throw new IllegalArgumentException();
            case 'L':
                int secondaryIndex = resultIndex;
                boolean condition = false;
                boolean secondaryCondition = false;
                while (true) {
                    charAt = text.charAt(resultIndex);
                    resultIndex++;
                    if (charAt == '.' || charAt == ';') {
                        if (!condition) {
                            String substring = text.substring(secondaryIndex, resultIndex - 1);
                            if (secondaryCondition) {
                                propertyEntryNode.setValue(substring);
                            } else {
                                propertyEntryNode.setKey(substring);
                            }
                        }
                        if (charAt == ';') {
                            propertyEntryNode.execute();
                            return resultIndex;
                        }
                        secondaryIndex = resultIndex;
                        condition = false;
                        secondaryCondition = true;
                    } else if (charAt == '<') {
                        String secondarySubstring = text.substring(secondaryIndex, resultIndex - 1);
                        if (secondaryCondition) {
                            propertyEntryNode.setValue(secondarySubstring);
                        } else {
                            propertyEntryNode.setKey(secondarySubstring);
                        }
                        condition = true;
                        while (true) {
                            char alternateCharAt = text.charAt(resultIndex);
                            if (alternateCharAt == '>') {
                                break;
                            }
                            switch (alternateCharAt) {
                                case '*':
                                    resultIndex++;
                                    propertyEntryNode.executeValue();
                                    break;
                                case '+':
                                case '-':
                                    resultIndex = computeValue(text, resultIndex + 1, propertyEntryNode.convertValueToPropertyEntryNode(alternateCharAt));
                                    break;
                                default:
                                    resultIndex = computeValue(text, resultIndex, propertyEntryNode.convertValueToPropertyEntryNode('='));
                                    break;
                            }
                        }
                    }
                }
            case 'T':
                int indexOf = text.indexOf(59, resultIndex);
                propertyEntryNode.processString(text.substring(resultIndex, indexOf));
                return indexOf + 1;
            case '[':
                return computeValue(text, resultIndex, propertyEntryNode.not());
        }
    }
}
