package com.unity3d.scar.adapter.common;

import android.app.Activity;
import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p006O00o0O00o0.InterfaceC0848oOooOoOooO;
import p006O00o0O00o0.oOOoooOOoo;
import p013O00oO00o.InterfaceC0857oOooooOooo;
import p013O00oO00o.oOoOoOoO;

/* renamed from: com.unity3d.scar.adapter.common.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class O0o00O0o00 implements O00ooO00oo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOOoooOOoo f15146oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public InterfaceC0848oOooOoOooO f15147oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public oOoOoOoO f15148oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public Map f15149oOooooOooo = new ConcurrentHashMap();

    /* renamed from: com.unity3d.scar.adapter.common.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements Runnable {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ Activity f15151oOOoooOOoo;

        public oOooOoOooO(Activity activity) {
            this.f15151oOOoooOOoo = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            O0o00O0o00.this.f15147oOoOoOoO.show(this.f15151oOOoooOOoo);
        }
    }

    public O0o00O0o00(oOOoooOOoo oooooooooo) {
        this.f15146oOOoooOOoo = oooooooooo;
    }

    @Override // com.unity3d.scar.adapter.common.O00ooO00oo
    /* renamed from: O000oŠO000o͗Š */
    public void mo13363O000oO000o(Activity activity, String str, String str2) {
        InterfaceC0848oOooOoOooO interfaceC0848oOooOoOooO = (InterfaceC0848oOooOoOooO) this.f15149oOooooOooo.get(str2);
        if (interfaceC0848oOooOoOooO != null) {
            this.f15147oOoOoOoO = interfaceC0848oOooOoOooO;
            AbstractC5810O0o0OO0o0O.m13367oOooOoOooO(new oOooOoOooO(activity));
            return;
        }
        this.f15146oOOoooOOoo.handleError(C5813oOooooOooo.m13375O00ooO00oo(str2, str, "Could not find ad for placement '" + str2 + "'."));
    }

    @Override // com.unity3d.scar.adapter.common.O00ooO00oo
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo13364oOoOoOoO(Context context, boolean z, InterfaceC0857oOooooOooo interfaceC0857oOooooOooo) {
        this.f15148oOooOoOooO.mo102oOoOoOoO(context, z, interfaceC0857oOooooOooo);
    }

    @Override // com.unity3d.scar.adapter.common.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public void mo13365oOooOoOooO(Context context, String str, oOOoooOOoo oooooooooo, InterfaceC0857oOooooOooo interfaceC0857oOooooOooo) {
        this.f15148oOooOoOooO.mo103oOooOoOooO(context, str, oooooooooo, interfaceC0857oOooooOooo);
    }

    @Override // com.unity3d.scar.adapter.common.O00ooO00oo
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo13366oOooooOooo(Context context, List list, InterfaceC0857oOooooOooo interfaceC0857oOooooOooo) {
        this.f15148oOooOoOooO.mo104oOooooOooo(context, list, interfaceC0857oOooooOooo);
    }
}
