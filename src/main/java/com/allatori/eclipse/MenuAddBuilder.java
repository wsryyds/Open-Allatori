package com.allatori.eclipse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.eclipse.core.commands.AbstractHandler;
import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.commands.IHandler;
import org.eclipse.core.resources.ICommand;
import org.eclipse.core.resources.IProject;
import org.eclipse.core.resources.IProjectDescription;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.Platform;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.ui.handlers.HandlerUtil;

public class MenuAddBuilder extends AbstractHandler implements IHandler {
    public static final boolean checkIproject(IProject iIIIiIIIi) {
        try {
            ICommand[] buildSpec = iIIIiIIIi.getDescription().getBuildSpec();
            int length = buildSpec.length;
            int index = 3 >> 2;
            int secondaryIndex = index;
            while (index < length) {
                if (!"com.allatori.eclipse".equals(buildSpec[secondaryIndex].getBuilderName())) {
                    secondaryIndex++;
                    index = secondaryIndex;
                } else {
                    return true;
                }
            }
            return false;
        } catch (CoreException coreException) {
            return false;
        }
    }

    public Object execute(ExecutionEvent iIIIiIIIi) {
        IProject projectM = convertExecutionEventToIproject(iIIIiIIIi);
        if (projectM != null) {
            try {
                if (!checkIproject(projectM)) {
                    IProjectDescription description = projectM.getDescription();
                    ICommand commandNewCommand = description.newCommand();
                    commandNewCommand.setBuilderName("com.allatori.eclipse");
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(Arrays.asList(description.getBuildSpec()));
                    int index = 3 >> 2;
                    Iterator iterator = arrayList.iterator();
                    while (iterator.hasNext()) {
                        index++;
                        if ("org.eclipse.jdt.core.javabuilder".equals(((ICommand) iterator.next()).getBuilderName())) {
                            break;
                        }
                    }
                    arrayList.add(index, commandNewCommand);
                    description.setBuildSpec((ICommand[]) arrayList.toArray(new ICommand[arrayList.size()]));
                    projectM.setDescription(description, (IProgressMonitor) null);
                    return null;
                }
                return null;
            } catch (CoreException coreException) {
                coreException.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public static IProject convertExecutionEventToIproject(ExecutionEvent iIIIiIIIi) {
        Object currentSelection = HandlerUtil.getCurrentSelection(iIIIiIIIi);
        if (!(currentSelection instanceof IStructuredSelection)) {
            return null;
        }
        return (IProject) Platform.getAdapterManager().getAdapter(((IStructuredSelection)currentSelection).getFirstElement(), IProject.class);
    }
}
