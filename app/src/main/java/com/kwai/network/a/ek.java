package com.kwai.network.a;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class ek implements Iterable<wl<?>> {

    @NonNull
    public final LinkedList<wl<?>> a = new LinkedList<>();

    @NonNull
    public final LinkedList<wl<?>> b = new LinkedList<>();

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<wl<?>> iterator() {
        return this.a.iterator();
    }
}
