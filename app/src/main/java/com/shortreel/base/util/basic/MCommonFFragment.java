package com.shortreel.base.util.basic;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import com.shortreel.base.util.utils.activityManager.PageUtil;
import com.thinkup.core.express.m.o;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p112Oo0OOo0O.O000oO000o;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J;\u0010\u001a\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0018\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001e\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0018\u0010\u0019\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0018¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010$\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0004¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0003R\"\u00101\u001a\u00020\u001c8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00105\u001a\u00020\u001c8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100¨\u00066"}, d2 = {"Lcom/shortreel/base/util/basic/MCommonFFragment;", "Lcom/shortreel/base/util/basic/VisibilityFFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroy", "onPause", "onResume", "onDestroyView", "", o.m0, "onHiddenChanged", "(Z)V", "", "O0o0OŮO0o0OࢎŮ", "()Ljava/lang/String;", "event", "action", "", "context", "O0oOoųO0oOoৈų", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "useTime", "O0oOOŲO0oOOࢲŲ", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/Map;)V", "Landroidx/fragment/app/Fragment;", "fragment", "", "contentId", "O0o00ŬO0o00̹Ŭ", "(Landroidx/fragment/app/Fragment;I)V", "O0oO0űO0oO0ƙű", "(Landroidx/fragment/app/Fragment;)V", "O0oo0ŴO0oo0ဉŴ", "oOOooşoOOooವş", "oOooOęoOooOၑę", "O00ooťO00ooӂť", "J", "getPageSession", "()J", "setPageSession", "(J)V", "pageSession", "O0O0oŦO0O0oࢼŦ", "O0o0oůO0o0oͻů", "setVisibleTime", "visibleTime", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public class MCommonFFragment extends VisibilityFFragment {

    /* renamed from: O00ooťO00ooӂť, reason: from kotlin metadata */
    public long pageSession = ProcessTimeUtils.m12250oOooOoOooO();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: from kotlin metadata */
    public long visibleTime;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final void m12209O0o00O0o00(Fragment fragment, int contentId) {
        if (fragment == null) {
            return;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        if (fragment.isAdded() || childFragmentManager.isDestroyed()) {
            m12215O0oo0O0oo0(fragment);
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(contentId, fragment, fragment.getClass().getSimpleName());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        childFragmentManager.executePendingTransactions();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public String mo12210O0o0OO0o0O() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: from getter */
    public final long getVisibleTime() {
        return this.visibleTime;
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final void m12212O0oO0O0oO0(Fragment fragment) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        if (fragment == null || !fragment.isAdded() || childFragmentManager.isDestroyed() || !PageUtil.m12268oOooOoOooO(getActivity())) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.remove(fragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        childFragmentManager.executePendingTransactions();
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final void m12213O0oOOO0oOO(String event, String action, long useTime, Map context) {
        O000oO000o.m2521O0OOoO0OOo(mo12210O0o0OO0o0O(), "", this.pageSession, ProcessTimeUtils.m12250oOooOoOooO(), event, action, useTime, context);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public final void m12214O0oOoO0oOo(String event, String action, Map context) {
        O000oO000o.m2522O0Oo0O0Oo0(mo12210O0o0OO0o0O(), "", this.pageSession, ProcessTimeUtils.m12250oOooOoOooO(), event, action, context);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final void m12215O0oo0O0oo0(Fragment fragment) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        if (fragment == null || !fragment.isAdded() || childFragmentManager.isDestroyed() || !PageUtil.m12268oOooOoOooO(getActivity())) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.show(fragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public void mo1879oOOoooOOoo() {
        super.mo1879oOOoooOOoo();
        this.visibleTime = SystemClock.elapsedRealtime();
        m12214O0oOoO0oOo("onVisible", "visible", null);
    }

    @Override // p089OOoOOOoO.oOooOoOooO
    /* renamed from: oOooOęoOooOၑę */
    public void mo1881oOooOoOooO() {
        super.mo1881oOooOoOooO();
        m12213O0oOOO0oOO("onInvisible", "Invisible", SystemClock.elapsedRealtime() - this.visibleTime, null);
        O000oO000o.m2524O0o00O0o00();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.shortreel.base.util.basic.VisibilityFFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            return;
        }
        this.pageSession = ProcessTimeUtils.m12250oOooOoOooO();
    }

    @Override // com.shortreel.base.util.basic.VisibilityFFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m12214O0oOoO0oOo("onPause", !isHidden() ? "visible" : o.m0, null);
    }

    @Override // com.shortreel.base.util.basic.VisibilityFFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (isHidden()) {
            return;
        }
        m12214O0oOoO0oOo("onResume", !isHidden() ? "visible" : o.m0, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!isHidden()) {
            this.pageSession = ProcessTimeUtils.m12250oOooOoOooO();
        }
        m12214O0oOoO0oOo("onStart", !isHidden() ? "visible" : o.m0, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        m12214O0oOoO0oOo("onStop", !isHidden() ? "visible" : o.m0, null);
        super.onStop();
    }
}
