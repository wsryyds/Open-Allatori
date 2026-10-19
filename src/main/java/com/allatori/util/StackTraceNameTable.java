package com.allatori.util;

import com.allatori.naming.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.allatori.naming.StackTraceLineTable;


public class StackTraceNameTable {
    public static String getNameTable(String text, StackTraceLineTable stackTraceNameTable) {
        String replace = text;
        Matcher matcher = Pattern.compile("L(.*?);").matcher(replace);
        while (matcher.find()) {
            String group = matcher.group(1);
            String secondaryReplace = group.replace('/', '.');
            if (stackTraceNameTable.labelNode.checkString(secondaryReplace)) {
                replace = replace.replace(group, stackTraceNameTable.labelNode.convertStringToString(secondaryReplace).replace('.', '/'));
            }
        }
        return replace;
    }

    public static void readNames(BufferedReader reader, StackTraceLineTable names, PrintWriter writer) throws IOException {
        StringBuilder out = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            int pos = 0;
            int length = line.length();
            out.setLength(0);
            do {
                int fileStart = -1, fileEnd = -1, numberStart = -1, numberEnd = -1;
                int chunkStart = pos;
                while (pos < length && !Character.isJavaIdentifierStart(line.charAt(pos))) {
                    pos++;
                }
                int nameStart = pos;
                while (pos < length && (Character.isJavaIdentifierPart(line.charAt(pos))
                        || line.charAt(pos) == '.' || line.charAt(pos) == '-'
                        || line.charAt(pos) == '<' || line.charAt(pos) == '>')) {
                    pos++;
                }
                int nameEnd = pos;
                while (pos < length && line.charAt(pos) == ' ') {
                    pos++;
                }
                if (pos < length && line.charAt(pos) == '(') {
                    fileStart = ++pos;
                    while (pos < length && Character.isLetter(line.charAt(pos))) {
                        pos++;
                    }
                    fileEnd = pos;
                    if (pos < length && line.charAt(pos) == ':') {
                        numberStart = ++pos;
                        while (pos < length && Character.isDigit(line.charAt(pos))) {
                            pos++;
                        }
                        numberEnd = pos;
                    }
                } else if (pos < length && line.charAt(pos) == ':') {
                    numberStart = ++pos;
                    while (pos < length && Character.isDigit(line.charAt(pos))) {
                        pos++;
                    }
                    numberEnd = pos;
                }
                // Both parser branches join this single output block in the original bytecode.
                if (nameEnd > nameStart) {
                    String name = line.substring(nameStart, nameEnd);
                    if (names.checkString(name)) {
                        out.append(line.substring(chunkStart, nameStart));
                        if (numberEnd > numberStart) {
                            int index = -1;
                            try {
                                index = names.items.indexOf(Integer.valueOf(line.substring(numberStart, numberEnd)));
                            } catch (NumberFormatException ignored) {
                            }
                            String mapped = names.getNameForLineNumber(name, index);
                            out.append(mapped != null ? mapped : names.convertStringToString(name));
                        } else {
                            out.append(names.convertStringToString(name));
                        }
                        if (fileEnd > fileStart) {
                            String file = line.substring(fileStart, fileEnd);
                            out.append(line.substring(nameEnd, fileStart));
                            if (names.labelNodeValue.checkString(file)) {
                                file = names.labelNodeValue.convertStringToString(file);
                            }
                            out.append(file);
                            if (numberEnd <= numberStart) {
                                out.append(line.substring(fileEnd, pos));
                            }
                        }
                        if (numberEnd > numberStart) {
                            String number = line.substring(numberStart, numberEnd);
                            try {
                                int index = names.items.indexOf(Integer.valueOf(number));
                                if (index >= 0) {
                                    number = Integer.toString(index);
                                }
                            } catch (NumberFormatException ignored) {
                            }
                            out.append(line.substring(fileEnd > fileStart ? fileEnd : nameEnd, numberStart));
                            out.append(number);
                            out.append(line.substring(numberEnd, pos));
                        }
                        if (fileEnd <= fileStart && numberEnd <= numberStart) {
                            out.append(line.substring(nameEnd, pos));
                        }
                    } else if ((name.indexOf('.') > 0 || name.length() > 3) && names.labelNode.checkString(name)) {
                        out.append(line.substring(chunkStart, nameStart));
                        out.append(names.labelNode.convertStringToString(name));
                        out.append(line.substring(nameEnd, pos));
                    } else {
                        out.append(line.substring(chunkStart, pos));
                    }
                } else {
                    out.append(line.substring(chunkStart, pos));
                }
            } while (pos < length);
            writer.println(getNameTable(out.toString(), names));
        }
    }
    public static void writeNames(BufferedReader bufferedReader, StackTraceLineTable stackTraceNameTable, PrintWriter printWriter) throws IOException {
        Pattern patternCompile = Pattern.compile("(.*(?:at|Frame)\\s+)(.*)\\((.*)\\)(.*)");
        Pattern secondaryPatternCompile = Pattern.compile("(.*syslog:\\s+)(.*?)\\((.*)\\)(.*)");
        Pattern alternatePatternCompile = Pattern.compile("(\\s*)(.*?)\\((.*)\\)(.*)");
        Pattern auxiliaryPatternCompile = Pattern.compile("(.*?\\s+)((?:\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*\\.)+\\p{javaJavaIdentifierStart}\\p{javaJavaIdentifierPart}*):(\\d+)(\\s+.*)");
        Pattern additionalPatternCompile = Pattern.compile("(.*lock.*a\\s+)(.*?)(\\).*)");
        String group = null;
        String secondaryGroup = null;
        String secondaryText = null;
        String alternateGroup = null;
        while (true) {
            String line = bufferedReader.readLine();
            String string = line;
            if (line == null) {
                return;
            }
            boolean condition = false;
            Matcher matcher = patternCompile.matcher(string);
            if (matcher.matches()) {
                condition = true;
                group = matcher.group(1);
                String auxiliaryGroup = matcher.group(2);
                secondaryGroup = auxiliaryGroup;
                if (auxiliaryGroup.indexOf(40) > 0) {
                    secondaryGroup = secondaryGroup.substring(0, secondaryGroup.indexOf(40));
                }
                secondaryText = matcher.group(3);
                alternateGroup = matcher.group(4);
            }
            if (!condition) {
                Matcher secondaryMatcher = secondaryPatternCompile.matcher(string);
                if (secondaryMatcher.matches()) {
                    condition = true;
                    group = secondaryMatcher.group(1);
                    secondaryGroup = secondaryMatcher.group(2);
                    secondaryText = secondaryMatcher.group(3);
                    alternateGroup = secondaryMatcher.group(4);
                }
            }
            if (!condition) {
                Matcher alternateMatcher = alternatePatternCompile.matcher(string);
                if (alternateMatcher.matches()) {
                    condition = true;
                    group = alternateMatcher.group(1);
                    secondaryGroup = alternateMatcher.group(2);
                    secondaryText = alternateMatcher.group(3);
                    alternateGroup = alternateMatcher.group(4);
                }
            }
            if (!condition) {
                Matcher auxiliaryMatcher = auxiliaryPatternCompile.matcher(string);
                if (auxiliaryMatcher.matches()) {
                    group = auxiliaryMatcher.group(1);
                    String additionalGroup = auxiliaryMatcher.group(2);
                    secondaryText = auxiliaryMatcher.group(3);
                    alternateGroup = auxiliaryMatcher.group(4);
                    if (stackTraceNameTable.labelNode.checkString(additionalGroup)) {
                        try {
                            string = "" + group + stackTraceNameTable.labelNode.convertStringToString(additionalGroup) + ":" + stackTraceNameTable.items.indexOf(Integer.valueOf(secondaryText)) + alternateGroup;
                            printWriter.println(string);
                        } catch (Exception exception) {
                            printWriter.println(string);
                        }
                    }
                }
            }
            if (!condition) {
                Matcher additionalMatcher = additionalPatternCompile.matcher(string);
                if (additionalMatcher.matches() && stackTraceNameTable.labelNode.checkString(additionalMatcher.group(2))) {
                    string = "" + additionalMatcher.group(1) + stackTraceNameTable.labelNode.convertStringToString(additionalMatcher.group(2)) + additionalMatcher.group(3);
                }
            } else if (stackTraceNameTable.checkString(secondaryGroup)) {
                boolean secondaryCondition = false;
                if (secondaryText.startsWith("(Compiled Method)")) {
                    secondaryCondition = true;
                    secondaryText = secondaryText.substring("(Compiled Method)".length());
                }
                int index = -1;
                if (secondaryText.indexOf(58) >= 0) {
                    String text = secondaryText;
                    String alternateText = secondaryText;
                    String substring = text.substring(0, alternateText.indexOf(58));
                    String secondarySubstring = text.substring(alternateText.indexOf(58) + 1);
                    if (stackTraceNameTable.labelNodeValue.checkString(substring)) {
                        substring = stackTraceNameTable.labelNodeValue.convertStringToString(substring);
                    }
                    try {
                        int indexOf = stackTraceNameTable.items.indexOf(Integer.valueOf(secondarySubstring));
                        index = indexOf;
                        if (indexOf >= 0) {
                            secondarySubstring = "" + index;
                            secondaryText = "" + substring + ":" + secondarySubstring;
                        } else {
                            secondaryText = "" + substring + ":" + secondarySubstring;
                        }
                    } catch (NumberFormatException unused) {
                    }
                } else if (stackTraceNameTable.labelNodeValue.checkString(secondaryText)) {
                    secondaryText = stackTraceNameTable.labelNodeValue.convertStringToString(secondaryText);
                }
                String auxiliaryText = stackTraceNameTable.getNameForLineNumber(secondaryGroup, index);
                String additionalText = auxiliaryText;
                if (auxiliaryText == null) {
                    additionalText = stackTraceNameTable.convertStringToString(secondaryGroup);
                }
                string = "" + group + additionalText + (secondaryCondition ? "(Compiled Method)" : "") + "(" + secondaryText + ")" + alternateGroup;
            }
            printWriter.println(string);
        }
    }
}
