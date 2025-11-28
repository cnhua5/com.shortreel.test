package com.kwai.network.a;

import android.content.Context;
import com.kwai.network.library.crash.CrashUploadRateConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class f9 {
    public final q9 a;
    public final p9 b;
    public final j9 c;
    public final String[] d;
    public final String[] e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final Context i;
    public final i9 j;
    public final String k;
    public final List<CrashUploadRateConfig> l;
    public final double m;

    public static class a {
        public int a;
        public Context f;
        public i9 g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        public String n;
        public int o;
        public String p;
        public String q;
        public String r;
        public String s;
        public String t;
        public j9 u;
        public String[] v;
        public String[] w;
        public boolean b = false;
        public boolean c = false;
        public boolean d = false;
        public boolean e = false;
        public List<CrashUploadRateConfig> x = new ArrayList();
        public double y = 1.0d;

        public f9 a() {
            return new f9(this);
        }
    }

    public f9(a aVar) {
        q9 q9Var = new q9();
        this.a = q9Var;
        p9 p9Var = new p9();
        this.b = p9Var;
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        this.f = aVar.b;
        this.g = aVar.c;
        this.h = aVar.d;
        boolean unused = aVar.e;
        this.i = aVar.f;
        this.j = aVar.g;
        String unused2 = aVar.h;
        String unused3 = aVar.t;
        String unused4 = aVar.n;
        String unused5 = aVar.i;
        String unused6 = aVar.j;
        String unused7 = aVar.k;
        this.k = aVar.l;
        p9Var.a = aVar.q;
        p9Var.b = aVar.r;
        p9Var.d = aVar.s;
        p9Var.c = aVar.p;
        q9Var.b = aVar.n;
        q9Var.c = aVar.o;
        q9Var.a = aVar.m;
        q9Var.d = aVar.a;
        this.c = aVar.u;
        this.d = aVar.v;
        this.e = aVar.w;
        arrayList.addAll(aVar.x);
        this.m = aVar.y;
    }
}
