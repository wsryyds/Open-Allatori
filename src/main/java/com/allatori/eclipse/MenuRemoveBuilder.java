package com.allatori.eclipse;

import java.util.ArrayList;
import java.util.Arrays;
import org.eclipse.core.commands.AbstractHandler;
import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.commands.IHandler;
import org.eclipse.core.resources.ICommand;
import org.eclipse.core.resources.IProject;
import org.eclipse.core.resources.IProjectDescription;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IProgressMonitor;

public class MenuRemoveBuilder extends AbstractHandler implements IHandler {
    public Object execute(ExecutionEvent iIIIiIIIi) {
        IProject projectM = MenuAddBuilder.convertExecutionEventToIproject(iIIIiIIIi);
        if (projectM == null) {
            return null;
        }
        try {
            IProjectDescription description = projectM.getDescription();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(Arrays.asList(description.getBuildSpec()));
            ICommand[] buildSpec = description.getBuildSpec();
            int length = buildSpec.length;
            int index = 3 & 4;
            int secondaryIndex = index;
            while (index < length) {
                ICommand command = buildSpec[secondaryIndex];
                if ("com.allatori.eclipse".equals(command.getBuilderName())) {
                    arrayList.remove(command);
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
            description.setBuildSpec((ICommand[]) arrayList.toArray(new ICommand[arrayList.size()]));
            projectM.setDescription(description, (IProgressMonitor) null);
            return null;
        } catch (CoreException coreException) {
            coreException.printStackTrace();
            return null;
        }
    }
}
