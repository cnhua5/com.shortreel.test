package com.kwai.network.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.wl;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class ck {
    public final void a(@NonNull wl<?> wlVar) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        kn knVar = (kn) ((fn) wlVar.c.h).a(kn.class);
        wlVar.h();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        aa.a(wlVar, jCurrentTimeMillis2);
        aa.a("RENDER_LAYOUT_DURATION", knVar, jCurrentTimeMillis2);
    }

    public final void b(@NonNull wl<?> wlVar) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        kn knVar = (kn) ((fn) wlVar.c.h).a(kn.class);
        wlVar.i();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        aa.a(wlVar, jCurrentTimeMillis2);
        aa.a("RENDER_LAYOUT_PARAMS_DURATION", knVar, jCurrentTimeMillis2);
    }

    public final void c(@NonNull wl<?> wlVar) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        wl.b<T> bVar = wlVar.c;
        tl tlVar = bVar.g.c;
        kn knVar = (kn) ((fn) bVar.h).a(kn.class);
        int i = wlVar.c.f.f;
        int iMin = tlVar.a;
        if (i > 0) {
            iMin = Math.min(i, iMin);
        }
        int i2 = wlVar.c.f.e;
        int iMin2 = tlVar.b;
        if (i2 > 0) {
            iMin2 = Math.min(i2, iMin2);
        }
        wlVar.a(iMin, iMin2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        aa.a(wlVar, jCurrentTimeMillis2);
        aa.a("RENDER_MEASURE_DURATION", knVar, jCurrentTimeMillis2);
    }

    @Nullable
    public wl<?> a(@NonNull Context context, @NonNull cl clVar, @NonNull tl tlVar, @Nullable b3 b3Var, @NonNull Map<Integer, wl<?>> map) {
        return new om().a(context, clVar, tlVar, b3Var, map);
    }

    @Nullable
    public View a(@NonNull Context context, @Nullable wl<?> wlVar) throws JSONException {
        aa.a(aa.a(wlVar), "解析数据，创建Render的View");
        if (wlVar == null) {
            aa.b((in) null, "PB的数据转换Render的tree，解析失败");
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        kn knVar = (kn) ((fn) wlVar.c.h).a(kn.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        wlVar.f();
        wlVar.g();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        aa.a("RENDER_LOAD_ATTRIBUTES_LAYOUT_DURATION", knVar, jCurrentTimeMillis2);
        aa.a(wlVar, jCurrentTimeMillis2);
        c(wlVar);
        a(wlVar);
        b(wlVar);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        kn knVar2 = (kn) ((fn) wlVar.c.h).a(kn.class);
        wlVar.b(frameLayout);
        wlVar.a(frameLayout);
        wlVar.c(frameLayout);
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        aa.a(wlVar, jCurrentTimeMillis4);
        aa.a("RENDER_DRAW_DURATION", knVar2, jCurrentTimeMillis4);
        kn knVar3 = (kn) ((fn) wlVar.c.h).a(kn.class);
        nn nnVar = (nn) ((fn) wlVar.c.h).a(nn.class);
        aa.a("RENDER_TOTAL_DURATION", knVar3, nnVar != null ? nnVar.a() : 0L);
        return frameLayout;
    }
}
