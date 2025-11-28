package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import kotlin.coroutines.CoroutineContext;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p021O0OoO0Oo.oOOoooOOoo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class O0o00O0o00 implements InterfaceC0875oOooooOooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12788oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12789oOooooOooo;

    public O0o00O0o00(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        this.f12788oOooOoOooO = oooooooooo;
        this.f12789oOooooOooo = oooooooooo2;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static DataStore m11493oOoOoOoO(Context context, CoroutineContext coroutineContext) {
        return (DataStore) oOOoooOOoo.m181oOOoooOOoo(FirebaseSessionsComponent.MainModule.INSTANCE.m11480O0Oo0O0Oo0(context, coroutineContext));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static O0o00O0o00 m11494oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2) {
        return new O0o00O0o00(oooooooooo, oooooooooo2);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public DataStore get() {
        return m11493oOoOoOoO((Context) this.f12788oOooOoOooO.get(), (CoroutineContext) this.f12789oOooooOooo.get());
    }
}
