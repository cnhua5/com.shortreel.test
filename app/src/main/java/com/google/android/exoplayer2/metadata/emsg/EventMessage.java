package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Arrays;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public final class EventMessage implements Metadata.Entry {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f10579O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final long f10580O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final long f10581O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final byte[] f10582O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int f10583O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f10584oOOoooOOoo;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final C4857o0o0o0o0 f10577O0OooO0Ooo = new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("application/id3").m9242OoOoOOoOoO();

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final C4857o0o0o0o0 f10578O0o00O0o00 = new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("application/x-scte35").m9242OoOoOOoOoO();
    public static final Parcelable.Creator<EventMessage> CREATOR = new oOooOoOooO();

    /* renamed from: com.google.android.exoplayer2.metadata.emsg.EventMessage$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public EventMessage createFromParcel(Parcel parcel) {
            return new EventMessage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public EventMessage[] newArray(int i) {
            return new EventMessage[i];
        }
    }

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr) {
        this.f10584oOOoooOOoo = str;
        this.f10579O000oO000o = str2;
        this.f10580O00ooO00oo = j;
        this.f10581O0O0oO0O0o = j2;
        this.f10582O0OOoO0OOo = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && EventMessage.class == obj.getClass()) {
            EventMessage eventMessage = (EventMessage) obj;
            if (this.f10580O00ooO00oo == eventMessage.f10580O00ooO00oo && this.f10581O0O0oO0O0o == eventMessage.f10581O0O0oO0O0o && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10584oOOoooOOoo, eventMessage.f10584oOOoooOOoo) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f10579O000oO000o, eventMessage.f10579O000oO000o) && Arrays.equals(this.f10582O0OOoO0OOo, eventMessage.f10582O0OOoO0OOo)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.f10582O0OOoO0OOo;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public C4857o0o0o0o0 getWrappedMetadataFormat() {
        String str = this.f10584oOOoooOOoo;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f10578O0o00O0o00;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f10577O0OooO0Ooo;
            default:
                return null;
        }
    }

    public int hashCode() {
        if (this.f10583O0Oo0O0Oo0 == 0) {
            String str = this.f10584oOOoooOOoo;
            int iHashCode = (TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f10579O000oO000o;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j = this.f10580O00ooO00oo;
            int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f10581O0O0oO0O0o;
            this.f10583O0Oo0O0Oo0 = ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.f10582O0OOoO0OOo);
        }
        return this.f10583O0Oo0O0Oo0;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f10584oOOoooOOoo + ", id=" + this.f10581O0O0oO0O0o + ", durationMs=" + this.f10580O00ooO00oo + ", value=" + this.f10579O000oO000o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10584oOOoooOOoo);
        parcel.writeString(this.f10579O000oO000o);
        parcel.writeLong(this.f10580O00ooO00oo);
        parcel.writeLong(this.f10581O0O0oO0O0o);
        parcel.writeByteArray(this.f10582O0OOoO0OOo);
    }

    public EventMessage(Parcel parcel) {
        this.f10584oOOoooOOoo = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10579O000oO000o = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f10580O00ooO00oo = parcel.readLong();
        this.f10581O0O0oO0O0o = parcel.readLong();
        this.f10582O0OOoO0OOo = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createByteArray());
    }
}
