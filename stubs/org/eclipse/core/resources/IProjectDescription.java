package org.eclipse.core.resources;
public interface IProjectDescription {
    ICommand[] getBuildSpec();
    void setBuildSpec(ICommand[] commands);
    ICommand newCommand();
}
