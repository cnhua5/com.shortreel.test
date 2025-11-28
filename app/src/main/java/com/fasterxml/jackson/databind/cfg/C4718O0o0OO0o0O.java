package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.core.oOOoooOOoo;
import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.databind.cfg.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4718O0o0OO0o0O implements Serializable {
    private static final long serialVersionUID = 1;
    private final int _enabledFor1;
    private final int _enabledFor2;
    private final int _explicitFor1;
    private final int _explicitFor2;

    /* renamed from: com.fasterxml.jackson.databind.cfg.O0o0OŮO0o0OࢎŮ$oOooOęoOooOၑę, reason: invalid class name */
    public static class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final C4718O0o0OO0o0O f9712oOooOoOooO = new C4718O0o0OO0o0O(m8110oOooOoOooO(EnumC4721O0oOOO0oOO.values()), 0, m8110oOooOoOooO(EnumC4723O0oo0O0oo0.values()), 0);

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static int m8110oOooOoOooO(Enum[] enumArr) {
            int mask = 0;
            for (oOOoooOOoo.oOooOoOooO oooooooooo : enumArr) {
                if (oooooooooo.mo8072oOooOoOooO()) {
                    mask |= oooooooooo.getMask();
                }
            }
            return mask;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static C4718O0o0OO0o0O m8111oOooooOooo() {
            return f9712oOooOoOooO;
        }
    }

    public C4718O0o0OO0o0O(int i, int i2, int i3, int i4) {
        this._enabledFor1 = i;
        this._explicitFor1 = i2;
        this._enabledFor2 = i3;
        this._explicitFor2 = i4;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static C4718O0o0OO0o0O m8109oOooOoOooO() {
        return oOooOoOooO.m8111oOooooOooo();
    }
}
