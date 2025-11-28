package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import com.google.common.collect.AbstractC5199OoOooOoOoo;
import com.google.common.collect.OoOoOOoOoO;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p120Oo0oOo0o.AbstractC1200O0o0oO0o0o;
import p120Oo0oOo0o.InterfaceC1213oOOoooOOoo;
import p120Oo0oOo0o.O000oO000o;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.InterfaceC6376oOooooOooo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public final class MergingMediaSource extends AbstractC4954oOoOoOoO {

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static final C4863o0ooOo0ooO f11570OOoOOOoO = new C4863o0ooOo0ooO.oOoOoOoO().m9338oOOoooOOoo("MergingMediaSource").m9340oOooOoOooO();

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final boolean f11571O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final boolean f11572O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final O0Oo0O0Oo0[] f11573O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final AbstractC4930oooooooooo[] f11574O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final ArrayList f11575O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final InterfaceC1213oOOoooOOoo f11576O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final Map f11577O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public int f11578O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final OoOoOOoOoO f11579O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public long[][] f11580OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public IllegalMergeException f11581OOo0OOo0;

    public static final class IllegalMergeException extends IOException {
        public final int reason;

        public IllegalMergeException(int i) {
            this.reason = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.MergingMediaSource$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends AbstractC1200O0o0oO0o0o {

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public final long[] f11582O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final long[] f11583O0o00O0o00;

        public oOooOoOooO(AbstractC4930oooooooooo abstractC4930oooooooooo, Map map) {
            super(abstractC4930oooooooooo);
            int iMo2651OOOoOOOo = abstractC4930oooooooooo.mo2651OOOoOOOo();
            this.f11583O0o00O0o00 = new long[abstractC4930oooooooooo.mo2651OOOoOOOo()];
            AbstractC4930oooooooooo.oOOoooOOoo oooooooooo = new AbstractC4930oooooooooo.oOOoooOOoo();
            for (int i = 0; i < iMo2651OOOoOOOo; i++) {
                this.f11583O0o00O0o00[i] = abstractC4930oooooooooo.m9722O0ooO0oo(i, oooooooooo).f11528O0oo0O0oo0;
            }
            int iMo2647O0o0oO0o0o = abstractC4930oooooooooo.mo2647O0o0oO0o0o();
            this.f11582O0OooO0Ooo = new long[iMo2647O0o0oO0o0o];
            AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo = new AbstractC4930oooooooooo.C4932oOooooOooo();
            for (int i2 = 0; i2 < iMo2647O0o0oO0o0o; i2++) {
                abstractC4930oooooooooo.mo2646O0o00O0o00(i2, c4932oOooooOooo, true);
                long jLongValue = ((Long) AbstractC6466oOooOoOooO.m17693O000oO000o((Long) map.get(c4932oOooooOooo.f11543O000oO000o))).longValue();
                long[] jArr = this.f11582O0OooO0Ooo;
                jLongValue = jLongValue == Long.MIN_VALUE ? c4932oOooooOooo.f11545O0O0oO0O0o : jLongValue;
                jArr[i2] = jLongValue;
                long j = c4932oOooooOooo.f11545O0O0oO0O0o;
                if (j != -9223372036854775807L) {
                    long[] jArr2 = this.f11583O0o00O0o00;
                    int i3 = c4932oOooooOooo.f11544O00ooO00oo;
                    jArr2[i3] = jArr2[i3] - (j - jLongValue);
                }
            }
        }

        @Override // p120Oo0oOo0o.AbstractC1200O0o0oO0o0o, com.google.android.exoplayer2.AbstractC4930oooooooooo
        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public AbstractC4930oooooooooo.C4932oOooooOooo mo2646O0o00O0o00(int i, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo, boolean z) {
            super.mo2646O0o00O0o00(i, c4932oOooooOooo, z);
            c4932oOooooOooo.f11545O0O0oO0O0o = this.f11582O0OooO0Ooo[i];
            return c4932oOooooOooo;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        @Override // p120Oo0oOo0o.AbstractC1200O0o0oO0o0o, com.google.android.exoplayer2.AbstractC4930oooooooooo
        /* renamed from: O0oooŷO0oooـŷ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.android.exoplayer2.AbstractC4930oooooooooo.oOOoooOOoo mo2650O0oooO0ooo(int r5, com.google.android.exoplayer2.AbstractC4930oooooooooo.oOOoooOOoo r6, long r7) {
            /*
                r4 = this;
                super.mo2650O0oooO0ooo(r5, r6, r7)
                long[] r7 = r4.f11583O0o00O0o00
                r0 = r7[r5]
                r6.f11528O0oo0O0oo0 = r0
                r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r5 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r5 == 0) goto L1e
                long r2 = r6.f11527O0oOoO0oOo
                int r5 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
                if (r5 != 0) goto L19
                goto L1e
            L19:
                long r7 = java.lang.Math.min(r2, r0)
                goto L20
            L1e:
                long r7 = r6.f11527O0oOoO0oOo
            L20:
                r6.f11527O0oOoO0oOo = r7
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.MergingMediaSource.oOooOoOooO.mo2650O0oooO0ooo(int, com.google.android.exoplayer2.oooooȐoooooງȐ$oOOooşoOOooವş, long):com.google.android.exoplayer2.oooooȐoooooງȐ$oOOooşoOOooವş");
        }
    }

    public MergingMediaSource(O0Oo0O0Oo0... o0Oo0O0Oo0Arr) {
        this(false, o0Oo0O0Oo0Arr);
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: O000oŠO000o͗Š */
    public void mo9772O000oO000o(O0OOoO0OOo o0OOoO0OOo) {
        if (this.f11572O0o0OO0o0O) {
            C4957oOooooOooo c4957oOooooOooo = (C4957oOooooOooo) o0OOoO0OOo;
            Iterator it = this.f11579O0ooO0oo.mo10755oOooOoOooO().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((C4957oOooooOooo) entry.getValue()).equals(c4957oOooooOooo)) {
                    this.f11579O0ooO0oo.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            o0OOoO0OOo = c4957oOooooOooo.f11840oOOoooOOoo;
        }
        O0o00O0o00 o0o00O0o00 = (O0o00O0o00) o0OOoO0OOo;
        int i = 0;
        while (true) {
            O0Oo0O0Oo0[] o0Oo0O0Oo0Arr = this.f11573O0o0oO0o0o;
            if (i >= o0Oo0O0Oo0Arr.length) {
                return;
            }
            o0Oo0O0Oo0Arr[i].mo9772O000oO000o(o0o00O0o00.m9845oOooooOooo(i));
            i++;
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO, com.google.android.exoplayer2.source.AbstractC4956oOooOoOooO
    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void mo9778OOOoOOOo(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        super.mo9778OOOoOOOo(interfaceC6373Oo0OoOo0Oo);
        for (int i = 0; i < this.f11573O0o0oO0o0o.length; i++) {
            m10008OoO0OoO0(Integer.valueOf(i), this.f11573O0o0oO0o0o[i]);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO, com.google.android.exoplayer2.source.AbstractC4956oOooOoOooO
    /* renamed from: OOoOŽOOoOࣗŽ */
    public void mo9773OOoOOOoO() {
        super.mo9773OOoOOOoO();
        Arrays.fill(this.f11574O0oO0O0oO0, (Object) null);
        this.f11578O0oooO0ooo = -1;
        this.f11581OOo0OOo0 = null;
        this.f11575O0oOOO0oOO.clear();
        Collections.addAll(this.f11575O0oOOO0oOO, this.f11573O0o0oO0o0o);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO
    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public O0Oo0O0Oo0.C4936oOooooOooo mo9779Oo0OOOo0OO(Integer num, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        if (num.intValue() == 0) {
            return c4936oOooooOooo;
        }
        return null;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final void m9782OoO0oOoO0o() {
        AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo = new AbstractC4930oooooooooo.C4932oOooooOooo();
        for (int i = 0; i < this.f11578O0oooO0ooo; i++) {
            long j = -this.f11574O0oO0O0oO0[0].m9719O0OooO0Ooo(i, c4932oOooooOooo).m9749O0oo0O0oo0();
            int i2 = 1;
            while (true) {
                AbstractC4930oooooooooo[] abstractC4930ooooooooooArr = this.f11574O0oO0O0oO0;
                if (i2 < abstractC4930ooooooooooArr.length) {
                    this.f11580OOOoOOOo[i][i2] = j - (-abstractC4930ooooooooooArr[i2].m9719O0OooO0Ooo(i, c4932oOooooOooo).m9749O0oo0O0oo0());
                    i2++;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO
    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9780Oo0oOOo0oO(Integer num, O0Oo0O0Oo0 o0Oo0O0Oo0, AbstractC4930oooooooooo abstractC4930oooooooooo) {
        if (this.f11581OOo0OOo0 != null) {
            return;
        }
        if (this.f11578O0oooO0ooo == -1) {
            this.f11578O0oooO0ooo = abstractC4930oooooooooo.mo2647O0o0oO0o0o();
        } else if (abstractC4930oooooooooo.mo2647O0o0oO0o0o() != this.f11578O0oooO0ooo) {
            this.f11581OOo0OOo0 = new IllegalMergeException(0);
            return;
        }
        if (this.f11580OOOoOOOo.length == 0) {
            this.f11580OOOoOOOo = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f11578O0oooO0ooo, this.f11574O0oO0O0oO0.length);
        }
        this.f11575O0oOOO0oOO.remove(o0Oo0O0Oo0);
        this.f11574O0oO0O0oO0[num.intValue()] = abstractC4930oooooooooo;
        if (this.f11575O0oOOO0oOO.isEmpty()) {
            if (this.f11571O0o00O0o00) {
                m9782OoO0oOoO0o();
            }
            AbstractC4930oooooooooo oooooooooo = this.f11574O0oO0O0oO0[0];
            if (this.f11572O0o0OO0o0O) {
                m9784OoOoOoOo();
                oooooooooo = new oOooOoOooO(oooooooooo, this.f11577O0oo0O0oo0);
            }
            m10017OOo0OOo0(oooooooooo);
        }
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final void m9784OoOoOoOo() {
        AbstractC4930oooooooooo[] abstractC4930ooooooooooArr;
        AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo = new AbstractC4930oooooooooo.C4932oOooooOooo();
        for (int i = 0; i < this.f11578O0oooO0ooo; i++) {
            int i2 = 0;
            long j = Long.MIN_VALUE;
            while (true) {
                abstractC4930ooooooooooArr = this.f11574O0oO0O0oO0;
                if (i2 >= abstractC4930ooooooooooArr.length) {
                    break;
                }
                long jM9745O0o0oO0o0o = abstractC4930ooooooooooArr[i2].m9719O0OooO0Ooo(i, c4932oOooooOooo).m9745O0o0oO0o0o();
                if (jM9745O0o0oO0o0o != -9223372036854775807L) {
                    long j2 = jM9745O0o0oO0o0o + this.f11580OOOoOOOo[i][i2];
                    if (j == Long.MIN_VALUE || j2 < j) {
                        j = j2;
                    }
                }
                i2++;
            }
            Object objMo2649O0oo0O0oo0 = abstractC4930ooooooooooArr[0].mo2649O0oo0O0oo0(i);
            this.f11577O0oo0O0oo0.put(objMo2649O0oo0O0oo0, Long.valueOf(j));
            Iterator it = this.f11579O0ooO0oo.get(objMo2649O0oo0O0oo0).iterator();
            while (it.hasNext()) {
                ((C4957oOooooOooo) it.next()).m10022O0o00O0o00(0L, j);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    public C4863o0ooOo0ooO getMediaItem() {
        O0Oo0O0Oo0[] o0Oo0O0Oo0Arr = this.f11573O0o0oO0o0o;
        return o0Oo0O0Oo0Arr.length > 0 ? o0Oo0O0Oo0Arr[0].getMediaItem() : f11570OOoOOOoO;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC4954oOoOoOoO, com.google.android.exoplayer2.source.O0Oo0O0Oo0
    public void maybeThrowSourceInfoRefreshError() throws IllegalMergeException {
        IllegalMergeException illegalMergeException = this.f11581OOo0OOo0;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0
    /* renamed from: oOoOŞoOoO๓Ş */
    public O0OOoO0OOo mo9776oOoOoOoO(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, InterfaceC6376oOooooOooo interfaceC6376oOooooOooo, long j) {
        int length = this.f11573O0o0oO0o0o.length;
        O0OOoO0OOo[] o0OOoO0OOoArr = new O0OOoO0OOo[length];
        int iMo2643O00ooO00oo = this.f11574O0oO0O0oO0[0].mo2643O00ooO00oo(c4936oOooooOooo.f3259oOooOoOooO);
        for (int i = 0; i < length; i++) {
            o0OOoO0OOoArr[i] = this.f11573O0o0oO0o0o[i].mo9776oOoOoOoO(c4936oOooooOooo.m9824oOoOoOoO(this.f11574O0oO0O0oO0[i].mo2649O0oo0O0oo0(iMo2643O00ooO00oo)), interfaceC6376oOooooOooo, j - this.f11580OOOoOOOo[iMo2643O00ooO00oo][i]);
        }
        O0o00O0o00 o0o00O0o00 = new O0o00O0o00(this.f11576O0oOoO0oOo, this.f11580OOOoOOOo[iMo2643O00ooO00oo], o0OOoO0OOoArr);
        if (!this.f11572O0o0OO0o0O) {
            return o0o00O0o00;
        }
        C4957oOooooOooo c4957oOooooOooo = new C4957oOooooOooo(o0o00O0o00, true, 0L, ((Long) AbstractC6466oOooOoOooO.m17693O000oO000o((Long) this.f11577O0oo0O0oo0.get(c4936oOooooOooo.f3259oOooOoOooO))).longValue());
        this.f11579O0ooO0oo.put(c4936oOooooOooo.f3259oOooOoOooO, c4957oOooooOooo);
        return c4957oOooooOooo;
    }

    public MergingMediaSource(boolean z, O0Oo0O0Oo0... o0Oo0O0Oo0Arr) {
        this(z, false, o0Oo0O0Oo0Arr);
    }

    public MergingMediaSource(boolean z, boolean z2, O0Oo0O0Oo0... o0Oo0O0Oo0Arr) {
        this(z, z2, new O000oO000o(), o0Oo0O0Oo0Arr);
    }

    public MergingMediaSource(boolean z, boolean z2, InterfaceC1213oOOoooOOoo interfaceC1213oOOoooOOoo, O0Oo0O0Oo0... o0Oo0O0Oo0Arr) {
        this.f11571O0o00O0o00 = z;
        this.f11572O0o0OO0o0O = z2;
        this.f11573O0o0oO0o0o = o0Oo0O0Oo0Arr;
        this.f11576O0oOoO0oOo = interfaceC1213oOOoooOOoo;
        this.f11575O0oOOO0oOO = new ArrayList(Arrays.asList(o0Oo0O0Oo0Arr));
        this.f11578O0oooO0ooo = -1;
        this.f11574O0oO0O0oO0 = new AbstractC4930oooooooooo[o0Oo0O0Oo0Arr.length];
        this.f11580OOOoOOOo = new long[0][];
        this.f11577O0oo0O0oo0 = new HashMap();
        this.f11579O0ooO0oo = AbstractC5199OoOooOoOoo.m11005oOooOoOooO().m11008oOooOoOooO().mo11010O000oO000o();
    }
}
