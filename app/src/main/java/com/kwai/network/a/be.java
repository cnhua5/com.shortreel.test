package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class be<V> {

    @Nullable
    public final V a;

    @Nullable
    public final Throwable b;

    public be(V v) {
        this.a = v;
        this.b = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof be)) {
            return false;
        }
        be beVar = (be) obj;
        V v = this.a;
        if (v != null && v.equals(beVar.a)) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || beVar.b == null) {
            return false;
        }
        return th.toString().equals(this.b.toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public be(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
