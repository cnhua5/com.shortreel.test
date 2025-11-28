package com.kwai.network.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.sp;
import java.util.HashMap;

/* loaded from: classes6.dex */
public abstract class tp implements sp {
    public final Context a;

    @NonNull
    public final FrameLayout b;

    @Nullable
    public View c;

    @NonNull
    public final bo d;

    @NonNull
    public final p1 e;
    public int f = -1;
    public int g = -1;
    public boolean h = true;

    public tp(@NonNull bo boVar, @NonNull p1 p1Var) {
        Context contextB = boVar.b();
        this.a = contextB;
        this.d = boVar;
        this.e = p1Var;
        FrameLayout frameLayout = new FrameLayout(contextB);
        this.b = frameLayout;
        frameLayout.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(sp.a aVar) {
        nd.a("ADBrowserLogger", "listenSceneWindowInfo sceneKey" + this.e.a + " mSceneContainer.getY()" + this.b.getY() + " mSceneContainer.getX(): " + this.b.getX() + " mSceneContainer.getWidth(): " + this.b.getWidth() + " mSceneContainer.getHeight():" + this.b.getHeight());
        aVar.a(this.b.getX(), this.b.getY(), this.b.getWidth(), this.b.getHeight());
    }

    @Override // com.kwai.network.a.sp
    public void a(@NonNull final sp.a aVar) {
        p();
        this.b.post(new Runnable() { // from class: com.kwai.network.a.o00Ooƨo00Oo٨ƨ
            @Override // java.lang.Runnable
            public final void run() {
                this.f13204oOOoooOOoo.b(aVar);
            }
        });
    }

    @Override // com.kwai.network.a.sp
    @NonNull
    public View c() {
        return this.b;
    }

    @Override // com.kwai.network.a.sp
    @Nullable
    public View h() {
        return this.c;
    }

    @Override // com.kwai.network.a.sp
    public String i() {
        return this.e.c;
    }

    @Override // com.kwai.network.a.sp
    public int k() {
        return this.e.a;
    }

    @Override // com.kwai.network.a.sp
    public int o() {
        if (this.f == -1) {
            int iGenerateViewId = View.generateViewId();
            this.f = iGenerateViewId;
            this.b.setId(iGenerateViewId);
        }
        return this.b.getId();
    }

    public final void p() {
        View view;
        q();
        if (this.b.getChildCount() > 0 || (view = this.c) == null) {
            return;
        }
        if (view.getParent() != null && (this.c.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.c.getParent()).removeView(this.c);
        }
        this.b.addView(this.c);
    }

    public void q() {
        b3 b3Var;
        if (this.c != null) {
            return;
        }
        up upVar = (up) this;
        n1 n1Var = upVar.e.b;
        View viewA = null;
        if (n1Var == null || (b3Var = n1Var.a) == null) {
            b3Var = null;
        }
        if (b3Var != null) {
            bo boVar = upVar.d;
            cq cqVar = boVar.d;
            int canvasWidth = boVar.b.getCanvasWidth();
            int canvasHeight = upVar.d.b.getCanvasHeight();
            dk dkVar = new dk();
            dkVar.a = b3Var;
            dkVar.c = canvasWidth;
            dkVar.d = canvasHeight;
            ((fn) dkVar.e).a(ln.class, cqVar.a);
            ((fn) dkVar.e).a(gn.class, cqVar.b);
            ((fn) dkVar.e).a(hn.class, cqVar.c);
            ((fn) dkVar.e).a(kn.class, cqVar.d);
            ((fn) dkVar.e).a(jn.class, cqVar.e);
            ((fn) dkVar.e).a(in.class, cqVar.f);
            upVar.i = dkVar;
            Context context = upVar.a;
            if (dkVar.a == null) {
                aa.d((in) ((fn) dkVar.e).a(in.class), "mData == null，上层传递的数据有问题");
            } else {
                tl tlVar = new tl();
                tlVar.a = dkVar.c;
                tlVar.b = dkVar.d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                HashMap map = new HashMap();
                dkVar.b = new om().a(context, dkVar.e, tlVar, dkVar.a, map);
                ((fn) dkVar.e).a(mn.class, new ik(map));
                ((fn) dkVar.e).a(nn.class, new jk());
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                aa.a("RENDER_BUILD_DURATION", (kn) ((fn) dkVar.e).a(kn.class), jCurrentTimeMillis2);
                aa.a(dkVar.b, jCurrentTimeMillis2);
                viewA = new ck().a(context, dkVar.b);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("render 渲染view renderView: ");
            sb.append(viewA != null);
            nd.a("ADBrowserLogger", sb.toString());
        }
        this.c = viewA;
    }

    @Override // com.kwai.network.a.sp
    public void a(int i) {
        int[] iArr;
        int[] iArr2;
        if (this.g == i) {
            return;
        }
        if (i == 0) {
            this.d.e.b(this.e.a);
        }
        if (i == 0) {
            a();
        } else {
            e();
        }
        this.b.setVisibility(i);
        a2 a2Var = null;
        if (i == 0) {
            super.n();
            o1 o1Var = this.e.d;
            if (o1Var != null && (iArr2 = o1Var.a) != null && iArr2.length > 0) {
                vo voVar = this.d.c;
                if (iArr2.length > 0) {
                    a2Var = new a2();
                    a2Var.a = iArr2;
                }
                voVar.a(a2.class, a2Var);
            }
        } else {
            super.b();
            o1 o1Var2 = this.e.d;
            if (o1Var2 != null && (iArr = o1Var2.b) != null && iArr.length > 0) {
                vo voVar2 = this.d.c;
                if (iArr.length > 0) {
                    a2Var = new a2();
                    a2Var.a = iArr;
                }
                voVar2.a(a2.class, a2Var);
            }
        }
        if (i == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            nd.a("ADBrowserLogger", "BaseADScene" + this.e.a + " 首帧时长，要展示，展示前 ：" + jCurrentTimeMillis);
            p();
            nd.a("ADBrowserLogger", "BaseADScene" + this.e.a + " 首帧时长，要展示，展示后 ：" + (System.currentTimeMillis() - jCurrentTimeMillis));
            if (this.h && this.c != null) {
                this.d.e.a(this.e.a);
                this.h = false;
            }
        }
        this.g = i;
    }
}
