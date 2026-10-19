package com.allatori.transform;


import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.app.ObfuscatorBranding;
import com.allatori.classfile.model.ClassFileContext;

public class WatermarkInjector implements ClassProcessor {
    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
    }

    public StringBuffer computeStringBuffer(StringBuffer stringBuffer, char character, int index) {
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < index) {
            secondaryIndex++;
            stringBuffer.append(character);
            outputIndex = secondaryIndex;
        }
        return stringBuffer;
    }

    public String getString() {
        String string = "" + ObfuscatorBranding.getString() + " " + ObfuscatorBranding.getStringEntry();
        String text = ObfuscatorBranding.getStringValue();
        int max = Math.max(" ## #   #    ## ### ### ##  ###".length(), Math.max(string.length(), Math.max(text.length(), "Protecting Java applications since 2006".length()))) + 4;
        StringBuffer stringBuffer = new StringBuffer("\n");
        computeStringBuffer(stringBuffer, '#', max).append("\n#");
        computeStringBuffer(stringBuffer, ' ', max - 2).append("#\n#");
        int length = ((max - " ## #   #    ## ### ### ##  ###".length()) - 2) / 2;
        int secondaryIndex = ((max - length) - " ## #   #    ## ### ### ##  ###".length()) - 2;
        if (length > secondaryIndex) {
            secondaryIndex++;
            length--;
        }
        computeStringBuffer(stringBuffer, ' ', length).append(" ## #   #    ## ### ### ##  ###");
        computeStringBuffer(stringBuffer, ' ', secondaryIndex).append("#\n#");
        computeStringBuffer(stringBuffer, ' ', length).append("# # #   #   # #  #  # # # #  # ");
        computeStringBuffer(stringBuffer, ' ', secondaryIndex).append("#\n#");
        computeStringBuffer(stringBuffer, ' ', length).append("### #   #   ###  #  # # ##   # ");
        computeStringBuffer(stringBuffer, ' ', secondaryIndex).append("#\n#");
        computeStringBuffer(stringBuffer, ' ', length).append("# # ### ### # #  #  ### # # ###");
        computeStringBuffer(stringBuffer, ' ', secondaryIndex).append("#\n#");
        computeStringBuffer(stringBuffer, ' ', max - 2).append("#\n#");
        int alternateIndex = ((max - "Protecting Java applications since 2006".length()) - 2) / 2;
        int auxiliaryIndex = ((max - alternateIndex) - "Protecting Java applications since 2006".length()) - 2;
        if (alternateIndex > auxiliaryIndex) {
            auxiliaryIndex++;
            alternateIndex--;
        }
        computeStringBuffer(stringBuffer, ' ', alternateIndex).append("Protecting Java applications since 2006");
        computeStringBuffer(stringBuffer, ' ', auxiliaryIndex).append("#\n#");
        computeStringBuffer(stringBuffer, ' ', max - 2).append("#\n#");
        int additionalIndex = ((max - string.length()) - 2) / 2;
        int workingIndex = ((max - additionalIndex) - string.length()) - 2;
        if (additionalIndex > workingIndex) {
            workingIndex++;
            additionalIndex--;
        }
        computeStringBuffer(stringBuffer, ' ', additionalIndex).append(string);
        computeStringBuffer(stringBuffer, ' ', workingIndex).append("#\n#");
        computeStringBuffer(stringBuffer, ' ', max - 2).append("#\n#");
        int temporaryIndex = ((max - "DEMO VERSION!".length()) - 2) / 2;
        int candidateIndex = ((max - temporaryIndex) - "DEMO VERSION!".length()) - 2;
        if (temporaryIndex > candidateIndex) {
            candidateIndex++;
            temporaryIndex--;
        }
        computeStringBuffer(stringBuffer, ' ', temporaryIndex).append("DEMO VERSION!");
        computeStringBuffer(stringBuffer, ' ', candidateIndex).append("#\n#");
        computeStringBuffer(stringBuffer, ' ', max - 2).append("#\n#");
        int sourceIndex = ((max - "NOT FOR COMMERCIAL USE!".length()) - 2) / 2;
        int targetIndex = ((max - sourceIndex) - "NOT FOR COMMERCIAL USE!".length()) - 2;
        if (sourceIndex > targetIndex) {
            targetIndex++;
            sourceIndex--;
        }
        computeStringBuffer(stringBuffer, ' ', sourceIndex).append("NOT FOR COMMERCIAL USE!");
        computeStringBuffer(stringBuffer, ' ', targetIndex).append("#\n#");
        computeStringBuffer(stringBuffer, ' ', max - 2).append("#\n#");
        int resultIndex = ((max - text.length()) - 2) / 2;
        int pendingIndex = ((max - resultIndex) - text.length()) - 2;
        if (resultIndex > pendingIndex) {
            pendingIndex++;
            resultIndex--;
        }
        computeStringBuffer(stringBuffer, ' ', resultIndex).append(text);
        computeStringBuffer(stringBuffer, ' ', pendingIndex).append("#\n#");
        computeStringBuffer(stringBuffer, ' ', max - 2).append("#\n");
        computeStringBuffer(stringBuffer, '#', max).append("\n");
        return stringBuffer.toString();
    }
}
