package org.eclipse.core.resources;
import java.util.Map;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IProgressMonitor;
public abstract class IncrementalProjectBuilder {
    public static final int INCREMENTAL_BUILD = 6;
    public static final int FULL_BUILD = 9;
    protected IProject getProject() { return null; }
    protected abstract IProject[] build(int kind, Map args, IProgressMonitor monitor) throws CoreException;
}
