package org.eclipse.core.resources;
public interface IPath {
    IPath removeFirstSegments(int count);
    String toString();
}
