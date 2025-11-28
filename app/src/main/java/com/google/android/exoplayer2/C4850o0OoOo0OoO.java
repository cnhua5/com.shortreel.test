package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.exoplayer.MediaPeriodQueue;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4781O0oO0O0oO0;
import com.google.android.exoplayer2.C4863o0ooOo0ooO;
import com.google.android.exoplayer2.C4890oOoOOoOoOO;
import com.google.android.exoplayer2.C4912oo0o0oo0o0;
import com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.oOooOoOooO;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.O0OOoO0OOo;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.common.base.InterfaceC5165OOoOOOoO;
import com.google.common.collect.AbstractC5219o00Ooo00Oo;
import com.google.common.collect.Oo00oOo00o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p027O0o0O0o0.InterfaceC0936oOooOoOooO;
import p084OOoO0OOoO0.C1114O0oOoO0oOo;
import p110Oo0OOo0O.AbstractC1178Oo0oOOo0oO;
import p110Oo0OOo0O.C1179OoO0OoO0;
import p110Oo0OOo0O.O0ooO0oo;
import p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o;
import p120Oo0oOo0o.InterfaceC1210OoO0OoO0;
import p120Oo0oOo0o.Ooo00Ooo00;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.InterfaceC6442O0o0oO0o0o;

/* renamed from: com.google.android.exoplayer2.o0OoOƺo0OoOပƺ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4850o0OoOo0OoO implements Handler.Callback, O0OOoO0OOo.oOooOoOooO, AbstractC1178Oo0oOOo0oO.oOooOoOooO, C4890oOoOOoOoOO.oOOoooOOoo, C4781O0oO0O0oO0.oOooOoOooO, C4912oo0o0oo0o0.oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final Set f10802O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final InterfaceC4922ooOo0ooOo0[] f10803O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final AbstractC1178Oo0oOOo0oO f10804O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final C1179OoO0OoO0 f10805O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InterfaceC4862o0oo0o0oo0 f10806O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final p211o0Ooo0Oo.oOOoooOOoo f10807O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final InterfaceC6442O0o0oO0o0o f10808O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final HandlerThread f10809O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final Looper f10810O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final AbstractC4930oooooooooo.oOOoooOOoo f10811O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final AbstractC4930oooooooooo.C4932oOooooOooo f10812O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final long f10813O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean f10814O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final ArrayList f10815O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final C4781O0oO0O0oO0 f10816O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final p232o0ooo0oo.O000oO000o f10817OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final O00ooO00oo f10818OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final oO0ooO0o f10819OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final C4890oOoOOoOoOO f10820Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final InterfaceC4860o0oOOo0oOO f10821Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final long f10822Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public C4920ooOOoooOOo f10823Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public C4904oo00Ooo00O f10824Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public boolean f10825OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public boolean f10826OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public O000oO000o f10827OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public boolean f10828OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public boolean f10829OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public int f10830OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public boolean f10831OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public boolean f10832Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public boolean f10833Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public boolean f10834Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public boolean f10835OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public int f10836Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public int f10837OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public long f10838OooooOoooo;

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public O0OOoO0OOo f10839OoooOooo;

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public boolean f10840o0000o0000;

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public long f10841o000Oo000O;

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public long f10842o000oo000o = -9223372036854775807L;

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public ExoPlaybackException f10843o000o000;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final InterfaceC4918ooO0oooO0o[] f10844oOOoooOOoo;

    /* renamed from: com.google.android.exoplayer2.o0OoOƺo0OoOပƺ$O000oŠO000o͗Š, reason: invalid class name */
    public static final class O000oO000o {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f10845O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public boolean f10846O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public int f10847O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f10848oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public int f10849oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f10850oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public C4904oo00Ooo00O f10851oOooooOooo;

        public O000oO000o(C4904oo00Ooo00O c4904oo00Ooo00O) {
            this.f10851oOooooOooo = c4904oo00Ooo00O;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m9187O000oO000o(int i) {
            if (this.f10848oOOoooOOoo && this.f10845O000oO000o != 5) {
                AbstractC6466oOooOoOooO.m17701oOooOoOooO(i == 5);
                return;
            }
            this.f10850oOooOoOooO = true;
            this.f10848oOOoooOOoo = true;
            this.f10845O000oO000o = i;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void m9188oOOoooOOoo(C4904oo00Ooo00O c4904oo00Ooo00O) {
            this.f10850oOooOoOooO |= this.f10851oOooooOooo != c4904oo00Ooo00O;
            this.f10851oOooooOooo = c4904oo00Ooo00O;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m9189oOoOoOoO(int i) {
            this.f10850oOooOoOooO = true;
            this.f10846O00ooO00oo = true;
            this.f10847O0O0oO0O0o = i;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m9190oOooooOooo(int i) {
            this.f10850oOooOoOooO |= i > 0;
            this.f10849oOoOoOoO += i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.o0OoOƺo0OoOပƺ$O00ooťO00ooӂť, reason: invalid class name */
    public interface O00ooO00oo {
        /* renamed from: oOooOęoOooOၑę */
        void mo8354oOooOoOooO(O000oO000o o000oO000o);
    }

    /* renamed from: com.google.android.exoplayer2.o0OoOƺo0OoOပƺ$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public static final class O0O0oO0O0o {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final boolean f10852O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final boolean f10853O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final boolean f10854oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f10855oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final O0Oo0O0Oo0.C4936oOooooOooo f10856oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f10857oOooooOooo;

        public O0O0oO0O0o(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f10856oOooOoOooO = c4936oOooooOooo;
            this.f10857oOooooOooo = j;
            this.f10855oOoOoOoO = j2;
            this.f10854oOOoooOOoo = z;
            this.f10852O000oO000o = z2;
            this.f10853O00ooO00oo = z3;
        }
    }

    /* renamed from: com.google.android.exoplayer2.o0OoOƺo0OoOပƺ$O0OOoŨO0OOoચŨ, reason: invalid class name */
    public static final class O0OOoO0OOo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final long f10858oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final AbstractC4930oooooooooo f10859oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final int f10860oOooooOooo;

        public O0OOoO0OOo(AbstractC4930oooooooooo abstractC4930oooooooooo, int i, long j) {
            this.f10859oOooOoOooO = abstractC4930oooooooooo;
            this.f10860oOooooOooo = i;
            this.f10858oOoOoOoO = j;
        }
    }

    /* renamed from: com.google.android.exoplayer2.o0OoOƺo0OoOပƺ$oOOooşoOOooವş, reason: invalid class name */
    public static final class oOOoooOOoo implements Comparable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int f10861O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public long f10862O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public Object f10863O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final C4912oo0o0oo0o0 f10864oOOoooOOoo;

        public oOOoooOOoo(C4912oo0o0oo0o0 c4912oo0o0oo0o0) {
            this.f10864oOOoooOOoo = c4912oo0o0oo0o0;
        }

        @Override // java.lang.Comparable
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(oOOoooOOoo oooooooooo) {
            Object obj = this.f10863O0O0oO0O0o;
            if ((obj == null) != (oooooooooo.f10863O0O0oO0O0o == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.f10861O000oO000o - oooooooooo.f10861O000oO000o;
            return i != 0 ? i : AbstractC6462OooOoOooOo.m17593O0oO0O0oO0(this.f10862O00ooO00oo, oooooooooo.f10862O00ooO00oo);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m9192oOooooOooo(int i, long j, Object obj) {
            this.f10861O000oO000o = i;
            this.f10862O00ooO00oo = j;
            this.f10863O0O0oO0O0o = obj;
        }
    }

    /* renamed from: com.google.android.exoplayer2.o0OoOƺo0OoOပƺ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static class oOoOoOoO {
    }

    /* renamed from: com.google.android.exoplayer2.o0OoOƺo0OoOပƺ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public class C4851oOooOoOooO implements InterfaceC4918ooO0oooO0o.oOooOoOooO {
        public C4851oOooOoOooO() {
        }

        @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o.oOooOoOooO
        public void onSleep() {
            C4850o0OoOo0OoO.this.f10834Ooo0oOoo0o = true;
        }

        @Override // com.google.android.exoplayer2.InterfaceC4918ooO0oooO0o.oOooOoOooO
        public void onWakeup() {
            C4850o0OoOo0OoO.this.f10808O0o00O0o00.sendEmptyMessage(2);
        }
    }

    /* renamed from: com.google.android.exoplayer2.o0OoOƺo0OoOပƺ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4852oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final long f10866oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final int f10867oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final List f10868oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC1209OoO0oOoO0o f10869oOooooOooo;

        public /* synthetic */ C4852oOooooOooo(List list, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o, int i, long j, C4851oOooOoOooO c4851oOooOoOooO) {
            this(list, interfaceC1209OoO0oOoO0o, i, j);
        }

        public C4852oOooooOooo(List list, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o, int i, long j) {
            this.f10868oOooOoOooO = list;
            this.f10869oOooooOooo = interfaceC1209OoO0oOoO0o;
            this.f10867oOoOoOoO = i;
            this.f10866oOOoooOOoo = j;
        }
    }

    public C4850o0OoOo0OoO(InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr, AbstractC1178Oo0oOOo0oO abstractC1178Oo0oOOo0oO, C1179OoO0OoO0 c1179OoO0OoO0, InterfaceC4862o0oo0o0oo0 interfaceC4862o0oo0o0oo0, p211o0Ooo0Oo.oOOoooOOoo oooooooooo, int i, boolean z, InterfaceC0936oOooOoOooO interfaceC0936oOooOoOooO, C4920ooOOoooOOo c4920ooOOoooOOo, InterfaceC4860o0oOOo0oOO interfaceC4860o0oOOo0oOO, long j, boolean z2, Looper looper, p232o0ooo0oo.O000oO000o o000oO000o, O00ooO00oo o00ooO00oo, C0933o0oO0o0oO0 c0933o0oO0o0oO0, Looper looper2) {
        this.f10818OOo0OOo0 = o00ooO00oo;
        this.f10844oOOoooOOoo = interfaceC4918ooO0oooO0oArr;
        this.f10804O0O0oO0O0o = abstractC1178Oo0oOOo0oO;
        this.f10805O0OOoO0OOo = c1179OoO0OoO0;
        this.f10806O0Oo0O0Oo0 = interfaceC4862o0oo0o0oo0;
        this.f10807O0OooO0Ooo = oooooooooo;
        this.f10830OoOooOoOoo = i;
        this.f10832Ooo00Ooo00 = z;
        this.f10823Oo0o0Oo0o0 = c4920ooOOoooOOo;
        this.f10821Oo0OOOo0OO = interfaceC4860o0oOOo0oOO;
        this.f10822Oo0OoOo0Oo = j;
        this.f10841o000Oo000O = j;
        this.f10825OoO0OOoO0O = z2;
        this.f10817OOOoOOOo = o000oO000o;
        this.f10813O0oOoO0oOo = interfaceC4862o0oo0o0oo0.getBackBufferDurationUs();
        this.f10814O0oo0O0oo0 = interfaceC4862o0oo0o0oo0.retainBackBufferFromKeyframe();
        C4904oo00Ooo00O c4904oo00Ooo00OM9630O0OooO0Ooo = C4904oo00Ooo00O.m9630O0OooO0Ooo(c1179OoO0OoO0);
        this.f10824Oo0oOOo0oO = c4904oo00Ooo00OM9630O0OooO0Ooo;
        this.f10827OoO0OoO0 = new O000oO000o(c4904oo00Ooo00OM9630O0OooO0Ooo);
        this.f10803O00ooO00oo = new InterfaceC4922ooOo0ooOo0[interfaceC4918ooO0oooO0oArr.length];
        for (int i2 = 0; i2 < interfaceC4918ooO0oooO0oArr.length; i2++) {
            interfaceC4918ooO0oooO0oArr[i2].mo8293oOOoooOOoo(i2, c0933o0oO0o0oO0);
            this.f10803O00ooO00oo[i2] = interfaceC4918ooO0oooO0oArr[i2].getCapabilities();
        }
        this.f10816O0ooO0oo = new C4781O0oO0O0oO0(this, o000oO000o);
        this.f10815O0oooO0ooo = new ArrayList();
        this.f10802O000oO000o = AbstractC5219o00Ooo00Oo.m11085O0OOoO0OOo();
        this.f10811O0oO0O0oO0 = new AbstractC4930oooooooooo.oOOoooOOoo();
        this.f10812O0oOOO0oOO = new AbstractC4930oooooooooo.C4932oOooooOooo();
        abstractC1178Oo0oOOo0oO.m2507oOooooOooo(this, oooooooooo);
        this.f10840o0000o0000 = true;
        InterfaceC6442O0o0oO0o0o interfaceC6442O0o0oO0o0oCreateHandler = o000oO000o.createHandler(looper, null);
        this.f10819OOoOOOoO = new oO0ooO0o(interfaceC0936oOooOoOooO, interfaceC6442O0o0oO0o0oCreateHandler);
        this.f10820Oo00oOo00o = new C4890oOoOOoOoOO(this, interfaceC0936oOooOoOooO, interfaceC6442O0o0oO0o0oCreateHandler, c0933o0oO0o0oO0);
        if (looper2 != null) {
            this.f10809O0o0OO0o0O = null;
            this.f10810O0o0oO0o0o = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.f10809O0o0OO0o0O = handlerThread;
            handlerThread.start();
            this.f10810O0o0oO0o0o = handlerThread.getLooper();
        }
        this.f10808O0o00O0o00 = o000oO000o.createHandler(this.f10810O0o0oO0o0o, this);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static /* synthetic */ void m9075O000oO000o(C4850o0OoOo0OoO c4850o0OoOo0OoO, C4912oo0o0oo0o0 c4912oo0o0oo0o0) {
        c4850o0OoOo0OoO.getClass();
        try {
            c4850o0OoOo0OoO.m9091O0o00O0o00(c4912oo0o0oo0o0);
        } catch (ExoPlaybackException e) {
            AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static C4857o0o0o0o0[] m9078OOo0OOo0(O0ooO0oo o0ooO0oo) {
        int length = o0ooO0oo != null ? o0ooO0oo.length() : 0;
        C4857o0o0o0o0[] c4857o0o0o0o0Arr = new C4857o0o0o0o0[length];
        for (int i = 0; i < length; i++) {
            c4857o0o0o0o0Arr[i] = o0ooO0oo.getFormat(i);
        }
        return c4857o0o0o0o0Arr;
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public static boolean m9079OooOoOooOo(boolean z, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo, long j2) {
        if (!z && j == j2 && c4936oOooooOooo.f3259oOooOoOooO.equals(c4936oOooooOooo2.f3259oOooOoOooO)) {
            if (c4936oOooooOooo.m2654oOooooOooo() && c4932oOooooOooo.m9752OOOoOOOo(c4936oOooooOooo.f3260oOooooOooo)) {
                return (c4932oOooooOooo.m9743O0o00O0o00(c4936oOooooOooo.f3260oOooooOooo, c4936oOooooOooo.f3258oOoOoOoO) == 4 || c4932oOooooOooo.m9743O0o00O0o00(c4936oOooooOooo.f3260oOooooOooo, c4936oOooooOooo.f3258oOoOoOoO) == 2) ? false : true;
            }
            if (c4936oOooooOooo2.m2654oOooooOooo() && c4932oOooooOooo.m9752OOOoOOOo(c4936oOooooOooo2.f3260oOooooOooo)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public static boolean m9080OoooOOoooO(C4904oo00Ooo00O c4904oo00Ooo00O, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo) {
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = c4904oo00Ooo00O.f11394oOooooOooo;
        AbstractC4930oooooooooo abstractC4930oooooooooo = c4904oo00Ooo00O.f11393oOooOoOooO;
        return abstractC4930oooooooooo.m9723OOo0OOo0() || abstractC4930oooooooooo.mo9498O0o0OO0o0O(c4936oOooooOooo.f3259oOooOoOooO, c4932oOooooOooo).f11547O0Oo0O0Oo0;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public static boolean m9081OoooOooo(InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o) {
        return interfaceC4918ooO0oooO0o.getState() != 0;
    }

    /* renamed from: o0oO0ǁo0oO0Ҋǁ, reason: contains not printable characters */
    public static void m9082o0oO0o0oO0(AbstractC4930oooooooooo abstractC4930oooooooooo, oOOoooOOoo oooooooooo, AbstractC4930oooooooooo.oOOoooOOoo oooooooooo2, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo) {
        int i = abstractC4930oooooooooo.m9722O0ooO0oo(abstractC4930oooooooooo.mo9498O0o0OO0o0O(oooooooooo.f10863O0O0oO0O0o, c4932oOooooOooo).f11544O00ooO00oo, oooooooooo2).f11529O0oooO0ooo;
        Object obj = abstractC4930oooooooooo.mo2646O0o00O0o00(i, c4932oOooooOooo, true).f11543O000oO000o;
        long j = c4932oOooooOooo.f11545O0O0oO0O0o;
        oooooooooo.m9192oOooooOooo(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    /* renamed from: o0oOǂo0oOЪǂ, reason: contains not printable characters */
    public static boolean m9083o0oOo0oO(oOOoooOOoo oooooooooo, AbstractC4930oooooooooo abstractC4930oooooooooo, AbstractC4930oooooooooo abstractC4930oooooooooo2, int i, boolean z, AbstractC4930oooooooooo.oOOoooOOoo oooooooooo2, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo) {
        Object obj = oooooooooo.f10863O0O0oO0O0o;
        if (obj == null) {
            Pair pairM9086o0ooo0oo = m9086o0ooo0oo(abstractC4930oooooooooo, new O0OOoO0OOo(oooooooooo.f10864oOOoooOOoo.m9658O0OOoO0OOo(), oooooooooo.f10864oOOoooOOoo.m9665oOOoooOOoo(), oooooooooo.f10864oOOoooOOoo.m9656O00ooO00oo() == Long.MIN_VALUE ? -9223372036854775807L : AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(oooooooooo.f10864oOOoooOOoo.m9656O00ooO00oo())), false, i, z, oooooooooo2, c4932oOooooOooo);
            if (pairM9086o0ooo0oo == null) {
                return false;
            }
            oooooooooo.m9192oOooooOooo(abstractC4930oooooooooo.mo2643O00ooO00oo(pairM9086o0ooo0oo.first), ((Long) pairM9086o0ooo0oo.second).longValue(), pairM9086o0ooo0oo.first);
            if (oooooooooo.f10864oOOoooOOoo.m9656O00ooO00oo() == Long.MIN_VALUE) {
                m9082o0oO0o0oO0(abstractC4930oooooooooo, oooooooooo, oooooooooo2, c4932oOooooOooo);
            }
            return true;
        }
        int iMo2643O00ooO00oo = abstractC4930oooooooooo.mo2643O00ooO00oo(obj);
        if (iMo2643O00ooO00oo == -1) {
            return false;
        }
        if (oooooooooo.f10864oOOoooOOoo.m9656O00ooO00oo() == Long.MIN_VALUE) {
            m9082o0oO0o0oO0(abstractC4930oooooooooo, oooooooooo, oooooooooo2, c4932oOooooOooo);
            return true;
        }
        oooooooooo.f10861O000oO000o = iMo2643O00ooO00oo;
        abstractC4930oooooooooo2.mo9498O0o0OO0o0O(oooooooooo.f10863O0O0oO0O0o, c4932oOooooOooo);
        if (c4932oOooooOooo.f11547O0Oo0O0Oo0 && abstractC4930oooooooooo2.m9722O0ooO0oo(c4932oOooooOooo.f11544O00ooO00oo, oooooooooo2).f11530O0ooO0oo == abstractC4930oooooooooo2.mo2643O00ooO00oo(oooooooooo.f10863O0O0oO0O0o)) {
            Pair pairM9720O0oO0O0oO0 = abstractC4930oooooooooo.m9720O0oO0O0oO0(oooooooooo2, c4932oOooooOooo, abstractC4930oooooooooo.mo9498O0o0OO0o0O(oooooooooo.f10863O0O0oO0O0o, c4932oOooooOooo).f11544O00ooO00oo, oooooooooo.f10862O00ooO00oo + c4932oOooooOooo.m9749O0oo0O0oo0());
            oooooooooo.m9192oOooooOooo(abstractC4930oooooooooo.mo2643O00ooO00oo(pairM9720O0oO0O0oO0.first), ((Long) pairM9720O0oO0O0oO0.second).longValue(), pairM9720O0oO0O0oO0.first);
        }
        return true;
    }

    /* renamed from: o0oo0ǅo0oo0࣪ǅ, reason: contains not printable characters */
    public static O0O0oO0O0o m9084o0oo0o0oo0(AbstractC4930oooooooooo abstractC4930oooooooooo, C4904oo00Ooo00O c4904oo00Ooo00O, O0OOoO0OOo o0OOoO0OOo, oO0ooO0o oo0ooo0o, int i, boolean z, AbstractC4930oooooooooo.oOOoooOOoo oooooooooo, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo) {
        long j;
        long jLongValue;
        int iMo2642O000oO000o;
        boolean z2;
        boolean z3;
        boolean z4;
        int iMo2642O000oO000o2;
        boolean z5;
        AbstractC4930oooooooooo abstractC4930oooooooooo2;
        AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo2;
        long j2;
        int i2;
        boolean z6;
        boolean z7;
        boolean z8;
        if (abstractC4930oooooooooo.m9723OOo0OOo0()) {
            return new O0O0oO0O0o(C4904oo00Ooo00O.m9631O0o00O0o00(), 0L, -9223372036854775807L, false, true, false);
        }
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = c4904oo00Ooo00O.f11394oOooooOooo;
        Object obj = c4936oOooooOooo.f3259oOooOoOooO;
        boolean zM9080OoooOOoooO = m9080OoooOOoooO(c4904oo00Ooo00O, c4932oOooooOooo);
        long j3 = (c4904oo00Ooo00O.f11394oOooooOooo.m2654oOooooOooo() || zM9080OoooOOoooO) ? c4904oo00Ooo00O.f11392oOoOoOoO : c4904oo00Ooo00O.f11390O0ooO0oo;
        boolean z9 = false;
        if (o0OOoO0OOo != null) {
            Pair pairM9086o0ooo0oo = m9086o0ooo0oo(abstractC4930oooooooooo, o0OOoO0OOo, true, i, z, oooooooooo, c4932oOooooOooo);
            if (pairM9086o0ooo0oo == null) {
                iMo2642O000oO000o = abstractC4930oooooooooo.mo2642O000oO000o(z);
                jLongValue = j3;
                j = -9223372036854775807L;
                z6 = false;
                z7 = false;
                z8 = true;
            } else {
                if (o0OOoO0OOo.f10858oOoOoOoO == -9223372036854775807L) {
                    iMo2642O000oO000o = abstractC4930oooooooooo.mo9498O0o0OO0o0O(pairM9086o0ooo0oo.first, c4932oOooooOooo).f11544O00ooO00oo;
                    jLongValue = j3;
                    z6 = false;
                } else {
                    obj = pairM9086o0ooo0oo.first;
                    jLongValue = ((Long) pairM9086o0ooo0oo.second).longValue();
                    iMo2642O000oO000o = -1;
                    z6 = true;
                }
                j = -9223372036854775807L;
                z7 = c4904oo00Ooo00O.f11377O000oO000o == 4;
                z8 = false;
            }
            z4 = z6;
            z2 = z7;
            z3 = z8;
        } else {
            j = -9223372036854775807L;
            if (c4904oo00Ooo00O.f11393oOooOoOooO.m9723OOo0OOo0()) {
                iMo2642O000oO000o = abstractC4930oooooooooo.mo2642O000oO000o(z);
            } else if (abstractC4930oooooooooo.mo2643O00ooO00oo(obj) == -1) {
                Object objM9085o0ooOo0ooO = m9085o0ooOo0ooO(oooooooooo, c4932oOooooOooo, i, z, obj, c4904oo00Ooo00O.f11393oOooOoOooO, abstractC4930oooooooooo);
                if (objM9085o0ooOo0ooO == null) {
                    iMo2642O000oO000o2 = abstractC4930oooooooooo.mo2642O000oO000o(z);
                    z5 = true;
                } else {
                    iMo2642O000oO000o2 = abstractC4930oooooooooo.mo9498O0o0OO0o0O(objM9085o0ooOo0ooO, c4932oOooooOooo).f11544O00ooO00oo;
                    z5 = false;
                }
                iMo2642O000oO000o = iMo2642O000oO000o2;
                obj = obj;
                jLongValue = j3;
                z3 = z5;
                z2 = false;
                z4 = false;
            } else if (j3 == -9223372036854775807L) {
                iMo2642O000oO000o = abstractC4930oooooooooo.mo9498O0o0OO0o0O(obj, c4932oOooooOooo).f11544O00ooO00oo;
                obj = obj;
            } else if (zM9080OoooOOoooO) {
                c4904oo00Ooo00O.f11393oOooOoOooO.mo9498O0o0OO0o0O(c4936oOooooOooo.f3259oOooOoOooO, c4932oOooooOooo);
                if (c4904oo00Ooo00O.f11393oOooOoOooO.m9722O0ooO0oo(c4932oOooooOooo.f11544O00ooO00oo, oooooooooo).f11530O0ooO0oo == c4904oo00Ooo00O.f11393oOooOoOooO.mo2643O00ooO00oo(c4936oOooooOooo.f3259oOooOoOooO)) {
                    Pair pairM9720O0oO0O0oO0 = abstractC4930oooooooooo.m9720O0oO0O0oO0(oooooooooo, c4932oOooooOooo, abstractC4930oooooooooo.mo9498O0o0OO0o0O(obj, c4932oOooooOooo).f11544O00ooO00oo, c4932oOooooOooo.m9749O0oo0O0oo0() + j3);
                    obj = pairM9720O0oO0O0oO0.first;
                    jLongValue = ((Long) pairM9720O0oO0O0oO0.second).longValue();
                } else {
                    obj = obj;
                    jLongValue = j3;
                }
                iMo2642O000oO000o = -1;
                z2 = false;
                z3 = false;
                z4 = true;
            } else {
                obj = obj;
                jLongValue = j3;
                iMo2642O000oO000o = -1;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            jLongValue = j3;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if (iMo2642O000oO000o != -1) {
            abstractC4930oooooooooo2 = abstractC4930oooooooooo;
            Pair pairM9720O0oO0O0oO02 = abstractC4930oooooooooo2.m9720O0oO0O0oO0(oooooooooo, c4932oOooooOooo, iMo2642O000oO000o, -9223372036854775807L);
            c4932oOooooOooo2 = c4932oOooooOooo;
            obj = pairM9720O0oO0O0oO02.first;
            jLongValue = ((Long) pairM9720O0oO0O0oO02.second).longValue();
            j2 = j;
        } else {
            abstractC4930oooooooooo2 = abstractC4930oooooooooo;
            c4932oOooooOooo2 = c4932oOooooOooo;
            j2 = jLongValue;
        }
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOoooM9442Oo0oOOo0oO = oo0ooo0o.m9442Oo0oOOo0oO(abstractC4930oooooooooo2, obj, jLongValue);
        int i3 = c4936oOooooOoooM9442Oo0oOOo0oO.f3256O000oO000o;
        boolean z10 = i3 == -1 || ((i2 = c4936oOooooOooo.f3256O000oO000o) != -1 && i3 >= i2);
        if (c4936oOooooOooo.f3259oOooOoOooO.equals(obj) && !c4936oOooooOooo.m2654oOooooOooo() && !c4936oOooooOoooM9442Oo0oOOo0oO.m2654oOooooOooo() && z10) {
            z9 = true;
        }
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2 = c4936oOooooOoooM9442Oo0oOOo0oO;
        boolean zM9079OooOoOooOo = m9079OooOoOooOo(zM9080OoooOOoooO, c4936oOooooOooo, j3, c4936oOooooOooo2, abstractC4930oooooooooo2.mo9498O0o0OO0o0O(obj, c4932oOooooOooo2), j2);
        if (z9 || zM9079OooOoOooOo) {
            c4936oOooooOooo2 = c4936oOooooOooo;
        }
        if (c4936oOooooOooo2.m2654oOooooOooo()) {
            if (c4936oOooooOooo2.equals(c4936oOooooOooo)) {
                jLongValue = c4904oo00Ooo00O.f11390O0ooO0oo;
            } else {
                abstractC4930oooooooooo2.mo9498O0o0OO0o0O(c4936oOooooOooo2.f3259oOooOoOooO, c4932oOooooOooo2);
                jLongValue = c4936oOooooOooo2.f3258oOoOoOoO == c4932oOooooOooo2.m9746O0oO0O0oO0(c4936oOooooOooo2.f3260oOooooOooo) ? c4932oOooooOooo2.m9742O0OooO0Ooo() : 0L;
            }
        }
        return new O0O0oO0O0o(c4936oOooooOooo2, jLongValue, j2, z2, z3, z4);
    }

    /* renamed from: o0ooOǇo0ooO݁Ǉ, reason: contains not printable characters */
    public static Object m9085o0ooOo0ooO(AbstractC4930oooooooooo.oOOoooOOoo oooooooooo, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo, int i, boolean z, Object obj, AbstractC4930oooooooooo abstractC4930oooooooooo, AbstractC4930oooooooooo abstractC4930oooooooooo2) {
        int iMo2643O00ooO00oo = abstractC4930oooooooooo.mo2643O00ooO00oo(obj);
        int iMo2647O0o0oO0o0o = abstractC4930oooooooooo.mo2647O0o0oO0o0o();
        int i2 = 0;
        int iM9718O0OOoO0OOo = iMo2643O00ooO00oo;
        int iMo2643O00ooO00oo2 = -1;
        while (i2 < iMo2647O0o0oO0o0o && iMo2643O00ooO00oo2 == -1) {
            AbstractC4930oooooooooo.oOOoooOOoo oooooooooo2 = oooooooooo;
            AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo2 = c4932oOooooOooo;
            int i3 = i;
            boolean z2 = z;
            AbstractC4930oooooooooo abstractC4930oooooooooo3 = abstractC4930oooooooooo;
            iM9718O0OOoO0OOo = abstractC4930oooooooooo3.m9718O0OOoO0OOo(iM9718O0OOoO0OOo, c4932oOooooOooo2, oooooooooo2, i3, z2);
            if (iM9718O0OOoO0OOo == -1) {
                break;
            }
            iMo2643O00ooO00oo2 = abstractC4930oooooooooo2.mo2643O00ooO00oo(abstractC4930oooooooooo3.mo2649O0oo0O0oo0(iM9718O0OOoO0OOo));
            i2++;
            abstractC4930oooooooooo = abstractC4930oooooooooo3;
            c4932oOooooOooo = c4932oOooooOooo2;
            oooooooooo = oooooooooo2;
            i = i3;
            z = z2;
        }
        if (iMo2643O00ooO00oo2 == -1) {
            return null;
        }
        return abstractC4930oooooooooo2.mo2649O0oo0O0oo0(iMo2643O00ooO00oo2);
    }

    /* renamed from: o0ooǆo0ooӗǆ, reason: contains not printable characters */
    public static Pair m9086o0ooo0oo(AbstractC4930oooooooooo abstractC4930oooooooooo, O0OOoO0OOo o0OOoO0OOo, boolean z, int i, boolean z2, AbstractC4930oooooooooo.oOOoooOOoo oooooooooo, AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo) {
        Pair pairM9720O0oO0O0oO0;
        AbstractC4930oooooooooo abstractC4930oooooooooo2;
        Object objM9085o0ooOo0ooO;
        AbstractC4930oooooooooo abstractC4930oooooooooo3 = o0OOoO0OOo.f10859oOooOoOooO;
        if (abstractC4930oooooooooo.m9723OOo0OOo0()) {
            return null;
        }
        if (abstractC4930oooooooooo3.m9723OOo0OOo0()) {
            abstractC4930oooooooooo3 = abstractC4930oooooooooo;
        }
        try {
            pairM9720O0oO0O0oO0 = abstractC4930oooooooooo3.m9720O0oO0O0oO0(oooooooooo, c4932oOooooOooo, o0OOoO0OOo.f10860oOooooOooo, o0OOoO0OOo.f10858oOoOoOoO);
            abstractC4930oooooooooo2 = abstractC4930oooooooooo3;
        } catch (IndexOutOfBoundsException unused) {
        }
        if (abstractC4930oooooooooo.equals(abstractC4930oooooooooo2)) {
            return pairM9720O0oO0O0oO0;
        }
        if (abstractC4930oooooooooo.mo2643O00ooO00oo(pairM9720O0oO0O0oO0.first) != -1) {
            return (abstractC4930oooooooooo2.mo9498O0o0OO0o0O(pairM9720O0oO0O0oO0.first, c4932oOooooOooo).f11547O0Oo0O0Oo0 && abstractC4930oooooooooo2.m9722O0ooO0oo(c4932oOooooOooo.f11544O00ooO00oo, oooooooooo).f11530O0ooO0oo == abstractC4930oooooooooo2.mo2643O00ooO00oo(pairM9720O0oO0O0oO0.first)) ? abstractC4930oooooooooo.m9720O0oO0O0oO0(oooooooooo, c4932oOooooOooo, abstractC4930oooooooooo.mo9498O0o0OO0o0O(pairM9720O0oO0O0oO0.first, c4932oOooooOooo).f11544O00ooO00oo, o0OOoO0OOo.f10858oOoOoOoO) : pairM9720O0oO0O0oO0;
        }
        if (z && (objM9085o0ooOo0ooO = m9085o0ooOo0ooO(oooooooooo, c4932oOooooOooo, i, z2, pairM9720O0oO0O0oO0.first, abstractC4930oooooooooo2, abstractC4930oooooooooo)) != null) {
            return abstractC4930oooooooooo.m9720O0oO0O0oO0(oooooooooo, c4932oOooooOooo, abstractC4930oooooooooo.mo9498O0o0OO0o0O(objM9085o0ooOo0ooO, c4932oOooooOooo).f11544O00ooO00oo, -9223372036854775807L);
        }
        return null;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m9088O0OOoO0OOo(C4852oOooooOooo c4852oOooooOooo, int i) throws Throwable {
        this.f10827OoO0OoO0.m9190oOooooOooo(1);
        C4890oOoOOoOoOO c4890oOoOOoOoOO = this.f10820Oo00oOo00o;
        if (i == -1) {
            i = c4890oOoOOoOoOO.m9470O0oo0O0oo0();
        }
        m9110OoOO0OoOO0(c4890oOoOOoOoOO.m9463O00ooO00oo(i, c4852oOooooOooo.f10868oOooOoOooO, c4852oOooooOooo.f10869oOooooOooo), false);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m9089O0Oo0O0Oo0(int i, List list, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) {
        this.f10808O0o00O0o00.obtainMessage(18, i, 0, new C4852oOooooOooo(list, interfaceC1209OoO0oOoO0o, -1, -9223372036854775807L, null)).sendToTarget();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m9090O0OooO0Ooo() throws ExoPlaybackException {
        m9143oO000oO000(true);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m9091O0o00O0o00(C4912oo0o0oo0o0 c4912oo0o0oo0o0) {
        if (c4912oo0o0oo0o0.m9660O0OooO0Ooo()) {
            return;
        }
        try {
            c4912oo0o0oo0o0.m9657O0O0oO0O0o().handleMessage(c4912oo0o0oo0o0.m9659O0Oo0O0Oo0(), c4912oo0o0oo0o0.m9655O000oO000o());
        } finally {
            c4912oo0o0oo0o0.m9661O0o00O0o00(true);
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m9092O0o0OO0o0O(InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o) {
        if (m9081OoooOooo(interfaceC4918ooO0oooO0o)) {
            this.f10816O0ooO0oo.m8317oOooOoOooO(interfaceC4918ooO0oooO0o);
            m9097O0oo0O0oo0(interfaceC4918ooO0oooO0o);
            interfaceC4918ooO0oooO0o.disable();
            this.f10836Oooo0Oooo0--;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01a2  */
    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9093O0o0oO0o0o() throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C4850o0OoOo0OoO.m9093O0o0oO0o0o():void");
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m9094O0oO0O0oO0(int i, boolean z) throws ExoPlaybackException {
        InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o = this.f10844oOOoooOOoo[i];
        if (m9081OoooOooo(interfaceC4918ooO0oooO0o)) {
            return;
        }
        C4916ooO00ooO00 c4916ooO00ooO00M9433O0oo0O0oo0 = this.f10819OOoOOOoO.m9433O0oo0O0oo0();
        boolean z2 = c4916ooO00ooO00M9433O0oo0O0oo0 == this.f10819OOoOOOoO.m9432O0oOoO0oOo();
        C1179OoO0OoO0 c1179OoO0OoO0M9681O0oOOO0oOO = c4916ooO00ooO00M9433O0oo0O0oo0.m9681O0oOOO0oOO();
        C4921ooOOooOO c4921ooOOooOO = c1179OoO0OoO0M9681O0oOOO0oOO.f3081oOooooOooo[i];
        C4857o0o0o0o0[] c4857o0o0o0o0ArrM9078OOo0OOo0 = m9078OOo0OOo0(c1179OoO0OoO0M9681O0oOOO0oOO.f3079oOoOoOoO[i]);
        boolean z3 = m9173oo00oo00() && this.f10824Oo0oOOo0oO.f11377O000oO000o == 3;
        boolean z4 = !z && z3;
        this.f10836Oooo0Oooo0++;
        this.f10802O000oO000o.add(interfaceC4918ooO0oooO0o);
        interfaceC4918ooO0oooO0o.mo8277O000oO000o(c4921ooOOooOO, c4857o0o0o0o0ArrM9078OOo0OOo0, c4916ooO00ooO00M9433O0oo0O0oo0.f11460oOoOoOoO[i], this.f10838OooooOoooo, z4, z2, c4916ooO00ooO00M9433O0oo0O0oo0.m9679O0o0oO0o0o(), c4916ooO00ooO00M9433O0oo0O0oo0.m9678O0o0OO0o0O());
        interfaceC4918ooO0oooO0o.handleMessage(11, new C4851oOooOoOooO());
        this.f10816O0ooO0oo.m8316oOoOoOoO(interfaceC4918ooO0oooO0o);
        if (z3) {
            interfaceC4918ooO0oooO0o.start();
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m9095O0oOOO0oOO() throws ExoPlaybackException {
        m9096O0oOoO0oOo(new boolean[this.f10844oOOoooOOoo.length]);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m9096O0oOoO0oOo(boolean[] zArr) throws ExoPlaybackException {
        C4916ooO00ooO00 c4916ooO00ooO00M9433O0oo0O0oo0 = this.f10819OOoOOOoO.m9433O0oo0O0oo0();
        C1179OoO0OoO0 c1179OoO0OoO0M9681O0oOOO0oOO = c4916ooO00ooO00M9433O0oo0O0oo0.m9681O0oOOO0oOO();
        for (int i = 0; i < this.f10844oOOoooOOoo.length; i++) {
            if (!c1179OoO0OoO0M9681O0oOOO0oOO.m2508oOoOoOoO(i) && this.f10802O000oO000o.remove(this.f10844oOOoooOOoo[i])) {
                this.f10844oOOoooOOoo[i].reset();
            }
        }
        for (int i2 = 0; i2 < this.f10844oOOoooOOoo.length; i2++) {
            if (c1179OoO0OoO0M9681O0oOOO0oOO.m2508oOoOoOoO(i2)) {
                m9094O0oO0O0oO0(i2, zArr[i2]);
            }
        }
        c4916ooO00ooO00M9433O0oo0O0oo0.f11450O0O0oO0O0o = true;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m9097O0oo0O0oo0(InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o) {
        if (interfaceC4918ooO0oooO0o.getState() == 2) {
            interfaceC4918ooO0oooO0o.stop();
        }
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final Oo00oOo00o m9098O0oooO0ooo(O0ooO0oo[] o0ooO0ooArr) {
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooO = new Oo00oOo00o.C5186oOooOoOooO();
        boolean z = false;
        for (O0ooO0oo o0ooO0oo : o0ooO0ooArr) {
            if (o0ooO0oo != null) {
                Metadata metadata = o0ooO0oo.getFormat(0).f10918O0o0oO0o0o;
                if (metadata == null) {
                    c5186oOooOoOooO.mo10872oOooOoOooO(new Metadata(new Metadata.Entry[0]));
                } else {
                    c5186oOooOoOooO.mo10872oOooOoOooO(metadata);
                    z = true;
                }
            }
        }
        return z ? c5186oOooOoOooO.m10898O0o0oO0o0o() : Oo00oOo00o.m10882O0oooO0ooo();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m9099O0ooO0oo(long j) {
        this.f10841o000Oo000O = j;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final long m9100OOOoOOOo() {
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
        return m9101OOoOOOoO(c4904oo00Ooo00O.f11393oOooOoOooO, c4904oo00Ooo00O.f11394oOooooOooo.f3259oOooOoOooO, c4904oo00Ooo00O.f11390O0ooO0oo);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final long m9101OOoOOOoO(AbstractC4930oooooooooo abstractC4930oooooooooo, Object obj, long j) {
        abstractC4930oooooooooo.m9722O0ooO0oo(abstractC4930oooooooooo.mo9498O0o0OO0o0O(obj, this.f10812O0oOOO0oOO).f11544O00ooO00oo, this.f10811O0oO0O0oO0);
        AbstractC4930oooooooooo.oOOoooOOoo oooooooooo = this.f10811O0oO0O0oO0;
        if (oooooooooo.f11520O0Oo0O0Oo0 != -9223372036854775807L && oooooooooo.m9730O0OOoO0OOo()) {
            AbstractC4930oooooooooo.oOOoooOOoo oooooooooo2 = this.f10811O0oO0O0oO0;
            if (oooooooooo2.f11523O0o0OO0o0O) {
                return AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(oooooooooo2.m9733oOoOoOoO() - this.f10811O0oO0O0oO0.f11520O0Oo0O0Oo0) - (j + this.f10812O0oOOO0oOO.m9749O0oo0O0oo0());
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final long m9102Oo00oOo00o() {
        C4916ooO00ooO00 c4916ooO00ooO00M9433O0oo0O0oo0 = this.f10819OOoOOOoO.m9433O0oo0O0oo0();
        if (c4916ooO00ooO00M9433O0oo0O0oo0 == null) {
            return 0L;
        }
        long jM9678O0o0OO0o0O = c4916ooO00ooO00M9433O0oo0O0oo0.m9678O0o0OO0o0O();
        if (!c4916ooO00ooO00M9433O0oo0O0oo0.f11459oOOoooOOoo) {
            return jM9678O0o0OO0o0O;
        }
        int i = 0;
        while (true) {
            InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr = this.f10844oOOoooOOoo;
            if (i >= interfaceC4918ooO0oooO0oArr.length) {
                return jM9678O0o0OO0o0O;
            }
            if (m9081OoooOooo(interfaceC4918ooO0oooO0oArr[i]) && this.f10844oOOoooOOoo[i].getStream() == c4916ooO00ooO00M9433O0oo0O0oo0.f11460oOoOoOoO[i]) {
                long readingPositionUs = this.f10844oOOoooOOoo[i].getReadingPositionUs();
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM9678O0o0OO0o0O = Math.max(readingPositionUs, jM9678O0o0OO0o0O);
            }
            i++;
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final Pair m9103Oo0OOOo0OO(AbstractC4930oooooooooo abstractC4930oooooooooo) {
        if (abstractC4930oooooooooo.m9723OOo0OOo0()) {
            return Pair.create(C4904oo00Ooo00O.m9631O0o00O0o00(), 0L);
        }
        Pair pairM9720O0oO0O0oO0 = abstractC4930oooooooooo.m9720O0oO0O0oO0(this.f10811O0oO0O0oO0, this.f10812O0oOOO0oOO, abstractC4930oooooooooo.mo2642O000oO000o(this.f10832Ooo00Ooo00), -9223372036854775807L);
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOoooM9442Oo0oOOo0oO = this.f10819OOoOOOoO.m9442Oo0oOOo0oO(abstractC4930oooooooooo, pairM9720O0oO0O0oO0.first, 0L);
        long jLongValue = ((Long) pairM9720O0oO0O0oO0.second).longValue();
        if (c4936oOooooOoooM9442Oo0oOOo0oO.m2654oOooooOooo()) {
            abstractC4930oooooooooo.mo9498O0o0OO0o0O(c4936oOooooOoooM9442Oo0oOOo0oO.f3259oOooOoOooO, this.f10812O0oOOO0oOO);
            jLongValue = c4936oOooooOoooM9442Oo0oOOo0oO.f3258oOoOoOoO == this.f10812O0oOOO0oOO.m9746O0oO0O0oO0(c4936oOooooOoooM9442Oo0oOOo0oO.f3260oOooooOooo) ? this.f10812O0oOOO0oOO.m9742O0OooO0Ooo() : 0L;
        }
        return Pair.create(c4936oOooooOoooM9442Oo0oOOo0oO, Long.valueOf(jLongValue));
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public Looper m9104Oo0OoOo0Oo() {
        return this.f10810O0o0oO0o0o;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final long m9105Oo0o0Oo0o0() {
        return m9106Oo0oOOo0oO(this.f10824Oo0oOOo0oO.f11388O0oOoO0oOo);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final long m9106Oo0oOOo0oO(long j) {
        C4916ooO00ooO00 c4916ooO00ooO00M9426O0OooO0Ooo = this.f10819OOoOOOoO.m9426O0OooO0Ooo();
        if (c4916ooO00ooO00M9426O0OooO0Ooo == null) {
            return 0L;
        }
        return Math.max(0L, j - c4916ooO00ooO00M9426O0OooO0Ooo.m9690Oo0OoOo0Oo(this.f10838OooooOoooo));
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final void m9107OoO0OOoO0O(boolean z) {
        C4916ooO00ooO00 c4916ooO00ooO00M9426O0OooO0Ooo = this.f10819OOoOOOoO.m9426O0OooO0Ooo();
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = c4916ooO00ooO00M9426O0OooO0Ooo == null ? this.f10824Oo0oOOo0oO.f11394oOooooOooo : c4916ooO00ooO00M9426O0OooO0Ooo.f11449O00ooO00oo.f11197oOooOoOooO;
        boolean zEquals = this.f10824Oo0oOOo0oO.f11383O0o00O0o00.equals(c4936oOooooOooo);
        if (!zEquals) {
            this.f10824Oo0oOOo0oO = this.f10824Oo0oOOo0oO.m9640oOooooOooo(c4936oOooooOooo);
        }
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
        c4904oo00Ooo00O.f11388O0oOoO0oOo = c4916ooO00ooO00M9426O0OooO0Ooo == null ? c4904oo00Ooo00O.f11390O0ooO0oo : c4916ooO00ooO00M9426O0OooO0Ooo.m9675O0Oo0O0Oo0();
        this.f10824Oo0oOOo0oO.f11389O0oo0O0oo0 = m9105Oo0o0Oo0o0();
        if ((!zEquals || z) && c4916ooO00ooO00M9426O0OooO0Ooo != null && c4916ooO00ooO00M9426O0OooO0Ooo.f11459oOOoooOOoo) {
            m9180oo0ooo0o(c4916ooO00ooO00M9426O0OooO0Ooo.m9680O0oO0O0oO0(), c4916ooO00ooO00M9426O0OooO0Ooo.m9681O0oOOO0oOO());
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final void m9108OoO0oOoO0o(IOException iOException, int i) {
        ExoPlaybackException exoPlaybackExceptionM8246O0O0oO0O0o = ExoPlaybackException.m8246O0O0oO0O0o(iOException, i);
        C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo();
        if (c4916ooO00ooO00M9432O0oOoO0oOo != null) {
            exoPlaybackExceptionM8246O0O0oO0O0o = exoPlaybackExceptionM8246O0O0oO0O0o.m8251O000oO000o(c4916ooO00ooO00M9432O0oOoO0oOo.f11449O00ooO00oo.f11197oOooOoOooO);
        }
        AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM8246O0O0oO0O0o);
        m9175oo0OOoo0OO(false, false);
        this.f10824Oo0oOOo0oO = this.f10824Oo0oOOo0oO.m9632O000oO000o(exoPlaybackExceptionM8246O0O0oO0O0o);
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final void m9109OoO0OoO0(com.google.android.exoplayer2.source.O0OOoO0OOo o0OOoO0OOo) {
        if (this.f10819OOoOOOoO.m9438OOoOOOoO(o0OOoO0OOo)) {
            this.f10819OOoOOOoO.m9440Oo0OOOo0OO(this.f10838OooooOoooo);
            m9119o0000o0000();
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public final void m9110OoOO0OoOO0(AbstractC4930oooooooooo abstractC4930oooooooooo, boolean z) throws Throwable {
        int i;
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo;
        long j;
        AbstractC4930oooooooooo abstractC4930oooooooooo2;
        long j2;
        boolean z2;
        AbstractC4930oooooooooo abstractC4930oooooooooo3;
        long j3;
        int i2;
        AbstractC4930oooooooooo abstractC4930oooooooooo4;
        O0O0oO0O0o o0O0oO0O0oM9084o0oo0o0oo0 = m9084o0oo0o0oo0(abstractC4930oooooooooo, this.f10824Oo0oOOo0oO, this.f10839OoooOooo, this.f10819OOoOOOoO, this.f10830OoOooOoOoo, this.f10832Ooo00Ooo00, this.f10811O0oO0O0oO0, this.f10812O0oOOO0oOO);
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2 = o0O0oO0O0oM9084o0oo0o0oo0.f10856oOooOoOooO;
        long j4 = o0O0oO0O0oM9084o0oo0o0oo0.f10855oOoOoOoO;
        boolean z3 = o0O0oO0O0oM9084o0oo0o0oo0.f10854oOOoooOOoo;
        long jM9147oO0OOoO0OO = o0O0oO0O0oM9084o0oo0o0oo0.f10857oOooooOooo;
        int i3 = 1;
        boolean z4 = (this.f10824Oo0oOOo0oO.f11394oOooooOooo.equals(c4936oOooooOooo2) && jM9147oO0OOoO0OO == this.f10824Oo0oOOo0oO.f11390O0ooO0oo) ? false : true;
        AbstractC4930oooooooooo abstractC4930oooooooooo5 = null;
        try {
            if (o0O0oO0O0oM9084o0oo0o0oo0.f10852O000oO000o) {
                if (this.f10824Oo0oOOo0oO.f11377O000oO000o != 1) {
                    m9165oOoOOoOoOO(4);
                }
                m9139o0o00o0o00(false, false, false, true);
            }
            try {
                if (z4) {
                    abstractC4930oooooooooo3 = abstractC4930oooooooooo;
                    i3 = -1;
                    i = 4;
                    if (!abstractC4930oooooooooo3.m9723OOo0OOo0()) {
                        for (C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo(); c4916ooO00ooO00M9432O0oOoO0oOo != null; c4916ooO00ooO00M9432O0oOoO0oOo = c4916ooO00ooO00M9432O0oOoO0oOo.m9676O0OooO0Ooo()) {
                            if (c4916ooO00ooO00M9432O0oOoO0oOo.f11449O00ooO00oo.f11197oOooOoOooO.equals(c4936oOooooOooo2)) {
                                c4916ooO00ooO00M9432O0oOoO0oOo.f11449O00ooO00oo = this.f10819OOoOOOoO.m9435O0ooO0oo(abstractC4930oooooooooo3, c4916ooO00ooO00M9432O0oOoO0oOo.f11449O00ooO00oo);
                                c4916ooO00ooO00M9432O0oOoO0oOo.m9692Oo0oOOo0oO();
                            }
                        }
                        jM9147oO0OOoO0OO = m9147oO0OOoO0OO(c4936oOooooOooo2, jM9147oO0OOoO0OO, z3);
                    }
                } else {
                    try {
                        try {
                            i = 4;
                            try {
                                i3 = -1;
                            } catch (Throwable th) {
                                th = th;
                                abstractC4930oooooooooo5 = abstractC4930oooooooooo;
                                i3 = -1;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            abstractC4930oooooooooo5 = abstractC4930oooooooooo;
                            i3 = -1;
                            i = 4;
                        }
                        try {
                            abstractC4930oooooooooo3 = abstractC4930oooooooooo;
                            if (!this.f10819OOoOOOoO.m9446OoOO0OoOO0(abstractC4930oooooooooo, this.f10838OooooOoooo, m9102Oo00oOo00o())) {
                                m9143oO000oO000(false);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            abstractC4930oooooooooo5 = abstractC4930oooooooooo;
                            c4936oOooooOooo = c4936oOooooOooo2;
                            j = j4;
                            abstractC4930oooooooooo2 = abstractC4930oooooooooo5;
                            C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
                            m9183ooO0oooO0o(abstractC4930oooooooooo2, c4936oOooooOooo, c4904oo00Ooo00O.f11393oOooOoOooO, c4904oo00Ooo00O.f11394oOooooOooo, o0O0oO0O0oM9084o0oo0o0oo0.f10853O00ooO00oo ? jM9147oO0OOoO0OO : -9223372036854775807L, false);
                            if (z4 || j != this.f10824Oo0oOOo0oO.f11392oOoOoOoO) {
                                C4904oo00Ooo00O c4904oo00Ooo00O2 = this.f10824Oo0oOOo0oO;
                                Object obj = c4904oo00Ooo00O2.f11394oOooooOooo.f3259oOooOoOooO;
                                AbstractC4930oooooooooo abstractC4930oooooooooo6 = c4904oo00Ooo00O2.f11393oOooOoOooO;
                                if (!z4 || !z || abstractC4930oooooooooo6.m9723OOo0OOo0() || abstractC4930oooooooooo6.mo9498O0o0OO0o0O(obj, this.f10812O0oOOO0oOO).f11547O0Oo0O0Oo0) {
                                    j2 = j;
                                    z2 = false;
                                } else {
                                    j2 = j;
                                    z2 = true;
                                }
                                this.f10824Oo0oOOo0oO = m9114Ooo00Ooo00(c4936oOooooOooo, jM9147oO0OOoO0OO, j2, this.f10824Oo0oOOo0oO.f11391oOOoooOOoo, z2, abstractC4930oooooooooo2.mo2643O00ooO00oo(obj) == i3 ? i : 3);
                            }
                            m9141o0o0o0o0();
                            m9142o0oOOo0oOO(abstractC4930oooooooooo2, this.f10824Oo0oOOo0oO.f11393oOooOoOooO);
                            this.f10824Oo0oOOo0oO = this.f10824Oo0oOOo0oO.m9636O0Oo0O0Oo0(abstractC4930oooooooooo2);
                            if (!abstractC4930oooooooooo2.m9723OOo0OOo0()) {
                                this.f10839OoooOooo = null;
                            }
                            m9107OoO0OOoO0O(false);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        abstractC4930oooooooooo5 = abstractC4930oooooooooo;
                        i3 = -1;
                        i = 4;
                    }
                }
                C4904oo00Ooo00O c4904oo00Ooo00O3 = this.f10824Oo0oOOo0oO;
                m9183ooO0oooO0o(abstractC4930oooooooooo3, c4936oOooooOooo2, c4904oo00Ooo00O3.f11393oOooOoOooO, c4904oo00Ooo00O3.f11394oOooooOooo, o0O0oO0O0oM9084o0oo0o0oo0.f10853O00ooO00oo ? jM9147oO0OOoO0OO : -9223372036854775807L, false);
                if (z4 || j4 != this.f10824Oo0oOOo0oO.f11392oOoOoOoO) {
                    C4904oo00Ooo00O c4904oo00Ooo00O4 = this.f10824Oo0oOOo0oO;
                    Object obj2 = c4904oo00Ooo00O4.f11394oOooooOooo.f3259oOooOoOooO;
                    AbstractC4930oooooooooo abstractC4930oooooooooo7 = c4904oo00Ooo00O4.f11393oOooOoOooO;
                    boolean z5 = z4 && z && !abstractC4930oooooooooo7.m9723OOo0OOo0() && !abstractC4930oooooooooo7.mo9498O0o0OO0o0O(obj2, this.f10812O0oOOO0oOO).f11547O0Oo0O0Oo0;
                    long j5 = this.f10824Oo0oOOo0oO.f11391oOOoooOOoo;
                    if (abstractC4930oooooooooo3.mo2643O00ooO00oo(obj2) == i3) {
                        j3 = j4;
                        i2 = i;
                    } else {
                        j3 = j4;
                        i2 = 3;
                    }
                    abstractC4930oooooooooo4 = abstractC4930oooooooooo3;
                    this.f10824Oo0oOOo0oO = m9114Ooo00Ooo00(c4936oOooooOooo2, jM9147oO0OOoO0OO, j3, j5, z5, i2);
                } else {
                    abstractC4930oooooooooo4 = abstractC4930oooooooooo3;
                }
                m9141o0o0o0o0();
                m9142o0oOOo0oOO(abstractC4930oooooooooo4, this.f10824Oo0oOOo0oO.f11393oOooOoOooO);
                this.f10824Oo0oOOo0oO = this.f10824Oo0oOOo0oO.m9636O0Oo0O0Oo0(abstractC4930oooooooooo4);
                if (!abstractC4930oooooooooo4.m9723OOo0OOo0()) {
                    this.f10839OoooOooo = null;
                }
                m9107OoO0OOoO0O(false);
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            i3 = -1;
            i = 4;
            c4936oOooooOooo = c4936oOooooOooo2;
            j = j4;
            abstractC4930oooooooooo2 = abstractC4930oooooooooo;
        }
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final void m9111OoOoOOoOoO(C4906oo0O0oo0O0 c4906oo0O0oo0O0, float f, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                this.f10827OoO0OoO0.m9190oOooooOooo(1);
            }
            this.f10824Oo0oOOo0oO = this.f10824Oo0oOOo0oO.m9633O00ooO00oo(c4906oo0O0oo0O0);
        }
        m9185ooOo0ooOo0(c4906oo0O0oo0O0.f11401oOOoooOOoo);
        for (InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o : this.f10844oOOoooOOoo) {
            if (interfaceC4918ooO0oooO0o != null) {
                interfaceC4918ooO0oooO0o.setPlaybackSpeed(f, c4906oo0O0oo0O0.f11401oOOoooOOoo);
            }
        }
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public final void m9112OoOooOoOoo(C4906oo0O0oo0O0 c4906oo0O0oo0O0, boolean z) {
        m9111OoOoOOoOoO(c4906oo0O0oo0O0, c4906oo0O0oo0O0.f11401oOOoooOOoo, true, z);
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final void m9113OoOoOoOo(com.google.android.exoplayer2.source.O0OOoO0OOo o0OOoO0OOo) throws ExoPlaybackException {
        if (this.f10819OOoOOOoO.m9438OOoOOOoO(o0OOoO0OOo)) {
            C4916ooO00ooO00 c4916ooO00ooO00M9426O0OooO0Ooo = this.f10819OOoOOOoO.m9426O0OooO0Ooo();
            c4916ooO00ooO00M9426O0OooO0Ooo.m9682O0oOoO0oOo(this.f10816O0ooO0oo.getPlaybackParameters().f11401oOOoooOOoo, this.f10824Oo0oOOo0oO.f11393oOooOoOooO);
            m9180oo0ooo0o(c4916ooO00ooO00M9426O0OooO0Ooo.m9680O0oO0O0oO0(), c4916ooO00ooO00M9426O0OooO0Ooo.m9681O0oOOO0oOO());
            if (c4916ooO00ooO00M9426O0OooO0Ooo == this.f10819OOoOOOoO.m9432O0oOoO0oOo()) {
                m9140o0o0Oo0o0O(c4916ooO00ooO00M9426O0OooO0Ooo.f11449O00ooO00oo.f11198oOooooOooo);
                m9095O0oOOO0oOO();
                C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
                O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = c4904oo00Ooo00O.f11394oOooooOooo;
                long j = c4916ooO00ooO00M9426O0OooO0Ooo.f11449O00ooO00oo.f11198oOooooOooo;
                this.f10824Oo0oOOo0oO = m9114Ooo00Ooo00(c4936oOooooOooo, j, c4904oo00Ooo00O.f11392oOoOoOoO, j, false, 5);
            }
            m9119o0000o0000();
        }
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public final C4904oo00Ooo00O m9114Ooo00Ooo00(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j, long j2, long j3, boolean z, int i) {
        List list;
        Ooo00Ooo00 ooo00Ooo00;
        C1179OoO0OoO0 c1179OoO0OoO0;
        this.f10840o0000o0000 = (!this.f10840o0000o0000 && j == this.f10824Oo0oOOo0oO.f11390O0ooO0oo && c4936oOooooOooo.equals(this.f10824Oo0oOOo0oO.f11394oOooooOooo)) ? false : true;
        m9141o0o0o0o0();
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
        Ooo00Ooo00 ooo00Ooo002 = c4904oo00Ooo00O.f11380O0OOoO0OOo;
        C1179OoO0OoO0 c1179OoO0OoO02 = c4904oo00Ooo00O.f11381O0Oo0O0Oo0;
        List listM10882O0oooO0ooo = c4904oo00Ooo00O.f11382O0OooO0Ooo;
        if (this.f10820Oo00oOo00o.m9471O0oooO0ooo()) {
            C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo();
            Ooo00Ooo00 ooo00Ooo00M9680O0oO0O0oO0 = c4916ooO00ooO00M9432O0oOoO0oOo == null ? Ooo00Ooo00.f3317O0O0oO0O0o : c4916ooO00ooO00M9432O0oOoO0oOo.m9680O0oO0O0oO0();
            C1179OoO0OoO0 c1179OoO0OoO0M9681O0oOOO0oOO = c4916ooO00ooO00M9432O0oOoO0oOo == null ? this.f10805O0OOoO0OOo : c4916ooO00ooO00M9432O0oOoO0oOo.m9681O0oOOO0oOO();
            List listM9098O0oooO0ooo = m9098O0oooO0ooo(c1179OoO0OoO0M9681O0oOOO0oOO.f3079oOoOoOoO);
            if (c4916ooO00ooO00M9432O0oOoO0oOo != null) {
                C4874oO0OooO0Oo c4874oO0OooO0Oo = c4916ooO00ooO00M9432O0oOoO0oOo.f11449O00ooO00oo;
                if (c4874oO0OooO0Oo.f11196oOoOoOoO != j2) {
                    c4916ooO00ooO00M9432O0oOoO0oOo.f11449O00ooO00oo = c4874oO0OooO0Oo.m9417oOooOoOooO(j2);
                }
            }
            ooo00Ooo00 = ooo00Ooo00M9680O0oO0O0oO0;
            c1179OoO0OoO0 = c1179OoO0OoO0M9681O0oOOO0oOO;
            list = listM9098O0oooO0ooo;
        } else {
            if (!c4936oOooooOooo.equals(this.f10824Oo0oOOo0oO.f11394oOooooOooo)) {
                ooo00Ooo002 = Ooo00Ooo00.f3317O0O0oO0O0o;
                c1179OoO0OoO02 = this.f10805O0OOoO0OOo;
                listM10882O0oooO0ooo = Oo00oOo00o.m10882O0oooO0ooo();
            }
            list = listM10882O0oooO0ooo;
            ooo00Ooo00 = ooo00Ooo002;
            c1179OoO0OoO0 = c1179OoO0OoO02;
        }
        if (z) {
            this.f10827OoO0OoO0.m9187O000oO000o(i);
        }
        return this.f10824Oo0oOOo0oO.m9638oOoOoOoO(c4936oOooooOooo, j, j2, j3, m9105Oo0o0Oo0o0(), ooo00Ooo00, c1179OoO0OoO0, list);
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public final boolean m9115Ooo0OOoo0O(InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o, C4916ooO00ooO00 c4916ooO00ooO00) {
        C4916ooO00ooO00 c4916ooO00ooO00M9676O0OooO0Ooo = c4916ooO00ooO00.m9676O0OooO0Ooo();
        if (c4916ooO00ooO00.f11449O00ooO00oo.f11191O00ooO00oo && c4916ooO00ooO00M9676O0OooO0Ooo.f11459oOOoooOOoo) {
            return (interfaceC4918ooO0oooO0o instanceof C1114O0oOoO0oOo) || (interfaceC4918ooO0oooO0o instanceof oOooOoOooO) || interfaceC4918ooO0oooO0o.getReadingPositionUs() >= c4916ooO00ooO00M9676O0OooO0Ooo.m9679O0o0oO0o0o();
        }
        return false;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public final boolean m9116Ooo0oOoo0o() {
        C4916ooO00ooO00 c4916ooO00ooO00M9433O0oo0O0oo0 = this.f10819OOoOOOoO.m9433O0oo0O0oo0();
        if (!c4916ooO00ooO00M9433O0oo0O0oo0.f11459oOOoooOOoo) {
            return false;
        }
        int i = 0;
        while (true) {
            InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr = this.f10844oOOoooOOoo;
            if (i >= interfaceC4918ooO0oooO0oArr.length) {
                return true;
            }
            InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o = interfaceC4918ooO0oooO0oArr[i];
            InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0 = c4916ooO00ooO00M9433O0oo0O0oo0.f11460oOoOoOoO[i];
            if (interfaceC4918ooO0oooO0o.getStream() != interfaceC1210OoO0OoO0 || (interfaceC1210OoO0OoO0 != null && !interfaceC4918ooO0oooO0o.hasReadStreamToEnd() && !m9115Ooo0OOoo0O(interfaceC4918ooO0oooO0o, c4916ooO00ooO00M9433O0oo0O0oo0))) {
                break;
            }
            i++;
        }
        return false;
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public final boolean m9117Oooo0Oooo0() {
        C4916ooO00ooO00 c4916ooO00ooO00M9426O0OooO0Ooo = this.f10819OOoOOOoO.m9426O0OooO0Ooo();
        return (c4916ooO00ooO00M9426O0OooO0Ooo == null || c4916ooO00ooO00M9426O0OooO0Ooo.m9677O0o00O0o00() == Long.MIN_VALUE) ? false : true;
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public final boolean m9118OooooOoooo() {
        C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo();
        long j = c4916ooO00ooO00M9432O0oOoO0oOo.f11449O00ooO00oo.f11190O000oO000o;
        if (c4916ooO00ooO00M9432O0oOoO0oOo.f11459oOOoooOOoo) {
            return j == -9223372036854775807L || this.f10824Oo0oOOo0oO.f11390O0ooO0oo < j || !m9173oo00oo00();
        }
        return false;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i;
        C4916ooO00ooO00 c4916ooO00ooO00M9433O0oo0O0oo0;
        try {
            switch (message.what) {
                case 0:
                    m9134o0OOo0OO();
                    break;
                case 1:
                    m9157oOOOOoOOOO(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m9093O0o0oO0o0o();
                    break;
                case 3:
                    m9144oO00OoO00O((O0OOoO0OOo) message.obj);
                    break;
                case 4:
                    m9158oOOOooOOOo((C4906oo0O0oo0O0) message.obj);
                    break;
                case 5:
                    m9162oOOooOOo((C4920ooOOoooOOo) message.obj);
                    break;
                case 6:
                    m9175oo0OOoo0OO(false, true);
                    break;
                case 7:
                    m9133o0OOoo0OOo();
                    return true;
                case 8:
                    m9113OoOoOoOo((com.google.android.exoplayer2.source.O0OOoO0OOo) message.obj);
                    break;
                case 9:
                    m9109OoO0OoO0((com.google.android.exoplayer2.source.O0OOoO0OOo) message.obj);
                    break;
                case 10:
                    m9137o0Oooo0Ooo();
                    break;
                case 11:
                    m9160oOOo0oOOo0(message.arg1);
                    break;
                case 12:
                    m9163oOo00oOo00(message.arg1 != 0);
                    break;
                case 13:
                    m9151oO0oooO0oo(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m9181ooO00ooO00((C4912oo0o0oo0o0) message.obj);
                    break;
                case 15:
                    m9149oO0o0oO0o0((C4912oo0o0oo0o0) message.obj);
                    break;
                case 16:
                    m9112OoOooOoOoo((C4906oo0O0oo0O0) message.obj, false);
                    break;
                case 17:
                    m9155oOO0oOO0((C4852oOooooOooo) message.obj);
                    break;
                case 18:
                    m9088O0OOoO0OOo((C4852oOooooOooo) message.obj, message.arg1);
                    break;
                case 19:
                    com.airbnb.lottie.O0ooO0oo.m6003oOooOoOooO(message.obj);
                    m9127o00o0o00o0(null);
                    break;
                case 20:
                    m9135o0Oo0o0Oo0(message.arg1, message.arg2, (InterfaceC1209OoO0oOoO0o) message.obj);
                    break;
                case 21:
                    m9164oOo0OoOo0O((InterfaceC1209OoO0oOoO0o) message.obj);
                    break;
                case 22:
                    m9125o00Ooo00Oo();
                    break;
                case 23:
                    m9156oOOO0oOOO0(message.arg1 != 0);
                    break;
                case 24:
                    m9154oOO0OoOO0O(message.arg1 == 1);
                    break;
                case 25:
                    m9090O0OooO0Ooo();
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e) {
            e = e;
            if (e.type == 1 && (c4916ooO00ooO00M9433O0oo0O0oo0 = this.f10819OOoOOOoO.m9433O0oo0O0oo0()) != null) {
                e = e.m8251O000oO000o(c4916ooO00ooO00M9433O0oo0O0oo0.f11449O00ooO00oo.f11197oOooOoOooO);
            }
            if (e.isRecoverable && this.f10843o000o000 == null) {
                AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f10843o000o000 = e;
                InterfaceC6442O0o0oO0o0o interfaceC6442O0o0oO0o0o = this.f10808O0o00O0o00;
                interfaceC6442O0o0oO0o0o.mo17391oOooOoOooO(interfaceC6442O0o0oO0o0o.obtainMessage(25, e));
            } else {
                ExoPlaybackException exoPlaybackException = this.f10843o000o000;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.f10843o000o000;
                }
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("ExoPlayerImplInternal", "Playback error", e);
                m9175oo0OOoo0OO(true, false);
                this.f10824Oo0oOOo0oO = this.f10824Oo0oOOo0oO.m9632O000oO000o(e);
            }
        } catch (ParserException e2) {
            int i2 = e2.dataType;
            if (i2 == 1) {
                i = e2.contentIsMalformed ? 3001 : 3003;
            } else {
                if (i2 == 4) {
                    i = e2.contentIsMalformed ? 3002 : 3004;
                }
                m9108OoO0oOoO0o(e2, i);
            }
            i = i;
            m9108OoO0oOoO0o(e2, i);
        } catch (DrmSession.DrmSessionException e3) {
            m9108OoO0oOoO0o(e3, e3.errorCode);
        } catch (BehindLiveWindowException e4) {
            m9108OoO0oOoO0o(e4, 1002);
        } catch (DataSourceException e5) {
            m9108OoO0oOoO0o(e5, e5.reason);
        } catch (IOException e6) {
            m9108OoO0oOoO0o(e6, 2000);
        } catch (RuntimeException e7) {
            ExoPlaybackException exoPlaybackExceptionM8248O0Oo0O0Oo0 = ExoPlaybackException.m8248O0Oo0O0Oo0(e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionM8248O0Oo0O0Oo0);
            m9175oo0OOoo0OO(true, false);
            this.f10824Oo0oOOo0oO = this.f10824Oo0oOOo0oO.m9632O000oO000o(exoPlaybackExceptionM8248O0Oo0O0Oo0);
        }
        m9122o000o000();
        return true;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public final void m9119o0000o0000() {
        boolean zM9169oOoooOoo = m9169oOoooOoo();
        this.f10829OoOoOOoOoO = zM9169oOoooOoo;
        if (zM9169oOoooOoo) {
            this.f10819OOoOOOoO.m9426O0OooO0Ooo().m9693oOOoooOOoo(this.f10838OooooOoooo);
        }
        m9178oo0o0oo0o0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9120o000Oo000O(long r9, long r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C4850o0OoOo0OoO.m9120o000Oo000O(long, long):void");
    }

    /* renamed from: o000oƣo000o০ƣ, reason: contains not printable characters */
    public final void m9121o000oo000o() {
        C4874oO0OooO0Oo c4874oO0OooO0OoM9431O0oOOO0oOO;
        this.f10819OOoOOOoO.m9440Oo0OOOo0OO(this.f10838OooooOoooo);
        if (this.f10819OOoOOOoO.m9444OoO0oOoO0o() && (c4874oO0OooO0OoM9431O0oOOO0oOO = this.f10819OOoOOOoO.m9431O0oOOO0oOO(this.f10838OooooOoooo, this.f10824Oo0oOOo0oO)) != null) {
            C4916ooO00ooO00 c4916ooO00ooO00M9423O0O0oO0O0o = this.f10819OOoOOOoO.m9423O0O0oO0O0o(this.f10803O00ooO00oo, this.f10804O0O0oO0O0o, this.f10806O0Oo0O0Oo0.getAllocator(), this.f10820Oo00oOo00o, c4874oO0OooO0OoM9431O0oOOO0oOO, this.f10805O0OOoO0OOo);
            c4916ooO00ooO00M9423O0O0oO0O0o.f11461oOooOoOooO.mo9791O0O0oO0O0o(this, c4874oO0OooO0OoM9431O0oOOO0oOO.f11198oOooooOooo);
            if (this.f10819OOoOOOoO.m9432O0oOoO0oOo() == c4916ooO00ooO00M9423O0O0oO0O0o) {
                m9140o0o0Oo0o0O(c4874oO0OooO0OoM9431O0oOOO0oOO.f11198oOooooOooo);
            }
            m9107OoO0OOoO0O(false);
        }
        if (!this.f10829OoOoOOoOoO) {
            m9119o0000o0000();
        } else {
            this.f10829OoOoOOoOoO = m9117Oooo0Oooo0();
            m9178oo0o0oo0o0();
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public final void m9122o000o000() {
        this.f10827OoO0OoO0.m9188oOOoooOOoo(this.f10824Oo0oOOo0oO);
        if (this.f10827OoO0OoO0.f10850oOooOoOooO) {
            this.f10818OOo0OOo0.mo8354oOooOoOooO(this.f10827OoO0OoO0);
            this.f10827OoO0OoO0 = new O000oO000o(this.f10824Oo0oOOo0oO);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* renamed from: o00O0ƥo00O0υƥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9123o00O0o00O0() {
        /*
            r14 = this;
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r14.m9166oOoo0oOoo0()
            if (r2 == 0) goto L61
            if (r1 == 0) goto Ld
            r14.m9122o000o000()
        Ld:
            com.google.android.exoplayer2.oO0oǕoO0oՏǕ r1 = r14.f10819OOoOOOoO
            com.google.android.exoplayer2.ooO00ǒooO00Οǒ r1 = r1.m9451oOooooOooo()
            java.lang.Object r1 = p232o0ooo0oo.AbstractC6466oOooOoOooO.m17693O000oO000o(r1)
            com.google.android.exoplayer2.ooO00ǒooO00Οǒ r1 = (com.google.android.exoplayer2.C4916ooO00ooO00) r1
            com.google.android.exoplayer2.oo00Oǯoo00Oڻǯ r2 = r14.f10824Oo0oOOo0oO
            com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ r2 = r2.f11394oOooooOooo
            java.lang.Object r2 = r2.f3259oOooOoOooO
            com.google.android.exoplayer2.oO0OoǓoO0Oo̯Ǔ r3 = r1.f11449O00ooO00oo
            com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ r3 = r3.f11197oOooOoOooO
            java.lang.Object r3 = r3.f3259oOooOoOooO
            boolean r2 = r2.equals(r3)
            r3 = 1
            if (r2 == 0) goto L45
            com.google.android.exoplayer2.oo00Oǯoo00Oڻǯ r2 = r14.f10824Oo0oOOo0oO
            com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ r2 = r2.f11394oOooooOooo
            int r4 = r2.f3260oOooooOooo
            r5 = -1
            if (r4 != r5) goto L45
            com.google.android.exoplayer2.oO0OoǓoO0Oo̯Ǔ r4 = r1.f11449O00ooO00oo
            com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ r4 = r4.f11197oOooOoOooO
            int r6 = r4.f3260oOooooOooo
            if (r6 != r5) goto L45
            int r2 = r2.f3256O000oO000o
            int r4 = r4.f3256O000oO000o
            if (r2 == r4) goto L45
            r2 = r3
            goto L46
        L45:
            r2 = r0
        L46:
            com.google.android.exoplayer2.oO0OoǓoO0Oo̯Ǔ r1 = r1.f11449O00ooO00oo
            com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ r5 = r1.f11197oOooOoOooO
            long r6 = r1.f11198oOooooOooo
            long r8 = r1.f11196oOoOoOoO
            r12 = r2 ^ 1
            r13 = 0
            r10 = r6
            r4 = r14
            com.google.android.exoplayer2.oo00Oǯoo00Oڻǯ r1 = r4.m9114Ooo00Ooo00(r5, r6, r8, r10, r12, r13)
            r4.f10824Oo0oOOo0oO = r1
            r14.m9141o0o0o0o0()
            r14.m9182ooO0OooO0O()
            r1 = r3
            goto L2
        L61:
            r4 = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C4850o0OoOo0OoO.m9123o00O0o00O0():void");
    }

    /* renamed from: o00OOƧo00OOਹƧ, reason: contains not printable characters */
    public final void m9124o00OOo00OO() throws ExoPlaybackException {
        C4916ooO00ooO00 c4916ooO00ooO00M9433O0oo0O0oo0 = this.f10819OOoOOOoO.m9433O0oo0O0oo0();
        if (c4916ooO00ooO00M9433O0oo0O0oo0 == null || this.f10819OOoOOOoO.m9432O0oOoO0oOo() == c4916ooO00ooO00M9433O0oo0O0oo0 || c4916ooO00ooO00M9433O0oo0O0oo0.f11450O0O0oO0O0o || !m9136o0OoOo0OoO()) {
            return;
        }
        m9095O0oOOO0oOO();
    }

    /* renamed from: o00Ooƨo00Oo٨ƨ, reason: contains not printable characters */
    public final void m9125o00Ooo00Oo() throws Throwable {
        m9110OoOO0OoOO0(this.f10820Oo00oOo00o.m9466O0Oo0O0Oo0(), true);
    }

    /* renamed from: o00OƦo00O॔Ʀ, reason: contains not printable characters */
    public final void m9126o00Oo00O() {
        C4916ooO00ooO00 c4916ooO00ooO00M9433O0oo0O0oo0 = this.f10819OOoOOOoO.m9433O0oo0O0oo0();
        if (c4916ooO00ooO00M9433O0oo0O0oo0 == null) {
            return;
        }
        int i = 0;
        if (c4916ooO00ooO00M9433O0oo0O0oo0.m9676O0OooO0Ooo() != null && !this.f10828OoOO0OoOO0) {
            if (m9116Ooo0oOoo0o()) {
                if (c4916ooO00ooO00M9433O0oo0O0oo0.m9676O0OooO0Ooo().f11459oOOoooOOoo || this.f10838OooooOoooo >= c4916ooO00ooO00M9433O0oo0O0oo0.m9676O0OooO0Ooo().m9679O0o0oO0o0o()) {
                    C1179OoO0OoO0 c1179OoO0OoO0M9681O0oOOO0oOO = c4916ooO00ooO00M9433O0oo0O0oo0.m9681O0oOOO0oOO();
                    C4916ooO00ooO00 c4916ooO00ooO00M9450oOoOoOoO = this.f10819OOoOOOoO.m9450oOoOoOoO();
                    C1179OoO0OoO0 c1179OoO0OoO0M9681O0oOOO0oOO2 = c4916ooO00ooO00M9450oOoOoOoO.m9681O0oOOO0oOO();
                    AbstractC4930oooooooooo abstractC4930oooooooooo = this.f10824Oo0oOOo0oO.f11393oOooOoOooO;
                    m9183ooO0oooO0o(abstractC4930oooooooooo, c4916ooO00ooO00M9450oOoOoOoO.f11449O00ooO00oo.f11197oOooOoOooO, abstractC4930oooooooooo, c4916ooO00ooO00M9433O0oo0O0oo0.f11449O00ooO00oo.f11197oOooOoOooO, -9223372036854775807L, false);
                    if (c4916ooO00ooO00M9450oOoOoOoO.f11459oOOoooOOoo && c4916ooO00ooO00M9450oOoOoOoO.f11461oOooOoOooO.readDiscontinuity() != -9223372036854775807L) {
                        m9152oO0ooO0o(c4916ooO00ooO00M9450oOoOoOoO.m9679O0o0oO0o0o());
                        return;
                    }
                    for (int i2 = 0; i2 < this.f10844oOOoooOOoo.length; i2++) {
                        boolean zM2508oOoOoOoO = c1179OoO0OoO0M9681O0oOOO0oOO.m2508oOoOoOoO(i2);
                        boolean zM2508oOoOoOoO2 = c1179OoO0OoO0M9681O0oOOO0oOO2.m2508oOoOoOoO(i2);
                        if (zM2508oOoOoOoO && !this.f10844oOOoooOOoo[i2].isCurrentStreamFinal()) {
                            boolean z = this.f10803O00ooO00oo[i2].getTrackType() == -2;
                            C4921ooOOooOO c4921ooOOooOO = c1179OoO0OoO0M9681O0oOOO0oOO.f3081oOooooOooo[i2];
                            C4921ooOOooOO c4921ooOOooOO2 = c1179OoO0OoO0M9681O0oOOO0oOO2.f3081oOooooOooo[i2];
                            if (!zM2508oOoOoOoO2 || !c4921ooOOooOO2.equals(c4921ooOOooOO) || z) {
                                m9150oO0oOoO0oO(this.f10844oOOoooOOoo[i2], c4916ooO00ooO00M9450oOoOoOoO.m9679O0o0oO0o0o());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!c4916ooO00ooO00M9433O0oo0O0oo0.f11449O00ooO00oo.f11194O0Oo0O0Oo0 && !this.f10828OoOO0OoOO0) {
            return;
        }
        while (true) {
            InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr = this.f10844oOOoooOOoo;
            if (i >= interfaceC4918ooO0oooO0oArr.length) {
                return;
            }
            InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o = interfaceC4918ooO0oooO0oArr[i];
            InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0 = c4916ooO00ooO00M9433O0oo0O0oo0.f11460oOoOoOoO[i];
            if (interfaceC1210OoO0OoO0 != null && interfaceC4918ooO0oooO0o.getStream() == interfaceC1210OoO0OoO0 && interfaceC4918ooO0oooO0o.hasReadStreamToEnd()) {
                long j = c4916ooO00ooO00M9433O0oo0O0oo0.f11449O00ooO00oo.f11190O000oO000o;
                m9150oO0oOoO0oO(interfaceC4918ooO0oooO0o, (j == -9223372036854775807L || j == Long.MIN_VALUE) ? -9223372036854775807L : c4916ooO00ooO00M9433O0oo0O0oo0.m9678O0o0OO0o0O() + c4916ooO00ooO00M9433O0oo0O0oo0.f11449O00ooO00oo.f11190O000oO000o);
            }
            i++;
        }
    }

    /* renamed from: o00o0Ʃo00o0శƩ, reason: contains not printable characters */
    public final void m9127o00o0o00o0(oOoOoOoO oooooooo) {
        this.f10827OoO0OoO0.m9190oOooooOooo(1);
        throw null;
    }

    /* renamed from: o00ooƬo00ooญƬ, reason: contains not printable characters */
    public final void m9128o00ooo00oo() {
        for (C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo(); c4916ooO00ooO00M9432O0oOoO0oOo != null; c4916ooO00ooO00M9432O0oOoO0oOo = c4916ooO00ooO00M9432O0oOoO0oOo.m9676O0OooO0Ooo()) {
            for (O0ooO0oo o0ooO0oo : c4916ooO00ooO00M9432O0oOoO0oOo.m9681O0oOOO0oOO().f3079oOoOoOoO) {
                if (o0ooO0oo != null) {
                    o0ooO0oo.onDiscontinuity();
                }
            }
        }
    }

    /* renamed from: o0O0OƱo0O0OĦƱ, reason: contains not printable characters */
    public final void m9129o0O0Oo0O0O() {
        for (C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo(); c4916ooO00ooO00M9432O0oOoO0oOo != null; c4916ooO00ooO00M9432O0oOoO0oOo = c4916ooO00ooO00M9432O0oOoO0oOo.m9676O0OooO0Ooo()) {
            for (O0ooO0oo o0ooO0oo : c4916ooO00ooO00M9432O0oOoO0oOo.m9681O0oOOO0oOO().f3079oOoOoOoO) {
                if (o0ooO0oo != null) {
                    o0ooO0oo.onRebuffer();
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.InterfaceC4949O0oo0O0oo0.oOooOoOooO
    /* renamed from: o0O0oƲo0O0oၜƲ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void mo9167oOooOoOooO(com.google.android.exoplayer2.source.O0OOoO0OOo o0OOoO0OOo) {
        this.f10808O0o00O0o00.obtainMessage(9, o0OOoO0OOo).sendToTarget();
    }

    /* renamed from: o0OO0ƴo0OO0आƴ, reason: contains not printable characters */
    public void m9131o0OO0o0OO0() {
        this.f10808O0o00O0o00.obtainMessage(0).sendToTarget();
    }

    /* renamed from: o0OOOƶo0OOOདƶ, reason: contains not printable characters */
    public synchronized boolean m9132o0OOOo0OOO() {
        if (!this.f10826OoO0oOoO0o && this.f10810O0o0oO0o0o.getThread().isAlive()) {
            this.f10808O0o00O0o00.sendEmptyMessage(7);
            m9184ooOOooOO(new InterfaceC5165OOoOOOoO() { // from class: com.google.android.exoplayer2.o0Oo0Ƹo0Oo0۝Ƹ
                @Override // com.google.common.base.InterfaceC5165OOoOOOoO
                public final Object get() {
                    return Boolean.valueOf(this.f10801oOOoooOOoo.f10826OoO0oOoO0o);
                }
            }, this.f10822Oo0OoOo0Oo);
            return this.f10826OoO0oOoO0o;
        }
        return true;
    }

    /* renamed from: o0OOoƷo0OOoݡƷ, reason: contains not printable characters */
    public final void m9133o0OOoo0OOo() {
        m9139o0o00o0o00(true, false, true, false);
        this.f10806O0Oo0O0Oo0.onReleased();
        m9165oOoOOoOoOO(1);
        HandlerThread handlerThread = this.f10809O0o0OO0o0O;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        synchronized (this) {
            this.f10826OoO0oOoO0o = true;
            notifyAll();
        }
    }

    /* renamed from: o0OOƵo0OOཱྀƵ, reason: contains not printable characters */
    public final void m9134o0OOo0OO() {
        this.f10827OoO0OoO0.m9190oOooooOooo(1);
        m9139o0o00o0o00(false, false, false, true);
        this.f10806O0Oo0O0Oo0.onPrepared();
        m9165oOoOOoOoOO(this.f10824Oo0oOOo0oO.f11393oOooOoOooO.m9723OOo0OOo0() ? 4 : 2);
        this.f10820Oo00oOo00o.m9473OOo0OOo0(this.f10807O0OooO0Ooo.getTransferListener());
        this.f10808O0o00O0o00.sendEmptyMessage(2);
    }

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ, reason: contains not printable characters */
    public final void m9135o0Oo0o0Oo0(int i, int i2, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) throws Throwable {
        this.f10827OoO0OoO0.m9190oOooooOooo(1);
        m9110OoOO0OoOO0(this.f10820Oo00oOo00o.m9477Oo0OoOo0Oo(i, i2, interfaceC1209OoO0oOoO0o), false);
    }

    /* renamed from: o0OoOƺo0OoOပƺ, reason: contains not printable characters */
    public final boolean m9136o0OoOo0OoO() {
        C4916ooO00ooO00 c4916ooO00ooO00M9433O0oo0O0oo0 = this.f10819OOoOOOoO.m9433O0oo0O0oo0();
        C1179OoO0OoO0 c1179OoO0OoO0M9681O0oOOO0oOO = c4916ooO00ooO00M9433O0oo0O0oo0.m9681O0oOOO0oOO();
        int i = 0;
        boolean z = false;
        while (true) {
            InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr = this.f10844oOOoooOOoo;
            if (i >= interfaceC4918ooO0oooO0oArr.length) {
                return !z;
            }
            InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o = interfaceC4918ooO0oooO0oArr[i];
            if (m9081OoooOooo(interfaceC4918ooO0oooO0o)) {
                boolean z2 = interfaceC4918ooO0oooO0o.getStream() != c4916ooO00ooO00M9433O0oo0O0oo0.f11460oOoOoOoO[i];
                if (!c1179OoO0OoO0M9681O0oOOO0oOO.m2508oOoOoOoO(i) || z2) {
                    if (!interfaceC4918ooO0oooO0o.isCurrentStreamFinal()) {
                        interfaceC4918ooO0oooO0o.mo8294oOoOoOoO(m9078OOo0OOo0(c1179OoO0OoO0M9681O0oOOO0oOO.f3079oOoOoOoO[i]), c4916ooO00ooO00M9433O0oo0O0oo0.f11460oOoOoOoO[i], c4916ooO00ooO00M9433O0oo0O0oo0.m9679O0o0oO0o0o(), c4916ooO00ooO00M9433O0oo0O0oo0.m9678O0o0OO0o0O());
                    } else if (interfaceC4918ooO0oooO0o.isEnded()) {
                        m9092O0o0OO0o0O(interfaceC4918ooO0oooO0o);
                    } else {
                        z = true;
                    }
                }
            }
            i++;
        }
    }

    /* renamed from: o0Oooƻo0OooԹƻ, reason: contains not printable characters */
    public final void m9137o0Oooo0Ooo() throws ExoPlaybackException {
        int i;
        float f = this.f10816O0ooO0oo.getPlaybackParameters().f11401oOOoooOOoo;
        C4916ooO00ooO00 c4916ooO00ooO00M9433O0oo0O0oo0 = this.f10819OOoOOOoO.m9433O0oo0O0oo0();
        boolean z = true;
        for (C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo(); c4916ooO00ooO00M9432O0oOoO0oOo != null && c4916ooO00ooO00M9432O0oOoO0oOo.f11459oOOoooOOoo; c4916ooO00ooO00M9432O0oOoO0oOo = c4916ooO00ooO00M9432O0oOoO0oOo.m9676O0OooO0Ooo()) {
            C1179OoO0OoO0 c1179OoO0OoO0M9687OOoOOOoO = c4916ooO00ooO00M9432O0oOoO0oOo.m9687OOoOOOoO(f, this.f10824Oo0oOOo0oO.f11393oOooOoOooO);
            if (!c1179OoO0OoO0M9687OOoOOOoO.m2509oOooOoOooO(c4916ooO00ooO00M9432O0oOoO0oOo.m9681O0oOOO0oOO())) {
                if (z) {
                    C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo2 = this.f10819OOoOOOoO.m9432O0oOoO0oOo();
                    boolean zM9441Oo0OoOo0Oo = this.f10819OOoOOOoO.m9441Oo0OoOo0Oo(c4916ooO00ooO00M9432O0oOoO0oOo2);
                    boolean[] zArr = new boolean[this.f10844oOOoooOOoo.length];
                    long jM9696oOooooOooo = c4916ooO00ooO00M9432O0oOoO0oOo2.m9696oOooooOooo(c1179OoO0OoO0M9687OOoOOOoO, this.f10824Oo0oOOo0oO.f11390O0ooO0oo, zM9441Oo0OoOo0Oo, zArr);
                    C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
                    boolean z2 = (c4904oo00Ooo00O.f11377O000oO000o == 4 || jM9696oOooooOooo == c4904oo00Ooo00O.f11390O0ooO0oo) ? false : true;
                    C4904oo00Ooo00O c4904oo00Ooo00O2 = this.f10824Oo0oOOo0oO;
                    i = 4;
                    this.f10824Oo0oOOo0oO = m9114Ooo00Ooo00(c4904oo00Ooo00O2.f11394oOooooOooo, jM9696oOooooOooo, c4904oo00Ooo00O2.f11392oOoOoOoO, c4904oo00Ooo00O2.f11391oOOoooOOoo, z2, 5);
                    if (z2) {
                        m9140o0o0Oo0o0O(jM9696oOooooOooo);
                    }
                    boolean[] zArr2 = new boolean[this.f10844oOOoooOOoo.length];
                    int i2 = 0;
                    while (true) {
                        InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr = this.f10844oOOoooOOoo;
                        if (i2 >= interfaceC4918ooO0oooO0oArr.length) {
                            break;
                        }
                        InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o = interfaceC4918ooO0oooO0oArr[i2];
                        boolean zM9081OoooOooo = m9081OoooOooo(interfaceC4918ooO0oooO0o);
                        zArr2[i2] = zM9081OoooOooo;
                        InterfaceC1210OoO0OoO0 interfaceC1210OoO0OoO0 = c4916ooO00ooO00M9432O0oOoO0oOo2.f11460oOoOoOoO[i2];
                        if (zM9081OoooOooo) {
                            if (interfaceC1210OoO0OoO0 != interfaceC4918ooO0oooO0o.getStream()) {
                                m9092O0o0OO0o0O(interfaceC4918ooO0oooO0o);
                            } else if (zArr[i2]) {
                                interfaceC4918ooO0oooO0o.resetPosition(this.f10838OooooOoooo);
                            }
                        }
                        i2++;
                    }
                    m9096O0oOoO0oOo(zArr2);
                } else {
                    i = 4;
                    this.f10819OOoOOOoO.m9441Oo0OoOo0Oo(c4916ooO00ooO00M9432O0oOoO0oOo);
                    if (c4916ooO00ooO00M9432O0oOoO0oOo.f11459oOOoooOOoo) {
                        c4916ooO00ooO00M9432O0oOoO0oOo.m9695oOooOoOooO(c1179OoO0OoO0M9687OOoOOOoO, Math.max(c4916ooO00ooO00M9432O0oOoO0oOo.f11449O00ooO00oo.f11198oOooooOooo, c4916ooO00ooO00M9432O0oOoO0oOo.m9690Oo0OoOo0Oo(this.f10838OooooOoooo)), false);
                    }
                }
                m9107OoO0OOoO0O(true);
                if (this.f10824Oo0oOOo0oO.f11377O000oO000o != i) {
                    m9119o0000o0000();
                    m9182ooO0OooO0O();
                    this.f10808O0o00O0o00.sendEmptyMessage(2);
                    return;
                }
                return;
            }
            if (c4916ooO00ooO00M9432O0oOoO0oOo == c4916ooO00ooO00M9433O0oo0O0oo0) {
                z = false;
            }
        }
    }

    /* renamed from: o0Ooƹo0Ooൕƹ, reason: contains not printable characters */
    public void m9138o0Ooo0Oo(int i, int i2, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) {
        this.f10808O0o00O0o00.obtainMessage(20, i, i2, interfaceC1209OoO0oOoO0o).sendToTarget();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3 A[PHI: r4 r5 r7
  0x00a3: PHI (r4v3 com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ) = 
  (r4v2 com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ)
  (r4v8 com.google.android.exoplayer2.source.O0Oo0ũO0Oo0ಒũ$oOoooĚoOoooюĚ)
 binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r5v2 long) = (r5v1 long), (r5v5 long) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a3: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0078, B:32:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: o0o00Ƽo0o00ҸƼ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9139o0o00o0o00(boolean r29, boolean r30, boolean r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C4850o0OoOo0OoO.m9139o0o00o0o00(boolean, boolean, boolean, boolean):void");
    }

    /* renamed from: o0o0Oƾo0o0Oĉƾ, reason: contains not printable characters */
    public final void m9140o0o0Oo0o0O(long j) {
        C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo();
        long jM9691Oo0o0Oo0o0 = c4916ooO00ooO00M9432O0oOoO0oOo == null ? j + MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US : c4916ooO00ooO00M9432O0oOoO0oOo.m9691Oo0o0Oo0o0(j);
        this.f10838OooooOoooo = jM9691Oo0o0Oo0o0;
        this.f10816O0ooO0oo.m8315oOOoooOOoo(jM9691Oo0o0Oo0o0);
        for (InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o : this.f10844oOOoooOOoo) {
            if (m9081OoooOooo(interfaceC4918ooO0oooO0o)) {
                interfaceC4918ooO0oooO0o.resetPosition(this.f10838OooooOoooo);
            }
        }
        m9128o00ooo00oo();
    }

    /* renamed from: o0o0ƽo0o0Ȋƽ, reason: contains not printable characters */
    public final void m9141o0o0o0o0() {
        C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo();
        this.f10828OoOO0OoOO0 = c4916ooO00ooO00M9432O0oOoO0oOo != null && c4916ooO00ooO00M9432O0oOoO0oOo.f11449O00ooO00oo.f11193O0OOoO0OOo && this.f10825OoO0OOoO0O;
    }

    /* renamed from: o0oOOǃo0oOO࣒ǃ, reason: contains not printable characters */
    public final void m9142o0oOOo0oOO(AbstractC4930oooooooooo abstractC4930oooooooooo, AbstractC4930oooooooooo abstractC4930oooooooooo2) {
        if (abstractC4930oooooooooo.m9723OOo0OOo0() && abstractC4930oooooooooo2.m9723OOo0OOo0()) {
            return;
        }
        int size = this.f10815O0oooO0ooo.size() - 1;
        while (size >= 0) {
            AbstractC4930oooooooooo abstractC4930oooooooooo3 = abstractC4930oooooooooo;
            AbstractC4930oooooooooo abstractC4930oooooooooo4 = abstractC4930oooooooooo2;
            if (!m9083o0oOo0oO((oOOoooOOoo) this.f10815O0oooO0ooo.get(size), abstractC4930oooooooooo3, abstractC4930oooooooooo4, this.f10830OoOooOoOoo, this.f10832Ooo00Ooo00, this.f10811O0oO0O0oO0, this.f10812O0oOOO0oOO)) {
                ((oOOoooOOoo) this.f10815O0oooO0ooo.get(size)).f10864oOOoooOOoo.m9661O0o00O0o00(false);
                this.f10815O0oooO0ooo.remove(size);
            }
            size--;
            abstractC4930oooooooooo = abstractC4930oooooooooo3;
            abstractC4930oooooooooo2 = abstractC4930oooooooooo4;
        }
        Collections.sort(this.f10815O0oooO0ooo);
    }

    /* renamed from: oO000ǋoO000ٷǋ, reason: contains not printable characters */
    public final void m9143oO000oO000(boolean z) throws ExoPlaybackException {
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = this.f10819OOoOOOoO.m9432O0oOoO0oOo().f11449O00ooO00oo.f11197oOooOoOooO;
        long jM9145oO00ooO00o = m9145oO00ooO00o(c4936oOooooOooo, this.f10824Oo0oOOo0oO.f11390O0ooO0oo, true, false);
        if (jM9145oO00ooO00o != this.f10824Oo0oOOo0oO.f11390O0ooO0oo) {
            C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
            this.f10824Oo0oOOo0oO = m9114Ooo00Ooo00(c4936oOooooOooo, jM9145oO00ooO00o, c4904oo00Ooo00O.f11392oOoOoOoO, c4904oo00Ooo00O.f11391oOOoooOOoo, z, 5);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:35|(7:(12:94|37|(1:45)(1:43)|46|47|89|48|(1:55)|56|57|58|59)(1:65)|92|77|78|79|58|59)|98|66|(1:68)(1:69)|70|71|(1:73)|74|96|75|76) */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x014b, code lost:
    
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* renamed from: oO00OǍoO00O߾Ǎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m9144oO00OoO00O(com.google.android.exoplayer2.C4850o0OoOo0OoO.O0OOoO0OOo r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C4850o0OoOo0OoO.m9144oO00OoO00O(com.google.android.exoplayer2.o0OoOƺo0OoOပƺ$O0OOoŨO0OOoચŨ):void");
    }

    /* renamed from: oO00oǏoO00oӊǏ, reason: contains not printable characters */
    public final long m9145oO00ooO00o(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j, boolean z, boolean z2) throws ExoPlaybackException {
        m9176oo0Oooo0Oo();
        this.f10831OoOoOoOo = false;
        if (z2 || this.f10824Oo0oOOo0oO.f11377O000oO000o == 3) {
            m9165oOoOOoOoOO(2);
        }
        C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo();
        C4916ooO00ooO00 c4916ooO00ooO00M9676O0OooO0Ooo = c4916ooO00ooO00M9432O0oOoO0oOo;
        while (c4916ooO00ooO00M9676O0OooO0Ooo != null && !c4936oOooooOooo.equals(c4916ooO00ooO00M9676O0OooO0Ooo.f11449O00ooO00oo.f11197oOooOoOooO)) {
            c4916ooO00ooO00M9676O0OooO0Ooo = c4916ooO00ooO00M9676O0OooO0Ooo.m9676O0OooO0Ooo();
        }
        if (z || c4916ooO00ooO00M9432O0oOoO0oOo != c4916ooO00ooO00M9676O0OooO0Ooo || (c4916ooO00ooO00M9676O0OooO0Ooo != null && c4916ooO00ooO00M9676O0OooO0Ooo.m9691Oo0o0Oo0o0(j) < 0)) {
            for (InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o : this.f10844oOOoooOOoo) {
                m9092O0o0OO0o0O(interfaceC4918ooO0oooO0o);
            }
            if (c4916ooO00ooO00M9676O0OooO0Ooo != null) {
                while (this.f10819OOoOOOoO.m9432O0oOoO0oOo() != c4916ooO00ooO00M9676O0OooO0Ooo) {
                    this.f10819OOoOOOoO.m9451oOooooOooo();
                }
                this.f10819OOoOOOoO.m9441Oo0OoOo0Oo(c4916ooO00ooO00M9676O0OooO0Ooo);
                c4916ooO00ooO00M9676O0OooO0Ooo.m9689Oo0OOOo0OO(MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US);
                m9095O0oOOO0oOO();
            }
        }
        if (c4916ooO00ooO00M9676O0OooO0Ooo != null) {
            this.f10819OOoOOOoO.m9441Oo0OoOo0Oo(c4916ooO00ooO00M9676O0OooO0Ooo);
            if (!c4916ooO00ooO00M9676O0OooO0Ooo.f11459oOOoooOOoo) {
                c4916ooO00ooO00M9676O0OooO0Ooo.f11449O00ooO00oo = c4916ooO00ooO00M9676O0OooO0Ooo.f11449O00ooO00oo.m9418oOooooOooo(j);
            } else if (c4916ooO00ooO00M9676O0OooO0Ooo.f11448O000oO000o) {
                j = c4916ooO00ooO00M9676O0OooO0Ooo.f11461oOooOoOooO.seekToUs(j);
                c4916ooO00ooO00M9676O0OooO0Ooo.f11461oOooOoOooO.discardBuffer(j - this.f10813O0oOoO0oOo, this.f10814O0oo0O0oo0);
            }
            m9140o0o0Oo0o0O(j);
            m9119o0000o0000();
        } else {
            this.f10819OOoOOOoO.m9422O00ooO00oo();
            m9140o0o0Oo0o0O(j);
        }
        m9107OoO0OOoO0O(false);
        this.f10808O0o00O0o00.sendEmptyMessage(2);
        return j;
    }

    /* renamed from: oO0O0ǊoO0O0ѰǊ, reason: contains not printable characters */
    public final void m9146oO0O0oO0O0(long j, long j2) {
        this.f10808O0o00O0o00.sendEmptyMessageAtTime(2, j + j2);
    }

    /* renamed from: oO0OOǎoO0OOĚǎ, reason: contains not printable characters */
    public final long m9147oO0OOoO0OO(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j, boolean z) {
        return m9145oO00ooO00o(c4936oOooooOooo, j, this.f10819OOoOOOoO.m9432O0oOoO0oOo() != this.f10819OOoOOOoO.m9433O0oo0O0oo0(), z);
    }

    /* renamed from: oO0OoǓoO0Oo̯Ǔ, reason: contains not printable characters */
    public final void m9148oO0OooO0Oo(C4912oo0o0oo0o0 c4912oo0o0oo0o0) {
        if (c4912oo0o0oo0o0.m9666oOoOoOoO() != this.f10810O0o0oO0o0o) {
            this.f10808O0o00O0o00.obtainMessage(15, c4912oo0o0oo0o0).sendToTarget();
            return;
        }
        m9091O0o00O0o00(c4912oo0o0oo0o0);
        int i = this.f10824Oo0oOOo0oO.f11377O000oO000o;
        if (i == 3 || i == 2) {
            this.f10808O0o00O0o00.sendEmptyMessage(2);
        }
    }

    /* renamed from: oO0o0ǔoO0o0Цǔ, reason: contains not printable characters */
    public final void m9149oO0o0oO0o0(final C4912oo0o0oo0o0 c4912oo0o0oo0o0) {
        Looper looperM9666oOoOoOoO = c4912oo0o0oo0o0.m9666oOoOoOoO();
        if (looperM9666oOoOoOoO.getThread().isAlive()) {
            this.f10817OOOoOOOo.createHandler(looperM9666oOoOoOoO, null).post(new Runnable() { // from class: com.google.android.exoplayer2.o0Ooƹo0Ooൕƹ
                @Override // java.lang.Runnable
                public final void run() {
                    C4850o0OoOo0OoO.m9075O000oO000o(this.f10873oOOoooOOoo, c4912oo0o0oo0o0);
                }
            });
        } else {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("TAG", "Trying to send message on a dead thread.");
            c4912oo0o0oo0o0.m9661O0o00O0o00(false);
        }
    }

    /* renamed from: oO0oOǖoO0oOฒǖ, reason: contains not printable characters */
    public final void m9150oO0oOoO0oO(InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o, long j) {
        interfaceC4918ooO0oooO0o.setCurrentStreamFinal();
        if (interfaceC4918ooO0oooO0o instanceof C1114O0oOoO0oOo) {
            ((C1114O0oOoO0oOo) interfaceC4918ooO0oooO0o).m1778OoOooOoOoo(j);
        }
    }

    /* renamed from: oO0ooǗoO0ooԍǗ, reason: contains not printable characters */
    public final void m9151oO0oooO0oo(boolean z, AtomicBoolean atomicBoolean) {
        if (this.f10833Ooo0OOoo0O != z) {
            this.f10833Ooo0OOoo0O = z;
            if (!z) {
                for (InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o : this.f10844oOOoooOOoo) {
                    if (!m9081OoooOooo(interfaceC4918ooO0oooO0o) && this.f10802O000oO000o.remove(interfaceC4918ooO0oooO0o)) {
                        interfaceC4918ooO0oooO0o.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* renamed from: oO0oǕoO0oՏǕ, reason: contains not printable characters */
    public final void m9152oO0ooO0o(long j) {
        for (InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o : this.f10844oOOoooOOoo) {
            if (interfaceC4918ooO0oooO0o.getStream() != null) {
                m9150oO0oOoO0oO(interfaceC4918ooO0oooO0o, j);
            }
        }
    }

    /* renamed from: oOO00ǚoOO00ྰǚ, reason: contains not printable characters */
    public final void m9153oOO00oOO00(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        this.f10808O0o00O0o00.removeMessages(16);
        this.f10816O0ooO0oo.mo8318oOooooOooo(c4906oo0O0oo0O0);
    }

    /* renamed from: oOO0OǜoOO0Oβǜ, reason: contains not printable characters */
    public final void m9154oOO0OoOO0O(boolean z) {
        if (z == this.f10835OooOoOooOo) {
            return;
        }
        this.f10835OooOoOooOo = z;
        if (z || !this.f10824Oo0oOOo0oO.f11387O0oOOO0oOO) {
            return;
        }
        this.f10808O0o00O0o00.sendEmptyMessage(2);
    }

    /* renamed from: oOO0ǛoOO0ĝǛ, reason: contains not printable characters */
    public final void m9155oOO0oOO0(C4852oOooooOooo c4852oOooooOooo) throws Throwable {
        this.f10827OoO0OoO0.m9190oOooooOooo(1);
        if (c4852oOooooOooo.f10867oOoOoOoO != -1) {
            this.f10839OoooOooo = new O0OOoO0OOo(new C4915oo0ooo0o(c4852oOooooOooo.f10868oOooOoOooO, c4852oOooooOooo.f10869oOooooOooo), c4852oOooooOooo.f10867oOoOoOoO, c4852oOooooOooo.f10866oOOoooOOoo);
        }
        m9110OoOO0OoOO0(this.f10820Oo00oOo00o.m9479Oo0oOOo0oO(c4852oOooooOooo.f10868oOooOoOooO, c4852oOooooOooo.f10869oOooooOooo), false);
    }

    /* renamed from: oOOO0ǟoOOO0ࠡǟ, reason: contains not printable characters */
    public final void m9156oOOO0oOOO0(boolean z) throws ExoPlaybackException {
        this.f10825OoO0OOoO0O = z;
        m9141o0o0o0o0();
        if (!this.f10828OoOO0OoOO0 || this.f10819OOoOOOoO.m9433O0oo0O0oo0() == this.f10819OOoOOOoO.m9432O0oOoO0oOo()) {
            return;
        }
        m9143oO000oO000(true);
        m9107OoO0OOoO0O(false);
    }

    /* renamed from: oOOOOǡoOOOOՔǡ, reason: contains not printable characters */
    public final void m9157oOOOOoOOOO(boolean z, int i, boolean z2, int i2) {
        this.f10827OoO0OoO0.m9190oOooooOooo(z2 ? 1 : 0);
        this.f10827OoO0OoO0.m9189oOoOoOoO(i2);
        this.f10824Oo0oOOo0oO = this.f10824Oo0oOOo0oO.m9637oOOoooOOoo(z, i);
        this.f10831OoOoOoOo = false;
        m9170oo000oo000(z);
        if (!m9173oo00oo00()) {
            m9176oo0Oooo0Oo();
            m9182ooO0OooO0O();
            return;
        }
        int i3 = this.f10824Oo0oOOo0oO.f11377O000oO000o;
        if (i3 == 3) {
            m9174oo0O0oo0O0();
            this.f10808O0o00O0o00.sendEmptyMessage(2);
        } else if (i3 == 2) {
            this.f10808O0o00O0o00.sendEmptyMessage(2);
        }
    }

    /* renamed from: oOOOoǢoOOOoӿǢ, reason: contains not printable characters */
    public final void m9158oOOOooOOOo(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        m9153oOO00oOO00(c4906oo0O0oo0O0);
        m9112OoOooOoOoo(this.f10816O0ooO0oo.getPlaybackParameters(), true);
    }

    /* renamed from: oOOOǠoOOOྺǠ, reason: contains not printable characters */
    public void m9159oOOOoOOO(boolean z, int i) {
        this.f10808O0o00O0o00.obtainMessage(1, z ? 1 : 0, i).sendToTarget();
    }

    /* renamed from: oOOo0ǣoOOo0̞ǣ, reason: contains not printable characters */
    public final void m9160oOOo0oOOo0(int i) throws ExoPlaybackException {
        this.f10830OoOooOoOoo = i;
        if (!this.f10819OOoOOOoO.m9448OoOoOoOo(this.f10824Oo0oOOo0oO.f11393oOooOoOooO, i)) {
            m9143oO000oO000(true);
        }
        m9107OoO0OOoO0O(false);
    }

    @Override // com.google.android.exoplayer2.source.O0OOoO0OOo.oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo9161oOOoooOOoo(com.google.android.exoplayer2.source.O0OOoO0OOo o0OOoO0OOo) {
        this.f10808O0o00O0o00.obtainMessage(8, o0OOoO0OOo).sendToTarget();
    }

    /* renamed from: oOOoǤoOOoʬǤ, reason: contains not printable characters */
    public final void m9162oOOooOOo(C4920ooOOoooOOo c4920ooOOoooOOo) {
        this.f10823Oo0o0Oo0o0 = c4920ooOOoooOOo;
    }

    /* renamed from: oOo00ǦoOo00ႎǦ, reason: contains not printable characters */
    public final void m9163oOo00oOo00(boolean z) throws ExoPlaybackException {
        this.f10832Ooo00Ooo00 = z;
        if (!this.f10819OOoOOOoO.m9447OoOoOOoOoO(this.f10824Oo0oOOo0oO.f11393oOooOoOooO, z)) {
            m9143oO000oO000(true);
        }
        m9107OoO0OOoO0O(false);
    }

    /* renamed from: oOo0OǨoOo0OకǨ, reason: contains not printable characters */
    public final void m9164oOo0OoOo0O(InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) throws Throwable {
        this.f10827OoO0OoO0.m9190oOooooOooo(1);
        m9110OoOO0OoOO0(this.f10820Oo00oOo00o.m9480OoO0OoO0(interfaceC1209OoO0oOoO0o), false);
    }

    /* renamed from: oOoOOǫoOoOOͧǫ, reason: contains not printable characters */
    public final void m9165oOoOOoOoOO(int i) {
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
        if (c4904oo00Ooo00O.f11377O000oO000o != i) {
            if (i != 2) {
                this.f10842o000oo000o = -9223372036854775807L;
            }
            this.f10824Oo0oOOo0oO = c4904oo00Ooo00O.m9634O0O0oO0O0o(i);
        }
    }

    /* renamed from: oOoo0ǬoOoo0ŒǬ, reason: contains not printable characters */
    public final boolean m9166oOoo0oOoo0() {
        C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo;
        C4916ooO00ooO00 c4916ooO00ooO00M9676O0OooO0Ooo;
        return m9173oo00oo00() && !this.f10828OoOO0OoOO0 && (c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo()) != null && (c4916ooO00ooO00M9676O0OooO0Ooo = c4916ooO00ooO00M9432O0oOoO0oOo.m9676O0OooO0Ooo()) != null && this.f10838OooooOoooo >= c4916ooO00ooO00M9676O0OooO0Ooo.m9679O0o0oO0o0o() && c4916ooO00ooO00M9676O0OooO0Ooo.f11450O0O0oO0O0o;
    }

    @Override // com.google.android.exoplayer2.C4912oo0o0oo0o0.oOooOoOooO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public synchronized void mo9168oOooooOooo(C4912oo0o0oo0o0 c4912oo0o0oo0o0) {
        if (!this.f10826OoO0oOoO0o && this.f10810O0o0oO0o0o.getThread().isAlive()) {
            this.f10808O0o00O0o00.obtainMessage(14, c4912oo0o0oo0o0).sendToTarget();
            return;
        }
        AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        c4912oo0o0oo0o0.m9661O0o00O0o00(false);
    }

    /* renamed from: oOooǭoOooୢǭ, reason: contains not printable characters */
    public final boolean m9169oOoooOoo() {
        if (!m9117Oooo0Oooo0()) {
            return false;
        }
        C4916ooO00ooO00 c4916ooO00ooO00M9426O0OooO0Ooo = this.f10819OOoOOOoO.m9426O0OooO0Ooo();
        long jM9106Oo0oOOo0oO = m9106Oo0oOOo0oO(c4916ooO00ooO00M9426O0OooO0Ooo.m9677O0o00O0o00());
        long jM9690Oo0OoOo0Oo = c4916ooO00ooO00M9426O0OooO0Ooo == this.f10819OOoOOOoO.m9432O0oOoO0oOo() ? c4916ooO00ooO00M9426O0OooO0Ooo.m9690Oo0OoOo0Oo(this.f10838OooooOoooo) : c4916ooO00ooO00M9426O0OooO0Ooo.m9690Oo0OoOo0Oo(this.f10838OooooOoooo) - c4916ooO00ooO00M9426O0OooO0Ooo.f11449O00ooO00oo.f11198oOooooOooo;
        boolean zShouldContinueLoading = this.f10806O0Oo0O0Oo0.shouldContinueLoading(jM9690Oo0OoOo0Oo, jM9106Oo0oOOo0oO, this.f10816O0ooO0oo.getPlaybackParameters().f11401oOOoooOOoo);
        if (zShouldContinueLoading || jM9106Oo0oOOo0oO >= 500000) {
            return zShouldContinueLoading;
        }
        if (this.f10813O0oOoO0oOo <= 0 && !this.f10814O0oo0O0oo0) {
            return zShouldContinueLoading;
        }
        this.f10819OOoOOOoO.m9432O0oOoO0oOo().f11461oOooOoOooO.discardBuffer(this.f10824Oo0oOOo0oO.f11390O0ooO0oo, false);
        return this.f10806O0Oo0O0Oo0.shouldContinueLoading(jM9690Oo0OoOo0Oo, jM9106Oo0oOOo0oO, this.f10816O0ooO0oo.getPlaybackParameters().f11401oOOoooOOoo);
    }

    @Override // com.google.android.exoplayer2.C4781O0oO0O0oO0.oOooOoOooO
    public void onPlaybackParametersChanged(C4906oo0O0oo0O0 c4906oo0O0oo0O0) {
        this.f10808O0o00O0o00.obtainMessage(16, c4906oo0O0oo0O0).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.C4890oOoOOoOoOO.oOOoooOOoo
    public void onPlaylistUpdateRequested() {
        this.f10808O0o00O0o00.sendEmptyMessage(22);
    }

    @Override // p110Oo0OOo0O.AbstractC1178Oo0oOOo0oO.oOooOoOooO
    public void onTrackSelectionsInvalidated() {
        this.f10808O0o00O0o00.sendEmptyMessage(10);
    }

    /* renamed from: oo000ưoo000ວư, reason: contains not printable characters */
    public final void m9170oo000oo000(boolean z) {
        for (C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo(); c4916ooO00ooO00M9432O0oOoO0oOo != null; c4916ooO00ooO00M9432O0oOoO0oOo = c4916ooO00ooO00M9432O0oOoO0oOo.m9676O0OooO0Ooo()) {
            for (O0ooO0oo o0ooO0oo : c4916ooO00ooO00M9432O0oOoO0oOo.m9681O0oOOO0oOO().f3079oOoOoOoO) {
                if (o0ooO0oo != null) {
                    o0ooO0oo.onPlayWhenReadyChanged(z);
                }
            }
        }
    }

    /* renamed from: oo00Oǯoo00Oڻǯ, reason: contains not printable characters */
    public final boolean m9171oo00Ooo00O(boolean z) {
        if (this.f10836Oooo0Oooo0 == 0) {
            return m9118OooooOoooo();
        }
        if (!z) {
            return false;
        }
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
        if (!c4904oo00Ooo00O.f11379O0O0oO0O0o) {
            return true;
        }
        long targetLiveOffsetUs = m9172oo00ooo00o(c4904oo00Ooo00O.f11393oOooOoOooO, this.f10819OOoOOOoO.m9432O0oOoO0oOo().f11449O00ooO00oo.f11197oOooOoOooO) ? this.f10821Oo0OOOo0OO.getTargetLiveOffsetUs() : -9223372036854775807L;
        C4916ooO00ooO00 c4916ooO00ooO00M9426O0OooO0Ooo = this.f10819OOoOOOoO.m9426O0OooO0Ooo();
        return (c4916ooO00ooO00M9426O0OooO0Ooo.m9683O0oo0O0oo0() && c4916ooO00ooO00M9426O0OooO0Ooo.f11449O00ooO00oo.f11194O0Oo0O0Oo0) || (c4916ooO00ooO00M9426O0OooO0Ooo.f11449O00ooO00oo.f11197oOooOoOooO.m2654oOooooOooo() && !c4916ooO00ooO00M9426O0OooO0Ooo.f11459oOOoooOOoo) || this.f10806O0Oo0O0Oo0.shouldStartPlayback(m9105Oo0o0Oo0o0(), this.f10816O0ooO0oo.getPlaybackParameters().f11401oOOoooOOoo, this.f10831OoOoOoOo, targetLiveOffsetUs);
    }

    /* renamed from: oo00oǰoo00o݂ǰ, reason: contains not printable characters */
    public final boolean m9172oo00ooo00o(AbstractC4930oooooooooo abstractC4930oooooooooo, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        if (!c4936oOooooOooo.m2654oOooooOooo() && !abstractC4930oooooooooo.m9723OOo0OOo0()) {
            abstractC4930oooooooooo.m9722O0ooO0oo(abstractC4930oooooooooo.mo9498O0o0OO0o0O(c4936oOooooOooo.f3259oOooOoOooO, this.f10812O0oOOO0oOO).f11544O00ooO00oo, this.f10811O0oO0O0oO0);
            if (this.f10811O0oO0O0oO0.m9730O0OOoO0OOo()) {
                AbstractC4930oooooooooo.oOOoooOOoo oooooooooo = this.f10811O0oO0O0oO0;
                if (oooooooooo.f11523O0o0OO0o0O && oooooooooo.f11520O0Oo0O0Oo0 != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: oo00Ǯoo00ൾǮ, reason: contains not printable characters */
    public final boolean m9173oo00oo00() {
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
        return c4904oo00Ooo00O.f11384O0o0OO0o0O && c4904oo00Ooo00O.f11385O0o0oO0o0o == 0;
    }

    /* renamed from: oo0O0ǲoo0O0෯ǲ, reason: contains not printable characters */
    public final void m9174oo0O0oo0O0() {
        this.f10831OoOoOoOo = false;
        this.f10816O0ooO0oo.m8311O00ooO00oo();
        for (InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o : this.f10844oOOoooOOoo) {
            if (m9081OoooOooo(interfaceC4918ooO0oooO0o)) {
                interfaceC4918ooO0oooO0o.start();
            }
        }
    }

    /* renamed from: oo0OOǴoo0OOݷǴ, reason: contains not printable characters */
    public final void m9175oo0OOoo0OO(boolean z, boolean z2) {
        m9139o0o00o0o00(z || !this.f10833Ooo0OOoo0O, false, true, false);
        this.f10827OoO0OoO0.m9190oOooooOooo(z2 ? 1 : 0);
        this.f10806O0Oo0O0Oo0.onStopped();
        m9165oOoOOoOoOO(1);
    }

    /* renamed from: oo0Ooǵoo0Ooũǵ, reason: contains not printable characters */
    public final void m9176oo0Oooo0Oo() {
        this.f10816O0ooO0oo.m8312O0O0oO0O0o();
        for (InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o : this.f10844oOOoooOOoo) {
            if (m9081OoooOooo(interfaceC4918ooO0oooO0o)) {
                m9097O0oo0O0oo0(interfaceC4918ooO0oooO0o);
            }
        }
    }

    /* renamed from: oo0Oǳoo0Oಪǳ, reason: contains not printable characters */
    public void m9177oo0Ooo0O() {
        this.f10808O0o00O0o00.obtainMessage(6).sendToTarget();
    }

    /* renamed from: oo0o0Ƕoo0o0ƙǶ, reason: contains not printable characters */
    public final void m9178oo0o0oo0o0() {
        C4916ooO00ooO00 c4916ooO00ooO00M9426O0OooO0Ooo = this.f10819OOoOOOoO.m9426O0OooO0Ooo();
        boolean z = this.f10829OoOoOOoOoO || (c4916ooO00ooO00M9426O0OooO0Ooo != null && c4916ooO00ooO00M9426O0OooO0Ooo.f11461oOooOoOooO.isLoading());
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
        if (z != c4904oo00Ooo00O.f11379O0O0oO0O0o) {
            this.f10824Oo0oOOo0oO = c4904oo00Ooo00O.m9639oOooOoOooO(z);
        }
    }

    /* renamed from: oo0ooǸoo0ooໆǸ, reason: contains not printable characters */
    public final void m9179oo0oooo0oo() throws ExoPlaybackException {
        if (this.f10824Oo0oOOo0oO.f11393oOooOoOooO.m9723OOo0OOo0() || !this.f10820Oo00oOo00o.m9471O0oooO0ooo()) {
            return;
        }
        m9121o000oo000o();
        m9126o00Oo00O();
        m9124o00OOo00OO();
        m9123o00O0o00O0();
    }

    /* renamed from: oo0oǷoo0oӑǷ, reason: contains not printable characters */
    public final void m9180oo0ooo0o(Ooo00Ooo00 ooo00Ooo00, C1179OoO0OoO0 c1179OoO0OoO0) {
        this.f10806O0Oo0O0Oo0.mo8307oOooOoOooO(this.f10844oOOoooOOoo, ooo00Ooo00, c1179OoO0OoO0.f3079oOoOoOoO);
    }

    /* renamed from: ooO00ǒooO00Οǒ, reason: contains not printable characters */
    public final void m9181ooO00ooO00(C4912oo0o0oo0o0 c4912oo0o0oo0o0) {
        if (c4912oo0o0oo0o0.m9656O00ooO00oo() == -9223372036854775807L) {
            m9148oO0OooO0Oo(c4912oo0o0oo0o0);
            return;
        }
        if (this.f10824Oo0oOOo0oO.f11393oOooOoOooO.m9723OOo0OOo0()) {
            this.f10815O0oooO0ooo.add(new oOOoooOOoo(c4912oo0o0oo0o0));
            return;
        }
        oOOoooOOoo oooooooooo = new oOOoooOOoo(c4912oo0o0oo0o0);
        AbstractC4930oooooooooo abstractC4930oooooooooo = this.f10824Oo0oOOo0oO.f11393oOooOoOooO;
        if (!m9083o0oOo0oO(oooooooooo, abstractC4930oooooooooo, abstractC4930oooooooooo, this.f10830OoOooOoOoo, this.f10832Ooo00Ooo00, this.f10811O0oO0O0oO0, this.f10812O0oOOO0oOO)) {
            c4912oo0o0oo0o0.m9661O0o00O0o00(false);
        } else {
            this.f10815O0oooO0ooo.add(oooooooooo);
            Collections.sort(this.f10815O0oooO0ooo);
        }
    }

    /* renamed from: ooO0OǻooO0O९ǻ, reason: contains not printable characters */
    public final void m9182ooO0OooO0O() {
        C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo();
        if (c4916ooO00ooO00M9432O0oOoO0oOo == null) {
            return;
        }
        long discontinuity = c4916ooO00ooO00M9432O0oOoO0oOo.f11459oOOoooOOoo ? c4916ooO00ooO00M9432O0oOoO0oOo.f11461oOooOoOooO.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != -9223372036854775807L) {
            m9140o0o0Oo0o0O(discontinuity);
            if (discontinuity != this.f10824Oo0oOOo0oO.f11390O0ooO0oo) {
                C4904oo00Ooo00O c4904oo00Ooo00O = this.f10824Oo0oOOo0oO;
                long j = discontinuity;
                this.f10824Oo0oOOo0oO = m9114Ooo00Ooo00(c4904oo00Ooo00O.f11394oOooooOooo, j, c4904oo00Ooo00O.f11392oOoOoOoO, j, true, 5);
            }
        } else {
            long jM8313O0OOoO0OOo = this.f10816O0ooO0oo.m8313O0OOoO0OOo(c4916ooO00ooO00M9432O0oOoO0oOo != this.f10819OOoOOOoO.m9433O0oo0O0oo0());
            this.f10838OooooOoooo = jM8313O0OOoO0OOo;
            long jM9690Oo0OoOo0Oo = c4916ooO00ooO00M9432O0oOoO0oOo.m9690Oo0OoOo0Oo(jM8313O0OOoO0OOo);
            m9120o000Oo000O(this.f10824Oo0oOOo0oO.f11390O0ooO0oo, jM9690Oo0OoOo0Oo);
            this.f10824Oo0oOOo0oO.f11390O0ooO0oo = jM9690Oo0OoOo0Oo;
        }
        this.f10824Oo0oOOo0oO.f11388O0oOoO0oOo = this.f10819OOoOOOoO.m9426O0OooO0Ooo().m9675O0Oo0O0Oo0();
        this.f10824Oo0oOOo0oO.f11389O0oo0O0oo0 = m9105Oo0o0Oo0o0();
        C4904oo00Ooo00O c4904oo00Ooo00O2 = this.f10824Oo0oOOo0oO;
        if (c4904oo00Ooo00O2.f11384O0o0OO0o0O && c4904oo00Ooo00O2.f11377O000oO000o == 3 && m9172oo00ooo00o(c4904oo00Ooo00O2.f11393oOooOoOooO, c4904oo00Ooo00O2.f11394oOooooOooo) && this.f10824Oo0oOOo0oO.f11386O0oO0O0oO0.f11401oOOoooOOoo == 1.0f) {
            float adjustedPlaybackSpeed = this.f10821Oo0OOOo0OO.getAdjustedPlaybackSpeed(m9100OOOoOOOo(), m9105Oo0o0Oo0o0());
            if (this.f10816O0ooO0oo.getPlaybackParameters().f11401oOOoooOOoo != adjustedPlaybackSpeed) {
                m9153oOO00oOO00(this.f10824Oo0oOOo0oO.f11386O0oO0O0oO0.m9642oOoOoOoO(adjustedPlaybackSpeed));
                m9111OoOoOOoOoO(this.f10824Oo0oOOo0oO.f11386O0oO0O0oO0, this.f10816O0ooO0oo.getPlaybackParameters().f11401oOOoooOOoo, false, false);
            }
        }
    }

    /* renamed from: ooO0oǼooO0oοǼ, reason: contains not printable characters */
    public final void m9183ooO0oooO0o(AbstractC4930oooooooooo abstractC4930oooooooooo, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, AbstractC4930oooooooooo abstractC4930oooooooooo2, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2, long j, boolean z) {
        if (!m9172oo00ooo00o(abstractC4930oooooooooo, c4936oOooooOooo)) {
            C4906oo0O0oo0O0 c4906oo0O0oo0O0 = c4936oOooooOooo.m2654oOooooOooo() ? C4906oo0O0oo0O0.f11395O0O0oO0O0o : this.f10824Oo0oOOo0oO.f11386O0oO0O0oO0;
            if (this.f10816O0ooO0oo.getPlaybackParameters().equals(c4906oo0O0oo0O0)) {
                return;
            }
            m9153oOO00oOO00(c4906oo0O0oo0O0);
            m9111OoOoOOoOoO(this.f10824Oo0oOOo0oO.f11386O0oO0O0oO0, c4906oo0O0oo0O0.f11401oOOoooOOoo, false, false);
            return;
        }
        abstractC4930oooooooooo.m9722O0ooO0oo(abstractC4930oooooooooo.mo9498O0o0OO0o0O(c4936oOooooOooo.f3259oOooOoOooO, this.f10812O0oOOO0oOO).f11544O00ooO00oo, this.f10811O0oO0O0oO0);
        this.f10821Oo0OOOo0OO.mo8299oOooOoOooO((C4863o0ooOo0ooO.O0O0oO0O0o) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10811O0oO0O0oO0.f11525O0oO0O0oO0));
        if (j != -9223372036854775807L) {
            this.f10821Oo0OOOo0OO.setTargetLiveOffsetOverrideUs(m9101OOoOOOoO(abstractC4930oooooooooo, c4936oOooooOooo.f3259oOooOoOooO, j));
            return;
        }
        if (!AbstractC6462OooOoOooOo.m17674oOoOoOoO(!abstractC4930oooooooooo2.m9723OOo0OOo0() ? abstractC4930oooooooooo2.m9722O0ooO0oo(abstractC4930oooooooooo2.mo9498O0o0OO0o0O(c4936oOooooOooo2.f3259oOooOoOooO, this.f10812O0oOOO0oOO).f11544O00ooO00oo, this.f10811O0oO0O0oO0).f11532oOOoooOOoo : null, this.f10811O0oO0O0oO0.f11532oOOoooOOoo) || z) {
            this.f10821Oo0OOOo0OO.setTargetLiveOffsetOverrideUs(-9223372036854775807L);
        }
    }

    /* renamed from: ooOOȀooOOǖȀ, reason: contains not printable characters */
    public final synchronized void m9184ooOOooOO(InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO, long j) {
        long jElapsedRealtime = this.f10817OOOoOOOo.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) interfaceC5165OOoOOOoO.get()).booleanValue() && j > 0) {
            try {
                this.f10817OOOoOOOo.onThreadBlocked();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = jElapsedRealtime - this.f10817OOOoOOOo.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: ooOo0ǾooOo0পǾ, reason: contains not printable characters */
    public final void m9185ooOo0ooOo0(float f) {
        for (C4916ooO00ooO00 c4916ooO00ooO00M9432O0oOoO0oOo = this.f10819OOoOOOoO.m9432O0oOoO0oOo(); c4916ooO00ooO00M9432O0oOoO0oOo != null; c4916ooO00ooO00M9432O0oOoO0oOo = c4916ooO00ooO00M9432O0oOoO0oOo.m9676O0OooO0Ooo()) {
            for (O0ooO0oo o0ooO0oo : c4916ooO00ooO00M9432O0oOoO0oOo.m9681O0oOOO0oOO().f3079oOoOoOoO) {
                if (o0ooO0oo != null) {
                    o0ooO0oo.onPlaybackSpeed(f);
                }
            }
        }
    }
}
