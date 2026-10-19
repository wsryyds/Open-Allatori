package com.allatori.eclipse;

import org.eclipse.core.expressions.PropertyTester;
import org.eclipse.core.resources.IProject;
import org.eclipse.core.runtime.Platform;

public class AllatoriPropertyTester extends PropertyTester {
    public static final String IS_ENABLED = "isEnabled";

    public boolean test(Object objectValue, String text, Object[] objArr, Object secondaryObjectValue) {
        IProject project;
        if ("isEnabled".equals(text) && (project = (IProject) Platform.getAdapterManager().getAdapter(objectValue, IProject.class)) != null) {
            return MenuAddBuilder.checkIproject(project);
        }
        return false;
    }
}
