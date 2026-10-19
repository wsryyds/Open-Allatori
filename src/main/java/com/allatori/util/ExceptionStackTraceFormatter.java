package com.allatori.util;
import java.io.PrintWriter;
import java.io.StringWriter;

public final class ExceptionStackTraceFormatter {
    public static String convertThrowableToString(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
