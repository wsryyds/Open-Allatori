package org.eclipse.core.runtime;
public class CoreException extends Exception {
    public CoreException(Status status) { super(status == null ? "" : String.valueOf(status.getMessage())); }
}
