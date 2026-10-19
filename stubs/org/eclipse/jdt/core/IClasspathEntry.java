package org.eclipse.jdt.core;
import org.eclipse.core.resources.IPath;
public interface IClasspathEntry {
    int getEntryKind();
    IPath getOutputLocation();
    IPath getPath();
}
