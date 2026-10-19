package com.allatori.util;

import com.allatori.config.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import com.allatori.config.ObfuscationContext;


public class StreamIoUtil {
    public static void copyStream(InputStream inputStream, OutputStream outputStream, String text) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, text));
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, text));
        copyReader(bufferedReader, bufferedWriter);
        bufferedWriter.flush();
        outputStream.flush();
    }

    public static String readAsString(String text, String resultText) {
        String substring;
        String lengthText = text;
        if (lengthText == null) {
            lengthText = "";
        }
        if (lengthText.length() <= 0) {
            substring = resultText;
        } else {
            if (!resultText.startsWith(lengthText)) {
                return resultText;
            }
            substring = resultText.substring(lengthText.length());
            resultText = substring;
        }
        String[] arrSplit = substring.split("/");
        String secondarySubstring = arrSplit[arrSplit.length - 1];
        String string = "";
        if (secondarySubstring.contains(".")) {
            string = secondarySubstring.substring(secondarySubstring.indexOf(46));
            secondarySubstring = secondarySubstring.substring(0, secondarySubstring.indexOf(46));
        }
        String secondaryString = "";
        int index = 0;
        int secondaryIndex = 0;
        while (index < arrSplit.length - 1) {
            StringBuilder sbAppend = new StringBuilder(secondaryString).append(arrSplit[secondaryIndex]);
            secondaryIndex++;
            secondaryString = sbAppend.append('.').toString();
            index = secondaryIndex;
        }
        String alternateString = "" + secondaryString + secondarySubstring;
        if (ObfuscationContext.getLabelRef().classInfoCollection.labelNode.checkString(alternateString)) {
            return "" + lengthText + ObfuscationContext.getLabelRef().classInfoCollection.labelNode.convertStringToString(alternateString).replace('.', '/') + string;
        }
        while (secondarySubstring.contains("_")) {
            String secondaryText = secondarySubstring;
            string = "" + secondaryText.substring(secondaryText.lastIndexOf(95)) + string;
            String alternateText = secondarySubstring;
            secondarySubstring = alternateText.substring(0, alternateText.lastIndexOf(95));
            String auxiliaryString = "" + secondaryString + secondarySubstring;
            if (ObfuscationContext.getLabelRef().classInfoCollection.labelNode.checkString(auxiliaryString)) {
                return "" + lengthText + ObfuscationContext.getLabelRef().classInfoCollection.labelNode.convertStringToString(auxiliaryString).replace('.', '/') + string;
            }
        }
        int length = arrSplit.length - 2;
        int alternateIndex = length;
        while (length >= 0) {
            String additionalString = "";
            int outputIndex = 0;
            int auxiliaryIndex = 0;
            while (outputIndex < alternateIndex) {
                StringBuilder secondarySbAppend = new StringBuilder(additionalString).append(arrSplit[auxiliaryIndex]);
                auxiliaryIndex++;
                additionalString = secondarySbAppend.append('.').toString();
                outputIndex = auxiliaryIndex;
            }
            String workingString = "" + additionalString + arrSplit[alternateIndex];
            if (!ObfuscationContext.getLabelRef().labelNode.checkString(workingString) || workingString.equals(ObfuscationContext.getLabelRef().labelNode.convertStringToString(workingString))) {
                alternateIndex--;
                length = alternateIndex;
            } else {
                String resultString = "" + lengthText + ObfuscationContext.getLabelRef().labelNode.convertStringToString(workingString).replace('.', '/');
                int additionalIndex = alternateIndex + 1;
                int workingIndex = additionalIndex;
                while (additionalIndex <= arrSplit.length - 1) {
                    StringBuilder alternateSbAppend = new StringBuilder(resultString).append('/');
                    String auxiliaryText = arrSplit[workingIndex];
                    workingIndex++;
                    resultString = alternateSbAppend.append(auxiliaryText).toString();
                    additionalIndex = workingIndex;
                }
                return resultString;
            }
        }
        return "" + lengthText + resultText;
    }

    public static void copyReader(Reader reader, Writer writer) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int index = reader.read();
            if (index < 0) {
                writeString(writer, stringBuffer.toString());
                return;
            }
            char character = (char) index;
            if (stringBuffer.length() == 0) {
                if (Character.isJavaIdentifierStart(character)) {
                    stringBuffer.append(character);
                } else {
                    writer.write(character);
                }
            } else if (Character.isJavaIdentifierPart(character) || character == '.' || character == '-') {
                stringBuffer.append(character);
            } else {
                writeString(writer, stringBuffer.toString());
                stringBuffer.setLength(0);
                writer.write(character);
            }
        }
    }

    public static void writeString(Writer writer, String text) throws IOException {
        String secondaryText = ObfuscationContext.getLabelRef().classInfoCollection.labelNode.convertStringToString(text);
        if (secondaryText != null) {
            writer.write(secondaryText);
        } else {
            writer.write(text);
        }
    }
}
