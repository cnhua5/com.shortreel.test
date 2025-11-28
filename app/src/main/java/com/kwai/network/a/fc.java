package com.kwai.network.a;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.kwai.network.a.bd;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class fc {
    public final Resources a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final hd f;
    public final Executor g;
    public final Executor h;
    public final Executor i;
    public final boolean j;
    public final boolean k;
    public final int l;
    public final int m;
    public final rc n;
    public final yb o;
    public final rb p;
    public final bd q;
    public final xc r;
    public final dc s;
    public final bd t;
    public final bd u;

    public static class a {
        public static final rc A = rc.FIFO;
        public Context a;
        public String v;
        public xc x;
        public int b = 0;
        public int c = 0;
        public int d = 0;
        public int e = 0;
        public hd f = null;
        public Executor g = null;
        public Executor h = null;
        public Executor i = null;
        public boolean j = false;
        public boolean k = false;
        public int l = 3;
        public int m = 3;
        public boolean n = false;
        public rc o = A;
        public int p = 0;
        public long q = 0;
        public int r = 0;
        public yb s = null;
        public rb t = null;
        public vb u = null;
        public bd w = null;
        public dc y = null;
        public boolean z = false;

        public a(Context context) {
            this.a = context.getApplicationContext();
        }
    }

    public static class b implements bd {
        public final bd a;

        public b(bd bdVar) {
            this.a = bdVar;
        }

        @Override // com.kwai.network.a.bd
        public InputStream a(String str, Object obj) {
            int iOrdinal = bd.a.c(str).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                throw new IllegalStateException();
            }
            return this.a.a(str, obj);
        }
    }

    public static class c implements bd {
        public final bd a;

        public c(bd bdVar) {
            this.a = bdVar;
        }

        @Override // com.kwai.network.a.bd
        public InputStream a(String str, Object obj) {
            InputStream inputStreamA = this.a.a(str, obj);
            int iOrdinal = bd.a.c(str).ordinal();
            return (iOrdinal == 0 || iOrdinal == 1) ? new nc(inputStreamA) : inputStreamA;
        }
    }

    public fc(a aVar) {
        this.a = aVar.a.getResources();
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.l = aVar.l;
        this.m = aVar.m;
        this.n = aVar.o;
        this.p = aVar.t;
        this.o = aVar.s;
        this.s = aVar.y;
        bd bdVar = aVar.w;
        this.q = bdVar;
        this.r = aVar.x;
        this.j = aVar.j;
        this.k = aVar.k;
        this.t = new b(bdVar);
        this.u = new c(bdVar);
        jd.a(aVar.z);
    }

    public pc a() {
        DisplayMetrics displayMetrics = this.a.getDisplayMetrics();
        int i = this.b;
        if (i <= 0) {
            i = displayMetrics.widthPixels;
        }
        int i2 = this.c;
        if (i2 <= 0) {
            i2 = displayMetrics.heightPixels;
        }
        return new pc(i, i2);
    }
}
