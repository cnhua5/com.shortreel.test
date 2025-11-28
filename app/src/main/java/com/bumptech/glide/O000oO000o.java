package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public class O000oO000o {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f7983oOooOoOooO;

    /* renamed from: com.bumptech.glide.O000oŠO000o͗Š$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Map f7984oOooOoOooO = new HashMap();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public O000oO000o m6698oOooooOooo() {
            return new O000oO000o(this);
        }
    }

    public O000oO000o(oOooOoOooO oooooooooo) {
        this.f7983oOooOoOooO = Collections.unmodifiableMap(new HashMap(oooooooooo.f7984oOooOoOooO));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m6696oOooOoOooO(Class cls) {
        return this.f7983oOooOoOooO.containsKey(cls);
    }
}
