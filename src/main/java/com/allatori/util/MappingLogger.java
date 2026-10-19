package com.allatori.util;



import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.Calendar;
import java.util.Collections;
import java.util.Vector;
import com.allatori.naming.RenameStatistics;
import com.allatori.app.ObfuscatorBranding;
import com.allatori.bytecode.model.ObjectTypePair;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.bytecode.support.OptimizationStatistics;
import com.allatori.classfile.model.ClassInfoCollection;
import com.allatori.config.ObfuscationContext;


public class MappingLogger {
    public static StringBuilder logBuffer = new StringBuilder(4096);

    public static void writeHeader(PrintWriter printWriter) {
        printWriter.println("</allatori>");
    }

    public static void execute() {
        String text = ObfuscationContext.getOutputLogConfig().getLogFileName();
        if (text == null) {
            ObfuscationLogger.logWarning("Log file is not set.");
            logBuffer.delete(0, logBuffer.length());
            return;
        }
        PrintWriter printWriter = null;
        try {
            try {
                PrintWriter secondaryPrintWriter = new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(text), "UTF-8"), OpcodeCategoryTable.VALUE_524288));
                printWriter = secondaryPrintWriter;
                writeFooter(secondaryPrintWriter);
                writeMappings(secondaryPrintWriter, ObfuscationContext.getLabelRef().classInfoCollection);
                writeHeader(secondaryPrintWriter);
                secondaryPrintWriter.flush();
                logBuffer.delete(0, logBuffer.length());
                try {
                    printWriter.close();
                } catch (Exception exception) {
                }
            } catch (Throwable th) {
                logBuffer.delete(0, logBuffer.length());
                try {
                    printWriter.close();
                    throw th;
                } catch (Exception unused) {
                    throw th;
                }
            }
        } catch (FileNotFoundException fileNotFoundException) {
            ObfuscationLogger.logError("Cannot write log to '" + text + "' file.");
            logBuffer.delete(0, logBuffer.length());
            try {
                printWriter.close();
            } catch (Exception secondaryException) {
            }
        } catch (Exception alternateException) {
            ObfuscationLogger.logError("Writing log file failed with exception: " + alternateException.getMessage());
            logBuffer.delete(0, logBuffer.length());
            try {
                printWriter.close();
            } catch (Exception auxiliaryException) {
            }
        }
    }

    public static void writeMappings(PrintWriter printWriter, ClassInfoCollection secondaryClassInfoCollection) {
        printWriter.println(" <mapping>");
        Vector vector = new Vector(secondaryClassInfoCollection.labelNode.getItems());
        Vector lengthVector = new Vector(secondaryClassInfoCollection.labelNodeItem.getItems());
        Vector secondaryVector = new Vector(secondaryClassInfoCollection.labelNodeValue.getItems());
        Collections.sort(lengthVector);
        Collections.sort(secondaryVector);
        String secondaryText = "  <class old=\"";
        int size = vector.size() - 1;
        int index = size;
        while (size >= 0) {
            String text = (String) vector.get(index);
            printWriter.println(secondaryText + text + "\" new=\"" + secondaryClassInfoCollection.labelNode.convertStringToString(text) + "\">");
            String string = "" + text + "&";
            int secondaryIndex = binarySearchName(lengthVector, string);
            secondaryIndex = secondaryIndex;
            while (secondaryIndex < lengthVector.size()) {
                String alternateText = (String) lengthVector.get(secondaryIndex);
                if (!alternateText.startsWith(string)) {
                    break;
                }
                String substring = alternateText.substring(alternateText.indexOf("&") + 1, alternateText.lastIndexOf("&"));
                if ("<init>".equals(substring) || "<clinit>".equals(substring)) {
                    lengthVector.remove(secondaryIndex);
                } else {
                    String secondarySubstring = alternateText.substring(alternateText.lastIndexOf("&") + 1);
                    if (secondaryClassInfoCollection.labelNodeEntry.checkString(alternateText)) {
                        printWriter.println("   <method old=\"" + substring + secondarySubstring + "\" new=\"" + secondaryClassInfoCollection.labelNodeItem.convertStringToString(alternateText) + secondaryClassInfoCollection.labelNodeEntry.convertStringToString(alternateText) + "\"/>");
                        secondaryClassInfoCollection.labelNodeEntry.processString(alternateText);
                    } else {
                        printWriter.println("   <method old=\"" + substring + secondarySubstring + "\" new=\"" + secondaryClassInfoCollection.labelNodeItem.convertStringToString(alternateText) + "\"/>");
                    }
                    lengthVector.remove(secondaryIndex);
                }
            }
            int alternateIndex = binarySearchName(secondaryVector, string);
            while (alternateIndex < secondaryVector.size()) {
                String auxiliaryText = (String) secondaryVector.get(alternateIndex);
                if (!auxiliaryText.startsWith(string)) {
                    break;
                }
                String alternateSubstring = auxiliaryText.substring(auxiliaryText.indexOf("&") + 1, auxiliaryText.lastIndexOf("&"));
                String auxiliarySubstring = auxiliaryText.substring(auxiliaryText.lastIndexOf("&") + 1);
                alternateIndex = alternateIndex;
                printWriter.println("   <field old=\"" + alternateSubstring + " " + auxiliarySubstring + "\" new=\"" + secondaryClassInfoCollection.labelNodeValue.convertStringToString(auxiliaryText) + "\"/>");
                secondaryVector.remove(alternateIndex);
            }
            index--;
            printWriter.println("  </class>");
            size = index;
        }
        Vector alternateVector = new Vector(secondaryClassInfoCollection.labelNodeNode.getItems());
        if (alternateVector.size() > 0) {
            printWriter.println("  <annotations>");
            int outputSize = alternateVector.size() - 1;
            int auxiliaryIndex = outputSize;
            while (outputSize >= 0) {
                String additionalText = (String) alternateVector.get(auxiliaryIndex);
                String workingText = secondaryClassInfoCollection.labelNodeNode.convertStringToString(additionalText);
                String additionalSubstring = additionalText.substring(additionalText.indexOf("&") + 1);
                String workingSubstring = additionalText.substring(0, additionalText.indexOf("&"));
                if (!"<init>".equals(additionalSubstring) && !"<clinit>".equals(additionalSubstring)) {
                    printWriter.println("   <annotation oldClassName=\"" + workingSubstring + "\" oldMethodName=\"" + additionalSubstring + "\" newMethodName=\"" + workingText + "\"/>");
                }
                auxiliaryIndex--;
                outputSize = auxiliaryIndex;
            }
            printWriter.println("  </annotations>");
        }
        printWriter.println("  <sources>");
        int secondarySize = secondaryClassInfoCollection.itemsValue.size() - 1;
        int additionalIndex = secondarySize;
        while (secondarySize >= 0) {
            ObjectTypePair objectTypePair = (ObjectTypePair) secondaryClassInfoCollection.itemsValue.get(additionalIndex);
            additionalIndex--;
            printWriter.println("   <source old=\"" + objectTypePair.string + "\" new=\"" + objectTypePair.stringValue + "\"/>");
            secondarySize = additionalIndex;
        }
        printWriter.println("  </sources>");
        String temporaryText = "   <line l=\"";
        printWriter.println("  <lines>");
        int outputIndex = 0;
        int workingIndex = 0;
        while (outputIndex < secondaryClassInfoCollection.items.size()) {
            StringBuilder sbAppend = new StringBuilder(temporaryText).append(secondaryClassInfoCollection.items.get(workingIndex));
            workingIndex++;
            printWriter.println(sbAppend.append("\"/>").toString());
            outputIndex = workingIndex;
        }
        printWriter.println("  </lines>");
        printWriter.println(" </mapping>");
    }

    public static void writeFooter(PrintWriter printWriter) {
        printWriter.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        printWriter.println("<!--\n   " + ObfuscatorBranding.getString() + " " + ObfuscatorBranding.getStringEntry() + "\n   Web: " + ObfuscatorBranding.getStringValue() + "\n\n   Log created: " + Calendar.getInstance().getTime() + "\n-->\n");
        if (logBuffer.length() > 0) {
            printWriter.println("<!--\n" + logBuffer + "-->\n");
        }
        printWriter.println("<!--\n" + RenameStatistics.renamedClassCount + " classes renamed\n" + RenameStatistics.renamedMethodCount + " methods renamed\n" + RenameStatistics.renamedFieldCount + " fields renamed\n\n" + (OptimizationStatistics.removedUnusedLocalVariableCount + OptimizationStatistics.mergedAndRemovedLocalVariableCount + OptimizationStatistics.removedUnusedAssignmentLocalVariableCount + OptimizationStatistics.optimizedLocalVariableUsageCount) + " local variables optimized:\n" + "   " + OptimizationStatistics.mergedAndRemovedLocalVariableCount + " merged and removed\n" + "   " + OptimizationStatistics.removedUnusedLocalVariableCount + " removed (unused)\n" + "   " + OptimizationStatistics.removedUnusedAssignmentLocalVariableCount + " removed (assigned a value but never used)\n" + "   " + OptimizationStatistics.optimizedLocalVariableUsageCount + " usage optimized\n" + "-->\n");
        printWriter.println("<allatori>");
    }

    public static int binarySearchName(Vector vector, String text) {
        int index = 0;
        int size = vector.size() - 1;
        while (index <= size) {
            int resultIndex = (index + size) >> 1;
            int compareTo = ((Comparable) vector.get(resultIndex)).compareTo(text);
            if (compareTo < 0) {
                index = resultIndex + 1;
            } else {
                if (compareTo <= 0) {
                    return resultIndex;
                }
                size = resultIndex - 1;
            }
        }
        return index;
    }
}
