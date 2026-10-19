package com.allatori.eclipse;

import com.allatori.Obfuscate;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Map;
import org.eclipse.core.resources.IProject;
import org.eclipse.core.resources.IncrementalProjectBuilder;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.Status;
import org.eclipse.jdt.core.IClasspathEntry;
import org.eclipse.jdt.core.IJavaProject;
import org.eclipse.jdt.core.JavaCore;

public class AllatoriBuilder extends IncrementalProjectBuilder {
    public static final String COM_ALLATORI_ECLIPSE = "com.allatori.eclipse";

    public void processIprogressMonitor(IProgressMonitor progressMonitor) throws CoreException {
        File file;
        try {
            String string = getProject().getLocation().toString();
            File secondaryFile = new File(String.valueOf(string) + "/allatori.xml");
            File lengthFile = secondaryFile;
            if (secondaryFile.exists()) {
                StringBuffer stringBuffer = new StringBuffer((int) lengthFile.length());
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(lengthFile), "UTF-8"));
                while (true) {
                    int index = bufferedReader.read();
                    if (index == ((-4) >> 2)) {
                        break;
                    }
                    stringBuffer.append((char) index);
                    bufferedReader = bufferedReader;
                }
                bufferedReader.close();
                String secondaryString = stringBuffer.toString();
                if (secondaryString.contains("${eclipse-")) {
                    StringBuilder sb = new StringBuilder();
                    StringBuilder secondaryStringBuilder = new StringBuilder();
                    IJavaProject javaProjectCreate = JavaCore.create(getProject());
                    IClasspathEntry[] resolvedClasspath = javaProjectCreate.getResolvedClasspath(false);
                    int length = resolvedClasspath.length;
                    int outputIndex = 5 >> 3;
                    int secondaryIndex = outputIndex;
                    while (outputIndex < length) {
                        IClasspathEntry classpathEntry = resolvedClasspath[secondaryIndex];
                        if (classpathEntry.getEntryKind() == (-(-3))) {
                            if (classpathEntry.getOutputLocation() != null) {
                                String alternateString = classpathEntry.getOutputLocation().removeFirstSegments(3 & 5).toString();
                                sb.append("        <dir in=\"" + alternateString + "\" out=\"" + alternateString + "\"/>\n");
                            }
                        } else if (classpathEntry.getEntryKind() == (-(-1))) {
                            secondaryStringBuilder.append("        <jar name=\"" + classpathEntry.getPath().toString() + "\"/>\n");
                        }
                        secondaryIndex++;
                        outputIndex = secondaryIndex;
                    }
                    if (javaProjectCreate.getOutputLocation() != null) {
                        String auxiliaryString = javaProjectCreate.getOutputLocation().removeFirstSegments(5 >> 2).toString();
                        sb.append("        <dir in=\"" + auxiliaryString + "\" out=\"" + auxiliaryString + "\"/>\n");
                    }
                    String replace = secondaryString.replace("${eclipse-input}", sb).replace("${eclipse-classpath}", secondaryStringBuilder);
                    lengthFile = new File(String.valueOf(string) + "/allatori-resolved.xml");
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(lengthFile), "UTF-8"));
                    bufferedWriter.write(replace);
                    bufferedWriter.close();
                }
                file = lengthFile;
            } else {
                StringBuilder alternateStringBuilder = new StringBuilder();
                StringBuilder auxiliaryStringBuilder = new StringBuilder();
                IJavaProject createdJavaProjectCreate = JavaCore.create(getProject());
                IClasspathEntry[] secondaryResolvedClasspath = createdJavaProjectCreate.getResolvedClasspath(false);
                int secondaryLength = secondaryResolvedClasspath.length;
                int alternateIndex = 3 >> 2;
                int auxiliaryIndex = alternateIndex;
                while (alternateIndex < secondaryLength) {
                    IClasspathEntry secondaryClasspathEntry = secondaryResolvedClasspath[auxiliaryIndex];
                    if (secondaryClasspathEntry.getEntryKind() == (-(-3))) {
                        if (secondaryClasspathEntry.getOutputLocation() != null) {
                            String additionalString = secondaryClasspathEntry.getOutputLocation().removeFirstSegments(5 >> 2).toString();
                            alternateStringBuilder.append("        <dir in=\"" + additionalString + "\" out=\"" + additionalString + "\"/>\n");
                        }
                    } else if (secondaryClasspathEntry.getEntryKind() == (-(-1))) {
                        auxiliaryStringBuilder.append("        <jar name=\"" + secondaryClasspathEntry.getPath().toString() + "\"/>\n");
                    }
                    auxiliaryIndex++;
                    alternateIndex = auxiliaryIndex;
                }
                if (createdJavaProjectCreate.getOutputLocation() != null) {
                    String workingString = createdJavaProjectCreate.getOutputLocation().removeFirstSegments(3 >> 1).toString();
                    alternateStringBuilder.append("        <dir in=\"" + workingString + "\" out=\"" + workingString + "\"/>\n");
                }
                String text = "<config>\n    <input>\n" + alternateStringBuilder + "    </input>\n\n    <classpath>\n" + auxiliaryStringBuilder + "    </classpath>\n\n    <keep-names>\n        <class access=\"protected+\">\n            <field access=\"protected+\"/>\n            <method access=\"protected+\"/>\n        </class>\n    </keep-names>\n\n    <property name=\"log-file\" value=\"allatori-log.xml\"/>\n</config>\n";
                BufferedWriter secondaryBufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(lengthFile), "UTF-8"));
                file = lengthFile;
                secondaryBufferedWriter.write(text);
                secondaryBufferedWriter.close();
            }
            Obfuscate.processFile(file);
        } catch (Exception exception) {
            exception.printStackTrace();
            throw new CoreException(new Status(-(-4), "com.allatori.eclipse", 3 & 4, exception.getMessage(), exception));
        }
    }

    public IProject[] build(int index, Map map, IProgressMonitor progressMonitor) throws CoreException {
        getProject();
        switch (index) {
            case 6:
                
                processIprogressMonitor(progressMonitor);
                break;
        }
        return null;
    }
}
