package com.google.android.exoplayer2.source;

import android.net.Uri;
import java.util.Map;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p140OoOoOoOo.C1321Oo0OoOo0Oo;
import p140OoOoOoOo.InterfaceC1314O0o0oO0o0o;
import p211o0Ooo0Oo.O00ooO00oo;

/* renamed from: com.google.android.exoplayer2.source.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC4939O0o0OO0o0O {

    /* renamed from: com.google.android.exoplayer2.source.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        InterfaceC4939O0o0OO0o0O mo2655oOooOoOooO(C0933o0oO0o0oO0 c0933o0oO0o0oO0);
    }

    void disableSeekingOnMp3Streams();

    long getCurrentInputPosition();

    /* renamed from: oOooOęoOooOၑę */
    int mo2676oOooOoOooO(C1321Oo0OoOo0Oo c1321Oo0OoOo0Oo);

    /* renamed from: oOoooĚoOoooюĚ */
    void mo2677oOooooOooo(O00ooO00oo o00ooO00oo, Uri uri, Map map, long j, long j2, InterfaceC1314O0o0oO0o0o interfaceC1314O0o0oO0o0o);

    void release();

    void seek(long j, long j2);
}
