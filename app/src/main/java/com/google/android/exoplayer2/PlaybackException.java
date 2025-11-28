package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* loaded from: classes4.dex */
public class PlaybackException extends Exception implements InterfaceC4777O0OooO0Ooo {
    public final int errorCode;
    public final long timestampMs;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final String f10107oOOoooOOoo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final String f10102O000oO000o = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final String f10103O00ooO00oo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(2);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final String f10104O0O0oO0O0o = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(3);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final String f10105O0OOoO0OOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(4);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f10106O0Oo0O0Oo0 = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.oo00Ǯoo00ൾǮ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return new PlaybackException(bundle);
        }
    };

    public PlaybackException(Bundle bundle) {
        this(bundle.getString(f10103O00ooO00oo), m8358oOoOoOoO(bundle), bundle.getInt(f10107oOOoooOOoo, 1000), bundle.getLong(f10102O000oO000o, SystemClock.elapsedRealtime()));
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static Throwable m8358oOoOoOoO(Bundle bundle) {
        String string = bundle.getString(f10104O0O0oO0O0o);
        String string2 = bundle.getString(f10105O0OOoO0OOo);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, PlaybackException.class.getClassLoader());
            Throwable thM8360oOooooOooo = Throwable.class.isAssignableFrom(cls) ? m8360oOooooOooo(cls, string2) : null;
            return thM8360oOooooOooo == null ? m8359oOooOoOooO(string2) : thM8360oOooooOooo;
        } catch (Throwable unused) {
            return m8359oOooOoOooO(string2);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static RemoteException m8359oOooOoOooO(String str) {
        return new RemoteException(str);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Throwable m8360oOooooOooo(Class cls, String str) {
        return (Throwable) cls.getConstructor(String.class).newInstance(str);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f10107oOOoooOOoo, this.errorCode);
        bundle.putLong(f10102O000oO000o, this.timestampMs);
        bundle.putString(f10103O00ooO00oo, getMessage());
        Throwable cause = getCause();
        if (cause != null) {
            bundle.putString(f10104O0O0oO0O0o, cause.getClass().getName());
            bundle.putString(f10105O0OOoO0OOo, cause.getMessage());
        }
        return bundle;
    }

    public PlaybackException(String str, Throwable th, int i, long j) {
        super(str, th);
        this.errorCode = i;
        this.timestampMs = j;
    }
}
