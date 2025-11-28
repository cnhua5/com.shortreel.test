package com.thinkup.expressad.video.dynview;

import android.content.Context;
import android.view.View;
import com.thinkup.expressad.foundation.o0.o0;
import java.util.List;

/* loaded from: classes7.dex */
public final class n {
    private String m;
    private View m0;
    private int mm;
    private boolean mn;
    private List<o0> mo;
    private int n;
    private List<String> n0;
    private String nm;
    private int nn;
    private int no;
    private Context o;
    private float o0;
    private int o00;
    private String o0o;
    private int om;
    private int on;
    private float oo;

    public interface m {
        m m(float f);

        m m(int i);

        m m(String str);

        m m(List<String> list);

        m n(int i);

        m n(String str);

        m o(float f);

        m o(int i);

        m o(Context context);

        m o(View view);

        m o(String str);

        m o(List<o0> list);

        m o(boolean z);

        n o();

        m o0(int i);

        m om(int i);

        m on(int i);

        m oo(int i);
    }

    public static class o implements m {
        private String m;
        private View m0;
        private int mm;
        private boolean mn;
        private List<o0> mo;
        private int n;
        private List<String> n0;
        private String nm;
        private int nn;
        private int no;
        private Context o;
        private float o0;
        private int o00 = 1;
        private String o0o;
        private int om;
        private int on;
        private float oo;

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m m(float f) {
            this.oo = f;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m n(int i) {
            this.on = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m o(Context context) {
            this.o = context.getApplicationContext();
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m o0(int i) {
            this.mm = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m om(int i) {
            this.nn = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m on(int i) {
            this.o00 = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m oo(int i) {
            this.no = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m m(int i) {
            this.om = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m n(String str) {
            this.o0o = str;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m o(String str) {
            this.m = str;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m m(List<String> list) {
            this.n0 = list;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m o(int i) {
            this.n = i;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m m(String str) {
            this.nm = str;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m o(float f) {
            this.o0 = f;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m o(View view) {
            this.m0 = view;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m o(List<o0> list) {
            this.mo = list;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final m o(boolean z) {
            this.mn = z;
            return this;
        }

        @Override // com.thinkup.expressad.video.dynview.n.m
        public final n o() {
            return new n(this, (byte) 0);
        }
    }

    public /* synthetic */ n(o oVar, byte b) {
        this(oVar);
    }

    private List<String> nn() {
        return this.n0;
    }

    private int o00() {
        return this.no;
    }

    private static o o0m() {
        return new o();
    }

    private String o0o() {
        return this.nm;
    }

    public final String m() {
        return this.m;
    }

    public final int m0() {
        return this.n;
    }

    public final int mm() {
        return this.on;
    }

    public final boolean mn() {
        return this.mn;
    }

    public final int mo() {
        return this.mm;
    }

    public final float n() {
        return this.o0;
    }

    public final int n0() {
        return this.nn;
    }

    public final String nm() {
        return this.o0o;
    }

    public final int no() {
        return this.o00;
    }

    public final Context o() {
        return this.o;
    }

    public final float o0() {
        return this.oo;
    }

    public final View om() {
        return this.m0;
    }

    public final List<o0> on() {
        return this.mo;
    }

    public final int oo() {
        return this.om;
    }

    private n(o oVar) {
        this.oo = oVar.oo;
        this.o0 = oVar.o0;
        this.om = oVar.om;
        this.on = oVar.on;
        this.o = oVar.o;
        this.m = oVar.m;
        this.n = oVar.n;
        this.m0 = oVar.m0;
        this.mo = oVar.mo;
        this.mm = oVar.mm;
        this.mn = oVar.mn;
        this.n0 = oVar.n0;
        this.no = oVar.no;
        this.nm = oVar.nm;
    }
}
