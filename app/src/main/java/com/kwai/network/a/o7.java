package com.kwai.network.a;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class o7 implements Runnable {
    public final /* synthetic */ Application a;
    public final /* synthetic */ Context b;

    public static final class a extends Lambda implements Function0<Unit> {
        public final /* synthetic */ r7 a;
        public final /* synthetic */ o7 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(r7 r7Var, o7 o7Var) {
            super(0);
            this.a = r7Var;
            this.b = o7Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            nd.a("AdSafeModeManager", "appBackGround release flag.");
            Context context = this.b.b;
            if (!q7.b) {
                q7.b = true;
                nd.a("AdSafeModeManager", "onAppStartSuccess");
                Intrinsics.checkNotNullParameter(context, "context");
                SharedPreferences sharedPreferences = context.getSharedPreferences("safe_mode_sp", 0);
                if (sharedPreferences != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putBoolean("safe_mode_safe_flg", false);
                    editorEdit.commit();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(context, "context");
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("safe_mode_sp", 0);
                if (sharedPreferences2 != null) {
                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                    editorEdit2.putInt("safe_mode_crash_count", 0);
                    editorEdit2.commit();
                }
            }
            this.b.a.unregisterActivityLifecycleCallbacks(this.a);
            return Unit.INSTANCE;
        }
    }

    public o7(Application application, Context context) {
        this.a = application;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nd.a("AdSafeModeManager", "registerActivityLifecycleCallbacks");
        Application application = this.a;
        r7 r7Var = new r7();
        r7Var.c = new a(r7Var, this);
        Unit unit = Unit.INSTANCE;
        application.registerActivityLifecycleCallbacks(r7Var);
    }
}
