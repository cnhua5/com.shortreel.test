package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.O0OOoO0OOo;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* loaded from: classes4.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f10647O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long f10648O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final long f10649O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final long f10650O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f10651oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public MotionPhotoMetadata[] newArray(int i) {
            return new MotionPhotoMetadata[i];
        }
    }

    public /* synthetic */ MotionPhotoMetadata(Parcel parcel, oOooOoOooO oooooooooo) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MotionPhotoMetadata.class == obj.getClass()) {
            MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
            if (this.f10651oOOoooOOoo == motionPhotoMetadata.f10651oOOoooOOoo && this.f10647O000oO000o == motionPhotoMetadata.f10647O000oO000o && this.f10648O00ooO00oo == motionPhotoMetadata.f10648O00ooO00oo && this.f10649O0O0oO0O0o == motionPhotoMetadata.f10649O0O0oO0O0o && this.f10650O0OOoO0OOo == motionPhotoMetadata.f10650O0OOoO0OOo) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + O0OOoO0OOo.m11191oOoOoOoO(this.f10651oOOoooOOoo)) * 31) + O0OOoO0OOo.m11191oOoOoOoO(this.f10647O000oO000o)) * 31) + O0OOoO0OOo.m11191oOoOoOoO(this.f10648O00ooO00oo)) * 31) + O0OOoO0OOo.m11191oOoOoOoO(this.f10649O0O0oO0O0o)) * 31) + O0OOoO0OOo.m11191oOoOoOoO(this.f10650O0OOoO0OOo);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f10651oOOoooOOoo + ", photoSize=" + this.f10647O000oO000o + ", photoPresentationTimestampUs=" + this.f10648O00ooO00oo + ", videoStartPosition=" + this.f10649O0O0oO0O0o + ", videoSize=" + this.f10650O0OOoO0OOo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f10651oOOoooOOoo);
        parcel.writeLong(this.f10647O000oO000o);
        parcel.writeLong(this.f10648O00ooO00oo);
        parcel.writeLong(this.f10649O0O0oO0O0o);
        parcel.writeLong(this.f10650O0OOoO0OOo);
    }

    public MotionPhotoMetadata(long j, long j2, long j3, long j4, long j5) {
        this.f10651oOOoooOOoo = j;
        this.f10647O000oO000o = j2;
        this.f10648O00ooO00oo = j3;
        this.f10649O0O0oO0O0o = j4;
        this.f10650O0OOoO0OOo = j5;
    }

    public MotionPhotoMetadata(Parcel parcel) {
        this.f10651oOOoooOOoo = parcel.readLong();
        this.f10647O000oO000o = parcel.readLong();
        this.f10648O00ooO00oo = parcel.readLong();
        this.f10649O0O0oO0O0o = parcel.readLong();
        this.f10650O0OOoO0OOo = parcel.readLong();
    }
}
