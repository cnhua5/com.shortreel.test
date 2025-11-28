package com.facebook.ads.redexgen.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.vorbis.VorbisComment;

/* loaded from: assets/audience_network.dex */
public class I2 implements Parcelable.Creator<VorbisComment> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: A00 */
    public final VorbisComment createFromParcel(Parcel parcel) {
        return new VorbisComment(parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: A01 */
    public final VorbisComment[] newArray(int i) {
        return new VorbisComment[i];
    }
}
