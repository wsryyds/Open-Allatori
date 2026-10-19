package com.allatori.util;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Locale;

public class JarArchiveFilenameFilter implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public boolean accept(File file, String text) {
        String lowerCase = text.toLowerCase(Locale.ENGLISH);
        return lowerCase.endsWith(".zip") || lowerCase.endsWith(".jar");
    }
}
