package com.kwai.network.a;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.wl;
import com.kwai.network.a.z2;
import java.util.List;

/* loaded from: classes6.dex */
public class yl extends dm<a> {

    @NonNull
    public final kk h;

    @NonNull
    public final sd i;

    public static final class a extends gl {
        public String f;
        public float g;
        public boolean h;
        public int i;
        public float j;
        public boolean k;
        public List<z2.c> l;
        public List<z2.a> m;
        public List<z2.b> n;
        public ImageView.ScaleType o;
    }

    public yl(@NonNull wl.b<a> bVar) {
        super(bVar);
        this.h = new kk(this.c.e, this, (ln) a(ln.class));
        this.i = new sd(this.c.g.b);
    }

    @Override // com.kwai.network.a.bl
    @Nullable
    public View a() {
        return this.i;
    }

    @Override // com.kwai.network.a.wl
    public void f() {
        a aVar = (a) this.c.a;
        this.i.setScaleType(aVar.o);
        this.i.setMinProgress(0.0f);
        this.i.setMaxProgress(1.0f);
        this.i.setSpeed(aVar.g);
        this.i.setProgress(aVar.j);
        this.i.setRepeatMode(aVar.i);
        this.i.setFontAssetDelegate(new el());
        this.i.setRepeatCount(aVar.h ? -1 : 0);
        fl flVar = new fl(this.i);
        this.i.setTextDelegate(flVar);
        this.i.c.c.b.clear();
        this.i.c.c.b.add(this.h);
        List<z2.c> list = ((a) this.c.a).l;
        if (aa.a((List<?>) list)) {
            for (z2.c cVar : list) {
                flVar.a.put(cVar.a, cVar.b);
                sd sdVar = flVar.b;
                if (sdVar != null) {
                    sdVar.invalidate();
                }
                wd wdVar = flVar.c;
                if (wdVar != null) {
                    wdVar.invalidateSelf();
                }
            }
        }
        sd sdVar2 = this.i;
        wl.b<T> bVar = this.c;
        new dl(sdVar2, ((a) bVar.a).n, bVar.h).a();
        Drawable drawable = aVar.d;
        if (drawable != null) {
            this.i.setBackground(drawable);
        }
        if (!TextUtils.isEmpty(aVar.f)) {
            this.i.setAnimationFromUrl(aVar.f);
            if (aVar.k) {
                this.i.d();
            }
        }
        wl.b<T> bVar2 = this.c;
        if (bVar2.c != null) {
            xk xkVar = new xk(bVar2.g, (in) ((fn) bVar2.h).a(in.class));
            ln lnVar = (ln) ((fn) this.c.h).a(ln.class);
            in inVar = (in) ((fn) this.c.h).a(in.class);
            wl.b<T> bVar3 = this.c;
            xkVar.d = new tk(bVar3.c, bVar3.g, inVar, lnVar);
            xkVar.a(this.i);
        }
    }

    @Override // com.kwai.network.a.dm
    @NonNull
    public View k() {
        return this.i;
    }

    @Override // com.kwai.network.a.wl
    public void a(int i, int i2) {
        tl tlVar = this.b;
        int i3 = this.c.f.f;
        tlVar.a = aa.a(i3, i3, i);
        tl tlVar2 = this.b;
        int i4 = this.c.f.e;
        tlVar2.b = aa.a(i4, i4, i2);
        tl tlVar3 = this.b;
        tlVar3.a = aa.b(tlVar3.a, this.c.f.h);
        tl tlVar4 = this.b;
        tlVar4.b = aa.b(tlVar4.b, this.c.f.g);
    }

    @Override // com.kwai.network.a.wl
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable j2 j2Var) {
        z2 z2Var;
        s2 s2Var;
        if (!a(list)) {
            return false;
        }
        if (TextUtils.equals(str, "LOTTIE_PLAY")) {
            if (this.i.getProgress() == 0.0f) {
                this.i.d();
            } else {
                sd sdVar = this.i;
                sdVar.c.d();
                sdVar.b();
            }
            return true;
        }
        if (TextUtils.equals(str, "LOTTIE_REPLAY")) {
            this.i.setProgress(0.0f);
            this.i.d();
            return true;
        }
        if (TextUtils.equals(str, "LOTTIE_RESET")) {
            this.i.setProgress(0.0f);
            return true;
        }
        if (TextUtils.equals(str, "LOTTIE_PAUSE")) {
            sd sdVar2 = this.i;
            wd wdVar = sdVar2.c;
            wdVar.e.clear();
            wdVar.c.f();
            sdVar2.b();
            return true;
        }
        if (j2Var == null || (z2Var = j2Var.d) == null || (s2Var = z2Var.c) == null) {
            return false;
        }
        a aVar = (a) this.c.a;
        float f = s2Var.a;
        aVar.j = f;
        this.i.setProgress(f);
        return true;
    }
}
