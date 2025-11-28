package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.O000oO000o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: com.bumptech.glide.load.data.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public class O00ooO00oo {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final O000oO000o.oOooOoOooO f8045oOooooOooo = new oOooOoOooO();

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Map f8046oOooOoOooO = new HashMap();

    /* renamed from: com.bumptech.glide.load.data.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements O000oO000o.oOooOoOooO {
        @Override // com.bumptech.glide.load.data.O000oO000o.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public Class mo3679oOooOoOooO() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.O000oO000o.oOooOoOooO
        /* renamed from: oOoooĚoOoooюĚ */
        public O000oO000o mo3680oOooooOooo(Object obj) {
            return new C2743oOooooOooo(obj);
        }
    }

    /* renamed from: com.bumptech.glide.load.data.O00ooťO00ooӂť$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C2743oOooooOooo implements O000oO000o {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Object f8047oOooOoOooO;

        public C2743oOooooOooo(Object obj) {
            this.f8047oOooOoOooO = obj;
        }

        @Override // com.bumptech.glide.load.data.O000oO000o
        /* renamed from: oOooOęoOooOၑę */
        public Object mo3676oOooOoOooO() {
            return this.f8047oOooOoOooO;
        }

        @Override // com.bumptech.glide.load.data.O000oO000o
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo3677oOooooOooo() {
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public synchronized O000oO000o m6763oOooOoOooO(Object obj) {
        O000oO000o.oOooOoOooO oooooooooo;
        try {
            AbstractC6160O0OooO0Ooo.m16100O000oO000o(obj);
            oooooooooo = (O000oO000o.oOooOoOooO) this.f8046oOooOoOooO.get(obj.getClass());
            if (oooooooooo == null) {
                Iterator it = this.f8046oOooOoOooO.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    O000oO000o.oOooOoOooO oooooooooo2 = (O000oO000o.oOooOoOooO) it.next();
                    if (oooooooooo2.mo3679oOooOoOooO().isAssignableFrom(obj.getClass())) {
                        oooooooooo = oooooooooo2;
                        break;
                    }
                }
            }
            if (oooooooooo == null) {
                oooooooooo = f8045oOooooOooo;
            }
        } catch (Throwable th) {
            throw th;
        }
        return oooooooooo.mo3680oOooooOooo(obj);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized void m6764oOooooOooo(O000oO000o.oOooOoOooO oooooooooo) {
        this.f8046oOooOoOooO.put(oooooooooo.mo3679oOooOoOooO(), oooooooooo);
    }
}
