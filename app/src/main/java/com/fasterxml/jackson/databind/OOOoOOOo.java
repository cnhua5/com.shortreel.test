package com.fasterxml.jackson.databind;

import java.io.Serializable;
import java.util.logging.Logger;

/* renamed from: com.fasterxml.jackson.databind.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes4.dex */
public class OOOoOOOo implements Serializable {
    private static final long serialVersionUID = 2;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final OOOoOOOo f9653oOOoooOOoo = new OOOoOOOo();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final OOOoOOOo f9648O000oO000o = new O00ooO00oo(false);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final OOOoOOOo f9649O00ooO00oo = new O000oO000o(false);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final OOOoOOOo f9650O0O0oO0O0o = new C4715oOooooOooo(false);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final OOOoOOOo f9651O0OOoO0OOo = new C4714oOooOoOooO(false);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final OOOoOOOo f9652O0Oo0O0Oo0 = new oOoOoOoO(false);

    /* renamed from: com.fasterxml.jackson.databind.OOOoźOOOoօź$O000oŠO000o͗Š, reason: invalid class name */
    public static class O000oO000o extends oOOoooOOoo {
        public O000oO000o(boolean z) {
            super(z);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.OOOoźOOOoօź$O00ooťO00ooӂť, reason: invalid class name */
    public static class O00ooO00oo extends oOOoooOOoo {
        public O00ooO00oo(boolean z) {
            super(z);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.OOOoźOOOoօź$oOOooşoOOooವş, reason: invalid class name */
    public static abstract class oOOoooOOoo extends OOOoOOOo {
        public oOOoooOOoo(boolean z) {
            if (z) {
                String simpleName = getClass().getSimpleName();
                Logger.getLogger(getClass().getName()).warning("PropertyNamingStrategy." + simpleName + " is used but it has been deprecated due to risk of deadlock. Consider using PropertyNamingStrategies." + simpleName + " instead. See https://github.com/FasterXML/jackson-databind/issues/2715 for more details.");
            }
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.OOOoźOOOoօź$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO extends oOOoooOOoo {
        public oOoOoOoO(boolean z) {
            super(z);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.OOOoźOOOoօź$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public static class C4714oOooOoOooO extends oOOoooOOoo {
        public C4714oOooOoOooO(boolean z) {
            super(z);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.OOOoźOOOoօź$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static class C4715oOooooOooo extends oOOoooOOoo {
        public C4715oOooooOooo(boolean z) {
            super(z);
        }
    }
}
