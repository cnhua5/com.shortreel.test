package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public class fo extends eo<p0> {
    public fo(@NonNull bo boVar, @NonNull p0 p0Var) {
        super(boVar, p0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void d() {
        xp xpVar = xp.b;
        String str = ((p0) this.b).a;
        xpVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.Cdo
    public boolean a() {
        if (TextUtils.isEmpty(((p0) this.b).a)) {
            return false;
        }
        aq.a.submit(new Runnable() { // from class: com.kwai.network.a.Oo0o0ƄOo0o0కƄ
            @Override // java.lang.Runnable
            public final void run() {
                this.f13174oOOoooOOoo.d();
            }
        });
        return true;
    }

    @Override // com.kwai.network.a.Cdo
    public void b() {
        aq.a.submit(new Runnable() { // from class: com.kwai.network.a.Oo0oOƆOo0oOࡂƆ
            @Override // java.lang.Runnable
            public final void run() {
                xp.b.b();
            }
        });
    }
}
