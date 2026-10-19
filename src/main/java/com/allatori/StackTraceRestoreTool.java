package com.allatori;


import com.allatori.naming.*;
import com.allatori.util.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import org.xml.sax.SAXException;
import com.allatori.naming.StackTraceLineTable;
import com.allatori.naming.StackTraceXmlReader;
import com.allatori.util.ObfuscationLogger;
import com.allatori.util.StackTraceNameTable;


public class StackTraceRestoreTool {
    public static String computeString(File file, String text) throws SAXException, IOException, javax.xml.parsers.ParserConfigurationException {
        StackTraceLineTable stackTraceNameTable = StackTraceXmlReader.convertReaderToStackTraceNameTable2(new InputStreamReader(new FileInputStream(file), "UTF-8"));
        BufferedReader bufferedReader = new BufferedReader(new StringReader(text));
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        StackTraceNameTable.readNames(bufferedReader, stackTraceNameTable, printWriter);
        bufferedReader.close();
        printWriter.close();
        return stringWriter.toString();
    }

    public static void execute() {
        System.out.println("Restore Stack Trace Utility");
        System.out.println("Usage:");
        System.out.println("com.allatori.StackTrace2 <log file> <input file> <output file>");
    }

    public static void main(String[] args) {
        if (args.length != 3) {
            execute();
            return;
        }
        StackTraceLineTable stackTraceNameTable;
        try {
            stackTraceNameTable = StackTraceXmlReader.convertReaderToStackTraceNameTable2(new InputStreamReader(new FileInputStream(args[0]), "UTF-8"));
        } catch (FileNotFoundException fileNotFoundException) {
            ObfuscationLogger.logError("Log file not found: " + fileNotFoundException.getMessage());
            return;
        } catch (Exception exception) {
            ObfuscationLogger.logError("Error reading log file: " + exception.getMessage());
            return;
        }
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(args[1]));
             PrintWriter printWriter = new PrintWriter(new BufferedWriter(new FileWriter(args[2])))) {
            StackTraceNameTable.readNames(bufferedReader, stackTraceNameTable, printWriter);
        } catch (FileNotFoundException secondaryFileNotFoundException) {
            ObfuscationLogger.logError("Input file not found: " + secondaryFileNotFoundException.getMessage());
        } catch (IOException iOException) {
            ObfuscationLogger.logError("Error writing output file: " + iOException.getMessage());
        }
    }
}
