package com.kwai.network.framework.adCommon.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.l0;
import com.kwai.network.a.nd;
import com.kwai.network.a.w;
import com.kwai.network.framework.adCommon.interf.AbsCommonFragment;
import com.kwai.network.sdk.impl.R$id;
import com.kwai.network.sdk.impl.R$layout;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/kwai/network/framework/adCommon/activity/AllianceEmptyShellActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onStart", "onResume", "onPause", "onStop", "onDestroy", "Lcom/kuaishou/overseas/ads/service/model/dsl/IDslActivityListener;", "activityListener", "Lcom/kuaishou/overseas/ads/service/model/dsl/IDslActivityListener;", "Lcom/kwai/network/framework/adCommon/interf/AbsCommonFragment;", "contentFragment", "Lcom/kwai/network/framework/adCommon/interf/AbsCommonFragment;", "Companion", "adCommon_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class AllianceEmptyShellActivity extends FragmentActivity {
    public static Class<?> c;

    @NotNull
    public static final oOooOoOooO d = new oOooOoOooO();
    public AbsCommonFragment a;
    public l0 b;

    /* renamed from: com.kwai.network.framework.adCommon.activity.AllianceEmptyShellActivity$oOooOęoOooOၑę */
    public static final class oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        public final void m11885oOooOoOooO(Activity activity, Class cls, Map map) {
            Set<Map.Entry> setEntrySet;
            if (activity == null || cls == null) {
                return;
            }
            AllianceEmptyShellActivity.c = cls;
            Intent intent = new Intent(activity, (Class<?>) AllianceEmptyShellActivity.class);
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                for (Map.Entry entry : setEntrySet) {
                    intent.putExtra((String) entry.getKey(), (Serializable) entry.getValue());
                }
            }
            activity.startActivity(intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        nd.a("EmptyShellActivity", "onBackPressed");
        AbsCommonFragment absCommonFragment = this.a;
        if (absCommonFragment == null || !absCommonFragment.a()) {
            nd.a("EmptyShellActivity", "super.onBackPressed()");
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws IllegalAccessException, InstantiationException {
        super.onCreate(savedInstanceState);
        try {
            requestWindowFeature(1);
        } catch (Throwable unused) {
        }
        try {
            getWindow().setStatusBarColor(0);
            getWindow().getDecorView().setSystemUiVisibility(TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        setContentView(R$layout.kwai_network_activity_empty_shell);
        Class<?> cls = c;
        if (cls != null) {
            Object objNewInstance = cls.newInstance();
            if (objNewInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.kwai.network.framework.adCommon.interf.AbsCommonFragment");
            }
            this.a = (AbsCommonFragment) objNewInstance;
            nd.a("EmptyShellActivity", "onCreate" + this.a);
            AbsCommonFragment absCommonFragment = this.a;
            if (absCommonFragment != null) {
                getSupportFragmentManager().beginTransaction().add(R$id.kwai_network_fl_content, absCommonFragment, "EmptyShellActivity").commitAllowingStateLoss();
            }
            w wVar = (w) ServiceManager.get(w.class);
            l0 l0VarF = wVar != null ? wVar.f() : null;
            this.b = l0VarF;
            if (l0VarF != null) {
                l0VarF.b();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        l0 l0Var = this.b;
        if (l0Var != null) {
            l0Var.e();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        l0 l0Var = this.b;
        if (l0Var != null) {
            l0Var.a();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        l0 l0Var = this.b;
        if (l0Var != null) {
            l0Var.f();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        l0 l0Var = this.b;
        if (l0Var != null) {
            l0Var.c();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        l0 l0Var = this.b;
        if (l0Var != null) {
            l0Var.d();
        }
    }
}
