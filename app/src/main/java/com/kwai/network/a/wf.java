package com.kwai.network.a;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes6.dex */
public class wf<T> {

    @Nullable
    public T a;

    @Nullable
    public T b;

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        F f = pair.first;
        Object obj2 = this.a;
        if (f == obj2 || (f != 0 && f.equals(obj2))) {
            S s = pair.second;
            Object obj3 = this.b;
            if (s == obj3) {
                return true;
            }
            if (s != 0 && s.equals(obj3)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        T t = this.a;
        int iHashCode = t == null ? 0 : t.hashCode();
        T t2 = this.b;
        return iHashCode ^ (t2 != null ? t2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.a) + " " + String.valueOf(this.b) + "}";
    }
}
