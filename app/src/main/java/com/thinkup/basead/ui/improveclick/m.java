package com.thinkup.basead.ui.improveclick;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class m {
    protected int m0;
    View mm;
    protected o mn;
    RelativeLayout mo;
    protected Context o0;
    protected oom om;
    protected ViewGroup on;
    protected ooo oo;

    /* renamed from: com.thinkup.basead.ui.improveclick.m$m, reason: collision with other inner class name */
    public interface InterfaceC0512m extends o {
        void m();

        void o();

        void o(long j);
    }

    public interface o {
        void o(int i, int i2);
    }

    public abstract void o();

    public abstract void o(int i, Map<String, Object> map);

    public void o(Context context, ooo oooVar, oom oomVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, o oVar) {
        this.o0 = context;
        this.oo = oooVar;
        this.om = oomVar;
        this.on = viewGroup;
        this.m0 = i;
        this.mn = oVar;
        this.mo = relativeLayout;
        this.mm = view;
    }

    public static boolean o(Map<String, Object> map) {
        Object obj;
        if (map == null || (obj = map.get("key_has_endcard_improve")) == null || !(obj instanceof Boolean)) {
            return false;
        }
        return ((Boolean) obj).booleanValue();
    }
}
