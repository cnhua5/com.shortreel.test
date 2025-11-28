package p186o00o0o00o0;

import com.bytedance.applog.oneid.IDBindCallback;

/* renamed from: o00o0Ʃo00o0శƩ.o0OoOƺo0OoOပƺ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC6254o0OoOo0OoO implements Runnable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final /* synthetic */ int f16711O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final /* synthetic */ String f16712O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final /* synthetic */ IDBindCallback f16713oOOoooOOoo;

    public RunnableC6254o0OoOo0OoO(IDBindCallback iDBindCallback, int i, String str) {
        this.f16713oOOoooOOoo = iDBindCallback;
        this.f16711O000oO000o = i;
        this.f16712O00ooO00oo = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16713oOOoooOOoo.onFail(this.f16711O000oO000o, this.f16712O00ooO00oo);
    }
}
