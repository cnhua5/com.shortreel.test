package com.google.common.util.concurrent;

import com.google.common.base.AbstractC5159O0oOOO0oOO;
import com.google.common.util.concurrent.AbstractC5244O0o0OO0o0O;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* renamed from: com.google.common.util.concurrent.OoOO0ƏOoOO0ҞƏ, reason: invalid class name */
/* loaded from: classes5.dex */
public class OoOO0OoOO0 extends AbstractC5244O0o0OO0o0O.oOooOoOooO implements RunnableFuture {

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public volatile OOo0OOo0 f12625O0o00O0o00;

    /* renamed from: com.google.common.util.concurrent.OoOO0ƏOoOO0ҞƏ$oOooOęoOooOၑę, reason: invalid class name */
    public final class oOooOoOooO extends OOo0OOo0 {
        private final Callable<Object> callable;

        public oOooOoOooO(Callable callable) {
            this.callable = (Callable) AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(callable);
        }

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: O000oŠO000o͗Š */
        public Object mo11227O000oO000o() {
            return this.callable.call();
        }

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: O00ooťO00ooӂť */
        public String mo11228O00ooO00oo() {
            return this.callable.toString();
        }

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: oOOooşoOOooವş */
        public final boolean mo11231oOOoooOOoo() {
            return OoOO0OoOO0.this.isDone();
        }

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: oOooOęoOooOၑę */
        public void mo11232oOooOoOooO(Throwable th) {
            OoOO0OoOO0.this.mo11261Ooo0OOoo0O(th);
        }

        @Override // com.google.common.util.concurrent.OOo0OOo0
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo11233oOooooOooo(Object obj) {
            OoOO0OoOO0.this.mo11260Ooo00Ooo00(obj);
        }
    }

    public OoOO0OoOO0(Callable callable) {
        this.f12625O0o00O0o00 = new oOooOoOooO(callable);
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public static OoOO0OoOO0 m11269Oooo0Oooo0(Runnable runnable, Object obj) {
        return new OoOO0OoOO0(Executors.callable(runnable, obj));
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public static OoOO0OoOO0 m11270OoooOooo(Callable callable) {
        return new OoOO0OoOO0(callable);
    }

    @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo11207OOoOOOoO() {
        OOo0OOo0 oOo0OOo0;
        super.mo11207OOoOOOoO();
        if (m11288OooOoOooOo() && (oOo0OOo0 = this.f12625O0o00O0o00) != null) {
            oOo0OOo0.m11246oOoOoOoO();
        }
        this.f12625O0o00O0o00 = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC5261oOooOoOooO
    /* renamed from: OoOooƔOoOooғƔ */
    public String mo11208OoOooOoOoo() {
        OOo0OOo0 oOo0OOo0 = this.f12625O0o00O0o00;
        if (oOo0OOo0 == null) {
            return super.mo11208OoOooOoOoo();
        }
        return "task=[" + oOo0OOo0 + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        OOo0OOo0 oOo0OOo0 = this.f12625O0o00O0o00;
        if (oOo0OOo0 != null) {
            oOo0OOo0.run();
        }
        this.f12625O0o00O0o00 = null;
    }
}
