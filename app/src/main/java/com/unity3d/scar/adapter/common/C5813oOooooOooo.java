package com.unity3d.scar.adapter.common;

import p006O00o0O00o0.oOoOoOoO;

/* renamed from: com.unity3d.scar.adapter.common.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C5813oOooooOooo extends AbstractC5811O0o0oO0o0o {
    public C5813oOooooOooo(oOoOoOoO oooooooo, Object... objArr) {
        super(oooooooo, null, objArr);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static C5813oOooooOooo m13374O000oO000o(String str) {
        return new C5813oOooooOooo(oOoOoOoO.INTERNAL_SIGNALS_ERROR, str, str);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static C5813oOooooOooo m13375O00ooO00oo(String str, String str2, String str3) {
        return new C5813oOooooOooo(oOoOoOoO.NO_AD_ERROR, str3, str, str2, str3);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static C5813oOooooOooo m13376oOOoooOOoo(oOoOoOoO oooooooo, String str) {
        return new C5813oOooooOooo(oOoOoOoO.INTERNAL_SHOW_ERROR, str, oooooooo.m60oOoOoOoO(), oooooooo.m59oOOoooOOoo(), str);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C5813oOooooOooo m13377oOoOoOoO(oOoOoOoO oooooooo, String str) {
        return new C5813oOooooOooo(oOoOoOoO.INTERNAL_LOAD_ERROR, str, oooooooo.m60oOoOoOoO(), oooooooo.m59oOOoooOOoo(), str);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C5813oOooooOooo m13378oOooOoOooO(oOoOoOoO oooooooo) {
        String str = String.format("Cannot show ad that is not loaded for placement %s", oooooooo.m60oOoOoOoO());
        return new C5813oOooooOooo(oOoOoOoO.AD_NOT_LOADED_ERROR, str, oooooooo.m60oOoOoOoO(), oooooooo.m59oOOoooOOoo(), str);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static C5813oOooooOooo m13379oOooooOooo(String str) {
        return new C5813oOooooOooo(oOoOoOoO.SCAR_UNSUPPORTED, str, new Object[0]);
    }

    @Override // com.unity3d.scar.adapter.common.AbstractC5811O0o0oO0o0o
    public String getDomain() {
        return "GMA";
    }

    public C5813oOooooOooo(oOoOoOoO oooooooo, String str, Object... objArr) {
        super(oooooooo, str, objArr);
    }
}
