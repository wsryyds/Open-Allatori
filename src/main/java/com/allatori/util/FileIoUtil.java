package com.allatori.util;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.channels.FileChannel;
import java.util.Vector;
import java.io.FileNotFoundException;


public class FileIoUtil {
    public static void processFile(File file, String text, String secondaryText) throws IOException {
        BufferedWriter bufferedWriter;
        BufferedWriter secondaryBufferedWriter;
        if (text != null) {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), text));
            secondaryBufferedWriter = bufferedWriter;
        } else {
            bufferedWriter = new BufferedWriter(new FileWriter(file));
            secondaryBufferedWriter = bufferedWriter;
        }
        bufferedWriter.write(secondaryText);
        secondaryBufferedWriter.close();
    }

    public static void processFile(File file, File secondaryFile) throws java.io.FileNotFoundException, java.io.IOException {
        FileChannel channel = null;
        FileChannel fileChannel = null;
        try {
            channel = new FileInputStream(file).getChannel();
            FileChannel secondaryChannel = new FileOutputStream(secondaryFile).getChannel();
            secondaryChannel.write(channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size()));
            if (channel != null) {
                channel.close();
            }
            if (secondaryChannel != null) {
            }
        } finally {
            if (channel != null) {
                channel.close();
            }
            if (fileChannel != null) {
                fileChannel.close();
            }
        }
    }

    public static String computeString(File file, String text) throws IOException {
        BufferedReader bufferedReader;
        BufferedReader secondaryBufferedReader;
        StringBuffer stringBuffer = new StringBuffer((int) file.length());
        if (text != null) {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), text));
            secondaryBufferedReader = bufferedReader;
        } else {
            bufferedReader = new BufferedReader(new FileReader(file));
            secondaryBufferedReader = bufferedReader;
        }
        while (true) {
            int index = bufferedReader.read();
            if (index == -1) {
                secondaryBufferedReader.close();
                return stringBuffer.toString();
            }
            bufferedReader = secondaryBufferedReader;
            stringBuffer.append((char) index);
        }
    }

    public static String[] computeStrings(File file, String text, boolean condition) throws IOException {
        BufferedReader bufferedReader = text != null ? new BufferedReader(new InputStreamReader(new FileInputStream(file), text)) : new BufferedReader(new FileReader(file));
        Vector vector = new Vector();
        while (true) {
            bufferedReader = bufferedReader;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return (String[]) vector.toArray(new String[vector.size()]);
                }
                if (!condition) {
                    vector.add(line);
                } else if (line.length() > 0) {
                    vector.add(line);
                }
            }
        }
    }
}
