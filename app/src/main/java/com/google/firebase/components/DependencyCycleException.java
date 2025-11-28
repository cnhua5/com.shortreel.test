package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;
import p286oOoooOoo.C6559oOoOoOoO;

/* loaded from: classes5.dex */
public class DependencyCycleException extends DependencyException {
    private final List<C6559oOoOoOoO> componentsInCycle;

    public DependencyCycleException(List list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.componentsInCycle = list;
    }
}
