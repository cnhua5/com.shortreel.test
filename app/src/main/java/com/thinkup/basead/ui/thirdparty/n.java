package com.thinkup.basead.ui.thirdparty;

import android.view.View;
import android.view.ViewGroup;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.mn;

/* loaded from: classes7.dex */
public class n {
    private static final String o = "Y29tLmh1YXdlaS5vcGVuYWxsaWFuY2UuYWQudmlld3MuVmlkZW9WaWV3";

    /* renamed from: com.thinkup.basead.ui.thirdparty.n$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ View o;

        public AnonymousClass1(View view) {
            view = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = view;
            if (view != null) {
                view.setClickable(false);
                view.setEnabled(false);
            }
        }
    }

    public static void m(View view) {
        o0(view);
    }

    public static void n(View view) {
        if (view != null) {
            o0n.m().m(new Runnable() { // from class: com.thinkup.basead.ui.thirdparty.n.1
                final /* synthetic */ View o;

                public AnonymousClass1(View view2) {
                    view = view2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = view;
                    if (view2 != null) {
                        view2.setClickable(false);
                        view.setEnabled(false);
                    }
                }
            });
        }
    }

    public static void o(View view) {
        o(view, mn.m(o));
    }

    private static void o0(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                n(childAt);
                o0(childAt);
            }
        }
    }

    private static void o(View view, String str) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null && childAt.getClass().getName().equals(str)) {
                    n(childAt);
                    return;
                }
                o(childAt, str);
            }
        }
    }
}
