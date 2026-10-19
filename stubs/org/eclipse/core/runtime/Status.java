package org.eclipse.core.runtime;
public class Status {
    public Status(int severity, String pluginId, int code, String message, Throwable exception) {
        this.message = message;
    }
    private String message;
    public String getMessage() { return message; }
}
