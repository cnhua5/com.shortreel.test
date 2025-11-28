package com.bytedance.bdtracker;

import kotlin.Metadata;
import p186o00o0o00o0.OOOOOOOOOO;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/applog/exposure/task/ThrottleCheckExposureStrategy;", "Lcom/bytedance/applog/exposure/task/BaseCheckExposureStrategy;", "checkTask", "Ljava/lang/Runnable;", "(Ljava/lang/Runnable;)V", "isCheckFinish", "", "check", "", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class b1 extends OOOOOOOOOO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Runnable f8195oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public volatile boolean f8196oOooooOooo = true;

    /* renamed from: com.bytedance.bdtracker.b1$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Runnable {
        public oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b1.this.f8195oOoOoOoO.run();
            b1.this.f8196oOooooOooo = true;
        }
    }

    public b1(Runnable runnable) {
        this.f8195oOoOoOoO = runnable;
    }

    @Override // p186o00o0o00o0.OOOOOOOOOO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo6922oOooOoOooO() {
        if (this.f8196oOooooOooo) {
            this.f8196oOooooOooo = false;
            this.f16531oOooOoOooO.removeCallbacks(this.f8195oOoOoOoO);
            this.f16531oOooOoOooO.postDelayed(new oOooOoOooO(), 500L);
        }
    }
}
