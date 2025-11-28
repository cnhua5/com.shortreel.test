package com.kwai.network.a;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.n2;
import com.kwai.network.a.wl;
import com.kwai.network.a.xk;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class am extends dm<a> implements xk.c {

    @NonNull
    public final xn h;

    public static class a extends gl {
        public int f;
        public float g;
        public String h;
        public int i;
        public int j;
        public int k;
        public boolean l;
        public boolean m;
        public String n;
        public int o;
        public int p;
        public Integer q;
        public TextUtils.TruncateAt r;
        public List<ql> s;
    }

    public am(@NonNull wl.b<a> bVar) {
        super(bVar);
        this.h = new xn(this.c.g.b);
    }

    @Override // com.kwai.network.a.bl
    @Nullable
    public View a() {
        return this.h;
    }

    @Override // com.kwai.network.a.wl
    public void b(@NonNull List<n2.a> list) {
        int i = this.c.g.a;
        if (aa.a((List<?>) list)) {
            for (n2.a aVar : list) {
                if (aVar != null && aVar.a == i) {
                    j2 j2Var = aVar.b;
                    if (j2Var != null) {
                        wl.b<T> bVar = this.c;
                        nl nlVar = bVar.g;
                        bVar.b = aa.a(nlVar.b, bVar.h, nlVar.c, (a) bVar.a, j2Var);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.kwai.network.a.wl
    public void f() {
        wl.b<T> bVar = this.c;
        int i = bVar.g.a;
        a((a) bVar.a);
        aa.b((View) this.h);
        wl.b<T> bVar2 = this.c;
        boolean z = bVar2.c != null;
        boolean z2 = ((a) bVar2.a).q != null;
        boolean z3 = bVar2.i.size() > 0;
        if (z || z2 || z3) {
            in inVar = (in) ((fn) this.c.h).a(in.class);
            ln lnVar = (ln) ((fn) this.c.h).a(ln.class);
            xk xkVar = new xk(this.c.g, inVar);
            if (z2) {
                xkVar.e = new uk(inVar, this.c.g, this);
            }
            if (z) {
                wl.b<T> bVar3 = this.c;
                xkVar.d = new tk(bVar3.c, bVar3.g, inVar, lnVar);
            }
            if (z3) {
                Iterator<jl> it = this.c.i.iterator();
                while (it.hasNext()) {
                    ul ulVar = it.next().a;
                    if (ulVar != null) {
                        xkVar.a(new wk(ulVar, this.c.g, inVar, lnVar));
                    }
                }
            }
            xn xnVar = this.h;
            vk vkVar = new vk(new yk(xnVar));
            vkVar.g = xkVar.b;
            xkVar.a(xnVar, vkVar);
        }
    }

    @Override // com.kwai.network.a.dm
    @NonNull
    public View k() {
        return this.h;
    }

    public final void a(int i) {
        if (i > 1) {
            this.h.setMaxLines(i);
        } else {
            this.h.setMaxLines(1);
            this.h.setSingleLine(true);
        }
    }

    @Override // com.kwai.network.a.xk.c
    public void b(boolean z) {
        a((a) this.c.a);
    }

    @Override // com.kwai.network.a.wl
    public void a(int i, int i2) {
        this.h.setMaxWidth(aa.b(i, this.c.f.h));
        this.h.setMaxHeight(aa.b(i2, this.c.f.g));
        a(((a) this.c.a).i);
        this.h.measure(0, 0);
        this.b.a = aa.a(this.c.f.f, this.h.getMeasuredWidth(), i);
        this.b.b = aa.a(this.c.f.e, this.h.getMeasuredHeight(), i2);
        tl tlVar = this.b;
        tlVar.a = aa.b(tlVar.a, this.c.f.h);
        tl tlVar2 = this.b;
        tlVar2.b = aa.b(tlVar2.b, this.c.f.g);
    }

    @Override // com.kwai.network.a.xk.c
    public void a(boolean z) {
        if (z) {
            T t = this.c.b;
            if (t != 0) {
                a((a) t);
                return;
            }
            return;
        }
        Integer num = ((a) this.c.a).q;
        if (num != null) {
            this.h.setTextColor(num.intValue());
        }
    }

    @Override // com.kwai.network.a.wl
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable j2 j2Var) {
        if (!a(list)) {
            return false;
        }
        wl.b<T> bVar = this.c;
        nl nlVar = bVar.g;
        a aVarA = aa.a(nlVar.b, bVar.h, nlVar.c, (a) bVar.a, j2Var);
        if (aVarA == null) {
            return false;
        }
        a(aVarA);
        this.c.a = aVarA;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@androidx.annotation.NonNull com.kwai.network.a.am.a r10) {
        /*
            r9 = this;
            com.kwai.network.a.xn r0 = r9.h
            android.text.TextPaint r0 = r0.getPaint()
            int r1 = r10.j
            r0.setFlags(r1)
            int r0 = r10.i
            r9.a(r0)
            com.kwai.network.a.xn r0 = r9.h
            float r1 = r10.b
            r0.setAlpha(r1)
            com.kwai.network.a.xn r0 = r9.h
            float r1 = r10.g
            r2 = 1
            r0.setTextSize(r2, r1)
            com.kwai.network.a.xn r0 = r9.h
            int r1 = r10.f
            r0.setTextColor(r1)
            com.kwai.network.a.xn r0 = r9.h
            int r1 = r10.k
            r0.setGravity(r1)
            java.lang.String r0 = r10.n
            boolean r1 = r10.l
            boolean r3 = r10.m
            com.kwai.network.a.wl$b<T extends com.kwai.network.a.gl> r4 = r9.c
            com.kwai.network.a.nl r4 = r4.g
            android.content.Context r4 = r4.b
            android.graphics.Typeface r5 = android.graphics.Typeface.DEFAULT
            boolean r6 = android.text.TextUtils.isEmpty(r0)
            if (r6 != 0) goto L4e
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: java.lang.Exception -> L4a
            android.graphics.Typeface r0 = android.graphics.Typeface.createFromAsset(r4, r0)     // Catch: java.lang.Exception -> L4a
            goto L4f
        L4a:
            r0 = move-exception
            r0.printStackTrace()
        L4e:
            r0 = 0
        L4f:
            if (r0 == 0) goto L52
            r5 = r0
        L52:
            if (r1 == 0) goto L5d
            if (r3 == 0) goto L5d
            com.kwai.network.a.xn r0 = r9.h
            r1 = 3
        L59:
            r0.setTypeface(r5, r1)
            goto L6b
        L5d:
            com.kwai.network.a.xn r0 = r9.h
            if (r1 == 0) goto L65
            r0.setTypeface(r5, r2)
            goto L6b
        L65:
            if (r3 == 0) goto L69
            r1 = 2
            goto L59
        L69:
            r1 = 0
            goto L59
        L6b:
            com.kwai.network.a.xn r0 = r9.h
            java.lang.String r1 = r10.h
            r0.setText(r1)
            com.kwai.network.a.xn r3 = r9.h
            com.kwai.network.a.wl$b<T extends com.kwai.network.a.gl> r0 = r9.c
            com.kwai.network.a.nl r6 = r0.g
            java.util.List<com.kwai.network.a.ql> r5 = r10.s
            com.kwai.network.a.cl r4 = r0.h
            com.kwai.network.a.tl r8 = r6.c
            java.lang.CharSequence r0 = r3.getText()
            java.lang.String r7 = r0.toString()
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L9e
            boolean r0 = com.kwai.network.a.aa.a(r5)
            if (r0 == 0) goto L9e
            android.view.ViewTreeObserver r0 = r3.getViewTreeObserver()
            com.kwai.network.a.un r2 = new com.kwai.network.a.un
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.addOnGlobalLayoutListener(r2)
        L9e:
            com.kwai.network.a.xn r0 = r9.h
            r1 = 5
            r0.setTextDirection(r1)
            com.kwai.network.a.xn r0 = r9.h
            int r1 = r10.o
            float r1 = (float) r1
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.setLineSpacing(r1, r2)
            int r0 = r10.p
            if (r0 <= 0) goto Lb7
            com.kwai.network.a.xn r1 = r9.h
            r1.setLineHeight(r0)
        Lb7:
            android.text.TextUtils$TruncateAt r0 = r10.r
            if (r0 == 0) goto Lc0
            com.kwai.network.a.xn r1 = r9.h
            r1.setEllipsize(r0)
        Lc0:
            android.graphics.drawable.Drawable r10 = r10.d
            if (r10 == 0) goto Lc9
            com.kwai.network.a.xn r0 = r9.h
            r0.setBackground(r10)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.am.a(com.kwai.network.a.am$a):void");
    }
}
