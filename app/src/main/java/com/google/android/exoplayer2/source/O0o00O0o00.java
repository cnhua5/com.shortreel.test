package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C4856o0o0Oo0o0O;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4920ooOOoooOOo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.O0OOoO0OOo;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p110Oo0OOo0O.O0ooO0oo;
import p120Oo0oOo0o.InterfaceC1210OoO0OoO0;
import p120Oo0oOo0o.InterfaceC1213oOOoooOOoo;
import p120Oo0oOo0o.OoOoOOoOoO;
import p120Oo0oOo0o.Ooo00Ooo00;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.source.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0o00O0o00 implements O0OOoO0OOo, O0OOoO0OOo.oOooOoOooO {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final InterfaceC1213oOOoooOOoo f11617O00ooO00oo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public O0OOoO0OOo.oOooOoOooO f11620O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Ooo00Ooo00 f11621O0OooO0Ooo;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public InterfaceC4949O0oo0O0oo0 f11623O0o0OO0o0O;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0OOoO0OOo[] f11624oOOoooOOoo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final ArrayList f11618O0O0oO0O0o = new ArrayList();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final HashMap f11619O0OOoO0OOo = new HashMap();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final IdentityHashMap f11616O000oO000o = new IdentityHashMap();

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public O0OOoO0OOo[] f11622O0o00O0o00 = new O0OOoO0OOo[0];

    /* renamed from: com.google.android.exoplayer2.source.O0o00ŬO0o00̹Ŭ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC1210OoO0OoO0 {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final InterfaceC1210OoO0OoO0 f11625oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f11626oOooooOooo;

        public oOoOoOoO(InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0, long j) {
            this.f11625oOooOoOooO = interfaceC1210OoO0OoO0;
            this.f11626oOooooOooo = j;
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public boolean isReady() {
            return this.f11625oOooOoOooO.isReady();
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public void maybeThrowError() {
            this.f11625oOooOoOooO.maybeThrowError();
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        /* renamed from: oOooOęoOooOၑę */
        public int mo2641oOooOoOooO(C4856o0o0Oo0o0O c4856o0o0Oo0o0O, DecoderInputBuffer decoderInputBuffer, int i) {
            int iMo2641oOooOoOooO = this.f11625oOooOoOooO.mo2641oOooOoOooO(c4856o0o0Oo0o0O, decoderInputBuffer, i);
            if (iMo2641oOooOoOooO == -4) {
                decoderInputBuffer.f10335O0OOoO0OOo = Math.max(0L, decoderInputBuffer.f10335O0OOoO0OOo + this.f11626oOooooOooo);
            }
            return iMo2641oOooOoOooO;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public InterfaceC1210OoO0OoO0 m9846oOooooOooo() {
            return this.f11625oOooOoOooO;
        }

        @Override // p120Oo0oOo0o.InterfaceC1210OoO0OoO0
        public int skipData(long j) {
            return this.f11625oOooOoOooO.skipData(j - this.f11626oOooooOooo);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements O0ooO0oo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final O0ooO0oo f11627oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final OoOoOOoOoO f11628oOooooOooo;

        public oOooOoOooO(O0ooO0oo o0ooO0oo, OoOoOOoOoO ooOoOOoOoO) {
            this.f11627oOooOoOooO = o0ooO0oo;
            this.f11628oOooooOooo = ooOoOOoOoO;
        }

        @Override // p110Oo0OOo0O.O0ooO0oo
        public void disable() {
            this.f11627oOooOoOooO.disable();
        }

        @Override // p110Oo0OOo0O.O0ooO0oo
        public void enable() {
            this.f11627oOooOoOooO.enable();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof oOooOoOooO)) {
                return false;
            }
            oOooOoOooO oooooooooo = (oOooOoOooO) obj;
            return this.f11627oOooOoOooO.equals(oooooooooo.f11627oOooOoOooO) && this.f11628oOooooOooo.equals(oooooooooo.f11628oOooooOooo);
        }

        @Override // p110Oo0OOo0O.OOo0OOo0
        public C4857o0o0o0o0 getFormat(int i) {
            return this.f11627oOooOoOooO.getFormat(i);
        }

        @Override // p110Oo0OOo0O.OOo0OOo0
        public int getIndexInTrackGroup(int i) {
            return this.f11627oOooOoOooO.getIndexInTrackGroup(i);
        }

        @Override // p110Oo0OOo0O.O0ooO0oo
        public C4857o0o0o0o0 getSelectedFormat() {
            return this.f11627oOooOoOooO.getSelectedFormat();
        }

        @Override // p110Oo0OOo0O.OOo0OOo0
        public OoOoOOoOoO getTrackGroup() {
            return this.f11628oOooooOooo;
        }

        public int hashCode() {
            return ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f11628oOooooOooo.hashCode()) * 31) + this.f11627oOooOoOooO.hashCode();
        }

        @Override // p110Oo0OOo0O.OOo0OOo0
        public int indexOf(int i) {
            return this.f11627oOooOoOooO.indexOf(i);
        }

        @Override // p110Oo0OOo0O.OOo0OOo0
        public int length() {
            return this.f11627oOooOoOooO.length();
        }

        @Override // p110Oo0OOo0O.O0ooO0oo
        public void onDiscontinuity() {
            this.f11627oOooOoOooO.onDiscontinuity();
        }

        @Override // p110Oo0OOo0O.O0ooO0oo
        public void onPlayWhenReadyChanged(boolean z) {
            this.f11627oOooOoOooO.onPlayWhenReadyChanged(z);
        }

        @Override // p110Oo0OOo0O.O0ooO0oo
        public void onPlaybackSpeed(float f) {
            this.f11627oOooOoOooO.onPlaybackSpeed(f);
        }

        @Override // p110Oo0OOo0O.O0ooO0oo
        public void onRebuffer() {
            this.f11627oOooOoOooO.onRebuffer();
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.O0o00ŬO0o00̹Ŭ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4938oOooooOooo implements O0OOoO0OOo, O0OOoO0OOo.oOooOoOooO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final long f11629O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public O0OOoO0OOo.oOooOoOooO f11630O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final O0OOoO0OOo f11631oOOoooOOoo;

        public C4938oOooooOooo(O0OOoO0OOo o0OOoO0OOo, long j) {
            this.f11631oOOoooOOoo = o0OOoO0OOo;
            this.f11629O000oO000o = j;
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0.oOooOoOooO
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo9167oOooOoOooO(O0OOoO0OOo o0OOoO0OOo) {
            ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11630O00ooO00oo)).mo9167oOooOoOooO(this);
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
        /* renamed from: O00ooťO00ooӂť */
        public long mo9790O00ooO00oo(long j, C4920ooOOoooOOo c4920ooOOoooOOo) {
            return this.f11631oOOoooOOoo.mo9790O00ooO00oo(j - this.f11629O000oO000o, c4920ooOOoooOOo) + this.f11629O000oO000o;
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo9791O0O0oO0O0o(O0OOoO0OOo.oOooOoOooO oooooooooo, long j) {
            this.f11630O00ooO00oo = oooooooooo;
            this.f11631oOOoooOOoo.mo9791O0O0oO0O0o(this, j - this.f11629O000oO000o);
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
        public boolean continueLoading(long j) {
            return this.f11631oOOoooOOoo.continueLoading(j - this.f11629O000oO000o);
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
        public void discardBuffer(long j, boolean z) {
            this.f11631oOOoooOOoo.discardBuffer(j - this.f11629O000oO000o, z);
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
        public long getBufferedPositionUs() {
            long bufferedPositionUs = this.f11631oOOoooOOoo.getBufferedPositionUs();
            if (bufferedPositionUs == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return bufferedPositionUs + this.f11629O000oO000o;
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
        public long getNextLoadPositionUs() {
            long nextLoadPositionUs = this.f11631oOOoooOOoo.getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return nextLoadPositionUs + this.f11629O000oO000o;
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
        public Ooo00Ooo00 getTrackGroups() {
            return this.f11631oOOoooOOoo.getTrackGroups();
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
        public boolean isLoading() {
            return this.f11631oOOoooOOoo.isLoading();
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
        public void maybeThrowPrepareError() {
            this.f11631oOOoooOOoo.maybeThrowPrepareError();
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo.oOooOoOooO
        /* renamed from: oOOooşoOOooವş */
        public void mo9161oOOoooOOoo(O0OOoO0OOo o0OOoO0OOo) {
            ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11630O00ooO00oo)).mo9161oOOoooOOoo(this);
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
        /* renamed from: oOoOŞoOoO๓Ş */
        public long mo9798oOoOoOoO(O0ooO0oo[] o0ooO0ooArr, boolean[] zArr, InterfaceC1210OoO0OoO0[] interfaceC1210OoO0OoO0Arr, boolean[] zArr2, long j) {
            InterfaceC1210OoO0OoO0[] interfaceC1210OoO0OoO0Arr2 = new InterfaceC1210OoO0OoO0[interfaceC1210OoO0OoO0Arr.length];
            int i = 0;
            while (true) {
                InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0M9846oOooooOooo = null;
                if (i >= interfaceC1210OoO0OoO0Arr.length) {
                    break;
                }
                oOoOoOoO oooooooo = (oOoOoOoO) interfaceC1210OoO0OoO0Arr[i];
                if (oooooooo != null) {
                    interfaceC1210OoO0OoO0M9846oOooooOooo = oooooooo.m9846oOooooOooo();
                }
                interfaceC1210OoO0OoO0Arr2[i] = interfaceC1210OoO0OoO0M9846oOooooOooo;
                i++;
            }
            long jMo9798oOoOoOoO = this.f11631oOOoooOOoo.mo9798oOoOoOoO(o0ooO0ooArr, zArr, interfaceC1210OoO0OoO0Arr2, zArr2, j - this.f11629O000oO000o);
            for (int i2 = 0; i2 < interfaceC1210OoO0OoO0Arr.length; i2++) {
                InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0 = interfaceC1210OoO0OoO0Arr2[i2];
                if (interfaceC1210OoO0OoO0 == null) {
                    interfaceC1210OoO0OoO0Arr[i2] = null;
                } else {
                    InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO02 = interfaceC1210OoO0OoO0Arr[i2];
                    if (interfaceC1210OoO0OoO02 == null || ((oOoOoOoO) interfaceC1210OoO0OoO02).m9846oOooooOooo() != interfaceC1210OoO0OoO0) {
                        interfaceC1210OoO0OoO0Arr[i2] = new oOoOoOoO(interfaceC1210OoO0OoO0, this.f11629O000oO000o);
                    }
                }
            }
            return jMo9798oOoOoOoO + this.f11629O000oO000o;
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
        public long readDiscontinuity() {
            long discontinuity = this.f11631oOOoooOOoo.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return discontinuity + this.f11629O000oO000o;
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
        public void reevaluateBuffer(long j) {
            this.f11631oOOoooOOoo.reevaluateBuffer(j - this.f11629O000oO000o);
        }

        @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
        public long seekToUs(long j) {
            return this.f11631oOOoooOOoo.seekToUs(j - this.f11629O000oO000o) + this.f11629O000oO000o;
        }
    }

    public O0o00O0o00(InterfaceC1213oOOoooOOoo interfaceC1213oOOoooOOoo, long[] jArr, O0OOoO0OOo... o0OOoO0OOoArr) {
        this.f11617O00ooO00oo = interfaceC1213oOOoooOOoo;
        this.f11624oOOoooOOoo = o0OOoO0OOoArr;
        this.f11623O0o0OO0o0O = interfaceC1213oOOoooOOoo.mo2640oOooOoOooO(new InterfaceC4949O0oo0O0oo0[0]);
        for (int i = 0; i < o0OOoO0OOoArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.f11624oOOoooOOoo[i] = new C4938oOooooOooo(o0OOoO0OOoArr[i], j);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0.oOooOoOooO
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9167oOooOoOooO(O0OOoO0OOo o0OOoO0OOo) {
        ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11620O0Oo0O0Oo0)).mo9167oOooOoOooO(this);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: O00ooťO00ooӂť */
    public long mo9790O00ooO00oo(long j, C4920ooOOoooOOo c4920ooOOoooOOo) {
        O0OOoO0OOo[] o0OOoO0OOoArr = this.f11622O0o00O0o00;
        return (o0OOoO0OOoArr.length > 0 ? o0OOoO0OOoArr[0] : this.f11624oOOoooOOoo[0]).mo9790O00ooO00oo(j, c4920ooOOoooOOo);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void mo9791O0O0oO0O0o(O0OOoO0OOo.oOooOoOooO oooooooooo, long j) {
        this.f11620O0Oo0O0Oo0 = oooooooooo;
        Collections.addAll(this.f11618O0O0oO0O0o, this.f11624oOOoooOOoo);
        for (O0OOoO0OOo o0OOoO0OOo : this.f11624oOOoooOOoo) {
            o0OOoO0OOo.mo9791O0O0oO0O0o(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean continueLoading(long j) {
        if (this.f11618O0O0oO0O0o.isEmpty()) {
            return this.f11623O0o0OO0o0O.continueLoading(j);
        }
        int size = this.f11618O0O0oO0O0o.size();
        for (int i = 0; i < size; i++) {
            ((O0OOoO0OOo) this.f11618O0O0oO0O0o.get(i)).continueLoading(j);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public void discardBuffer(long j, boolean z) {
        for (O0OOoO0OOo o0OOoO0OOo : this.f11622O0o00O0o00) {
            o0OOoO0OOo.discardBuffer(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public long getBufferedPositionUs() {
        return this.f11623O0o0OO0o0O.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public long getNextLoadPositionUs() {
        return this.f11623O0o0OO0o0O.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public Ooo00Ooo00 getTrackGroups() {
        return (Ooo00Ooo00) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11621O0OooO0Ooo);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public boolean isLoading() {
        return this.f11623O0o0OO0o0O.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public void maybeThrowPrepareError() {
        for (O0OOoO0OOo o0OOoO0OOo : this.f11624oOOoooOOoo) {
            o0OOoO0OOo.maybeThrowPrepareError();
        }
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo.oOooOoOooO
    /* renamed from: oOOooşoOOooವş */
    public void mo9161oOOoooOOoo(O0OOoO0OOo o0OOoO0OOo) {
        this.f11618O0O0oO0O0o.remove(o0OOoO0OOo);
        if (!this.f11618O0O0oO0O0o.isEmpty()) {
            return;
        }
        int i = 0;
        for (O0OOoO0OOo o0OOoO0OOo2 : this.f11624oOOoooOOoo) {
            i += o0OOoO0OOo2.getTrackGroups().f3322oOOoooOOoo;
        }
        OoOoOOoOoO[] ooOoOOoOoOArr = new OoOoOOoOoO[i];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            O0OOoO0OOo[] o0OOoO0OOoArr = this.f11624oOOoooOOoo;
            if (i2 >= o0OOoO0OOoArr.length) {
                this.f11621O0OooO0Ooo = new Ooo00Ooo00(ooOoOOoOoOArr);
                ((O0OOoO0OOo.oOooOoOooO) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f11620O0Oo0O0Oo0)).mo9161oOOoooOOoo(this);
                return;
            }
            Ooo00Ooo00 trackGroups = o0OOoO0OOoArr[i2].getTrackGroups();
            int i4 = trackGroups.f3322oOOoooOOoo;
            int i5 = 0;
            while (i5 < i4) {
                OoOoOOoOoO ooOoOOoOoOM2675oOooooOooo = trackGroups.m2675oOooooOooo(i5);
                OoOoOOoOoO ooOoOOoOoOM2671oOooooOooo = ooOoOOoOoOM2675oOooooOooo.m2671oOooooOooo(i2 + ":" + ooOoOOoOoOM2675oOooooOooo.f3312O000oO000o);
                this.f11619O0OOoO0OOo.put(ooOoOOoOoOM2671oOooooOooo, ooOoOOoOoOM2675oOooooOooo);
                ooOoOOoOoOArr[i3] = ooOoOOoOoOM2671oOooooOooo;
                i5++;
                i3++;
            }
            i2++;
        }
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    /* renamed from: oOoOŞoOoO๓Ş */
    public long mo9798oOoOoOoO(O0ooO0oo[] o0ooO0ooArr, boolean[] zArr, InterfaceC1210OoO0OoO0[] interfaceC1210OoO0OoO0Arr, boolean[] zArr2, long j) {
        int[] iArr = new int[o0ooO0ooArr.length];
        int[] iArr2 = new int[o0ooO0ooArr.length];
        int i = 0;
        for (int i2 = 0; i2 < o0ooO0ooArr.length; i2++) {
            InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0 = interfaceC1210OoO0OoO0Arr[i2];
            Integer num = interfaceC1210OoO0OoO0 == null ? null : (Integer) this.f11616O000oO000o.get(interfaceC1210OoO0OoO0);
            iArr[i2] = num == null ? -1 : num.intValue();
            O0ooO0oo o0ooO0oo = o0ooO0ooArr[i2];
            if (o0ooO0oo != null) {
                String str = o0ooO0oo.getTrackGroup().f3312O000oO000o;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i2] = -1;
            }
        }
        this.f11616O000oO000o.clear();
        int length = o0ooO0ooArr.length;
        InterfaceC1210OoO0OoO0[] interfaceC1210OoO0OoO0Arr2 = new InterfaceC1210OoO0OoO0[length];
        InterfaceC1210OoO0OoO0[] interfaceC1210OoO0OoO0Arr3 = new InterfaceC1210OoO0OoO0[o0ooO0ooArr.length];
        O0ooO0oo[] o0ooO0ooArr2 = new O0ooO0oo[o0ooO0ooArr.length];
        ArrayList arrayList = new ArrayList(this.f11624oOOoooOOoo.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.f11624oOOoooOOoo.length) {
            for (int i4 = i; i4 < o0ooO0ooArr.length; i4++) {
                interfaceC1210OoO0OoO0Arr3[i4] = iArr[i4] == i3 ? interfaceC1210OoO0OoO0Arr[i4] : null;
                if (iArr2[i4] == i3) {
                    O0ooO0oo o0ooO0oo2 = (O0ooO0oo) AbstractC6466oOooOoOooO.m17693O000oO000o(o0ooO0ooArr[i4]);
                    o0ooO0ooArr2[i4] = new oOooOoOooO(o0ooO0oo2, (OoOoOOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o((OoOoOOoOoO) this.f11619O0OOoO0OOo.get(o0ooO0oo2.getTrackGroup())));
                } else {
                    o0ooO0ooArr2[i4] = null;
                }
            }
            int i5 = i3;
            long jMo9798oOoOoOoO = this.f11624oOOoooOOoo[i3].mo9798oOoOoOoO(o0ooO0ooArr2, zArr, interfaceC1210OoO0OoO0Arr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jMo9798oOoOoOoO;
            } else if (jMo9798oOoOoOoO != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < o0ooO0ooArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO02 = (InterfaceC1210OoO0OoO0) AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC1210OoO0OoO0Arr3[i6]);
                    interfaceC1210OoO0OoO0Arr2[i6] = interfaceC1210OoO0OoO0Arr3[i6];
                    this.f11616O000oO000o.put(interfaceC1210OoO0OoO02, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(interfaceC1210OoO0OoO0Arr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(this.f11624oOOoooOOoo[i5]);
            }
            i3 = i5 + 1;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(interfaceC1210OoO0OoO0Arr2, i7, interfaceC1210OoO0OoO0Arr, i7, length);
        O0OOoO0OOo[] o0OOoO0OOoArr = (O0OOoO0OOo[]) arrayList.toArray(new O0OOoO0OOo[i7]);
        this.f11622O0o00O0o00 = o0OOoO0OOoArr;
        this.f11623O0o0OO0o0O = this.f11617O00ooO00oo.mo2640oOooOoOooO(o0OOoO0OOoArr);
        return j2;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public O0OOoO0OOo m9845oOooooOooo(int i) {
        O0OOoO0OOo o0OOoO0OOo = this.f11624oOOoooOOoo[i];
        return o0OOoO0OOo instanceof C4938oOooooOooo ? ((C4938oOooooOooo) o0OOoO0OOo).f11631oOOoooOOoo : o0OOoO0OOo;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public long readDiscontinuity() {
        long j = -9223372036854775807L;
        for (O0OOoO0OOo o0OOoO0OOo : this.f11622O0o00O0o00) {
            long discontinuity = o0OOoO0OOo.readDiscontinuity();
            if (discontinuity == -9223372036854775807L) {
                if (j != -9223372036854775807L && o0OOoO0OOo.seekToUs(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (O0OOoO0OOo o0OOoO0OOo2 : this.f11622O0o00O0o00) {
                    if (o0OOoO0OOo2 == o0OOoO0OOo) {
                        break;
                    }
                    if (o0OOoO0OOo2.seekToUs(discontinuity) != discontinuity) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = discontinuity;
            } else if (discontinuity != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo, com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0
    public void reevaluateBuffer(long j) {
        this.f11623O0o0OO0o0O.reevaluateBuffer(j);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo
    public long seekToUs(long j) {
        long jSeekToUs = this.f11622O0o00O0o00[0].seekToUs(j);
        int i = 1;
        while (true) {
            O0OOoO0OOo[] o0OOoO0OOoArr = this.f11622O0o00O0o00;
            if (i >= o0OOoO0OOoArr.length) {
                return jSeekToUs;
            }
            if (o0OOoO0OOoArr[i].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }
}
