package com.thinkup.expressad.foundation.m0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

/* loaded from: classes7.dex */
public final class omn {
    private static boolean m = false;
    private static final String o = "ViewUtils";

    private static boolean m(View view, ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0 && o(view, childAt)) {
                if ((childAt instanceof WebView) && childAt.getVisibility() == 0) {
                    m = true;
                }
                if (o(childAt)) {
                    m = true;
                }
                if (m) {
                    break;
                }
                if (childAt instanceof ViewGroup) {
                    m(view, (ViewGroup) childAt);
                }
            }
        }
        return m;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean o(android.view.View r6, int r7) {
        /*
            int r0 = r6.getVisibility()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            float r0 = r6.getAlpha()
            r2 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L13
            return r1
        L13:
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L2e
            android.view.ViewParent r0 = r6.getParent()
            boolean r0 = r0 instanceof android.view.ViewGroup
            if (r0 == 0) goto L2e
            android.view.ViewParent r0 = r6.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L2e
            return r1
        L2e:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            boolean r3 = r6.getGlobalVisibleRect(r0)
            if (r7 != r1) goto L3a
            r2 = 0
        L3a:
            int r7 = r0.bottom
            int r4 = r0.top
            int r7 = r7 - r4
            int r4 = r0.right
            int r0 = r0.left
            int r4 = r4 - r0
            int r7 = r7 * r4
            float r7 = (float) r7
            int r0 = r6.getMeasuredHeight()
            int r4 = r6.getMeasuredWidth()
            int r0 = r0 * r4
            float r0 = (float) r0
            float r0 = r0 * r2
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r0 = 0
            if (r7 < 0) goto L58
            r7 = r1
            goto L59
        L58:
            r7 = r0
        L59:
            if (r3 == 0) goto L5f
            if (r7 == 0) goto L5f
            r7 = r1
            goto L60
        L5f:
            r7 = r0
        L60:
            if (r7 != 0) goto L63
            return r1
        L63:
            r7 = r6
        L64:
            android.view.ViewParent r2 = r7.getParent()
            boolean r2 = r2 instanceof android.view.ViewGroup
            if (r2 == 0) goto Laf
            android.view.ViewParent r2 = r7.getParent()
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            int r7 = o(r7, r2)
            int r7 = r7 + r1
        L77:
            int r3 = r2.getChildCount()
            if (r7 >= r3) goto Lad
            android.view.View r3 = r2.getChildAt(r7)
            int r4 = r3.getVisibility()
            if (r4 != 0) goto Laa
            boolean r4 = o(r6, r3)
            if (r4 == 0) goto Laa
            boolean r4 = r3 instanceof android.view.ViewGroup
            if (r4 == 0) goto La3
            r4 = r3
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r5 = r4.getChildCount()
            if (r5 <= 0) goto La3
            boolean r3 = m(r6, r4)
            com.thinkup.expressad.foundation.m0.omn.m = r0
            if (r3 == 0) goto Laa
            return r1
        La3:
            boolean r3 = o(r3)
            if (r3 == 0) goto Laa
            return r1
        Laa:
            int r7 = r7 + 1
            goto L77
        Lad:
            r7 = r2
            goto L64
        Laf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.foundation.m0.omn.o(android.view.View, int):boolean");
    }

    private static boolean o(View view) {
        return view.getAlpha() > 0.5f && view.getBackground() != null && view.getBackground().getAlpha() > 127;
    }

    private static boolean o(View view, View view2) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        view2.getGlobalVisibleRect(rect2);
        return Rect.intersects(rect, rect2) && ((Math.min(rect.right, rect2.right) - Math.max(rect.left, rect2.left)) * (Math.min(rect.bottom, rect2.bottom) - Math.max(rect.top, rect2.top))) * 2 >= view.getMeasuredHeight() * view.getMeasuredWidth();
    }

    private static int o(View view, ViewGroup viewGroup) {
        int i = 0;
        while (i < viewGroup.getChildCount() && viewGroup.getChildAt(i) != view) {
            i++;
        }
        return i;
    }
}
