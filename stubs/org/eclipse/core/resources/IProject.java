package org.eclipse.core.resources;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IProgressMonitor;
public interface IProject {
    IProjectDescription getDescription() throws CoreException;
    void setDescription(IProjectDescription description, IProgressMonitor monitor) throws CoreException;
    IPath getLocation();
}
