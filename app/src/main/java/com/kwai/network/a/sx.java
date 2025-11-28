package com.kwai.network.a;

import androidx.annotation.NonNull;
import p122Oo0oOo0o.AbstractC1223oOooooOooo;
import p122Oo0oOo0o.oOooOoOooO;
import p287oOoooOoo.oOoOoOoO;

/* loaded from: classes6.dex */
public class sx<T extends AbstractC1223oOooooOooo, R> implements oOoOoOoO {

    @NonNull
    public final oOooOoOooO a;

    @NonNull
    public final p272oOOoOO.oOoOoOoO b;

    public sx(@NonNull oOooOoOooO oooooooooo, @NonNull p272oOOoOO.oOoOoOoO oooooooo) {
        this.a = oooooooooo;
        this.b = oooooooo;
    }

    @Override // p287oOoooOoo.oOoOoOoO
    public void loadAd(@NonNull T t) {
        this.a.m2773oOooOoOooO().onAdLoadFailed("", this.b);
    }

    @Override // p287oOoooOoo.oOoOoOoO
    public void release() {
    }
}
