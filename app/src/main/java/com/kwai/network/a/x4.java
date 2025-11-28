package com.kwai.network.a;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import p275oOo0oOo0.oOooOoOooO;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kwai/network/feature/reward/kwai/riaid/event/ConversionOrUrlEventConsume;", "Lcom/kwai/network/library/riaid/adbrowser/event/ADBrowserMetricsEventListener;", "Landroid/content/Context;", "context", "", "trackId", "", "creativeId", "LoOo0ʼoOo0Έʼ/oOooOęoOooOၑę;", "rewardAdListener", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Long;LoOo0ʼoOo0Έʼ/oOooOęoOooOၑę;)V", "Lcom/kuaishou/riaid/proto/nano/ADConversionActionModel;", "action", "", "onConversionEvent", "(Lcom/kuaishou/riaid/proto/nano/ADConversionActionModel;)V", "Landroid/content/Context;", "Ljava/lang/Long;", "LoOo0ʼoOo0Έʼ/oOooOęoOooOၑę;", "Ljava/lang/String;", "reward_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class x4 implements kp {
    public final Context a;
    public final String b;
    public final Long c;
    public final oOooOoOooO d;

    public x4(@Nullable Context context, @Nullable String str, @Nullable Long l, @Nullable oOooOoOooO oooooooooo) {
        this.a = context;
        this.b = str;
        this.c = l;
        this.d = oooooooooo;
    }

    @Override // com.kwai.network.a.kp
    public void a(@NotNull z0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        h5.a.b(this.b, "onConversionEvent " + action.a + ' ' + action.b);
        oOooOoOooO oooooooooo = this.d;
        if (oooooooooo != null) {
            oooooooooo.onAdClick();
        }
        u7 u7Var = new u7(action.a, action.b);
        u7Var.c = new a(action);
        f.a(this.a, u7Var);
    }

    public static final class a implements t7 {
        public final /* synthetic */ z0 b;

        public a(z0 z0Var) {
            this.b = z0Var;
        }

        @Override // com.kwai.network.a.t7
        public void a(boolean z, @Nullable String str, @Nullable String str2) throws JSONException {
            x4 x4Var = x4.this;
            String str3 = x4Var.b;
            Long l = x4Var.c;
            z0 z0Var = this.b;
            j5.a(false, str3, l, z, str, z0Var.a, z0Var.b, str2);
        }

        @Override // com.kwai.network.a.t7
        public void a(boolean z, @Nullable String str) throws JSONException {
            x4 x4Var = x4.this;
            String str2 = x4Var.b;
            Long l = x4Var.c;
            z0 z0Var = this.b;
            j5.a(true, str2, l, z, str, z0Var.a, z0Var.b, null);
        }
    }
}
