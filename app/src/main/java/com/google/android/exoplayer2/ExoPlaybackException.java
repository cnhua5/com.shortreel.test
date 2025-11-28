package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import java.io.IOException;
import p120Oo0oOo0o.C1203O0oOoO0oOo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class ExoPlaybackException extends PlaybackException {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f9917O0OooO0Ooo = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: com.google.android.exoplayer2.O0ooŵO0ooॷŵ
        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
        public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
            return ExoPlaybackException.m8250oOOoooOOoo(bundle);
        }
    };

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final String f9918O0o00O0o00 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1001);

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final String f9919O0o0OO0o0O = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1002);

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final String f9920O0o0oO0o0o = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1003);

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final String f9921O0oO0O0oO0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1004);

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static final String f9922O0oOOO0oOO = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1005);

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static final String f9923O0oOoO0oOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1006);
    final boolean isRecoverable;

    @Nullable
    public final C1203O0oOoO0oOo mediaPeriodId;

    @Nullable
    public final C4857o0o0o0o0 rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;

    @Nullable
    public final String rendererName;
    public final int type;

    public ExoPlaybackException(int i, Throwable th, int i2) {
        this(i, th, null, i2, null, -1, null, 4, false);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static ExoPlaybackException m8245O00ooO00oo(Throwable th, String str, int i, C4857o0o0o0o0 c4857o0o0o0o0, int i2, boolean z, int i3) {
        if (c4857o0o0o0o0 == null) {
            i2 = 4;
        }
        return new ExoPlaybackException(1, th, null, i3, str, i, c4857o0o0o0o0, i2, z);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static ExoPlaybackException m8246O0O0oO0O0o(IOException iOException, int i) {
        return new ExoPlaybackException(0, iOException, i);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static ExoPlaybackException m8247O0OOoO0OOo(RuntimeException runtimeException) {
        return m8248O0Oo0O0Oo0(runtimeException, 1000);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static ExoPlaybackException m8248O0Oo0O0Oo0(RuntimeException runtimeException, int i) {
        return new ExoPlaybackException(2, runtimeException, i);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static String m8249O0OooO0Ooo(int i, String str, String str2, int i2, C4857o0o0o0o0 c4857o0o0o0o0, int i3) {
        String str3;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i2 + ", format=" + c4857o0o0o0o0 + ", format_supported=" + AbstractC6462OooOoOooOo.m17622o0000o0000(i3);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ ExoPlaybackException m8250oOOoooOOoo(Bundle bundle) {
        return new ExoPlaybackException(bundle);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public ExoPlaybackException m8251O000oO000o(C1203O0oOoO0oOo c1203O0oOoO0oOo) {
        return new ExoPlaybackException((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(getMessage()), getCause(), this.errorCode, this.type, this.rendererName, this.rendererIndex, this.rendererFormat, this.rendererFormatSupport, c1203O0oOoO0oOo, this.timestampMs, this.isRecoverable);
    }

    @Override // com.google.android.exoplayer2.PlaybackException, com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
    public Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putInt(f9918O0o00O0o00, this.type);
        bundle.putString(f9919O0o0OO0o0O, this.rendererName);
        bundle.putInt(f9920O0o0oO0o0o, this.rendererIndex);
        C4857o0o0o0o0 c4857o0o0o0o0 = this.rendererFormat;
        if (c4857o0o0o0o0 != null) {
            bundle.putBundle(f9921O0oO0O0oO0, c4857o0o0o0o0.toBundle());
        }
        bundle.putInt(f9922O0oOOO0oOO, this.rendererFormatSupport);
        bundle.putBoolean(f9923O0oOoO0oOo, this.isRecoverable);
        return bundle;
    }

    public ExoPlaybackException(int i, Throwable th, String str, int i2, String str2, int i3, C4857o0o0o0o0 c4857o0o0o0o0, int i4, boolean z) {
        this(m8249O0OooO0Ooo(i, str, str2, i3, c4857o0o0o0o0, i4), th, i2, i, str2, i3, c4857o0o0o0o0, i4, null, SystemClock.elapsedRealtime(), z);
    }

    public ExoPlaybackException(Bundle bundle) {
        super(bundle);
        this.type = bundle.getInt(f9918O0o00O0o00, 2);
        this.rendererName = bundle.getString(f9919O0o0OO0o0O);
        this.rendererIndex = bundle.getInt(f9920O0o0oO0o0o, -1);
        Bundle bundle2 = bundle.getBundle(f9921O0oO0O0oO0);
        this.rendererFormat = bundle2 == null ? null : (C4857o0o0o0o0) C4857o0o0o0o0.f10908o0ooo0oo.fromBundle(bundle2);
        this.rendererFormatSupport = bundle.getInt(f9922O0oOOO0oOO, 4);
        this.isRecoverable = bundle.getBoolean(f9923O0oOoO0oOo, false);
        this.mediaPeriodId = null;
    }

    public ExoPlaybackException(String str, Throwable th, int i, int i2, String str2, int i3, C4857o0o0o0o0 c4857o0o0o0o0, int i4, C1203O0oOoO0oOo c1203O0oOoO0oOo, long j, boolean z) {
        super(str, th, i, j);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(!z || i2 == 1);
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(th != null || i2 == 3);
        this.type = i2;
        this.rendererName = str2;
        this.rendererIndex = i3;
        this.rendererFormat = c4857o0o0o0o0;
        this.rendererFormatSupport = i4;
        this.mediaPeriodId = c1203O0oOoO0oOo;
        this.isRecoverable = z;
    }
}
