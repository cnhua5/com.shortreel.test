package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import p077OOOoOOOo.oOooOoOooO;

/* loaded from: classes6.dex */
public class a4 implements kp {

    @Nullable
    public final Context a;
    public final long b;
    public final String c;

    @Nullable
    public final oOooOoOooO d;

    public a4(@Nullable Context context, @Nullable String str, long j, @Nullable oOooOoOooO oooooooooo) {
        this.a = context;
        this.b = j;
        this.c = str;
        this.d = oooooooooo;
    }

    @Override // com.kwai.network.a.kp
    public void a(@NonNull z0 z0Var) {
        nd.a("ConversionOrUrlEventConsume", "onConversionEvent ");
        oOooOoOooO oooooooooo = this.d;
        if (oooooooooo != null) {
            oooooooooo.onAdClick();
        }
        u7 u7Var = new u7(z0Var.a, z0Var.b);
        u7Var.c = new a(z0Var);
        f.a(this.a, u7Var);
    }

    public class a implements t7 {
        public final /* synthetic */ z0 a;

        public a(z0 z0Var) {
            this.a = z0Var;
        }

        @Override // com.kwai.network.a.t7
        public void a(boolean z, String str, String str2) throws JSONException {
            a4 a4Var = a4.this;
            String str3 = a4Var.c;
            Long lValueOf = Long.valueOf(a4Var.b);
            z0 z0Var = this.a;
            n4.a(false, str3, lValueOf, str, z0Var.a, z0Var.b, str2);
        }

        @Override // com.kwai.network.a.t7
        public void a(boolean z, String str) throws JSONException {
            a4 a4Var = a4.this;
            String str2 = a4Var.c;
            Long lValueOf = Long.valueOf(a4Var.b);
            z0 z0Var = this.a;
            n4.a(true, str2, lValueOf, str, z0Var.a, z0Var.b, null);
        }
    }
}
