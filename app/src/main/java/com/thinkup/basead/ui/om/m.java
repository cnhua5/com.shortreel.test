package com.thinkup.basead.ui.om;

import android.view.View;
import android.view.ViewGroup;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;

/* loaded from: classes7.dex */
public final class m {

    public interface o {
        void o(int i, int i2);
    }

    public static void o(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = 0;
        if (z) {
            layoutParams.height = 0;
        }
        view.setLayoutParams(layoutParams);
    }

    private static float o(com.thinkup.basead.ui.m mVar, boolean z, oom oomVar) {
        return o(mVar, z, oomVar, true);
    }

    public static float o(com.thinkup.basead.ui.m mVar, boolean z, oom oomVar, boolean z2) {
        int iO0m;
        oon oonVar;
        oon oonVar2;
        if (oomVar == null || (oonVar2 = oomVar.nn) == null) {
            iO0m = 1;
        } else if (z) {
            iO0m = oonVar2.o0o();
        } else {
            iO0m = oonVar2.o0m();
        }
        float f = 1.0f;
        if (mVar != null) {
            if (iO0m == 2) {
                f = 1.5f;
            } else if (iO0m == 3) {
                f = 0.75f;
            } else if (iO0m == 4) {
                f = 0.5f;
            }
            o(mVar, f, (z && z2) ? 1.0d : (oomVar == null || (oonVar = oomVar.nn) == null) ? 1.0d : oonVar.m000());
        }
        return f;
    }

    public static void o(com.thinkup.basead.ui.m mVar, float f, double d) {
        if (mVar != null) {
            mVar.setClickAreaScaleFactor(f);
            mVar.setClickViewAlpha(d);
        }
    }

    public static boolean o(long j, oom oomVar) {
        oon oonVar;
        if (oomVar != null && (oonVar = oomVar.nn) != null && oonVar.m00o() < 0) {
            return true;
        }
        if (j <= 0) {
            return false;
        }
        return oomVar == null || oomVar.nn == null || System.currentTimeMillis() - j > oomVar.nn.m00o();
    }
}
