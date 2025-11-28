package com.thinkup.basead.exoplayer.on.n;

import com.thinkup.basead.exoplayer.on.o;

/* loaded from: classes7.dex */
public abstract class m implements o.InterfaceC0479o {
    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "SCTE-35 splice command: type=" + getClass().getSimpleName();
    }
}
