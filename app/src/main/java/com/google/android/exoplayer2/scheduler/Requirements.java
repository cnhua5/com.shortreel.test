package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new oOooOoOooO();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f11554oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.scheduler.Requirements$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Requirements[] newArray(int i) {
            return new Requirements[i];
        }
    }

    public Requirements(int i) {
        this.f11554oOOoooOOoo = (i & 2) != 0 ? i | 1 : i;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static boolean m9757O0oOOO0oOO(ConnectivityManager connectivityManager) {
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return false;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException unused) {
            return true;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m9758O000oO000o(Context context) {
        int iM9768oOoOoOoO = m9768oOoOoOoO(context);
        if (m9760O0O0oO0O0o() && !m9761O0OOoO0OOo(context)) {
            iM9768oOoOoOoO |= 8;
        }
        if (m9763O0o0oO0o0o() && !m9762O0o0OO0o0O(context)) {
            iM9768oOoOoOoO |= 4;
        }
        return (!m9766O0oooO0ooo() || m9765O0oo0O0oo0(context)) ? iM9768oOoOoOoO : iM9768oOoOoOoO | 16;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m9759O00ooO00oo() {
        return this.f11554oOOoooOOoo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean m9760O0O0oO0O0o() {
        return (this.f11554oOOoooOOoo & 8) != 0;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final boolean m9761O0OOoO0OOo(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final boolean m9762O0o0OO0o0O(Context context) {
        PowerManager powerManager = (PowerManager) AbstractC6466oOooOoOooO.m17693O000oO000o(context.getSystemService("power"));
        int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
        return i >= 23 ? powerManager.isDeviceIdleMode() : i >= 20 ? !powerManager.isInteractive() : !powerManager.isScreenOn();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean m9763O0o0oO0o0o() {
        return (this.f11554oOOoooOOoo & 4) != 0;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public boolean m9764O0oOoO0oOo() {
        return (this.f11554oOOoooOOoo & 1) != 0;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m9765O0oo0O0oo0(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public boolean m9766O0oooO0ooo() {
        return (this.f11554oOOoooOOoo & 16) != 0;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public boolean m9767OOo0OOo0() {
        return (this.f11554oOOoooOOoo & 2) != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.f11554oOOoooOOoo == ((Requirements) obj).f11554oOOoooOOoo;
    }

    public int hashCode() {
        return this.f11554oOOoooOOoo;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final int m9768oOoOoOoO(Context context) {
        if (!m9764O0oOoO0oOo()) {
            return 0;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) AbstractC6466oOooOoOooO.m17693O000oO000o(context.getSystemService("connectivity"));
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo != null && activeNetworkInfo.isConnected() && m9757O0oOOO0oOO(connectivityManager)) ? (m9767OOo0OOo0() && connectivityManager.isActiveNetworkMetered()) ? 2 : 0 : this.f11554oOOoooOOoo & 3;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Requirements m9769oOooOoOooO(int i) {
        int i2 = this.f11554oOOoooOOoo;
        int i3 = i & i2;
        return i3 == i2 ? this : new Requirements(i3);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f11554oOOoooOOoo);
    }
}
