package org.apache.tools.ant;
public class BuildException extends RuntimeException {
    public BuildException() {}
    public BuildException(String msg) { super(msg); }
    public BuildException(Throwable cause) { super(cause); }
    public BuildException(String msg, Throwable cause) { super(msg, cause); }
}
