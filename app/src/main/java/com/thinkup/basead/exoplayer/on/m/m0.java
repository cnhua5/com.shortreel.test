package com.thinkup.basead.exoplayer.on.m;

import com.thinkup.basead.exoplayer.on.o;

/* loaded from: classes7.dex */
public abstract class m0 implements o.InterfaceC0479o {
    public final String on;

    public m0(String str) {
        this.on = (String) com.thinkup.basead.exoplayer.mn.o.o(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.on;
    }
}
