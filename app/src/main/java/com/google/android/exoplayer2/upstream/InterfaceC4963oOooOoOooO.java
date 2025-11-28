package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.O00ooO00oo;
import p211o0Ooo0Oo.O0o00O0o00;

/* renamed from: com.google.android.exoplayer2.upstream.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC4963oOooOoOooO extends O00ooO00oo {

    /* renamed from: com.google.android.exoplayer2.upstream.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public interface InterfaceC0276oOooOoOooO {
        InterfaceC4963oOooOoOooO createDataSource();
    }

    void close();

    default Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    Uri getUri();

    /* renamed from: oOooOęoOooOၑę */
    long mo9786oOooOoOooO(O0o00O0o00 o0o00O0o00);

    /* renamed from: oOoooĚoOoooюĚ */
    void mo9787oOooooOooo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo);
}
