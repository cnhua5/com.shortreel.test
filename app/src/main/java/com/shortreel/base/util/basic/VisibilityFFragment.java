package com.shortreel.base.util.basic;

import androidx.fragment.app.Fragment;
import com.thinkup.core.express.m.o;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p089OOoOOOoO.oOooOoOooO;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004R\u0016\u0010\u0016\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/shortreel/base/util/basic/VisibilityFFragment;", "Landroidx/fragment/app/Fragment;", "LOOoỌOOoOຟ̣/oOooOęoOooOၑę;", "<init>", "()V", "", "onResume", "onPause", "", o.m0, "onHiddenChanged", "(Z)V", "isVisibleToUser", "setUserVisibleHint", "O0OooūO0Oooېū", "()Z", "O0Oo0ũO0Oo0ಒũ", "O0OOoŨO0OOoચŨ", "O0O0oŦO0O0oࢼŦ", "O00ooťO00ooӂť", "oOOooşoOOooವş", "Z", "mIsFragmentVisible", "O000oŠO000o͗Š", "mIsFragmentVisibleFirst", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVisibilityFFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisibilityFFragment.kt\ncom/shortreel/base/util/basic/VisibilityFFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n1869#2,2:96\n1869#2,2:98\n*S KotlinDebug\n*F\n+ 1 VisibilityFFragment.kt\ncom/shortreel/base/util/basic/VisibilityFFragment\n*L\n79#1:96,2\n87#1:98,2\n*E\n"})
/* loaded from: classes6.dex */
public class VisibilityFFragment extends Fragment implements oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from kotlin metadata */
    public boolean mIsFragmentVisibleFirst = true;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from kotlin metadata */
    public boolean mIsFragmentVisible;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m12216O00ooO00oo() {
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof VisibilityFFragment) {
                ((VisibilityFFragment) fragment).m12218O0OOoO0OOo();
            }
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m12217O0O0oO0O0o() {
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof VisibilityFFragment) {
                ((VisibilityFFragment) fragment).m12219O0Oo0O0Oo0();
            }
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m12218O0OOoO0OOo() {
        if (this.mIsFragmentVisible) {
            this.mIsFragmentVisible = false;
            mo1881oOooOoOooO();
            m12216O00ooO00oo();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final void m12219O0Oo0O0Oo0() {
        Fragment parentFragment = getParentFragment();
        if ((parentFragment == null || !(parentFragment instanceof VisibilityFFragment) || ((VisibilityFFragment) parentFragment).getMIsFragmentVisible()) && isResumed() && !isHidden() && getUserVisibleHint() && !this.mIsFragmentVisible) {
            this.mIsFragmentVisible = true;
            mo1879oOOoooOOoo();
            if (this.mIsFragmentVisibleFirst) {
                this.mIsFragmentVisibleFirst = false;
                m1882oOooooOooo();
            } else {
                mo1880oOoOoOoO();
            }
            m12217O0O0oO0O0o();
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and from getter */
    public boolean getMIsFragmentVisible() {
        return this.mIsFragmentVisible;
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            m12218O0OOoO0OOo();
        } else {
            m12219O0Oo0O0Oo0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m12218O0OOoO0OOo();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m12219O0Oo0O0Oo0();
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            m12219O0Oo0O0Oo0();
        } else {
            m12218O0OOoO0OOo();
        }
    }
}
