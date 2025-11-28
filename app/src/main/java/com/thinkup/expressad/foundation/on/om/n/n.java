package com.thinkup.expressad.foundation.on.om.n;

import android.text.TextUtils;

/* loaded from: classes7.dex */
public final class n {
    private final String m;
    private final String o;

    public n(String str, String str2) {
        this.o = str;
        this.m = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (TextUtils.equals(this.o, nVar.o) && TextUtils.equals(this.m, nVar.m)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.o.hashCode() * 31) + this.m.hashCode();
    }

    public final String m() {
        return this.m;
    }

    public final String o() {
        return this.o;
    }

    public final String toString() {
        return "Header[name=" + this.o + ",value=" + this.m + "]";
    }
}
