package com.google.android.exoplayer2;

import androidx.media3.exoplayer.DefaultLoadControl;
import p110Oo0OOo0O.O0ooO0oo;
import p120Oo0oOo0o.Ooo00Ooo00;
import p211o0Ooo0Oo.C6363O0o0OO0o0O;
import p211o0Ooo0Oo.InterfaceC6376oOooooOooo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4780O0o0oO0o0o implements InterfaceC4862o0oo0o0oo0 {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final long f9984O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final int f9985O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f9986O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final long f9987O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final boolean f9988O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int f9989O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f9990O0o00O0o00;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final long f9991oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final long f9992oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6363O0o0OO0o0O f9993oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final long f9994oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.O0o0oůO0o0oͻů$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO {

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public boolean f10000O0OooO0Ooo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public C6363O0o0OO0o0O f10003oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public int f10004oOooooOooo = 50000;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f10002oOoOoOoO = 50000;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f10001oOOoooOOoo = 2500;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f9995O000oO000o = 5000;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int f9996O00ooO00oo = -1;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public boolean f9997O0O0oO0O0o = false;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public int f9998O0OOoO0OOo = 0;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public boolean f9999O0Oo0O0Oo0 = false;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public C4780O0o0oO0o0o m8308oOooOoOooO() {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f10000O0OooO0Ooo);
            this.f10000O0OooO0Ooo = true;
            if (this.f10003oOooOoOooO == null) {
                this.f10003oOooOoOooO = new C6363O0o0OO0o0O(true, 65536);
            }
            return new C4780O0o0oO0o0o(this.f10003oOooOoOooO, this.f10004oOooooOooo, this.f10002oOoOoOoO, this.f10001oOOoooOOoo, this.f9995O000oO000o, this.f9996O00ooO00oo, this.f9997O0O0oO0O0o, this.f9998O0OOoO0OOo, this.f9999O0Oo0O0Oo0);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public oOooOoOooO m8309oOooooOooo(int i, int i2, int i3, int i4) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f10000O0OooO0Ooo);
            C4780O0o0oO0o0o.m8303oOoOoOoO(i3, 0, "bufferForPlaybackMs", "0");
            C4780O0o0oO0o0o.m8303oOoOoOoO(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
            C4780O0o0oO0o0o.m8303oOoOoOoO(i, i3, "minBufferMs", "bufferForPlaybackMs");
            C4780O0o0oO0o0o.m8303oOoOoOoO(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            C4780O0o0oO0o0o.m8303oOoOoOoO(i2, i, "maxBufferMs", "minBufferMs");
            this.f10004oOooooOooo = i;
            this.f10002oOoOoOoO = i2;
            this.f10001oOOoooOOoo = i3;
            this.f9995O000oO000o = i4;
            return this;
        }
    }

    public C4780O0o0oO0o0o() {
        this(new C6363O0o0OO0o0O(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m8302O000oO000o(int i) {
        switch (i) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return DefaultLoadControl.DEFAULT_MUXED_BUFFER_SIZE;
            case 1:
                return 13107200;
            case 2:
                return DefaultLoadControl.DEFAULT_VIDEO_BUFFER_SIZE;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m8303oOoOoOoO(int i, int i2, String str, String str2) {
        AbstractC6466oOooOoOooO.m17702oOooooOooo(i >= i2, str + " cannot be less than " + str2);
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m8305O00ooO00oo(boolean z) {
        int i = this.f9985O00ooO00oo;
        if (i == -1) {
            i = 13107200;
        }
        this.f9989O0OooO0Ooo = i;
        this.f9990O0o00O0o00 = false;
        if (z) {
            this.f9993oOooOoOooO.m16919oOOoooOOoo();
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0
    public InterfaceC6376oOooooOooo getAllocator() {
        return this.f9993oOooOoOooO;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0
    public long getBackBufferDurationUs() {
        return this.f9987O0OOoO0OOo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m8306oOOoooOOoo(InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr, O0ooO0oo[] o0ooO0ooArr) {
        int iM8302O000oO000o = 0;
        for (int i = 0; i < interfaceC4918ooO0oooO0oArr.length; i++) {
            if (o0ooO0ooArr[i] != null) {
                iM8302O000oO000o += m8302O000oO000o(interfaceC4918ooO0oooO0oArr[i].getTrackType());
            }
        }
        return Math.max(13107200, iM8302O000oO000o);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo8307oOooOoOooO(InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr, Ooo00Ooo00 ooo00Ooo00, O0ooO0oo[] o0ooO0ooArr) {
        int iM8306oOOoooOOoo = this.f9985O00ooO00oo;
        if (iM8306oOOoooOOoo == -1) {
            iM8306oOOoooOOoo = m8306oOOoooOOoo(interfaceC4918ooO0oooO0oArr, o0ooO0ooArr);
        }
        this.f9989O0OooO0Ooo = iM8306oOOoooOOoo;
        this.f9993oOooOoOooO.m16918O000oO000o(iM8306oOOoooOOoo);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0
    public void onPrepared() {
        m8305O00ooO00oo(false);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0
    public void onReleased() {
        m8305O00ooO00oo(true);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0
    public void onStopped() {
        m8305O00ooO00oo(true);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0
    public boolean retainBackBufferFromKeyframe() {
        return this.f9988O0Oo0O0Oo0;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0
    public boolean shouldContinueLoading(long j, long j2, float f) {
        boolean z = true;
        boolean z2 = this.f9993oOooOoOooO.m16920oOoOoOoO() >= this.f9989O0OooO0Ooo;
        long jMin = this.f9994oOooooOooo;
        if (f > 1.0f) {
            jMin = Math.min(AbstractC6462OooOoOooOo.m17624o000oo000o(jMin, f), this.f9992oOoOoOoO);
        }
        if (j2 < Math.max(jMin, 500000L)) {
            if (!this.f9986O0O0oO0O0o && z2) {
                z = false;
            }
            this.f9990O0o00O0o00 = z;
            if (!z && j2 < 500000) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= this.f9992oOoOoOoO || z2) {
            this.f9990O0o00O0o00 = false;
        }
        return this.f9990O0o00O0o00;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4862o0oo0o0oo0
    public boolean shouldStartPlayback(long j, float f, boolean z, long j2) {
        long jM17630o00o0o00o0 = AbstractC6462OooOoOooOo.m17630o00o0o00o0(j, f);
        long jMin = z ? this.f9984O000oO000o : this.f9991oOOoooOOoo;
        if (j2 != -9223372036854775807L) {
            jMin = Math.min(j2 / 2, jMin);
        }
        if (jMin <= 0 || jM17630o00o0o00o0 >= jMin) {
            return true;
        }
        return !this.f9986O0O0oO0O0o && this.f9993oOooOoOooO.m16920oOoOoOoO() >= this.f9989O0OooO0Ooo;
    }

    public C4780O0o0oO0o0o(C6363O0o0OO0o0O c6363O0o0OO0o0O, int i, int i2, int i3, int i4, int i5, boolean z, int i6, boolean z2) {
        m8303oOoOoOoO(i3, 0, "bufferForPlaybackMs", "0");
        m8303oOoOoOoO(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m8303oOoOoOoO(i, i3, "minBufferMs", "bufferForPlaybackMs");
        m8303oOoOoOoO(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m8303oOoOoOoO(i2, i, "maxBufferMs", "minBufferMs");
        m8303oOoOoOoO(i6, 0, "backBufferDurationMs", "0");
        this.f9993oOooOoOooO = c6363O0o0OO0o0O;
        this.f9994oOooooOooo = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(i);
        this.f9992oOoOoOoO = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(i2);
        this.f9991oOOoooOOoo = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(i3);
        this.f9984O000oO000o = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(i4);
        this.f9985O00ooO00oo = i5;
        this.f9989O0OooO0Ooo = i5 == -1 ? 13107200 : i5;
        this.f9986O0O0oO0O0o = z;
        this.f9987O0OOoO0OOo = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(i6);
        this.f9988O0Oo0O0Oo0 = z2;
    }
}
