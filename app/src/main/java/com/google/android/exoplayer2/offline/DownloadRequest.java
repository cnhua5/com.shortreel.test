package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.common.collect.Oo00oOo00o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new oOooOoOooO();

    /* renamed from: O000oŠO000o͗Š */
    public final Uri f11285O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final String f11286O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final List f11287O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final byte[] f11288O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final String f11289O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final byte[] f11290O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş */
    public final String f11291oOOoooOOoo;

    public static class UnsupportedRequestException extends IOException {
    }

    /* renamed from: com.google.android.exoplayer2.offline.DownloadRequest$oOooOęoOooOၑę */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę */
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ */
        public DownloadRequest[] newArray(int i) {
            return new DownloadRequest[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.offline.DownloadRequest$oOoooĚoOoooюĚ */
    public static class C4898oOooooOooo {

        /* renamed from: O000oŠO000o͗Š */
        public byte[] f11292O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public String f11293O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public byte[] f11294O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş */
        public List f11295oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public String f11296oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final String f11297oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final Uri f11298oOooooOooo;

        public C4898oOooooOooo(String str, Uri uri) {
            this.f11297oOooOoOooO = str;
            this.f11298oOooooOooo = uri;
        }

        /* renamed from: O000oŠO000o͗Š */
        public C4898oOooooOooo m9516O000oO000o(String str) {
            this.f11296oOoOoOoO = str;
            return this;
        }

        /* renamed from: O00ooťO00ooӂť */
        public C4898oOooooOooo m9517O00ooO00oo(List list) {
            this.f11295oOOoooOOoo = list;
            return this;
        }

        /* renamed from: oOOooşoOOooವş */
        public C4898oOooooOooo m9518oOOoooOOoo(byte[] bArr) {
            this.f11292O000oO000o = bArr;
            return this;
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public C4898oOooooOooo m9519oOoOoOoO(byte[] bArr) {
            this.f11294O0O0oO0O0o = bArr;
            return this;
        }

        /* renamed from: oOooOęoOooOၑę */
        public DownloadRequest m9520oOooOoOooO() {
            String str = this.f11297oOooOoOooO;
            Uri uri = this.f11298oOooooOooo;
            String str2 = this.f11296oOoOoOoO;
            List listM10882O0oooO0ooo = this.f11295oOOoooOOoo;
            if (listM10882O0oooO0ooo == null) {
                listM10882O0oooO0ooo = Oo00oOo00o.m10882O0oooO0ooo();
            }
            return new DownloadRequest(str, uri, str2, listM10882O0oooO0ooo, this.f11292O000oO000o, this.f11293O00ooO00oo, this.f11294O0O0oO0O0o, null);
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public C4898oOooooOooo m9521oOooooOooo(String str) {
            this.f11293O00ooO00oo = str;
            return this;
        }
    }

    public /* synthetic */ DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2, oOooOoOooO oooooooooo) {
        this(str, uri, str2, list, bArr, str3, bArr2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f11291oOOoooOOoo.equals(downloadRequest.f11291oOOoooOOoo) && this.f11285O000oO000o.equals(downloadRequest.f11285O000oO000o) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f11286O00ooO00oo, downloadRequest.f11286O00ooO00oo) && this.f11287O0O0oO0O0o.equals(downloadRequest.f11287O0O0oO0O0o) && Arrays.equals(this.f11288O0OOoO0OOo, downloadRequest.f11288O0OOoO0OOo) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f11289O0Oo0O0Oo0, downloadRequest.f11289O0Oo0O0Oo0) && Arrays.equals(this.f11290O0OooO0Ooo, downloadRequest.f11290O0OooO0Ooo);
    }

    public final int hashCode() {
        int iHashCode = ((this.f11291oOOoooOOoo.hashCode() * 961) + this.f11285O000oO000o.hashCode()) * 31;
        String str = this.f11286O00ooO00oo;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f11287O0O0oO0O0o.hashCode()) * 31) + Arrays.hashCode(this.f11288O0OOoO0OOo)) * 31;
        String str2 = this.f11289O0Oo0O0Oo0;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f11290O0OooO0Ooo);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public C4863o0ooOo0ooO m9512oOoOoOoO() {
        return new C4863o0ooOo0ooO.oOoOoOoO().m9338oOOoooOOoo(this.f11291oOOoooOOoo).m9336O0Oo0O0Oo0(this.f11285O000oO000o).m9341oOooooOooo(this.f11289O0Oo0O0Oo0).m9332O000oO000o(this.f11286O00ooO00oo).m9333O00ooO00oo(this.f11287O0O0oO0O0o).m9340oOooOoOooO();
    }

    /* renamed from: oOooOęoOooOၑę */
    public DownloadRequest m9513oOooOoOooO(DownloadRequest downloadRequest) {
        List arrayList;
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(this.f11291oOOoooOOoo.equals(downloadRequest.f11291oOOoooOOoo));
        if (this.f11287O0O0oO0O0o.isEmpty() || downloadRequest.f11287O0O0oO0O0o.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList(this.f11287O0O0oO0O0o);
            for (int i = 0; i < downloadRequest.f11287O0O0oO0O0o.size(); i++) {
                StreamKey streamKey = (StreamKey) downloadRequest.f11287O0O0oO0O0o.get(i);
                if (!arrayList.contains(streamKey)) {
                    arrayList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.f11291oOOoooOOoo, downloadRequest.f11285O000oO000o, downloadRequest.f11286O00ooO00oo, arrayList, downloadRequest.f11288O0OOoO0OOo, downloadRequest.f11289O0Oo0O0Oo0, downloadRequest.f11290O0OooO0Ooo);
    }

    public String toString() {
        return this.f11286O00ooO00oo + ":" + this.f11291oOOoooOOoo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11291oOOoooOOoo);
        parcel.writeString(this.f11285O000oO000o.toString());
        parcel.writeString(this.f11286O00ooO00oo);
        parcel.writeInt(this.f11287O0O0oO0O0o.size());
        for (int i2 = 0; i2 < this.f11287O0O0oO0O0o.size(); i2++) {
            parcel.writeParcelable((Parcelable) this.f11287O0O0oO0O0o.get(i2), 0);
        }
        parcel.writeByteArray(this.f11288O0OOoO0OOo);
        parcel.writeString(this.f11289O0Oo0O0Oo0);
        parcel.writeByteArray(this.f11290O0OooO0Ooo);
    }

    public DownloadRequest(String str, Uri uri, String str2, List list, byte[] bArr, String str3, byte[] bArr2) {
        int iM17641o0Ooo0Oo = AbstractC6462OooOoOooOo.m17641o0Ooo0Oo(uri, str2);
        if (iM17641o0Ooo0Oo == 0 || iM17641o0Ooo0Oo == 2 || iM17641o0Ooo0Oo == 1) {
            AbstractC6466oOooOoOooO.m17702oOooooOooo(str3 == null, "customCacheKey must be null for type: " + iM17641o0Ooo0Oo);
        }
        this.f11291oOOoooOOoo = str;
        this.f11285O000oO000o = uri;
        this.f11286O00ooO00oo = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.f11287O0O0oO0O0o = Collections.unmodifiableList(arrayList);
        this.f11288O0OOoO0OOo = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.f11289O0Oo0O0Oo0 = str3;
        this.f11290O0OooO0Ooo = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : AbstractC6462OooOoOooOo.f17690O00ooO00oo;
    }

    public DownloadRequest(Parcel parcel) {
        this.f11291oOOoooOOoo = (String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString());
        this.f11285O000oO000o = Uri.parse((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.readString()));
        this.f11286O00ooO00oo = parcel.readString();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f11287O0O0oO0O0o = Collections.unmodifiableList(arrayList);
        this.f11288O0OOoO0OOo = parcel.createByteArray();
        this.f11289O0Oo0O0Oo0 = parcel.readString();
        this.f11290O0OooO0Ooo = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(parcel.createByteArray());
    }
}
