package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.DataStore;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import kotlin.coroutines.CoroutineContext;
import p021O0OoO0Oo.InterfaceC0875oOooooOooo;
import p021O0OoO0Oo.oOOoooOOoo;
import p144OoOoOoOo.oOooOoOooO;

/* renamed from: com.google.firebase.sessions.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C5270O0o0OO0o0O implements InterfaceC0875oOooooOooo {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOooOoOooO f12790oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOooOoOooO f12791oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final oOooOoOooO f12792oOooooOooo;

    public C5270O0o0OO0o0O(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3) {
        this.f12791oOooOoOooO = oooooooooo;
        this.f12792oOooooOooo = oooooooooo2;
        this.f12790oOoOoOoO = oooooooooo3;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static DataStore m11496oOoOoOoO(Context context, CoroutineContext coroutineContext, SessionDataSerializer sessionDataSerializer) {
        return (DataStore) oOOoooOOoo.m181oOOoooOOoo(FirebaseSessionsComponent.MainModule.INSTANCE.m11481O0o0OO0o0O(context, coroutineContext, sessionDataSerializer));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5270O0o0OO0o0O m11497oOooOoOooO(oOooOoOooO oooooooooo, oOooOoOooO oooooooooo2, oOooOoOooO oooooooooo3) {
        return new C5270O0o0OO0o0O(oooooooooo, oooooooooo2, oooooooooo3);
    }

    @Override // p144OoOoOoOo.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public DataStore get() {
        return m11496oOoOoOoO((Context) this.f12791oOooOoOooO.get(), (CoroutineContext) this.f12792oOooooOooo.get(), (SessionDataSerializer) this.f12790oOoOoOoO.get());
    }
}
