package com.allatori.wtk;


import com.allatori.app.*;
import com.allatori.config.*;
import com.allatori.util.*;
import com.allatori.util.FileIoUtil;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.ObfuscationLogger;
import com.allatori.Obfuscate;
import com.sun.kvem.environment.Obfuscator;
import java.io.File;
import java.io.IOException;
import java.util.StringTokenizer;

public class WTKObfuscator implements Obfuscator {
    public String string = "allatori.xml";

    public void processFile(File file, File secondaryFile) {
        createScriptFile(file, secondaryFile);
    }

    public void createScriptFile(File file, File secondaryFile) {
    }

    public void processFile(java.io.File file, java.lang.String text, java.lang.String secondaryText, java.lang.String alternateText, java.lang.String auxiliaryText, java.lang.String additionalText, java.lang.String workingText) {
        run(file, text, secondaryText, alternateText, auxiliaryText, additionalText, workingText);
    }

    public void run(File file, String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText, String workingText) {
        String string;
        if (auxiliaryText.endsWith("/") || auxiliaryText.endsWith("\\")) {
            string = "" + auxiliaryText + this.string;
        } else {
            string = "" + auxiliaryText + "/" + this.string;
        }
        File secondaryFile = new File(string);
        if (secondaryFile.exists() && !secondaryFile.canWrite()) {
            ObfuscationLogger.logMessage("Using the existing configuration file.");
        } else {
            String computedText = computeString(file, text, secondaryText, alternateText, auxiliaryText, additionalText, workingText);
            try {
                FileIoUtil.processFile(secondaryFile, "UTF-8", computedText);
            } catch (Exception exception) {
                exception.printStackTrace();
                throw WTKObfuscator.<RuntimeException>sneakyThrow(new IOException());
            }
        }
        try {
            ObfuscationContext.processString(secondaryFile.getPath());
            Obfuscate.executeValue();
        } catch (Exception secondaryException) {
            throw WTKObfuscator.<RuntimeException>sneakyThrow(secondaryException);
        }
        ObfuscationContext.resetSession();
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    public String computeString(File file, String text, String secondaryText, String alternateText, String auxiliaryText, String additionalText, String workingText) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<config>\n");
        stringBuffer.append("    <jars>\n");
        stringBuffer.append("        <jar in=\"" + alternateText + "\" out=\"" + file.getPath() + "\"/>\n");
        stringBuffer.append("    </jars>\n\n");
        stringBuffer.append("    <classpath>\n");
        StringTokenizer stringTokenizer = new StringTokenizer(additionalText, System.getProperty("path.separator"));
        StringTokenizer secondaryStringTokenizer = stringTokenizer;
        while (secondaryStringTokenizer.hasMoreTokens()) {
            secondaryStringTokenizer = stringTokenizer;
            stringBuffer.append("        <jar name=\"" + secondaryStringTokenizer.nextToken() + "\"/>\n");
        }
        stringBuffer.append("    </classpath>\n\n");
        stringBuffer.append("    <keep-names>\n");
        stringBuffer.append("        <class template=\"class * extends javax.microedition.midlet.MIDlet\"/>\n");
        stringBuffer.append("    </keep-names>\n\n");
        stringBuffer.append("    <property name=\"line-numbers\" value=\"remove\"/>\n");
        stringBuffer.append("    <property name=\"string-encryption\" value=\"disable\"/>\n");
        stringBuffer.append("    <property name=\"member-reorder\" value=\"enable\"/>\n");
        stringBuffer.append("    <property name=\"control-flow-obfuscation\" value=\"enable\"/>\n");
        stringBuffer.append("    <property name=\"local-variables-naming\" value=\"remove\"/>\n");
        stringBuffer.append("</config>\n");
        return stringBuffer.toString();
    }
}
