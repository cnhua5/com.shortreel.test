package p186o00o0o00o0;

import com.bytedance.applog.oneid.IDBindCallback;
import com.bytedance.applog.oneid.IDBindResult;

/* renamed from: o00o0Ʃo00o0శƩ.o0oOǂo0oOЪǂ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC6262o0oOo0oO implements Runnable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final /* synthetic */ IDBindResult f16724O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ IDBindCallback f16725oOOoooOOoo;

    public RunnableC6262o0oOo0oO(IDBindCallback iDBindCallback, IDBindResult iDBindResult) {
        this.f16725oOOoooOOoo = iDBindCallback;
        this.f16724O000oO000o = iDBindResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16725oOOoooOOoo.onSuccess(this.f16724O000oO000o);
    }
}
