package com.bytedance.sdk.component.gff.fxn;

import android.os.SystemClock;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class fxn {
    long bh;
    long fxn = SystemClock.elapsedRealtime();
    long gff;
    long hm;
    long kg;
    long rb;

    /* renamed from: sg, reason: collision with root package name */
    long f20006sg;
    long tw;

    public long bh() {
        return this.bh;
    }

    public void ckl() {
        this.kg = SystemClock.elapsedRealtime();
    }

    public void dgx() {
        this.f20006sg = SystemClock.elapsedRealtime();
    }

    public void fxn() {
        this.gff = SystemClock.elapsedRealtime();
    }

    public void gff() {
        this.rb = SystemClock.elapsedRealtime();
    }

    public long hie() {
        return this.f20006sg;
    }

    public long hm() {
        return this.fxn;
    }

    public long jq() {
        return this.rb;
    }

    public void kg() {
        this.hm = SystemClock.elapsedRealtime();
    }

    public long mvp() {
        return this.tw;
    }

    public void rb() {
        this.bh = SystemClock.elapsedRealtime();
    }

    public void rlu() {
        this.tw = SystemClock.elapsedRealtime();
    }

    public long sg() {
        return this.gff;
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.fxn + ", asyncCallExecTs=" + this.kg + ", requestStartExecTs=" + this.gff + ", requestConnectStartTs=" + this.hm + ", requestConnectFinishTs=" + this.rb + ", reqCallServerStartTs=" + this.f20006sg + ", reqCallServerFinishTs=" + this.tw + AbstractJsonLexerKt.END_OBJ;
    }

    public long tw() {
        return this.hm;
    }

    public long zu() {
        return this.kg;
    }
}
