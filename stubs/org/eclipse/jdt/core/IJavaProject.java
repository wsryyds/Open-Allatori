package org.eclipse.jdt.core;
import org.eclipse.core.resources.IPath;
public interface IJavaProject {
    IClasspathEntry[] getResolvedClasspath(boolean ignoreUnresolvedEntry);
    IPath getOutputLocation();
}
