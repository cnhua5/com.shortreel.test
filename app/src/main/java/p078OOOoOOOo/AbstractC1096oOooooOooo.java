package p078OOOoOOOo;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import p102Oo00Oo00.InterfaceC1151oOooOoOooO;
import p192o00o00.O000oO000o;

/* renamed from: OOOo̠OOOoෞ̠.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC1096oOooooOooo {
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m1615oOooooOooo(View view, O000oO000o o000oO000o, final InterfaceC1151oOooOoOooO interfaceC1151oOooOoOooO) {
        try {
            if (view instanceof CoordinatorLayout) {
                o000oO000o.mo12181oOoOoOoO().mo12175oOooOoOooO(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: OOOo̠OOOoෞ̠.oOooOęoOooOၑę
                            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                                interfaceC1151oOooOoOooO.mo1737O0OooO0Ooo(i >= 0, appBarLayout.getTotalScrollRange() + i <= 0);
                            }
                        });
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
