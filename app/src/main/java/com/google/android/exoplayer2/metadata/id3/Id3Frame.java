package com.google.android.exoplayer2.metadata.id3;

import com.google.android.exoplayer2.metadata.Metadata;

/* loaded from: classes4.dex */
public abstract class Id3Frame implements Metadata.Entry {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f10627oOOoooOOoo;

    public Id3Frame(String str) {
        this.f10627oOOoooOOoo = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f10627oOOoooOOoo;
    }
}
