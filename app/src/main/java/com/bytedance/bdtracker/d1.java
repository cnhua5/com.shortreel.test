package com.bytedance.bdtracker;

import android.app.Activity;
import com.bytedance.applog.exposure.ExposureCheckType;
import com.bytedance.applog.exposure.ViewExposureManager;
import kotlin.Metadata;
import p186o00o0o00o0.AbstractC6195O0oOoO0oOo;
import p186o00o0o00o0.C6293oOooooOooo;
import p186o00o0o00o0.OOOOOOOOOO;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/applog/exposure/task/ViewExposureTask;", "", "manager", "Lcom/bytedance/applog/exposure/ViewExposureManager;", "(Lcom/bytedance/applog/exposure/ViewExposureManager;)V", "checkStrategy", "Lcom/bytedance/applog/exposure/task/BaseCheckExposureStrategy;", "getCheckStrategy", "()Lcom/bytedance/applog/exposure/task/BaseCheckExposureStrategy;", "setCheckStrategy", "(Lcom/bytedance/applog/exposure/task/BaseCheckExposureStrategy;)V", "checkTask", "Ljava/lang/Runnable;", "check", "", "updateExposureCheckStrategy", "exposureCheckType", "Lcom/bytedance/applog/exposure/ExposureCheckType;", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class d1 {

    /* renamed from: oOoOŞoOoO๓Ş */
    public final ViewExposureManager f8198oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final Runnable f8199oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public OOOOOOOOOO f8200oOooooOooo;

    /* renamed from: com.bytedance.bdtracker.d1$oOooOęoOooOၑę */
    public static final class oOooOoOooO implements Runnable {
        public oOooOoOooO() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Activity currActivity = d1.this.f8198oOoOoOoO.getCurrActivity();
            if (currActivity != null) {
                d1.this.f8198oOoOoOoO.checkViewExposureFromActivity$agent_liteGlobalRelease(currActivity);
            }
        }
    }

    public d1(ViewExposureManager viewExposureManager) {
        this.f8198oOoOoOoO = viewExposureManager;
        oOooOoOooO oooooooooo = new oOooOoOooO();
        this.f8199oOooOoOooO = oooooooooo;
        this.f8200oOooooOooo = new C6293oOooooOooo(oooooooooo);
    }

    /* renamed from: oOooOęoOooOၑę */
    public final void m6923oOooOoOooO(ExposureCheckType exposureCheckType) {
        this.f8200oOooooOooo = (exposureCheckType != null && AbstractC6195O0oOoO0oOo.f16433oOooOoOooO[exposureCheckType.ordinal()] == 1) ? new b1(this.f8199oOooOoOooO) : new C6293oOooooOooo(this.f8199oOooOoOooO);
    }
}
