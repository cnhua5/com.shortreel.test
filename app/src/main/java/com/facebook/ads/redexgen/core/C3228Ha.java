package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.CommentFrame;

/* renamed from: com.facebook.ads.redexgen.X.Ha */
/* loaded from: assets/audience_network.dex */
public class C3228Ha implements Parcelable.Creator<CommentFrame> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final CommentFrame createFromParcel(Parcel parcel) {
        return new CommentFrame(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final CommentFrame[] newArray(int i) {
        return new CommentFrame[i];
    }
}
