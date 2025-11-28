package com.thinkup.expressad.out;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.io.Serializable;

/* loaded from: classes7.dex */
public class oo implements com.thinkup.expressad.foundation.on.o0.n, com.thinkup.expressad.on.o, Serializable {
    public static final int nom0 = 2;
    public static final int nomo = 3;
    public static final int noon = 1;
    private static final long o = 1;
    private double mm;
    private Object n0;
    private String nm;
    private Drawable nn;
    public String nomm;
    private Drawable o00;
    private n0 o0o;
    private String m = "";
    private String n = "";
    private String o0 = "";
    private String oo = "";
    private String om = "";
    private String on = "";
    private String m0 = "";
    private long mo = 0;
    private int mn = 33333;
    private int no = 1;
    private int o0m = 0;
    private int o0n = 0;
    private int oo0 = 0;

    private Drawable m() {
        return this.o00;
    }

    private void n(n0 n0Var) {
        this.o0o = n0Var;
    }

    private String o0() {
        return this.nomm;
    }

    private int om() {
        return this.o0n;
    }

    private String on() {
        return this.nm;
    }

    private int oo() {
        return this.o0m;
    }

    public void nn(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.nomm = str;
    }

    @Override // com.thinkup.expressad.foundation.on.o0.n
    public final void o(String str, String str2) {
    }

    public final void o0m(int i) {
        if (i > 0) {
            this.mn = i;
        }
    }

    public final void o0n(int i) {
        this.no = i;
    }

    public final void om0(String str) {
        this.n = str;
    }

    public final void omm(String str) {
        this.oo = str;
    }

    public final void omn(String str) {
        this.on = str;
    }

    public final double omnm() {
        return this.mm;
    }

    public final int omnn() {
        return this.mn;
    }

    public final void omo(String str) {
        this.o0 = str;
    }

    public final void on0(String str) {
        this.m0 = str;
    }

    public final String on00() {
        return this.m;
    }

    public final String on0m() {
        return this.o0;
    }

    public final String on0n() {
        return this.oo;
    }

    public final String on0o() {
        return this.n;
    }

    public final String onm0() {
        return this.om;
    }

    public final int onmo() {
        return this.oo0;
    }

    public final void ono(String str) {
        this.om = str;
    }

    public final String ono0() {
        return this.on;
    }

    public final int onom() {
        return this.no;
    }

    public final long onon() {
        return this.mo;
    }

    public final String onoo() {
        return this.m0;
    }

    public final void oo0(int i) {
        this.oo0 = i;
    }

    public final void oon(String str) {
        this.m = str;
    }

    private void m(n0 n0Var) {
        this.o0o = n0Var;
        if (TextUtils.isEmpty(this.m0)) {
            return;
        }
        com.thinkup.expressad.foundation.on.o0.m.o(com.thinkup.core.common.n.o0n.m().on()).o(this.m0, this);
    }

    private Object n() {
        return this.n0;
    }

    private Drawable o() {
        return this.nn;
    }

    private void o(n0 n0Var) {
        this.o0o = n0Var;
        if (TextUtils.isEmpty(this.on)) {
            return;
        }
        com.thinkup.expressad.foundation.on.o0.m.o(com.thinkup.core.common.n.o0n.m().on()).o(this.on, this);
    }

    private void m(int i) {
        this.o0n = i;
    }

    private void m(Drawable drawable) {
        this.o00 = drawable;
    }

    public final void o(double d) {
        this.mm = d;
    }

    private void o(Object obj) {
        this.n0 = obj;
    }

    public final void o(long j) {
        this.mo = j;
    }

    private void o(int i) {
        this.o0m = i;
    }

    private void o(String str) {
        this.nm = str;
    }

    private static Drawable o(Bitmap bitmap) {
        return new BitmapDrawable(bitmap);
    }

    private void o(Drawable drawable) {
        this.nn = drawable;
    }

    @Override // com.thinkup.expressad.foundation.on.o0.n
    public final void o(Bitmap bitmap, String str) {
        String str2;
        if (!TextUtils.isEmpty(this.m0) && this.m0.equals(str) && bitmap != null) {
            this.o00 = o(bitmap);
            if (this.o0o != null) {
                o(bitmap);
            }
        }
        if (TextUtils.isEmpty(this.on) || (str2 = this.on) == null || !str2.equals(str) || bitmap == null) {
            return;
        }
        this.nn = o(bitmap);
        if (this.o0o != null) {
            o(bitmap);
        }
    }
}
