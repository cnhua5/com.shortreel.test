package com.kwai.network.a;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.jn;
import com.kwai.network.a.wl;
import com.kwai.network.a.yj;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class cm extends dm<a> implements al, jn.f {

    @NonNull
    public final FrameLayout h;

    @NonNull
    public final rn i;

    @NonNull
    public final yn j;

    @NonNull
    public final sk k;

    @NonNull
    public final ok l;

    public static final class a extends gl {
        public boolean f;
        public boolean g;
        public long h;
        public boolean i;
        public String j;
        public String k;
        public String l;
        public int m;
        public boolean n;
    }

    public cm(@NonNull wl.b<a> bVar) {
        super(bVar);
        this.h = new FrameLayout(this.c.g.b);
        this.i = new rn(this.c.g.b);
        yn ynVar = new yn(this.c.g.b);
        this.j = ynVar;
        sk skVar = new sk(ynVar);
        this.k = skVar;
        ok okVar = new ok(this, (ln) a(ln.class));
        this.l = okVar;
        skVar.a((jn) a(jn.class));
        skVar.a(okVar);
        skVar.a((in) a(in.class));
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

    public final void c(boolean z) {
        float f = z ? 0.0f : 1.0f;
        sk skVar = this.k;
        skVar.getClass();
        try {
            jn jnVar = skVar.b;
            if (jnVar != null) {
                jnVar.a(f, f);
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            aa.a(skVar.d, "media setVolume failed", (Throwable) e);
        }
    }

    @Override // com.kwai.network.a.al
    public void e() {
        if (TextUtils.isEmpty(((a) this.c.a).l)) {
            return;
        }
        this.i.setVisibility(8);
    }

    @Override // com.kwai.network.a.wl
    public void f() {
        a aVar = (a) this.c.a;
        this.j.setOpaque(aVar.n);
        c(aVar.f);
        this.j.setAlpha(aVar.b);
        this.j.setDispatchEventService(this.l);
        this.j.setLogService((in) ((fn) this.c.h).a(in.class));
        pk pkVar = this.j.e;
        if (!pkVar.b.contains(this)) {
            pkVar.b.add(this);
        }
        rk rkVar = this.j.i;
        if (!rkVar.a.contains(this)) {
            rkVar.a.add(this);
        }
        yn ynVar = this.j;
        sk skVar = this.k;
        a aVar2 = (a) this.c.a;
        ynVar.getClass();
        if (!TextUtils.isEmpty(aVar2.j) || !TextUtils.isEmpty(aVar2.k)) {
            ynVar.a = aVar2;
            ynVar.setSurfaceTextureListener(ynVar);
            ynVar.f.b = aVar2.g;
            qk qkVar = ynVar.h;
            qkVar.b = aVar2.i;
            qkVar.c = (int) aVar2.h;
            ynVar.c.b = skVar;
        }
        Drawable drawable = aVar.d;
        if (drawable != null) {
            this.h.setBackground(drawable);
        }
        this.i.setScaleType(ImageView.ScaleType.CENTER_CROP);
        hn hnVar = (hn) ((fn) this.c.h).a(hn.class);
        ln lnVar = (ln) ((fn) this.c.h).a(ln.class);
        if (hnVar != null && !TextUtils.isEmpty(aVar.l)) {
            hnVar.a(aVar.l, this.i);
        }
        wl.b<T> bVar = this.c;
        if (bVar.c == null || lnVar == null) {
            return;
        }
        new ArrayList();
        wl.b<T> bVar2 = this.c;
        kl klVar = bVar2.c;
    }

    @Override // com.kwai.network.a.dm
    @NonNull
    public View k() {
        return this.h;
    }

    @Override // com.kwai.network.a.dm
    public void l() {
        if (TextUtils.isEmpty(((a) this.c.a).l)) {
            rn rnVar = this.i;
            tl tlVar = this.b;
            aa.a(rnVar, tlVar.a, tlVar.b);
        } else {
            aa.a((View) this.j);
            aa.a((View) this.i);
        }
        wl.b<T> bVar = this.c;
        String str = ((a) bVar.a).l;
        hn hnVar = (hn) ((fn) bVar.h).a(hn.class);
        if (hnVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        hnVar.a(str, (Drawable) null, (Drawable) null, new bm(this));
    }

    @Override // com.kwai.network.a.jn.f
    public void a(jn jnVar, int i, int i2) {
        tl tlVar = new tl();
        tlVar.a = jnVar.f();
        tlVar.b = jnVar.c();
        a(((a) this.c.a).m, this.j, this.b, tlVar);
    }

    public final void a(int i, @NonNull View view, @NonNull tl tlVar, @NonNull tl tlVar2) {
        yj.a aVarA;
        il ilVar = this.c.f.d;
        int i2 = tlVar.a - (ilVar.c + ilVar.b);
        tlVar.a = i2;
        tlVar.b -= ilVar.a + ilVar.d;
        tlVar.a = Math.max(i2, 0);
        tlVar.b = Math.max(tlVar.b, 0);
        ArrayList<yj> arrayList = new ArrayList();
        arrayList.add(new ak());
        arrayList.add(new zj());
        arrayList.add(new bk());
        if (tlVar.a <= 0 || tlVar.b <= 0 || tlVar2.a <= 0 || tlVar2.b <= 0) {
            aVarA = null;
        } else {
            for (yj yjVar : arrayList) {
                if (yjVar.a() == i) {
                    aVarA = yjVar.a(tlVar, tlVar2);
                    break;
                }
            }
            aVarA = null;
        }
        if (aVarA != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                tl tlVar3 = aVarA.a;
                marginLayoutParams.width = tlVar3.a;
                marginLayoutParams.height = tlVar3.b;
                marginLayoutParams.setMarginStart(aVarA.b.b);
                marginLayoutParams.topMargin = aVarA.b.a;
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.kwai.network.a.wl
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable j2 j2Var) {
        if (!a(list)) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "VIDEO_PLAY":
                this.k.start();
                return true;
            case "VIDEO_PAUSE":
                this.k.b();
                return true;
            case "VIDEO_RESET":
                this.k.a(0L);
                this.k.b();
                return true;
            case "VIDEO_REPLAY":
                this.k.a(0L);
                this.k.start();
                return true;
            case "VIDEO_SOUND_TURN_OFF":
                c(true);
                return true;
            case "VIDEO_SOUND_TURN_ON":
                c(false);
                return true;
            default:
                aa.b((in) ((fn) this.c.h).a(in.class), "VideoItemNode 无法识别的type类型 " + str);
                return true;
        }
    }

    @Override // com.kwai.network.a.dm, com.kwai.network.a.wl
    public void a(@NonNull ViewGroup viewGroup) {
        FrameLayout frameLayout;
        View view;
        if (TextUtils.isEmpty(((a) this.c.a).l)) {
            frameLayout = this.h;
            view = this.j;
        } else {
            aa.a(this, this.h, this.j);
            frameLayout = this.h;
            view = this.i;
        }
        aa.a(this, frameLayout, view);
        aa.a(this, viewGroup, d());
    }
}
