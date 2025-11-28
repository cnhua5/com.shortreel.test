package com.kwai.network.a;

import android.os.Bundle;
import androidx.annotation.CallSuper;
import com.kwai.network.a.xr;
import com.kwai.network.framework.adCommon.interf.AbsCommonFragment;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public abstract class vr<PRESENTER extends xr> extends AbsCommonFragment implements ur {
    public PRESENTER a;

    @NotNull
    public abstract PRESENTER b();

    @NotNull
    public final PRESENTER c() {
        PRESENTER presenter = this.a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        return presenter;
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        PRESENTER presenter = (PRESENTER) b();
        this.a = presenter;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.a();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onDestroy() {
        super.onDestroy();
        PRESENTER presenter = this.a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.f();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onPause() {
        super.onPause();
        PRESENTER presenter = this.a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.c();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onResume() {
        super.onResume();
        PRESENTER presenter = this.a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.d();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onStart() {
        super.onStart();
        PRESENTER presenter = this.a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.e();
    }

    @Override // androidx.fragment.app.Fragment
    @CallSuper
    public void onStop() {
        super.onStop();
        PRESENTER presenter = this.a;
        if (presenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentPresenter");
        }
        presenter.b();
    }
}
