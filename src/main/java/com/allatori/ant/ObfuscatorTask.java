package com.allatori.ant;


import com.allatori.app.*;
import com.allatori.config.*;
import com.allatori.util.*;
import com.allatori.util.FileIoUtil;
import com.allatori.config.ObfuscationContext;
import com.allatori.Obfuscate;
import java.io.File;
import org.apache.tools.ant.BuildException;
import org.apache.tools.ant.Task;

public class ObfuscatorTask extends Task {
    public String string;

    public void execute() {
        if (this.string == null) {
            throw new BuildException("Missing 'config' attribute.");
        }
        try {
            File file = new File(this.string);
            if (!file.canRead()) {
                throw new BuildException("Cannot find configuration file: '" + this.string + "'");
            }
            File secondaryFile = new File("" + this.string + ".resolved");
            secondaryFile.deleteOnExit();
            String text = FileIoUtil.computeString(file, "UTF-8");
            String replaceProperties = getProject().replaceProperties(text);
            FileIoUtil.processFile(secondaryFile, "UTF-8", replaceProperties);
            ObfuscationContext.processString(secondaryFile.getPath());
            Obfuscate.executeValue();
            ObfuscationContext.resetSession();
        } catch (Exception exception) {
            throw new BuildException(exception);
        }
    }

    public void processString(String text) {
        setConfig(text);
    }

    public void executeValue() {
        execute();
    }

    public void setConfig(String text) {
        this.string = text;
    }
}
