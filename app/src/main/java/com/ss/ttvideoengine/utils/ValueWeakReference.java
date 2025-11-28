package com.ss.ttvideoengine.utils;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class ValueWeakReference<T> extends WeakReference<T> {
    public ValueWeakReference(T t) {
        super(t);
    }

    public boolean equals(Object obj) {
        T t;
        if ((obj instanceof ValueWeakReference) && (t = get()) != null) {
            return t.equals(((ValueWeakReference) obj).get());
        }
        return false;
    }

    public ValueWeakReference(T t, ReferenceQueue<? super T> referenceQueue) {
        super(t, referenceQueue);
    }
}
