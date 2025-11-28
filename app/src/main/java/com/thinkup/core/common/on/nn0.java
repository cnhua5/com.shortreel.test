package com.thinkup.core.common.on;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class nn0 extends ooo<nno> {
    public static final int o00n = 1;
    public static final int o0m0 = 6;
    public static final int o0o0 = 2;
    public static final int o0om = 4;
    public static final int o0on = 5;
    public static final int o0oo = 3;
    private int m;
    private int n;
    long nnn;
    private int o0;
    String o000;
    int o00m;
    String o00o;
    String o0mm;
    nnm o0mn;
    String o0mo;
    int o0n0;
    long o0nm;
    long o0nn;
    String o0no;
    private int oo;
    long oo00;
    private String oo0m;
    private String oo0n;
    private int oom0;
    private String ooo0;
    private String ooom;
    private int ooon;
    private String oooo;
    private final String o = getClass().getSimpleName();
    String oo0o = "";

    private long om() {
        return this.nnn;
    }

    private String on() {
        return this.o000;
    }

    private int oo() {
        return this.o0n0;
    }

    private String oomn() {
        return this.o0mm;
    }

    private int oon0() {
        return this.m;
    }

    private int oonm() {
        return this.o0;
    }

    private int oonn() {
        return this.oo;
    }

    private int oono() {
        return this.n;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final /* synthetic */ List m(oon oonVar) {
        nno nnoVar = (nno) oonVar;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(nnoVar.onm());
        if (TextUtils.equals(sb.toString(), "2") && this.o00m == 3 && !TextUtils.isEmpty(this.o0o)) {
            arrayList.add(this.o0o);
        }
        if (TextUtils.equals(String.valueOf(nnoVar.onm()), "4") && 1 != this.o00m && !TextUtils.isEmpty(this.o0o)) {
            arrayList.add(this.o0o);
        }
        return arrayList;
    }

    public final void n(long j) {
        this.o0nn = j;
    }

    public final void n0m(String str) {
        this.oo0m = str;
    }

    public final void n0n(String str) {
        this.oo0n = str;
    }

    public final void nm0(String str) {
        this.o00o = str;
    }

    public final void nmm(String str) {
        this.o0mm = str;
    }

    public final void nmn(String str) {
        this.o0no = str;
    }

    public final void nmo(String str) {
        this.o0mo = str;
    }

    public final void no0(String str) {
        this.ooo0 = str;
    }

    public final void nom(String str) {
        this.ooom = str;
    }

    public final void non(String str) {
        this.o000 = str;
    }

    public final void noo(String str) {
        this.oooo = str;
    }

    public final void o0(long j) {
        this.oo00 = j;
    }

    public final void o0m(int i) {
        this.ooon = i;
    }

    public final void o0n(int i) {
        this.oom0 = i;
    }

    public final long o0nm() {
        return this.oo00;
    }

    public final String o0nn() {
        return this.oo0m;
    }

    public final boolean o0no() {
        return System.currentTimeMillis() >= this.oo00;
    }

    public final void om0(int i) {
        this.oo = i;
    }

    public final void oo0(int i) {
        this.o00m = i;
    }

    public final String oo00() {
        return this.oo0n;
    }

    public final String oo0m() {
        return this.oooo;
    }

    public final String oo0n() {
        return this.ooom;
    }

    public final String oo0o() {
        return this.ooo0;
    }

    public final void oom(int i) {
        this.n = i;
    }

    public final int oom0() {
        return this.o00m;
    }

    public final String oomm() {
        return this.o0no;
    }

    public final String oomo() {
        return this.o0mo;
    }

    public final void oon(int i) {
        this.o0 = i;
    }

    public final void ooo(int i) {
        this.m = i;
    }

    public final int ooo0() {
        return this.ooon;
    }

    public final nnm ooom() {
        return this.o0mn;
    }

    public final String ooon() {
        return this.o00o;
    }

    public final int oooo() {
        return this.oom0;
    }

    private void o(int i) {
        this.o0n0 = i;
    }

    private long o0() {
        return this.o0nm;
    }

    public final void oo(long j) {
        this.nnn = j;
    }

    public final void o(nnm nnmVar) {
        this.o0mn = nnmVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0144  */
    @Override // com.thinkup.core.common.on.ooo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<java.lang.String> o(com.thinkup.core.common.on.nno r9) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.nn0.o(com.thinkup.core.common.on.nno):java.util.List");
    }

    public final void m(long j) {
        this.o0nm = j;
        this.oo00 = this.o0nn + j;
    }

    private List<String> m(nno nnoVar) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        sb.append(nnoVar.onm());
        if (TextUtils.equals(sb.toString(), "2") && this.o00m == 3 && !TextUtils.isEmpty(this.o0o)) {
            arrayList.add(this.o0o);
        }
        if (TextUtils.equals(String.valueOf(nnoVar.onm()), "4") && 1 != this.o00m && !TextUtils.isEmpty(this.o0o)) {
            arrayList.add(this.o0o);
        }
        return arrayList;
    }

    @Override // com.thinkup.core.common.on.ooo
    public String o() {
        return this.oo0o;
    }

    public final boolean o(boolean z, boolean z2) {
        return z ? z2 ? this.m == 1 : this.n == 1 : z2 ? this.o0 == 1 : this.oo == 1;
    }
}
