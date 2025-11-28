package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p011O00oO00o.O0OOoO0OOo;
import p256oOO0oOO0.O000oO000o;
import p268oOOooOOo.C6525oOooooOooo;
import p268oOOooOOo.InterfaceC6524oOooOoOooO;
import p286oOoooOoo.C6553O0oo0O0oo0;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.O0O0oO0O0o;
import p286oOoooOoo.oOOoooOOoo;

@Keep
@KeepForSdk
/* loaded from: classes5.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC6524oOooOoOooO lambda$getComponents$0(oOOoooOOoo oooooooooo) {
        return C6525oOooooOooo.m18093oOoOoOoO((O000oO000o) oooooooooo.mo18295oOooOoOooO(O000oO000o.class), (Context) oooooooooo.mo18295oOooOoOooO(Context.class), (p225o0oOOo0oOO.oOOoooOOoo) oooooooooo.mo18295oOooOoOooO(p225o0oOOo0oOO.oOOoooOOoo.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    @KeepForSdk
    public List<C6559oOoOoOoO> getComponents() {
        return Arrays.asList(C6559oOoOoOoO.m18303oOoOoOoO(InterfaceC6524oOooOoOooO.class).m18323oOooooOooo(C6553O0oo0O0oo0.m18259O0Oo0O0Oo0(O000oO000o.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18259O0Oo0O0Oo0(Context.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18259O0Oo0O0Oo0(p225o0oOOo0oOO.oOOoooOOoo.class)).m18316O000oO000o(new O0O0oO0O0o() { // from class: OoOo0ɨOoOo0ഌɨ.oOooOęoOooOၑę
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final /* synthetic */ Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return AnalyticsConnectorRegistrar.lambda$getComponents$0(oooooooooo);
            }
        }).m18321oOOoooOOoo().m18322oOoOoOoO(), O0OOoO0OOo.m88oOooooOooo("fire-analytics", "23.0.0"));
    }
}
