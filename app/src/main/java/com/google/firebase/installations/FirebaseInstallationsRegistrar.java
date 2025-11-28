package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p134OoOOOoOO.O0O0oO0O0o;
import p149Ooo0Ooo0.AbstractC1379Oo0OoOo0Oo;
import p226o0oOoo0oOo.O0OOoO0OOo;
import p226o0oOoo0oOo.O0Oo0O0Oo0;
import p256oOO0oOO0.O000oO000o;
import p280oOoOoOoO.InterfaceC6538oOooOoOooO;
import p280oOoOoOoO.InterfaceC6539oOooooOooo;
import p286oOoooOoo.C6553O0oo0O0oo0;
import p286oOoooOoo.C6557Oo0oOOo0oO;
import p286oOoooOoo.C6559oOoOoOoO;
import p286oOoooOoo.oOOoooOOoo;

@Keep
/* loaded from: classes5.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ O0O0oO0O0o m11406oOooOoOooO(oOOoooOOoo oooooooooo) {
        return new oOooOoOooO((O000oO000o) oooooooooo.mo18295oOooOoOooO(O000oO000o.class), oooooooooo.mo18294oOOoooOOoo(O0Oo0O0Oo0.class), (ExecutorService) oooooooooo.mo18291O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, ExecutorService.class)), AbstractC1379Oo0OoOo0Oo.m3699oOooOoOooO((Executor) oooooooooo.mo18291O000oO000o(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C6559oOoOoOoO> getComponents() {
        return Arrays.asList(C6559oOoOoOoO.m18303oOoOoOoO(O0O0oO0O0o.class).m18318O0O0oO0O0o(LIBRARY_NAME).m18323oOooooOooo(C6553O0oo0O0oo0.m18259O0Oo0O0Oo0(O000oO000o.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18258O0OOoO0OOo(O0Oo0O0Oo0.class)).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6538oOooOoOooO.class, ExecutorService.class))).m18323oOooooOooo(C6553O0oo0O0oo0.m18260O0OooO0Ooo(C6557Oo0oOOo0oO.m18289oOooOoOooO(InterfaceC6539oOooooOooo.class, Executor.class))).m18316O000oO000o(new p286oOoooOoo.O0O0oO0O0o() { // from class: OoOOʝOoOOǹʝ.O0OOoŨO0OOoચŨ
            @Override // p286oOoooOoo.O0O0oO0O0o
            /* renamed from: oOooOęoOooOၑę */
            public final Object mo85oOooOoOooO(oOOoooOOoo oooooooooo) {
                return FirebaseInstallationsRegistrar.m11406oOooOoOooO(oooooooooo);
            }
        }).m18322oOoOoOoO(), O0OOoO0OOo.m17299oOooOoOooO(), p011O00oO00o.O0OOoO0OOo.m88oOooooOooo(LIBRARY_NAME, "19.0.0"));
    }
}
