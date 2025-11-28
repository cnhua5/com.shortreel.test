package p110Oo0OOo0O;

import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.emoji2.text.ExecutorC1895oOooOoOooO;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.C4921ooOOooOO;
import com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo;
import com.google.android.exoplayer2.InterfaceC4922ooOo0ooOo0;
import com.google.android.exoplayer2.audio.C4810oOooOoOooO;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import com.google.common.base.InterfaceC5160O0oOoO0oOo;
import com.google.common.collect.AbstractC5178O0oOOO0oOO;
import com.google.common.collect.AbstractC5213OoooOooo;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import p110Oo0OOo0O.C1167O0o0oO0o0o;
import p110Oo0OOo0O.C1177Oo0OoOo0Oo;
import p110Oo0OOo0O.C1181oOooOoOooO;
import p110Oo0OOo0O.O0ooO0oo;
import p110Oo0OOo0O.OOOoOOOo;
import p120Oo0oOo0o.OoOoOOoOoO;
import p120Oo0oOo0o.Ooo00Ooo00;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6464oOOoooOOoo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů */
/* loaded from: classes4.dex */
public class C1167O0o0oO0o0o extends OOOoOOOo {

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static final AbstractC5213OoooOooo f2857O0o00O0o00 = AbstractC5213OoooOooo.m11063oOooooOooo(new Comparator() { // from class: Oo0OɗOo0Oકɗ.oOOooşoOOooವş
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C1167O0o0oO0o0o.m2296O0oOoO0oOo((Integer) obj, (Integer) obj2);
        }
    });

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static final AbstractC5213OoooOooo f2858O0o0OO0o0O = AbstractC5213OoooOooo.m11063oOooooOooo(new Comparator() { // from class: Oo0OɗOo0Oકɗ.O000oŠO000o͗Š
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C1167O0o0oO0o0o.m2295O0oOOO0oOO((Integer) obj, (Integer) obj2);
        }
    });

    /* renamed from: O000oŠO000o͗Š */
    public final Context f2859O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final O0ooO0oo.InterfaceC1175oOooooOooo f2860O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f2861O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public oOOoooOOoo f2862O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public O00ooO00oo f2863O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public C4810oOooOoOooO f2864O0OooO0Ooo;

    /* renamed from: oOOooşoOOooವş */
    public final Object f2865oOOoooOOoo;

    /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$O000oŠO000o͗Š */
    public static final class O000oO000o implements InterfaceC4777O0OooO0Ooo {

        /* renamed from: O0OOoŨO0OOoચŨ */
        public static final String f2866O0OOoO0OOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(0);

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public static final String f2867O0Oo0O0Oo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1);

        /* renamed from: O0OooūO0Oooېū */
        public static final String f2868O0OooO0Ooo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(2);

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f2869O0o00O0o00 = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: Oo0OɗOo0Oકɗ.O0oOOŲO0oOOࢲŲ
            @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
            public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
                return C1167O0o0oO0o0o.O000oO000o.m2330oOooOoOooO(bundle);
            }
        };

        /* renamed from: O000oŠO000o͗Š */
        public final int[] f2870O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final int f2871O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final int f2872O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş */
        public final int f2873oOOoooOOoo;

        public O000oO000o(int i, int[] iArr, int i2) {
            this.f2873oOOoooOOoo = i;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f2870O000oO000o = iArrCopyOf;
            this.f2871O00ooO00oo = iArr.length;
            this.f2872O0O0oO0O0o = i2;
            Arrays.sort(iArrCopyOf);
        }

        /* renamed from: oOooOęoOooOၑę */
        public static /* synthetic */ O000oO000o m2330oOooOoOooO(Bundle bundle) {
            int i = bundle.getInt(f2866O0OOoO0OOo, -1);
            int[] intArray = bundle.getIntArray(f2867O0Oo0O0Oo0);
            int i2 = bundle.getInt(f2868O0OooO0Ooo, -1);
            AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= 0 && i2 >= 0);
            AbstractC6466oOooOoOooO.m17693O000oO000o(intArray);
            return new O000oO000o(i, intArray, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && O000oO000o.class == obj.getClass()) {
                O000oO000o o000oO000o = (O000oO000o) obj;
                if (this.f2873oOOoooOOoo == o000oO000o.f2873oOOoooOOoo && Arrays.equals(this.f2870O000oO000o, o000oO000o.f2870O000oO000o) && this.f2872O0O0oO0O0o == o000oO000o.f2872O0O0oO0O0o) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((this.f2873oOOoooOOoo * 31) + Arrays.hashCode(this.f2870O000oO000o)) * 31) + this.f2872O0O0oO0O0o;
        }

        @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(f2866O0OOoO0OOo, this.f2873oOOoooOOoo);
            bundle.putIntArray(f2867O0Oo0O0Oo0, this.f2870O000oO000o);
            bundle.putInt(f2868O0OooO0Ooo, this.f2872O0O0oO0O0o);
            return bundle;
        }
    }

    /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$O00ooťO00ooӂť */
    public static class O00ooO00oo {

        /* renamed from: oOOooşoOOooವş */
        public Spatializer$OnSpatializerStateChangedListener f2874oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public Handler f2875oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final Spatializer f2876oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final boolean f2877oOooooOooo;

        /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$O00ooťO00ooӂť$oOooOęoOooOၑę */
        public class oOooOoOooO implements Spatializer$OnSpatializerStateChangedListener {

            /* renamed from: oOooOęoOooOၑę */
            public final /* synthetic */ C1167O0o0oO0o0o f2878oOooOoOooO;

            public oOooOoOooO(O00ooO00oo o00ooO00oo, C1167O0o0oO0o0o c1167O0o0oO0o0o) {
                this.f2878oOooOoOooO = c1167O0o0oO0o0o;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
                this.f2878oOooOoOooO.m2322Ooo0oOoo0o();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
                this.f2878oOooOoOooO.m2322Ooo0oOoo0o();
            }
        }

        public O00ooO00oo(Spatializer spatializer) {
            this.f2876oOooOoOooO = spatializer;
            this.f2877oOooooOooo = spatializer.getImmersiveAudioLevel() != 0;
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public static O00ooO00oo m2331O0O0oO0O0o(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new O00ooO00oo(audioManager.getSpatializer());
        }

        /* renamed from: O000oŠO000o͗Š */
        public boolean m2332O000oO000o() {
            return this.f2877oOooooOooo;
        }

        /* renamed from: O00ooťO00ooӂť */
        public void m2333O00ooO00oo() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.f2874oOOoooOOoo;
            if (spatializer$OnSpatializerStateChangedListener == null || this.f2875oOoOoOoO == null) {
                return;
            }
            this.f2876oOooOoOooO.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            ((Handler) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f2875oOoOoOoO)).removeCallbacksAndMessages(null);
            this.f2875oOoOoOoO = null;
            this.f2874oOOoooOOoo = null;
        }

        /* renamed from: oOOooşoOOooವş */
        public boolean m2334oOOoooOOoo() {
            return this.f2876oOooOoOooO.isEnabled();
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public boolean m2335oOoOoOoO() {
            return this.f2876oOooOoOooO.isAvailable();
        }

        /* renamed from: oOooOęoOooOၑę */
        public boolean m2336oOooOoOooO(C4810oOooOoOooO c4810oOooOoOooO, C4857o0o0o0o0 c4857o0o0o0o0) throws IllegalArgumentException {
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(AbstractC6462OooOoOooOo.m17607OoO0OOoO0O(("audio/eac3-joc".equals(c4857o0o0o0o0.f10920O0oOOO0oOO) && c4857o0o0o0o0.f10935OoO0OoO0 == 16) ? 12 : c4857o0o0o0o0.f10935OoO0OoO0));
            int i = c4857o0o0o0o0.f10934OoO0oOoO0o;
            if (i != -1) {
                channelMask.setSampleRate(i);
            }
            return this.f2876oOooOoOooO.canBeSpatialized(c4810oOooOoOooO.m8533oOooooOooo().f10329oOooOoOooO, channelMask.build());
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public void m2337oOooooOooo(C1167O0o0oO0o0o c1167O0o0oO0o0o, Looper looper) {
            if (this.f2874oOOoooOOoo == null && this.f2875oOoOoOoO == null) {
                this.f2874oOOoooOOoo = new oOooOoOooO(this, c1167O0o0oO0o0o);
                Handler handler = new Handler(looper);
                this.f2875oOoOoOoO = handler;
                Spatializer spatializer = this.f2876oOooOoOooO;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new ExecutorC1895oOooOoOooO(handler), this.f2874oOOoooOOoo);
            }
        }
    }

    /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$O0O0oŦO0O0oࢼŦ */
    public static final class O0O0oO0O0o extends O0OOoO0OOo implements Comparable {

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final int f2879O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final boolean f2880O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū */
        public final boolean f2881O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public final boolean f2882O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public final int f2883O0o0OO0o0O;

        /* renamed from: O0o0oůO0o0oͻů */
        public final int f2884O0o0oO0o0o;

        /* renamed from: O0oO0űO0oO0ƙű */
        public final int f2885O0oO0O0oO0;

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public final int f2886O0oOOO0oOO;

        /* renamed from: O0oOoųO0oOoৈų */
        public final boolean f2887O0oOoO0oOo;

        public O0O0oO0O0o(int i, OoOoOOoOoO ooOoOOoOoO, int i2, oOOoooOOoo oooooooooo, int i3, String str) {
            int iM2310OoO0OoO0;
            super(i, ooOoOOoOoO, i2);
            int i4 = 0;
            this.f2880O0Oo0O0Oo0 = C1167O0o0oO0o0o.m2314Ooo00Ooo00(i3, false);
            int i5 = this.f2890O0O0oO0O0o.f10912O0O0oO0O0o & (~oooooooooo.f3042Oo0OOOo0OO);
            this.f2881O0OooO0Ooo = (i5 & 1) != 0;
            this.f2882O0o00O0o00 = (i5 & 2) != 0;
            Oo00oOo00o oo00oOo00oM10883OOOoOOOo = oooooooooo.f3040OOoOOOoO.isEmpty() ? Oo00oOo00o.m10883OOOoOOOo("") : oooooooooo.f3040OOoOOOoO;
            int i6 = 0;
            while (true) {
                if (i6 >= oo00oOo00oM10883OOOoOOOo.size()) {
                    i6 = Integer.MAX_VALUE;
                    iM2310OoO0OoO0 = 0;
                    break;
                } else {
                    iM2310OoO0OoO0 = C1167O0o0oO0o0o.m2310OoO0OoO0(this.f2890O0O0oO0O0o, (String) oo00oOo00oM10883OOOoOOOo.get(i6), oooooooooo.f3043Oo0OoOo0Oo);
                    if (iM2310OoO0OoO0 > 0) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
            this.f2883O0o0OO0o0O = i6;
            this.f2884O0o0oO0o0o = iM2310OoO0OoO0;
            int iM2311OoOO0OoOO0 = C1167O0o0oO0o0o.m2311OoOO0OoOO0(this.f2890O0O0oO0O0o.f10913O0OOoO0OOo, oooooooooo.f3041Oo00oOo00o);
            this.f2885O0oO0O0oO0 = iM2311OoOO0OoOO0;
            this.f2887O0oOoO0oOo = (this.f2890O0O0oO0O0o.f10913O0OOoO0OOo & 1088) != 0;
            int iM2310OoO0OoO02 = C1167O0o0oO0o0o.m2310OoO0OoO0(this.f2890O0O0oO0O0o, str, C1167O0o0oO0o0o.m2316OooOoOooOo(str) == null);
            this.f2886O0oOOO0oOO = iM2310OoO0OoO02;
            boolean z = iM2310OoO0OoO0 > 0 || (oooooooooo.f3040OOoOOOoO.isEmpty() && iM2311OoOO0OoOO0 > 0) || this.f2881O0OooO0Ooo || (this.f2882O0o00O0o00 && iM2310OoO0OoO02 > 0);
            if (C1167O0o0oO0o0o.m2314Ooo00Ooo00(i3, oooooooooo.f2935o0oOOo0oOO) && z) {
                i4 = 1;
            }
            this.f2879O0OOoO0OOo = i4;
        }

        /* renamed from: O000oŠO000o͗Š */
        public static Oo00oOo00o m2338O000oO000o(int i, OoOoOOoOoO ooOoOOoOoO, oOOoooOOoo oooooooooo, int[] iArr, String str) {
            Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
            for (int i2 = 0; i2 < ooOoOOoOoO.f3316oOOoooOOoo; i2++) {
                c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(new O0O0oO0O0o(i, ooOoOOoOoO, i2, oooooooooo, iArr[i2], str));
            }
            return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public static int m2339oOoOoOoO(List list, List list2) {
            return ((O0O0oO0O0o) list.get(0)).compareTo((O0O0oO0O0o) list2.get(0));
        }

        @Override // p110Oo0OOo0O.C1167O0o0oO0o0o.O0OOoO0OOo
        /* renamed from: O00ooťO00ooӂť */
        public boolean mo2343oOooooOooo(O0O0oO0O0o o0O0oO0O0o) {
            return false;
        }

        @Override // java.lang.Comparable
        /* renamed from: oOOooşoOOooವş */
        public int compareTo(O0O0oO0O0o o0O0oO0O0o) {
            AbstractC5178O0oOOO0oOO abstractC5178O0oOOO0oOOMo10842oOOoooOOoo = AbstractC5178O0oOOO0oOO.m10833O0OooO0Ooo().mo10839O0O0oO0O0o(this.f2880O0Oo0O0Oo0, o0O0oO0O0o.f2880O0Oo0O0Oo0).mo10838O00ooO00oo(Integer.valueOf(this.f2883O0o0OO0o0O), Integer.valueOf(o0O0oO0O0o.f2883O0o0OO0o0O), AbstractC5213OoooOooo.m11062oOoOoOoO().mo11041O000oO000o()).mo10842oOOoooOOoo(this.f2884O0o0oO0o0o, o0O0oO0O0o.f2884O0o0oO0o0o).mo10842oOOoooOOoo(this.f2885O0oO0O0oO0, o0O0oO0O0o.f2885O0oO0O0oO0).mo10839O0O0oO0O0o(this.f2881O0OooO0Ooo, o0O0oO0O0o.f2881O0OooO0Ooo).mo10838O00ooO00oo(Boolean.valueOf(this.f2882O0o00O0o00), Boolean.valueOf(o0O0oO0O0o.f2882O0o00O0o00), this.f2884O0o0oO0o0o == 0 ? AbstractC5213OoooOooo.m11062oOoOoOoO() : AbstractC5213OoooOooo.m11062oOoOoOoO().mo11041O000oO000o()).mo10842oOOoooOOoo(this.f2886O0oOOO0oOO, o0O0oO0O0o.f2886O0oOOO0oOO);
            if (this.f2885O0oO0O0oO0 == 0) {
                abstractC5178O0oOOO0oOOMo10842oOOoooOOoo = abstractC5178O0oOOO0oOOMo10842oOOoooOOoo.mo10840O0OOoO0OOo(this.f2887O0oOoO0oOo, o0O0oO0O0o.f2887O0oOoO0oOo);
            }
            return abstractC5178O0oOOO0oOOMo10842oOOoooOOoo.mo10841O0Oo0O0Oo0();
        }

        @Override // p110Oo0OOo0O.C1167O0o0oO0o0o.O0OOoO0OOo
        /* renamed from: oOooOęoOooOၑę */
        public int mo2342oOooOoOooO() {
            return this.f2879O0OOoO0OOo;
        }
    }

    /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$O0OOoŨO0OOoચŨ */
    public static abstract class O0OOoO0OOo {

        /* renamed from: O000oŠO000o͗Š */
        public final OoOoOOoOoO f2888O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public final int f2889O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public final C4857o0o0o0o0 f2890O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş */
        public final int f2891oOOoooOOoo;

        /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$O0OOoŨO0OOoચŨ$oOooOęoOooOၑę */
        public interface oOooOoOooO {
            /* renamed from: oOooOęoOooOၑę */
            List mo2292oOooOoOooO(int i, OoOoOOoOoO ooOoOOoOoO, int[] iArr);
        }

        public O0OOoO0OOo(int i, OoOoOOoOoO ooOoOOoOoO, int i2) {
            this.f2891oOOoooOOoo = i;
            this.f2888O000oO000o = ooOoOOoOoO;
            this.f2889O00ooO00oo = i2;
            this.f2890O0O0oO0O0o = ooOoOOoOoO.m2670oOoOoOoO(i2);
        }

        /* renamed from: oOooOęoOooOၑę */
        public abstract int mo2342oOooOoOooO();

        /* renamed from: oOoooĚoOoooюĚ */
        public abstract boolean mo2343oOooooOooo(O0OOoO0OOo o0OOoO0OOo);
    }

    /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$O0Oo0ũO0Oo0ಒũ */
    public static final class O0Oo0O0Oo0 extends O0OOoO0OOo {

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final boolean f2892O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final oOOoooOOoo f2893O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū */
        public final boolean f2894O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public final boolean f2895O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public final int f2896O0o0OO0o0O;

        /* renamed from: O0o0oůO0o0oͻů */
        public final int f2897O0o0oO0o0o;

        /* renamed from: O0oO0űO0oO0ƙű */
        public final int f2898O0oO0O0oO0;

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public final int f2899O0oOOO0oOO;

        /* renamed from: O0oOoųO0oOoৈų */
        public final boolean f2900O0oOoO0oOo;

        /* renamed from: O0oo0ŴO0oo0ဉŴ */
        public final boolean f2901O0oo0O0oo0;

        /* renamed from: O0oooŷO0oooـŷ */
        public final boolean f2902O0oooO0ooo;

        /* renamed from: O0ooŵO0ooॷŵ */
        public final int f2903O0ooO0oo;

        /* renamed from: OOOoźOOOoօź */
        public final boolean f2904OOOoOOOo;

        /* renamed from: OOo0ŻOOo0૭Ż */
        public final int f2905OOo0OOo0;

        /* JADX WARN: Removed duplicated region for block: B:113:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x0079  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public O0Oo0O0Oo0(int r5, p120Oo0oOo0o.OoOoOOoOoO r6, int r7, p110Oo0OOo0O.C1167O0o0oO0o0o.oOOoooOOoo r8, int r9, int r10, boolean r11) {
            /*
                Method dump skipped, instructions count: 246
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p110Oo0OOo0O.C1167O0o0oO0o0o.O0Oo0O0Oo0.<init>(int, Oo0oɈOo0oٰɈ.OoOoOƓOoOoOಢƓ, int, Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$oOOooşoOOooವş, int, int, boolean):void");
        }

        /* renamed from: O000oŠO000o͗Š */
        public static int m2344O000oO000o(O0Oo0O0Oo0 o0Oo0O0Oo0, O0Oo0O0Oo0 o0Oo0O0Oo02) {
            AbstractC5178O0oOOO0oOO abstractC5178O0oOOO0oOOMo10839O0O0oO0O0o = AbstractC5178O0oOOO0oOO.m10833O0OooO0Ooo().mo10839O0O0oO0O0o(o0Oo0O0Oo0.f2895O0o00O0o00, o0Oo0O0Oo02.f2895O0o00O0o00).mo10842oOOoooOOoo(o0Oo0O0Oo0.f2899O0oOOO0oOO, o0Oo0O0Oo02.f2899O0oOOO0oOO).mo10839O0O0oO0O0o(o0Oo0O0Oo0.f2900O0oOoO0oOo, o0Oo0O0Oo02.f2900O0oOoO0oOo).mo10839O0O0oO0O0o(o0Oo0O0Oo0.f2892O0OOoO0OOo, o0Oo0O0Oo02.f2892O0OOoO0OOo).mo10839O0O0oO0O0o(o0Oo0O0Oo0.f2894O0OooO0Ooo, o0Oo0O0Oo02.f2894O0OooO0Ooo).mo10838O00ooO00oo(Integer.valueOf(o0Oo0O0Oo0.f2898O0oO0O0oO0), Integer.valueOf(o0Oo0O0Oo02.f2898O0oO0O0oO0), AbstractC5213OoooOooo.m11062oOoOoOoO().mo11041O000oO000o()).mo10839O0O0oO0O0o(o0Oo0O0Oo0.f2902O0oooO0ooo, o0Oo0O0Oo02.f2902O0oooO0ooo).mo10839O0O0oO0O0o(o0Oo0O0Oo0.f2904OOOoOOOo, o0Oo0O0Oo02.f2904OOOoOOOo);
            if (o0Oo0O0Oo0.f2902O0oooO0ooo && o0Oo0O0Oo0.f2904OOOoOOOo) {
                abstractC5178O0oOOO0oOOMo10839O0O0oO0O0o = abstractC5178O0oOOO0oOOMo10839O0O0oO0O0o.mo10842oOOoooOOoo(o0Oo0O0Oo0.f2905OOo0OOo0, o0Oo0O0Oo02.f2905OOo0OOo0);
            }
            return abstractC5178O0oOOO0oOOMo10839O0O0oO0O0o.mo10841O0Oo0O0Oo0();
        }

        /* renamed from: O00ooťO00ooӂť */
        public static int m2345O00ooO00oo(O0Oo0O0Oo0 o0Oo0O0Oo0, O0Oo0O0Oo0 o0Oo0O0Oo02) {
            AbstractC5213OoooOooo abstractC5213OoooOoooMo11041O000oO000o = (o0Oo0O0Oo0.f2892O0OOoO0OOo && o0Oo0O0Oo0.f2895O0o00O0o00) ? C1167O0o0oO0o0o.f2857O0o00O0o00 : C1167O0o0oO0o0o.f2857O0o00O0o00.mo11041O000oO000o();
            return AbstractC5178O0oOOO0oOO.m10833O0OooO0Ooo().mo10838O00ooO00oo(Integer.valueOf(o0Oo0O0Oo0.f2896O0o0OO0o0O), Integer.valueOf(o0Oo0O0Oo02.f2896O0o0OO0o0O), o0Oo0O0Oo0.f2893O0Oo0O0Oo0.f3044Oo0o0Oo0o0 ? C1167O0o0oO0o0o.f2857O0o00O0o00.mo11041O000oO000o() : C1167O0o0oO0o0o.f2858O0o0OO0o0O).mo10838O00ooO00oo(Integer.valueOf(o0Oo0O0Oo0.f2897O0o0oO0o0o), Integer.valueOf(o0Oo0O0Oo02.f2897O0o0oO0o0o), abstractC5213OoooOoooMo11041O000oO000o).mo10838O00ooO00oo(Integer.valueOf(o0Oo0O0Oo0.f2896O0o0OO0o0O), Integer.valueOf(o0Oo0O0Oo02.f2896O0o0OO0o0O), abstractC5213OoooOoooMo11041O000oO000o).mo10841O0Oo0O0Oo0();
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public static int m2346O0O0oO0O0o(List list, List list2) {
            return AbstractC5178O0oOOO0oOO.m10833O0OooO0Ooo().mo10838O00ooO00oo((O0Oo0O0Oo0) Collections.max(list, new Comparator() { // from class: Oo0OɗOo0Oકɗ.O0oOoųO0oOoৈų
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C1167O0o0oO0o0o.O0Oo0O0Oo0.m2344O000oO000o((C1167O0o0oO0o0o.O0Oo0O0Oo0) obj, (C1167O0o0oO0o0o.O0Oo0O0Oo0) obj2);
                }
            }), (O0Oo0O0Oo0) Collections.max(list2, new Comparator() { // from class: Oo0OɗOo0Oકɗ.O0oOoųO0oOoৈų
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C1167O0o0oO0o0o.O0Oo0O0Oo0.m2344O000oO000o((C1167O0o0oO0o0o.O0Oo0O0Oo0) obj, (C1167O0o0oO0o0o.O0Oo0O0Oo0) obj2);
                }
            }), new Comparator() { // from class: Oo0OɗOo0Oકɗ.O0oOoųO0oOoৈų
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C1167O0o0oO0o0o.O0Oo0O0Oo0.m2344O000oO000o((C1167O0o0oO0o0o.O0Oo0O0Oo0) obj, (C1167O0o0oO0o0o.O0Oo0O0Oo0) obj2);
                }
            }).mo10842oOOoooOOoo(list.size(), list2.size()).mo10838O00ooO00oo((O0Oo0O0Oo0) Collections.max(list, new Comparator() { // from class: Oo0OɗOo0Oકɗ.O0oo0ŴO0oo0ဉŴ
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C1167O0o0oO0o0o.O0Oo0O0Oo0.m2345O00ooO00oo((C1167O0o0oO0o0o.O0Oo0O0Oo0) obj, (C1167O0o0oO0o0o.O0Oo0O0Oo0) obj2);
                }
            }), (O0Oo0O0Oo0) Collections.max(list2, new Comparator() { // from class: Oo0OɗOo0Oકɗ.O0oo0ŴO0oo0ဉŴ
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C1167O0o0oO0o0o.O0Oo0O0Oo0.m2345O00ooO00oo((C1167O0o0oO0o0o.O0Oo0O0Oo0) obj, (C1167O0o0oO0o0o.O0Oo0O0Oo0) obj2);
                }
            }), new Comparator() { // from class: Oo0OɗOo0Oકɗ.O0oo0ŴO0oo0ဉŴ
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C1167O0o0oO0o0o.O0Oo0O0Oo0.m2345O00ooO00oo((C1167O0o0oO0o0o.O0Oo0O0Oo0) obj, (C1167O0o0oO0o0o.O0Oo0O0Oo0) obj2);
                }
            }).mo10841O0Oo0O0Oo0();
        }

        /* renamed from: O0OOoŨO0OOoચŨ */
        public static Oo00oOo00o m2347O0OOoO0OOo(int i, OoOoOOoOoO ooOoOOoOoO, oOOoooOOoo oooooooooo, int[] iArr, int i2) {
            int iM2309OoO0oOoO0o = C1167O0o0oO0o0o.m2309OoO0oOoO0o(ooOoOOoOoO, oooooooooo.f3030O0o0OO0o0O, oooooooooo.f3031O0o0oO0o0o, oooooooooo.f3032O0oO0O0oO0);
            Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
            for (int i3 = 0; i3 < ooOoOOoOoO.f3316oOOoooOOoo; i3++) {
                int iM9205O00ooO00oo = ooOoOOoOoO.m2670oOoOoOoO(i3).m9205O00ooO00oo();
                c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(new O0Oo0O0Oo0(i, ooOoOOoOoO, i3, oooooooooo, iArr[i3], i2, iM2309OoO0oOoO0o == Integer.MAX_VALUE || (iM9205O00ooO00oo != -1 && iM9205O00ooO00oo <= iM2309OoO0oOoO0o)));
            }
            return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final int m2350O0Oo0O0Oo0(int i, int i2) {
            if ((this.f2890O0O0oO0O0o.f10913O0OOoO0OOo & 16384) != 0 || !C1167O0o0oO0o0o.m2314Ooo00Ooo00(i, this.f2893O0Oo0O0Oo0.f2935o0oOOo0oOO)) {
                return 0;
            }
            if (!this.f2892O0OOoO0OOo && !this.f2893O0Oo0O0Oo0.f2926o0OOoo0OOo) {
                return 0;
            }
            if (!C1167O0o0oO0o0o.m2314Ooo00Ooo00(i, false) || !this.f2894O0OooO0Ooo || !this.f2892O0OOoO0OOo || this.f2890O0O0oO0O0o.f10916O0o00O0o00 == -1) {
                return 1;
            }
            oOOoooOOoo oooooooooo = this.f2893O0Oo0O0Oo0;
            return (oooooooooo.f3045Oo0oOOo0oO || oooooooooo.f3044Oo0o0Oo0o0 || (i & i2) == 0) ? 1 : 2;
        }

        @Override // p110Oo0OOo0O.C1167O0o0oO0o0o.O0OOoO0OOo
        /* renamed from: O0OooūO0Oooېū */
        public boolean mo2343oOooooOooo(O0Oo0O0Oo0 o0Oo0O0Oo0) {
            if (!this.f2901O0oo0O0oo0 && !AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f2890O0O0oO0O0o.f10920O0oOOO0oOO, o0Oo0O0Oo0.f2890O0O0oO0O0o.f10920O0oOOO0oOO)) {
                return false;
            }
            if (this.f2893O0Oo0O0Oo0.f2928o0OoOo0OoO) {
                return true;
            }
            return this.f2902O0oooO0ooo == o0Oo0O0Oo0.f2902O0oooO0ooo && this.f2904OOOoOOOo == o0Oo0O0Oo0.f2904OOOoOOOo;
        }

        @Override // p110Oo0OOo0O.C1167O0o0oO0o0o.O0OOoO0OOo
        /* renamed from: oOooOęoOooOၑę */
        public int mo2342oOooOoOooO() {
            return this.f2903O0ooO0oo;
        }
    }

    /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$oOOooşoOOooವş */
    public static final class oOOoooOOoo extends C1177Oo0OoOo0Oo implements InterfaceC4777O0OooO0Ooo {

        /* renamed from: oO000ǋoO000ٷǋ */
        public static final oOOoooOOoo f2906oO000oO000;

        /* renamed from: oO00OǍoO00O߾Ǎ */
        public static final oOOoooOOoo f2907oO00OoO00O;

        /* renamed from: oO00oǏoO00oӊǏ */
        public static final String f2908oO00ooO00o;

        /* renamed from: oO0OOǎoO0OOĚǎ */
        public static final String f2909oO0OOoO0OO;

        /* renamed from: oO0OoǓoO0Oo̯Ǔ */
        public static final String f2910oO0OooO0Oo;

        /* renamed from: oO0o0ǔoO0o0Цǔ */
        public static final String f2911oO0o0oO0o0;

        /* renamed from: oO0oOǖoO0oOฒǖ */
        public static final String f2912oO0oOoO0oO;

        /* renamed from: oO0ooǗoO0ooԍǗ */
        public static final String f2913oO0oooO0oo;

        /* renamed from: oO0oǕoO0oՏǕ */
        public static final String f2914oO0ooO0o;

        /* renamed from: oOO00ǚoOO00ྰǚ */
        public static final String f2915oOO00oOO00;

        /* renamed from: oOO0OǜoOO0Oβǜ */
        public static final String f2916oOO0OoOO0O;

        /* renamed from: oOO0ǛoOO0ĝǛ */
        public static final String f2917oOO0oOO0;

        /* renamed from: oOOO0ǟoOOO0ࠡǟ */
        public static final String f2918oOOO0oOOO0;

        /* renamed from: oOOOOǡoOOOOՔǡ */
        public static final String f2919oOOOOoOOOO;

        /* renamed from: oOOOoǢoOOOoӿǢ */
        public static final String f2920oOOOooOOOo;

        /* renamed from: oOOOǠoOOOྺǠ */
        public static final String f2921oOOOoOOO;

        /* renamed from: oOOo0ǣoOOo0̞ǣ */
        public static final String f2922oOOo0oOOo0;

        /* renamed from: oOOoǤoOOoʬǤ */
        public static final String f2923oOOooOOo;

        /* renamed from: oOo00ǦoOo00ႎǦ */
        public static final InterfaceC4777O0OooO0Ooo.oOooOoOooO f2924oOo00oOo00;

        /* renamed from: ooO00ǒooO00Οǒ */
        public static final String f2925ooO00ooO00;

        /* renamed from: o0OOoƷo0OOoݡƷ */
        public final boolean f2926o0OOoo0OOo;

        /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ */
        public final boolean f2927o0Oo0o0Oo0;

        /* renamed from: o0OoOƺo0OoOပƺ */
        public final boolean f2928o0OoOo0OoO;

        /* renamed from: o0Oooƻo0OooԹƻ */
        public final boolean f2929o0Oooo0Ooo;

        /* renamed from: o0Ooƹo0Ooൕƹ */
        public final boolean f2930o0Ooo0Oo;

        /* renamed from: o0o00Ƽo0o00ҸƼ */
        public final boolean f2931o0o00o0o00;

        /* renamed from: o0o0Oƾo0o0Oĉƾ */
        public final boolean f2932o0o0Oo0o0O;

        /* renamed from: o0o0ƽo0o0Ȋƽ */
        public final boolean f2933o0o0o0o0;

        /* renamed from: o0oO0ǁo0oO0Ҋǁ */
        public final boolean f2934o0oO0o0oO0;

        /* renamed from: o0oOOǃo0oOO࣒ǃ */
        public final boolean f2935o0oOOo0oOO;

        /* renamed from: o0oOǂo0oOЪǂ */
        public final boolean f2936o0oOo0oO;

        /* renamed from: o0oo0ǅo0oo0࣪ǅ */
        public final boolean f2937o0oo0o0oo0;

        /* renamed from: o0ooOǇo0ooO݁Ǉ */
        public final SparseArray f2938o0ooOo0ooO;

        /* renamed from: o0ooǆo0ooӗǆ */
        public final boolean f2939o0ooo0oo;

        /* renamed from: oO0O0ǊoO0O0ѰǊ */
        public final SparseBooleanArray f2940oO0O0oO0O0;

        /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$oOOooşoOOooವş$oOooOęoOooOၑę */
        public static final class oOooOoOooO extends C1177Oo0OoOo0Oo.oOooOoOooO {

            /* renamed from: Oo0oOƆOo0oOࡂƆ */
            public boolean f2941Oo0oOOo0oO;

            /* renamed from: OoO0OƌOoO0Oҏƌ */
            public boolean f2942OoO0OOoO0O;

            /* renamed from: OoO0oƋOoO0oǯƋ */
            public boolean f2943OoO0oOoO0o;

            /* renamed from: OoO0ƊOoO0јƊ */
            public boolean f2944OoO0OoO0;

            /* renamed from: OoOO0ƏOoOO0ҞƏ */
            public boolean f2945OoOO0OoOO0;

            /* renamed from: OoOoOƓOoOoOಢƓ */
            public boolean f2946OoOoOOoOoO;

            /* renamed from: OoOooƔOoOooғƔ */
            public boolean f2947OoOooOoOoo;

            /* renamed from: OoOoƒOoOoतƒ */
            public boolean f2948OoOoOoOo;

            /* renamed from: Ooo00ƕOoo00ชƕ */
            public boolean f2949Ooo00Ooo00;

            /* renamed from: Ooo0OƗOoo0OઘƗ */
            public boolean f2950Ooo0OOoo0O;

            /* renamed from: Ooo0oƘOoo0oฑƘ */
            public boolean f2951Ooo0oOoo0o;

            /* renamed from: OooOoƛOooOo߰ƛ */
            public boolean f2952OooOoOooOo;

            /* renamed from: Oooo0ƜOooo0भƜ */
            public boolean f2953Oooo0Oooo0;

            /* renamed from: OooooƞOooooלƞ */
            public final SparseBooleanArray f2954OooooOoooo;

            /* renamed from: OoooƝOoooैƝ */
            public final SparseArray f2955OoooOooo;

            public /* synthetic */ oOooOoOooO(oOOoooOOoo oooooooooo, C1168oOooOoOooO c1168oOooOoOooO) {
                this(oooooooooo);
            }

            /* renamed from: o00o0Ʃo00o0శƩ */
            public static SparseArray m2397o00o0o00o0(SparseArray sparseArray) {
                SparseArray sparseArray2 = new SparseArray();
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
                }
                return sparseArray2;
            }

            @Override // p110Oo0OOo0O.C1177Oo0OoOo0Oo.oOooOoOooO
            /* renamed from: o00Ooƨo00Oo٨ƨ */
            public oOOoooOOoo mo2398Oo0oOOo0oO() {
                return new oOOoooOOoo(this);
            }

            /* renamed from: o00ooƬo00ooญƬ */
            public final void m2403o00ooo00oo() {
                this.f2941Oo0oOOo0oO = true;
                this.f2944OoO0OoO0 = false;
                this.f2943OoO0oOoO0o = true;
                this.f2942OoO0OOoO0O = false;
                this.f2945OoOO0OoOO0 = true;
                this.f2948OoOoOoOo = false;
                this.f2946OoOoOOoOoO = false;
                this.f2947OoOooOoOoo = false;
                this.f2949Ooo00Ooo00 = false;
                this.f2950Ooo0OOoo0O = true;
                this.f2951Ooo0oOoo0o = true;
                this.f2952OooOoOooOo = false;
                this.f2953Oooo0Oooo0 = true;
            }

            /* renamed from: o0O0OƱo0O0OĦƱ */
            public oOooOoOooO m2404o0O0Oo0O0O(C1177Oo0OoOo0Oo c1177Oo0OoOo0Oo) {
                super.m2500OoO0OOoO0O(c1177Oo0OoOo0Oo);
                return this;
            }

            /* renamed from: o0O0oƲo0O0oၜƲ */
            public oOooOoOooO m2405o0O0oo0O0o(boolean z) {
                this.f2947OoOooOoOoo = z;
                return this;
            }

            /* renamed from: o0OO0ƴo0OO0आƴ */
            public oOooOoOooO m2406o0OO0o0OO0(boolean z) {
                this.f2949Ooo00Ooo00 = z;
                return this;
            }

            /* renamed from: o0OOOƶo0OOOདƶ */
            public oOooOoOooO m2407o0OOOo0OOO(boolean z) {
                this.f2946OoOoOOoOoO = z;
                return this;
            }

            /* renamed from: o0OOoƷo0OOoݡƷ */
            public oOooOoOooO m2408o0OOoo0OOo(boolean z) {
                this.f2953Oooo0Oooo0 = z;
                return this;
            }

            /* renamed from: o0OOƵo0OOཱྀƵ */
            public oOooOoOooO m2409o0OOo0OO(boolean z) {
                this.f2948OoOoOoOo = z;
                return this;
            }

            /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ */
            public oOooOoOooO m2410o0Oo0o0Oo0(boolean z) {
                this.f2942OoO0OOoO0O = z;
                return this;
            }

            /* renamed from: o0OoOƺo0OoOပƺ */
            public oOooOoOooO m2411o0OoOo0OoO(boolean z) {
                this.f2943OoO0oOoO0o = z;
                return this;
            }

            /* renamed from: o0Oooƻo0OooԹƻ */
            public oOooOoOooO m2412o0Oooo0Ooo(boolean z) {
                this.f2950Ooo0OOoo0O = z;
                return this;
            }

            /* renamed from: o0Ooƹo0Ooൕƹ */
            public oOooOoOooO m2413o0Ooo0Oo(boolean z) {
                this.f2944OoO0OoO0 = z;
                return this;
            }

            /* renamed from: o0o00Ƽo0o00ҸƼ */
            public oOooOoOooO m2414o0o00o0o00(boolean z) {
                this.f2945OoOO0OoOO0 = z;
                return this;
            }

            /* renamed from: o0o0Oƾo0o0Oĉƾ */
            public oOooOoOooO m2415o0o0Oo0o0O(boolean z) {
                this.f2941Oo0oOOo0oO = z;
                return this;
            }

            /* renamed from: o0o0ƽo0o0Ȋƽ */
            public oOooOoOooO m2416o0o0o0o0(boolean z) {
                this.f2951Ooo0oOoo0o = z;
                return this;
            }

            @Override // p110Oo0OOo0O.C1177Oo0OoOo0Oo.oOooOoOooO
            /* renamed from: o0oO0ǁo0oO0Ҋǁ */
            public oOooOoOooO mo2399OoOO0OoOO0(Context context) {
                super.mo2399OoOO0OoOO0(context);
                return this;
            }

            /* renamed from: o0oOOǃo0oOO࣒ǃ */
            public final void m2418o0oOOo0oOO(Bundle bundle) {
                int[] intArray = bundle.getIntArray(oOOoooOOoo.f2916oOO0OoOO0O);
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(oOOoooOOoo.f2918oOOO0oOOO0);
                Oo00oOo00o oo00oOo00oM10882O0oooO0ooo = parcelableArrayList == null ? Oo00oOo00o.m10882O0oooO0ooo() : AbstractC6464oOOoooOOoo.m17688oOooooOooo(Ooo00Ooo00.f3319O0Oo0O0Oo0, parcelableArrayList);
                SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(oOOoooOOoo.f2921oOOOoOOO);
                SparseArray sparseArray = sparseParcelableArray == null ? new SparseArray() : AbstractC6464oOOoooOOoo.m17686oOoOoOoO(O000oO000o.f2869O0o00O0o00, sparseParcelableArray);
                if (intArray == null || intArray.length != oo00oOo00oM10882O0oooO0ooo.size()) {
                    return;
                }
                for (int i = 0; i < intArray.length; i++) {
                    m2419o0oOo0oO(intArray[i], (Ooo00Ooo00) oo00oOo00oM10882O0oooO0ooo.get(i), (O000oO000o) sparseArray.get(i));
                }
            }

            /* renamed from: o0oOǂo0oOЪǂ */
            public oOooOoOooO m2419o0oOo0oO(int i, Ooo00Ooo00 ooo00Ooo00, O000oO000o o000oO000o) {
                Map map = (Map) this.f2955OoooOooo.get(i);
                if (map == null) {
                    map = new HashMap();
                    this.f2955OoooOooo.put(i, map);
                }
                if (map.containsKey(ooo00Ooo00) && AbstractC6462OooOoOooOo.m17674oOoOoOoO(map.get(ooo00Ooo00), o000oO000o)) {
                    return this;
                }
                map.put(ooo00Ooo00, o000oO000o);
                return this;
            }

            /* renamed from: o0oo0ǅo0oo0࣪ǅ */
            public oOooOoOooO m2420o0oo0o0oo0(boolean z) {
                this.f2952OooOoOooOo = z;
                return this;
            }

            @Override // p110Oo0OOo0O.C1177Oo0OoOo0Oo.oOooOoOooO
            /* renamed from: o0ooOǇo0ooO݁Ǉ */
            public oOooOoOooO mo2401OoOooOoOoo(Context context, boolean z) {
                super.mo2401OoOooOoOoo(context, z);
                return this;
            }

            @Override // p110Oo0OOo0O.C1177Oo0OoOo0Oo.oOooOoOooO
            /* renamed from: o0ooǆo0ooӗǆ */
            public oOooOoOooO mo2400OoOoOOoOoO(int i, int i2, boolean z) {
                super.mo2400OoOoOOoOoO(i, i2, z);
                return this;
            }

            /* renamed from: oo000ưoo000ວư */
            public final SparseBooleanArray m2423oo000oo000(int[] iArr) {
                if (iArr == null) {
                    return new SparseBooleanArray();
                }
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray(iArr.length);
                for (int i : iArr) {
                    sparseBooleanArray.append(i, true);
                }
                return sparseBooleanArray;
            }

            public /* synthetic */ oOooOoOooO(Bundle bundle, C1168oOooOoOooO c1168oOooOoOooO) {
                this(bundle);
            }

            public oOooOoOooO() {
                this.f2955OoooOooo = new SparseArray();
                this.f2954OooooOoooo = new SparseBooleanArray();
                m2403o00ooo00oo();
            }

            public oOooOoOooO(Context context) {
                super(context);
                this.f2955OoooOooo = new SparseArray();
                this.f2954OooooOoooo = new SparseBooleanArray();
                m2403o00ooo00oo();
            }

            public oOooOoOooO(oOOoooOOoo oooooooooo) {
                super(oooooooooo);
                this.f2941Oo0oOOo0oO = oooooooooo.f2926o0OOoo0OOo;
                this.f2944OoO0OoO0 = oooooooooo.f2927o0Oo0o0Oo0;
                this.f2943OoO0oOoO0o = oooooooooo.f2930o0Ooo0Oo;
                this.f2942OoO0OOoO0O = oooooooooo.f2928o0OoOo0OoO;
                this.f2945OoOO0OoOO0 = oooooooooo.f2929o0Oooo0Ooo;
                this.f2948OoOoOoOo = oooooooooo.f2931o0o00o0o00;
                this.f2946OoOoOOoOoO = oooooooooo.f2933o0o0o0o0;
                this.f2947OoOooOoOoo = oooooooooo.f2932o0o0Oo0o0O;
                this.f2949Ooo00Ooo00 = oooooooooo.f2934o0oO0o0oO0;
                this.f2950Ooo0OOoo0O = oooooooooo.f2936o0oOo0oO;
                this.f2951Ooo0oOoo0o = oooooooooo.f2935o0oOOo0oOO;
                this.f2952OooOoOooOo = oooooooooo.f2937o0oo0o0oo0;
                this.f2953Oooo0Oooo0 = oooooooooo.f2939o0ooo0oo;
                this.f2955OoooOooo = m2397o00o0o00o0(oooooooooo.f2938o0ooOo0ooO);
                this.f2954OooooOoooo = oooooooooo.f2940oO0O0oO0O0.clone();
            }

            public oOooOoOooO(Bundle bundle) {
                super(bundle);
                m2403o00ooo00oo();
                oOOoooOOoo oooooooooo = oOOoooOOoo.f2906oO000oO000;
                m2415o0o0Oo0o0O(bundle.getBoolean(oOOoooOOoo.f2909oO0OOoO0OO, oooooooooo.f2926o0OOoo0OOo));
                m2413o0Ooo0Oo(bundle.getBoolean(oOOoooOOoo.f2908oO00ooO00o, oooooooooo.f2927o0Oo0o0Oo0));
                m2411o0OoOo0OoO(bundle.getBoolean(oOOoooOOoo.f2925ooO00ooO00, oooooooooo.f2930o0Ooo0Oo));
                m2410o0Oo0o0Oo0(bundle.getBoolean(oOOoooOOoo.f2920oOOOooOOOo, oooooooooo.f2928o0OoOo0OoO));
                m2414o0o00o0o00(bundle.getBoolean(oOOoooOOoo.f2910oO0OooO0Oo, oooooooooo.f2929o0Oooo0Ooo));
                m2409o0OOo0OO(bundle.getBoolean(oOOoooOOoo.f2911oO0o0oO0o0, oooooooooo.f2931o0o00o0o00));
                m2407o0OOOo0OOO(bundle.getBoolean(oOOoooOOoo.f2914oO0ooO0o, oooooooooo.f2933o0o0o0o0));
                m2405o0O0oo0O0o(bundle.getBoolean(oOOoooOOoo.f2912oO0oOoO0oO, oooooooooo.f2932o0o0Oo0o0O));
                m2406o0OO0o0OO0(bundle.getBoolean(oOOoooOOoo.f2922oOOo0oOOo0, oooooooooo.f2934o0oO0o0oO0));
                m2412o0Oooo0Ooo(bundle.getBoolean(oOOoooOOoo.f2923oOOooOOo, oooooooooo.f2936o0oOo0oO));
                m2416o0o0o0o0(bundle.getBoolean(oOOoooOOoo.f2913oO0oooO0oo, oooooooooo.f2935o0oOOo0oOO));
                m2420o0oo0o0oo0(bundle.getBoolean(oOOoooOOoo.f2915oOO00oOO00, oooooooooo.f2937o0oo0o0oo0));
                m2408o0OOoo0OOo(bundle.getBoolean(oOOoooOOoo.f2917oOO0oOO0, oooooooooo.f2939o0ooo0oo));
                this.f2955OoooOooo = new SparseArray();
                m2418o0oOOo0oOO(bundle);
                this.f2954OooooOoooo = m2423oo000oo000(bundle.getIntArray(oOOoooOOoo.f2919oOOOOoOOOO));
            }
        }

        static {
            oOOoooOOoo ooooooooooMo2398Oo0oOOo0oO = new oOooOoOooO().mo2398Oo0oOOo0oO();
            f2906oO000oO000 = ooooooooooMo2398Oo0oOOo0oO;
            f2907oO00OoO00O = ooooooooooMo2398Oo0oOOo0oO;
            f2909oO0OOoO0OO = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1000);
            f2908oO00ooO00o = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1001);
            f2925ooO00ooO00 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1002);
            f2910oO0OooO0Oo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1003);
            f2911oO0o0oO0o0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1004);
            f2914oO0ooO0o = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1005);
            f2912oO0oOoO0oO = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1006);
            f2913oO0oooO0oo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1007);
            f2915oOO00oOO00 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1008);
            f2917oOO0oOO0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1009);
            f2916oOO0OoOO0O = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1010);
            f2918oOOO0oOOO0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1011);
            f2921oOOOoOOO = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1012);
            f2919oOOOOoOOOO = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1013);
            f2920oOOOooOOOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1014);
            f2922oOOo0oOOo0 = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1015);
            f2923oOOooOOo = AbstractC6462OooOoOooOo.m17640o0Oooo0Ooo(1016);
            f2924oOo00oOo00 = new InterfaceC4777O0OooO0Ooo.oOooOoOooO() { // from class: Oo0OɗOo0Oકɗ.O0oO0űO0oO0ƙű
                @Override // com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo.oOooOoOooO
                public final InterfaceC4777O0OooO0Ooo fromBundle(Bundle bundle) {
                    return new C1167O0o0oO0o0o.oOOoooOOoo.oOooOoOooO(bundle).mo2398Oo0oOOo0oO();
                }
            };
        }

        public /* synthetic */ oOOoooOOoo(oOooOoOooO oooooooooo, C1168oOooOoOooO c1168oOooOoOooO) {
            this(oooooooooo);
        }

        /* renamed from: OoOO0ƏOoOO0ҞƏ */
        public static boolean m2370OoOO0OoOO0(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: OoOoOƓOoOoOಢƓ */
        public static boolean m2371OoOoOOoOoO(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                Ooo00Ooo00 ooo00Ooo00 = (Ooo00Ooo00) entry.getKey();
                if (!map2.containsKey(ooo00Ooo00) || !AbstractC6462OooOoOooOo.m17674oOoOoOoO(entry.getValue(), map2.get(ooo00Ooo00))) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: OoOoƒOoOoतƒ */
        public static boolean m2372OoOoOoOo(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i));
                if (iIndexOfKey < 0 || !m2371OoOoOOoOoO((Map) sparseArray.valueAt(i), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        /* renamed from: Ooo00ƕOoo00ชƕ */
        public static oOOoooOOoo m2373Ooo00Ooo00(Context context) {
            return new oOooOoOooO(context).mo2398Oo0oOOo0oO();
        }

        /* renamed from: Ooo0OƗOoo0OઘƗ */
        public static int[] m2374Ooo0OOoo0O(SparseBooleanArray sparseBooleanArray) {
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i = 0; i < sparseBooleanArray.size(); i++) {
                iArr[i] = sparseBooleanArray.keyAt(i);
            }
            return iArr;
        }

        /* renamed from: OoooƝOoooैƝ */
        public static void m2375OoooOooo(Bundle bundle, SparseArray sparseArray) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray2 = new SparseArray();
            for (int i = 0; i < sparseArray.size(); i++) {
                int iKeyAt = sparseArray.keyAt(i);
                for (Map.Entry entry : ((Map) sparseArray.valueAt(i)).entrySet()) {
                    O000oO000o o000oO000o = (O000oO000o) entry.getValue();
                    if (o000oO000o != null) {
                        sparseArray2.put(arrayList2.size(), o000oO000o);
                    }
                    arrayList2.add((Ooo00Ooo00) entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(f2916oOO0OoOO0O, com.google.common.primitives.O00ooO00oo.m11176O0o0oO0o0o(arrayList));
                bundle.putParcelableArrayList(f2918oOOO0oOOO0, AbstractC6464oOOoooOOoo.m17685oOOoooOOoo(arrayList2));
                bundle.putSparseParcelableArray(f2921oOOOoOOO, AbstractC6464oOOoooOOoo.m17684O000oO000o(sparseArray2));
            }
        }

        /* renamed from: OoOooƔOoOooғƔ */
        public oOooOoOooO m2378OoOooOoOoo() {
            return new oOooOoOooO();
        }

        /* renamed from: Ooo0oƘOoo0oฑƘ */
        public boolean m2379Ooo0oOoo0o(int i) {
            return this.f2940oO0O0oO0O0.get(i);
        }

        /* renamed from: OooOoƛOooOo߰ƛ */
        public O000oO000o m2380OooOoOooOo(int i, Ooo00Ooo00 ooo00Ooo00) {
            Map map = (Map) this.f2938o0ooOo0ooO.get(i);
            if (map != null) {
                return (O000oO000o) map.get(ooo00Ooo00);
            }
            return null;
        }

        /* renamed from: Oooo0ƜOooo0भƜ */
        public boolean m2381Oooo0Oooo0(int i, Ooo00Ooo00 ooo00Ooo00) {
            Map map = (Map) this.f2938o0ooOo0ooO.get(i);
            return map != null && map.containsKey(ooo00Ooo00);
        }

        @Override // p110Oo0OOo0O.C1177Oo0OoOo0Oo
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && oOOoooOOoo.class == obj.getClass()) {
                oOOoooOOoo oooooooooo = (oOOoooOOoo) obj;
                if (super.equals(oooooooooo) && this.f2926o0OOoo0OOo == oooooooooo.f2926o0OOoo0OOo && this.f2927o0Oo0o0Oo0 == oooooooooo.f2927o0Oo0o0Oo0 && this.f2930o0Ooo0Oo == oooooooooo.f2930o0Ooo0Oo && this.f2928o0OoOo0OoO == oooooooooo.f2928o0OoOo0OoO && this.f2929o0Oooo0Ooo == oooooooooo.f2929o0Oooo0Ooo && this.f2931o0o00o0o00 == oooooooooo.f2931o0o00o0o00 && this.f2933o0o0o0o0 == oooooooooo.f2933o0o0o0o0 && this.f2932o0o0Oo0o0O == oooooooooo.f2932o0o0Oo0o0O && this.f2934o0oO0o0oO0 == oooooooooo.f2934o0oO0o0oO0 && this.f2936o0oOo0oO == oooooooooo.f2936o0oOo0oO && this.f2935o0oOOo0oOO == oooooooooo.f2935o0oOOo0oOO && this.f2937o0oo0o0oo0 == oooooooooo.f2937o0oo0o0oo0 && this.f2939o0ooo0oo == oooooooooo.f2939o0ooo0oo && m2370OoOO0OoOO0(this.f2940oO0O0oO0O0, oooooooooo.f2940oO0O0oO0O0) && m2372OoOoOoOo(this.f2938o0ooOo0ooO, oooooooooo.f2938o0ooOo0ooO)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p110Oo0OOo0O.C1177Oo0OoOo0Oo
        public int hashCode() {
            return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f2926o0OOoo0OOo ? 1 : 0)) * 31) + (this.f2927o0Oo0o0Oo0 ? 1 : 0)) * 31) + (this.f2930o0Ooo0Oo ? 1 : 0)) * 31) + (this.f2928o0OoOo0OoO ? 1 : 0)) * 31) + (this.f2929o0Oooo0Ooo ? 1 : 0)) * 31) + (this.f2931o0o00o0o00 ? 1 : 0)) * 31) + (this.f2933o0o0o0o0 ? 1 : 0)) * 31) + (this.f2932o0o0Oo0o0O ? 1 : 0)) * 31) + (this.f2934o0oO0o0oO0 ? 1 : 0)) * 31) + (this.f2936o0oOo0oO ? 1 : 0)) * 31) + (this.f2935o0oOOo0oOO ? 1 : 0)) * 31) + (this.f2937o0oo0o0oo0 ? 1 : 0)) * 31) + (this.f2939o0ooo0oo ? 1 : 0);
        }

        @Override // p110Oo0OOo0O.C1177Oo0OoOo0Oo, com.google.android.exoplayer2.InterfaceC4777O0OooO0Ooo
        public Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(f2909oO0OOoO0OO, this.f2926o0OOoo0OOo);
            bundle.putBoolean(f2908oO00ooO00o, this.f2927o0Oo0o0Oo0);
            bundle.putBoolean(f2925ooO00ooO00, this.f2930o0Ooo0Oo);
            bundle.putBoolean(f2920oOOOooOOOo, this.f2928o0OoOo0OoO);
            bundle.putBoolean(f2910oO0OooO0Oo, this.f2929o0Oooo0Ooo);
            bundle.putBoolean(f2911oO0o0oO0o0, this.f2931o0o00o0o00);
            bundle.putBoolean(f2914oO0ooO0o, this.f2933o0o0o0o0);
            bundle.putBoolean(f2912oO0oOoO0oO, this.f2932o0o0Oo0o0O);
            bundle.putBoolean(f2922oOOo0oOOo0, this.f2934o0oO0o0oO0);
            bundle.putBoolean(f2923oOOooOOo, this.f2936o0oOo0oO);
            bundle.putBoolean(f2913oO0oooO0oo, this.f2935o0oOOo0oOO);
            bundle.putBoolean(f2915oOO00oOO00, this.f2937o0oo0o0oo0);
            bundle.putBoolean(f2917oOO0oOO0, this.f2939o0ooo0oo);
            m2375OoooOooo(bundle, this.f2938o0ooOo0ooO);
            bundle.putIntArray(f2919oOOOOoOOOO, m2374Ooo0OOoo0O(this.f2940oO0O0oO0O0));
            return bundle;
        }

        public oOOoooOOoo(oOooOoOooO oooooooooo) {
            super(oooooooooo);
            this.f2926o0OOoo0OOo = oooooooooo.f2941Oo0oOOo0oO;
            this.f2927o0Oo0o0Oo0 = oooooooooo.f2944OoO0OoO0;
            this.f2930o0Ooo0Oo = oooooooooo.f2943OoO0oOoO0o;
            this.f2928o0OoOo0OoO = oooooooooo.f2942OoO0OOoO0O;
            this.f2929o0Oooo0Ooo = oooooooooo.f2945OoOO0OoOO0;
            this.f2931o0o00o0o00 = oooooooooo.f2948OoOoOoOo;
            this.f2933o0o0o0o0 = oooooooooo.f2946OoOoOOoOoO;
            this.f2932o0o0Oo0o0O = oooooooooo.f2947OoOooOoOoo;
            this.f2934o0oO0o0oO0 = oooooooooo.f2949Ooo00Ooo00;
            this.f2936o0oOo0oO = oooooooooo.f2950Ooo0OOoo0O;
            this.f2935o0oOOo0oOO = oooooooooo.f2951Ooo0oOoo0o;
            this.f2937o0oo0o0oo0 = oooooooooo.f2952OooOoOooOo;
            this.f2939o0ooo0oo = oooooooooo.f2953Oooo0Oooo0;
            this.f2938o0ooOo0ooO = oooooooooo.f2955OoooOooo;
            this.f2940oO0O0oO0O0 = oooooooooo.f2954OooooOoooo;
        }
    }

    /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$oOoOŞoOoO๓Ş */
    public static final class oOoOoOoO implements Comparable {

        /* renamed from: O000oŠO000o͗Š */
        public final boolean f2956O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final boolean f2957oOOoooOOoo;

        public oOoOoOoO(C4857o0o0o0o0 c4857o0o0o0o0, int i) {
            this.f2957oOOoooOOoo = (c4857o0o0o0o0.f10912O0O0oO0O0o & 1) != 0;
            this.f2956O000oO000o = C1167O0o0oO0o0o.m2314Ooo00Ooo00(i, false);
        }

        @Override // java.lang.Comparable
        /* renamed from: oOooOęoOooOၑę */
        public int compareTo(oOoOoOoO oooooooo) {
            return AbstractC5178O0oOOO0oOO.m10833O0OooO0Ooo().mo10839O0O0oO0O0o(this.f2956O000oO000o, oooooooo.f2956O000oO000o).mo10839O0O0oO0O0o(this.f2957oOOoooOOoo, oooooooo.f2957oOOoooOOoo).mo10841O0Oo0O0Oo0();
        }
    }

    /* renamed from: Oo0OɗOo0Oકɗ.O0o0oůO0o0oͻů$oOoooĚoOoooюĚ */
    public static final class C1169oOooooOooo extends O0OOoO0OOo implements Comparable {

        /* renamed from: O0OOoŨO0OOoચŨ */
        public final int f2958O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public final boolean f2959O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū */
        public final String f2960O0OooO0Ooo;

        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public final oOOoooOOoo f2961O0o00O0o00;

        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public final boolean f2962O0o0OO0o0O;

        /* renamed from: O0o0oůO0o0oͻů */
        public final int f2963O0o0oO0o0o;

        /* renamed from: O0oO0űO0oO0ƙű */
        public final int f2964O0oO0O0oO0;

        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public final int f2965O0oOOO0oOO;

        /* renamed from: O0oOoųO0oOoৈų */
        public final boolean f2966O0oOoO0oOo;

        /* renamed from: O0oo0ŴO0oo0ဉŴ */
        public final int f2967O0oo0O0oo0;

        /* renamed from: O0oooŷO0oooـŷ */
        public final boolean f2968O0oooO0ooo;

        /* renamed from: O0ooŵO0ooॷŵ */
        public final int f2969O0ooO0oo;

        /* renamed from: OOOoźOOOoօź */
        public final int f2970OOOoOOOo;

        /* renamed from: OOo0ŻOOo0૭Ż */
        public final int f2971OOo0OOo0;

        /* renamed from: OOoOŽOOoOࣗŽ */
        public final int f2972OOoOOOoO;

        /* renamed from: Oo00oƀOo00oરƀ */
        public final int f2973Oo00oOo00o;

        /* renamed from: Oo0OOƂOo0OOஐƂ */
        public final boolean f2974Oo0OOOo0OO;

        /* renamed from: Oo0OoƃOo0Oo෦ƃ */
        public final boolean f2975Oo0OoOo0Oo;

        public C1169oOooooOooo(int i, OoOoOOoOoO ooOoOOoOoO, int i2, oOOoooOOoo oooooooooo, int i3, boolean z, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
            int i4;
            int iM2310OoO0OoO0;
            int iM2310OoO0OoO02;
            super(i, ooOoOOoOoO, i2);
            this.f2961O0o00O0o00 = oooooooooo;
            this.f2960O0OooO0Ooo = C1167O0o0oO0o0o.m2316OooOoOooOo(this.f2890O0O0oO0O0o.f10911O00ooO00oo);
            this.f2962O0o0OO0o0O = C1167O0o0oO0o0o.m2314Ooo00Ooo00(i3, false);
            int i5 = 0;
            while (true) {
                i4 = Integer.MAX_VALUE;
                if (i5 >= oooooooooo.f3035O0oo0O0oo0.size()) {
                    iM2310OoO0OoO0 = 0;
                    i5 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM2310OoO0OoO0 = C1167O0o0oO0o0o.m2310OoO0OoO0(this.f2890O0O0oO0O0o, (String) oooooooooo.f3035O0oo0O0oo0.get(i5), false);
                    if (iM2310OoO0OoO0 > 0) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.f2964O0oO0O0oO0 = i5;
            this.f2963O0o0oO0o0o = iM2310OoO0OoO0;
            this.f2965O0oOOO0oOO = C1167O0o0oO0o0o.m2311OoOO0OoOO0(this.f2890O0O0oO0O0o.f10913O0OOoO0OOo, oooooooooo.f3037O0ooO0oo);
            C4857o0o0o0o0 c4857o0o0o0o0 = this.f2890O0O0oO0O0o;
            int i6 = c4857o0o0o0o0.f10913O0OOoO0OOo;
            this.f2966O0oOoO0oOo = i6 == 0 || (i6 & 1) != 0;
            this.f2968O0oooO0ooo = (c4857o0o0o0o0.f10912O0O0oO0O0o & 1) != 0;
            int i7 = c4857o0o0o0o0.f10935OoO0OoO0;
            this.f2970OOOoOOOo = i7;
            this.f2971OOo0OOo0 = c4857o0o0o0o0.f10934OoO0oOoO0o;
            int i8 = c4857o0o0o0o0.f10916O0o00O0o00;
            this.f2972OOoOOOoO = i8;
            this.f2959O0Oo0O0Oo0 = (i8 == -1 || i8 <= oooooooooo.f3038OOOoOOOo) && (i7 == -1 || i7 <= oooooooooo.f3036O0oooO0ooo) && interfaceC5160O0oOoO0oOo.apply(c4857o0o0o0o0);
            String[] strArrM17677oo000oo000 = AbstractC6462OooOoOooOo.m17677oo000oo000();
            int i9 = 0;
            while (true) {
                if (i9 >= strArrM17677oo000oo000.length) {
                    iM2310OoO0OoO02 = 0;
                    i9 = Integer.MAX_VALUE;
                    break;
                } else {
                    iM2310OoO0OoO02 = C1167O0o0oO0o0o.m2310OoO0OoO0(this.f2890O0O0oO0O0o, strArrM17677oo000oo000[i9], false);
                    if (iM2310OoO0OoO02 > 0) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            this.f2967O0oo0O0oo0 = i9;
            this.f2969O0ooO0oo = iM2310OoO0OoO02;
            int i10 = 0;
            while (true) {
                if (i10 < oooooooooo.f3039OOo0OOo0.size()) {
                    String str = this.f2890O0O0oO0O0o.f10920O0oOOO0oOO;
                    if (str != null && str.equals(oooooooooo.f3039OOo0OOo0.get(i10))) {
                        i4 = i10;
                        break;
                    }
                    i10++;
                } else {
                    break;
                }
            }
            this.f2973Oo00oOo00o = i4;
            this.f2974Oo0OOOo0OO = InterfaceC4922ooOo0ooOo0.getDecoderSupport(i3) == 128;
            this.f2975Oo0OoOo0Oo = InterfaceC4922ooOo0ooOo0.getHardwareAccelerationSupport(i3) == 64;
            this.f2958O0OOoO0OOo = m2427O00ooO00oo(i3, z);
        }

        /* renamed from: O000oŠO000o͗Š */
        public static Oo00oOo00o m2425O000oO000o(int i, OoOoOOoOoO ooOoOOoOoO, oOOoooOOoo oooooooooo, int[] iArr, boolean z, InterfaceC5160O0oOoO0oOo interfaceC5160O0oOoO0oOo) {
            Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
            for (int i2 = 0; i2 < ooOoOOoOoO.f3316oOOoooOOoo; i2++) {
                c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(new C1169oOooooOooo(i, ooOoOOoOoO, i2, oooooooooo, iArr[i2], z, interfaceC5160O0oOoO0oOo));
            }
            return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public static int m2426oOoOoOoO(List list, List list2) {
            return ((C1169oOooooOooo) Collections.max(list)).compareTo((C1169oOooooOooo) Collections.max(list2));
        }

        /* renamed from: O00ooťO00ooӂť */
        public final int m2427O00ooO00oo(int i, boolean z) {
            if (!C1167O0o0oO0o0o.m2314Ooo00Ooo00(i, this.f2961O0o00O0o00.f2935o0oOOo0oOO)) {
                return 0;
            }
            if (!this.f2959O0Oo0O0Oo0 && !this.f2961O0o00O0o00.f2929o0Oooo0Ooo) {
                return 0;
            }
            if (!C1167O0o0oO0o0o.m2314Ooo00Ooo00(i, false) || !this.f2959O0Oo0O0Oo0 || this.f2890O0O0oO0O0o.f10916O0o00O0o00 == -1) {
                return 1;
            }
            oOOoooOOoo oooooooooo = this.f2961O0o00O0o00;
            if (oooooooooo.f3045Oo0oOOo0oO || oooooooooo.f3044Oo0o0Oo0o0) {
                return 1;
            }
            return (oooooooooo.f2939o0ooo0oo || !z) ? 2 : 1;
        }

        @Override // p110Oo0OOo0O.C1167O0o0oO0o0o.O0OOoO0OOo
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public boolean mo2343oOooooOooo(C1169oOooooOooo c1169oOooooOooo) {
            int i;
            String str;
            int i2;
            oOOoooOOoo oooooooooo = this.f2961O0o00O0o00;
            if (!oooooooooo.f2932o0o0Oo0o0O && ((i2 = this.f2890O0O0oO0O0o.f10935OoO0OoO0) == -1 || i2 != c1169oOooooOooo.f2890O0O0oO0O0o.f10935OoO0OoO0)) {
                return false;
            }
            if (!oooooooooo.f2931o0o00o0o00 && ((str = this.f2890O0O0oO0O0o.f10920O0oOOO0oOO) == null || !TextUtils.equals(str, c1169oOooooOooo.f2890O0O0oO0O0o.f10920O0oOOO0oOO))) {
                return false;
            }
            oOOoooOOoo oooooooooo2 = this.f2961O0o00O0o00;
            if (!oooooooooo2.f2933o0o0o0o0 && ((i = this.f2890O0O0oO0O0o.f10934OoO0oOoO0o) == -1 || i != c1169oOooooOooo.f2890O0O0oO0O0o.f10934OoO0oOoO0o)) {
                return false;
            }
            if (oooooooooo2.f2934o0oO0o0oO0) {
                return true;
            }
            return this.f2974Oo0OOOo0OO == c1169oOooooOooo.f2974Oo0OOOo0OO && this.f2975Oo0OoOo0Oo == c1169oOooooOooo.f2975Oo0OoOo0Oo;
        }

        @Override // java.lang.Comparable
        /* renamed from: oOOooşoOOooವş */
        public int compareTo(C1169oOooooOooo c1169oOooooOooo) {
            AbstractC5213OoooOooo abstractC5213OoooOoooMo11041O000oO000o = (this.f2959O0Oo0O0Oo0 && this.f2962O0o0OO0o0O) ? C1167O0o0oO0o0o.f2857O0o00O0o00 : C1167O0o0oO0o0o.f2857O0o00O0o00.mo11041O000oO000o();
            AbstractC5178O0oOOO0oOO abstractC5178O0oOOO0oOOMo10838O00ooO00oo = AbstractC5178O0oOOO0oOO.m10833O0OooO0Ooo().mo10839O0O0oO0O0o(this.f2962O0o0OO0o0O, c1169oOooooOooo.f2962O0o0OO0o0O).mo10838O00ooO00oo(Integer.valueOf(this.f2964O0oO0O0oO0), Integer.valueOf(c1169oOooooOooo.f2964O0oO0O0oO0), AbstractC5213OoooOooo.m11062oOoOoOoO().mo11041O000oO000o()).mo10842oOOoooOOoo(this.f2963O0o0oO0o0o, c1169oOooooOooo.f2963O0o0oO0o0o).mo10842oOOoooOOoo(this.f2965O0oOOO0oOO, c1169oOooooOooo.f2965O0oOOO0oOO).mo10839O0O0oO0O0o(this.f2968O0oooO0ooo, c1169oOooooOooo.f2968O0oooO0ooo).mo10839O0O0oO0O0o(this.f2966O0oOoO0oOo, c1169oOooooOooo.f2966O0oOoO0oOo).mo10838O00ooO00oo(Integer.valueOf(this.f2967O0oo0O0oo0), Integer.valueOf(c1169oOooooOooo.f2967O0oo0O0oo0), AbstractC5213OoooOooo.m11062oOoOoOoO().mo11041O000oO000o()).mo10842oOOoooOOoo(this.f2969O0ooO0oo, c1169oOooooOooo.f2969O0ooO0oo).mo10839O0O0oO0O0o(this.f2959O0Oo0O0Oo0, c1169oOooooOooo.f2959O0Oo0O0Oo0).mo10838O00ooO00oo(Integer.valueOf(this.f2973Oo00oOo00o), Integer.valueOf(c1169oOooooOooo.f2973Oo00oOo00o), AbstractC5213OoooOooo.m11062oOoOoOoO().mo11041O000oO000o()).mo10838O00ooO00oo(Integer.valueOf(this.f2972OOoOOOoO), Integer.valueOf(c1169oOooooOooo.f2972OOoOOOoO), this.f2961O0o00O0o00.f3044Oo0o0Oo0o0 ? C1167O0o0oO0o0o.f2857O0o00O0o00.mo11041O000oO000o() : C1167O0o0oO0o0o.f2858O0o0OO0o0O).mo10839O0O0oO0O0o(this.f2974Oo0OOOo0OO, c1169oOooooOooo.f2974Oo0OOOo0OO).mo10839O0O0oO0O0o(this.f2975Oo0OoOo0Oo, c1169oOooooOooo.f2975Oo0OoOo0Oo).mo10838O00ooO00oo(Integer.valueOf(this.f2970OOOoOOOo), Integer.valueOf(c1169oOooooOooo.f2970OOOoOOOo), abstractC5213OoooOoooMo11041O000oO000o).mo10838O00ooO00oo(Integer.valueOf(this.f2971OOo0OOo0), Integer.valueOf(c1169oOooooOooo.f2971OOo0OOo0), abstractC5213OoooOoooMo11041O000oO000o);
            Integer numValueOf = Integer.valueOf(this.f2972OOoOOOoO);
            Integer numValueOf2 = Integer.valueOf(c1169oOooooOooo.f2972OOoOOOoO);
            if (!AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f2960O0OooO0Ooo, c1169oOooooOooo.f2960O0OooO0Ooo)) {
                abstractC5213OoooOoooMo11041O000oO000o = C1167O0o0oO0o0o.f2858O0o0OO0o0O;
            }
            return abstractC5178O0oOOO0oOOMo10838O00ooO00oo.mo10838O00ooO00oo(numValueOf, numValueOf2, abstractC5213OoooOoooMo11041O000oO000o).mo10841O0Oo0O0Oo0();
        }

        @Override // p110Oo0OOo0O.C1167O0o0oO0o0o.O0OOoO0OOo
        /* renamed from: oOooOęoOooOၑę */
        public int mo2342oOooOoOooO() {
            return this.f2958O0OOoO0OOo;
        }
    }

    public C1167O0o0oO0o0o(Context context) {
        this(context, new C1181oOooOoOooO.oOooooOooo());
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static /* synthetic */ int m2295O0oOOO0oOO(Integer num, Integer num2) {
        return 0;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static /* synthetic */ int m2296O0oOoO0oOo(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static /* synthetic */ List m2299O0ooO0oo(final C1167O0o0oO0o0o c1167O0o0oO0o0o, oOOoooOOoo oooooooooo, boolean z, int i, OoOoOOoOoO ooOoOOoOoO, int[] iArr) {
        c1167O0o0oO0o0o.getClass();
        return C1169oOooooOooo.m2425O000oO000o(i, ooOoOOoOoO, oooooooooo, iArr, z, new InterfaceC5160O0oOoO0oOo() { // from class: Oo0OɗOo0Oકɗ.O0o0OŮO0o0OࢎŮ
            @Override // com.google.common.base.InterfaceC5160O0oOoO0oOo
            public final boolean apply(Object obj) {
                return this.f2856oOOoooOOoo.m2321OoOoOOoOoO((C4857o0o0o0o0) obj);
            }
        });
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static void m2305Oo0OoOo0Oo(OOOoOOOo.oOooOoOooO oooooooooo, oOOoooOOoo oooooooooo2, O0ooO0oo.oOooOoOooO[] ooooooooooArr) {
        int iM2440oOOoooOOoo = oooooooooo.m2440oOOoooOOoo();
        for (int i = 0; i < iM2440oOOoooOOoo; i++) {
            Ooo00Ooo00 ooo00Ooo00M2437O00ooO00oo = oooooooooo.m2437O00ooO00oo(i);
            if (oooooooooo2.m2381Oooo0Oooo0(i, ooo00Ooo00M2437O00ooO00oo)) {
                O000oO000o o000oO000oM2380OooOoOooOo = oooooooooo2.m2380OooOoOooOo(i, ooo00Ooo00M2437O00ooO00oo);
                ooooooooooArr[i] = (o000oO000oM2380OooOoOooOo == null || o000oO000oM2380OooOoOooOo.f2870O000oO000o.length == 0) ? null : new O0ooO0oo.oOooOoOooO(ooo00Ooo00M2437O00ooO00oo.m2675oOooooOooo(o000oO000oM2380OooOoOooOo.f2873oOOoooOOoo), o000oO000oM2380OooOoOooOo.f2870O000oO000o, o000oO000oM2380OooOoOooOo.f2872O0O0oO0O0o);
            }
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public static void m2306Oo0o0Oo0o0(OOOoOOOo.oOooOoOooO oooooooooo, C1177Oo0OoOo0Oo c1177Oo0OoOo0Oo, O0ooO0oo.oOooOoOooO[] ooooooooooArr) {
        int iM2440oOOoooOOoo = oooooooooo.m2440oOOoooOOoo();
        HashMap map = new HashMap();
        for (int i = 0; i < iM2440oOOoooOOoo; i++) {
            m2307Oo0oOOo0oO(oooooooooo.m2437O00ooO00oo(i), c1177Oo0OoOo0Oo, map);
        }
        m2307Oo0oOOo0oO(oooooooooo.m2439O0OOoO0OOo(), c1177Oo0OoOo0Oo, map);
        for (int i2 = 0; i2 < iM2440oOOoooOOoo; i2++) {
            Oo00oOo00o oo00oOo00o = (Oo00oOo00o) map.get(Integer.valueOf(oooooooooo.m2436O000oO000o(i2)));
            if (oo00oOo00o != null) {
                ooooooooooArr[i2] = (oo00oOo00o.f2992O000oO000o.isEmpty() || oooooooooo.m2437O00ooO00oo(i2).m2674oOoOoOoO(oo00oOo00o.f2993oOOoooOOoo) == -1) ? null : new O0ooO0oo.oOooOoOooO(oo00oOo00o.f2993oOOoooOOoo, com.google.common.primitives.O00ooO00oo.m11176O0o0oO0o0o(oo00oOo00o.f2992O000oO000o));
            }
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static void m2307Oo0oOOo0oO(Ooo00Ooo00 ooo00Ooo00, C1177Oo0OoOo0Oo c1177Oo0OoOo0Oo, Map map) {
        Oo00oOo00o oo00oOo00o;
        for (int i = 0; i < ooo00Ooo00.f3322oOOoooOOoo; i++) {
            Oo00oOo00o oo00oOo00o2 = (Oo00oOo00o) c1177Oo0OoOo0Oo.f3047OoO0OoO0.get(ooo00Ooo00.m2675oOooooOooo(i));
            if (oo00oOo00o2 != null && ((oo00oOo00o = (Oo00oOo00o) map.get(Integer.valueOf(oo00oOo00o2.m2445oOooooOooo()))) == null || (oo00oOo00o.f2992O000oO000o.isEmpty() && !oo00oOo00o2.f2992O000oO000o.isEmpty()))) {
                map.put(Integer.valueOf(oo00oOo00o2.m2445oOooooOooo()), oo00oOo00o2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x000f  */
    /* renamed from: OoO0OƌOoO0Oҏƌ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Point m2308OoO0OOoO0O(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto Lf
            r3 = 0
            r0 = 1
            if (r6 <= r7) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r3
        L9:
            if (r4 <= r5) goto Lc
            r3 = r0
        Lc:
            if (r1 == r3) goto Lf
            goto L12
        Lf:
            r2 = r5
            r5 = r4
            r4 = r2
        L12:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L22
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = p232o0ooo0oo.AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L22:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = p232o0ooo0oo.AbstractC6462OooOoOooOo.m17591O0o0OO0o0O(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p110Oo0OOo0O.C1167O0o0oO0o0o.m2308OoO0OOoO0O(boolean, int, int, int, int):android.graphics.Point");
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public static int m2309OoO0oOoO0o(OoOoOOoOoO ooOoOOoOoO, int i, int i2, boolean z) {
        int i3;
        int i4 = Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            for (int i5 = 0; i5 < ooOoOOoOoO.f3316oOOoooOOoo; i5++) {
                C4857o0o0o0o0 c4857o0o0o0o0M2670oOoOoOoO = ooOoOOoOoO.m2670oOoOoOoO(i5);
                int i6 = c4857o0o0o0o0M2670oOoOoOoO.f10925OOOoOOOo;
                if (i6 > 0 && (i3 = c4857o0o0o0o0M2670oOoOoOoO.f10926OOo0OOo0) > 0) {
                    Point pointM2308OoO0OOoO0O = m2308OoO0OOoO0O(z, i, i2, i6, i3);
                    int i7 = c4857o0o0o0o0M2670oOoOoOoO.f10925OOOoOOOo;
                    int i8 = c4857o0o0o0o0M2670oOoOoOoO.f10926OOo0OOo0;
                    int i9 = i7 * i8;
                    if (i7 >= ((int) (pointM2308OoO0OOoO0O.x * 0.98f)) && i8 >= ((int) (pointM2308OoO0OOoO0O.y * 0.98f)) && i9 < i4) {
                        i4 = i9;
                    }
                }
            }
        }
        return i4;
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public static int m2310OoO0OoO0(C4857o0o0o0o0 c4857o0o0o0o0, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(c4857o0o0o0o0.f10911O00ooO00oo)) {
            return 4;
        }
        String strM2316OooOoOooOo = m2316OooOoOooOo(str);
        String strM2316OooOoOooOo2 = m2316OooOoOooOo(c4857o0o0o0o0.f10911O00ooO00oo);
        if (strM2316OooOoOooOo2 == null || strM2316OooOoOooOo == null) {
            return (z && strM2316OooOoOooOo2 == null) ? 1 : 0;
        }
        if (strM2316OooOoOooOo2.startsWith(strM2316OooOoOooOo) || strM2316OooOoOooOo.startsWith(strM2316OooOoOooOo2)) {
            return 3;
        }
        return AbstractC6462OooOoOooOo.m17663oOO0oOO0(strM2316OooOoOooOo2, "-")[0].equals(AbstractC6462OooOoOooOo.m17663oOO0oOO0(strM2316OooOoOooOo, "-")[0]) ? 2 : 0;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public static int m2311OoOO0OoOO0(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    /* renamed from: OoOooƔOoOooғƔ */
    public static boolean m2312OoOooOoOoo(C4857o0o0o0o0 c4857o0o0o0o0) {
        String str = c4857o0o0o0o0.f10920O0oOOO0oOO;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
        }
        return false;
    }

    /* renamed from: OoOoƒOoOoतƒ */
    public static int m2313OoOoOoOo(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
        }
        return 0;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public static boolean m2314Ooo00Ooo00(int i, boolean z) {
        int formatSupport = InterfaceC4922ooOo0ooOo0.getFormatSupport(i);
        if (formatSupport != 4) {
            return z && formatSupport == 3;
        }
        return true;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public static void m2315Ooo0OOoo0O(OOOoOOOo.oOooOoOooO oooooooooo, int[][][] iArr, C4921ooOOooOO[] c4921ooOOooOOArr, O0ooO0oo[] o0ooO0ooArr) {
        boolean z;
        boolean z2 = false;
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < oooooooooo.m2440oOOoooOOoo(); i3++) {
            int iM2436O000oO000o = oooooooooo.m2436O000oO000o(i3);
            O0ooO0oo o0ooO0oo = o0ooO0ooArr[i3];
            if ((iM2436O000oO000o == 1 || iM2436O000oO000o == 2) && o0ooO0oo != null && m2317Oooo0Oooo0(iArr[i3], oooooooooo.m2437O00ooO00oo(i3), o0ooO0oo)) {
                if (iM2436O000oO000o == 1) {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i3;
                } else {
                    if (i != -1) {
                        z = false;
                        break;
                    }
                    i = i3;
                }
            }
        }
        z = true;
        if (i2 != -1 && i != -1) {
            z2 = true;
        }
        if (z && z2) {
            C4921ooOOooOO c4921ooOOooOO = new C4921ooOOooOO(true);
            c4921ooOOooOOArr[i2] = c4921ooOOooOO;
            c4921ooOOooOOArr[i] = c4921ooOOooOO;
        }
    }

    /* renamed from: OooOoƛOooOo߰ƛ */
    public static String m2316OooOoOooOo(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* renamed from: Oooo0ƜOooo0भƜ */
    public static boolean m2317Oooo0Oooo0(int[][] iArr, Ooo00Ooo00 ooo00Ooo00, O0ooO0oo o0ooO0oo) {
        if (o0ooO0oo == null) {
            return false;
        }
        int iM2674oOoOoOoO = ooo00Ooo00.m2674oOoOoOoO(o0ooO0oo.getTrackGroup());
        for (int i = 0; i < o0ooO0oo.length(); i++) {
            if (InterfaceC4922ooOo0ooOo0.getTunnelingSupport(iArr[iM2674oOoOoOoO][o0ooO0oo.getIndexInTrackGroup(i)]) != 32) {
                return false;
            }
        }
        return true;
    }

    @Override // p110Oo0OOo0O.AbstractC1178Oo0oOOo0oO
    /* renamed from: O00ooťO00ooӂť */
    public void mo2318O00ooO00oo() {
        O00ooO00oo o00ooO00oo;
        synchronized (this.f2865oOOoooOOoo) {
            try {
                if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 32 && (o00ooO00oo = this.f2863O0Oo0O0Oo0) != null) {
                    o00ooO00oo.m2333O00ooO00oo();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.mo2318O00ooO00oo();
    }

    @Override // p110Oo0OOo0O.AbstractC1178Oo0oOOo0oO
    /* renamed from: O0OOoŨO0OOoચŨ */
    public void mo2319O0OOoO0OOo(C4810oOooOoOooO c4810oOooOoOooO) {
        boolean zEquals;
        synchronized (this.f2865oOOoooOOoo) {
            zEquals = this.f2864O0OooO0Ooo.equals(c4810oOooOoOooO);
            this.f2864O0OooO0Ooo = c4810oOooOoOooO;
        }
        if (zEquals) {
            return;
        }
        m2322Ooo0oOoo0o();
    }

    @Override // p110Oo0OOo0O.OOOoOOOo
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final Pair mo2320O0o0OO0o0O(OOOoOOOo.oOooOoOooO oooooooooo, int[][][] iArr, int[] iArr2, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, AbstractC4930oooooooooo abstractC4930oooooooooo) {
        oOOoooOOoo oooooooooo2;
        O00ooO00oo o00ooO00oo;
        synchronized (this.f2865oOOoooOOoo) {
            try {
                oooooooooo2 = this.f2862O0OOoO0OOo;
                if (oooooooooo2.f2936o0oOo0oO && AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 32 && (o00ooO00oo = this.f2863O0Oo0O0Oo0) != null) {
                    o00ooO00oo.m2337oOooooOooo(this, (Looper) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(Looper.myLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iM2440oOOoooOOoo = oooooooooo.m2440oOOoooOOoo();
        O0ooO0oo.oOooOoOooO[] ooooooooooArrM2325OoooOooo = m2325OoooOooo(oooooooooo, iArr, iArr2, oooooooooo2);
        m2306Oo0o0Oo0o0(oooooooooo, oooooooooo2, ooooooooooArrM2325OoooOooo);
        m2305Oo0OoOo0Oo(oooooooooo, oooooooooo2, ooooooooooArrM2325OoooOooo);
        for (int i = 0; i < iM2440oOOoooOOoo; i++) {
            int iM2436O000oO000o = oooooooooo.m2436O000oO000o(i);
            if (oooooooooo2.m2379Ooo0oOoo0o(i) || oooooooooo2.f3046OoO0oOoO0o.contains(Integer.valueOf(iM2436O000oO000o))) {
                ooooooooooArrM2325OoooOooo[i] = null;
            }
        }
        O0ooO0oo[] o0ooO0ooArrMo2430oOooOoOooO = this.f2860O00ooO00oo.mo2430oOooOoOooO(ooooooooooArrM2325OoooOooo, m2506oOooOoOooO(), c4936oOooooOooo, abstractC4930oooooooooo);
        C4921ooOOooOO[] c4921ooOOooOOArr = new C4921ooOOooOO[iM2440oOOoooOOoo];
        for (int i2 = 0; i2 < iM2440oOOoooOOoo; i2++) {
            c4921ooOOooOOArr[i2] = (oooooooooo2.m2379Ooo0oOoo0o(i2) || oooooooooo2.f3046OoO0oOoO0o.contains(Integer.valueOf(oooooooooo.m2436O000oO000o(i2))) || (oooooooooo.m2436O000oO000o(i2) != -2 && o0ooO0ooArrMo2430oOooOoOooO[i2] == null)) ? null : C4921ooOOooOO.f11472oOooooOooo;
        }
        if (oooooooooo2.f2937o0oo0o0oo0) {
            m2315Ooo0OOoo0O(oooooooooo, iArr, c4921ooOOooOOArr, o0ooO0ooArrMo2430oOooOoOooO);
        }
        return Pair.create(c4921ooOOooOOArr, o0ooO0ooArrMo2430oOooOoOooO);
    }

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public final boolean m2321OoOoOOoOoO(C4857o0o0o0o0 c4857o0o0o0o0) {
        boolean z;
        O00ooO00oo o00ooO00oo;
        O00ooO00oo o00ooO00oo2;
        synchronized (this.f2865oOOoooOOoo) {
            try {
                if (this.f2862O0OOoO0OOo.f2936o0oOo0oO && !this.f2861O0O0oO0O0o && c4857o0o0o0o0.f10935OoO0OoO0 > 2 && (!m2312OoOooOoOoo(c4857o0o0o0o0) || (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 32 && (o00ooO00oo2 = this.f2863O0Oo0O0Oo0) != null && o00ooO00oo2.m2332O000oO000o()))) {
                    z = AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 32 && (o00ooO00oo = this.f2863O0Oo0O0Oo0) != null && o00ooO00oo.m2332O000oO000o() && this.f2863O0Oo0O0Oo0.m2335oOoOoOoO() && this.f2863O0Oo0O0Oo0.m2334oOOoooOOoo() && this.f2863O0Oo0O0Oo0.m2336oOooOoOooO(this.f2864O0OooO0Ooo, c4857o0o0o0o0);
                }
            } finally {
            }
        }
        return z;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public final void m2322Ooo0oOoo0o() {
        boolean z;
        O00ooO00oo o00ooO00oo;
        synchronized (this.f2865oOOoooOOoo) {
            try {
                z = this.f2862O0OOoO0OOo.f2936o0oOo0oO && !this.f2861O0O0oO0O0o && AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 32 && (o00ooO00oo = this.f2863O0Oo0O0Oo0) != null && o00ooO00oo.m2332O000oO000o();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m2505oOoOoOoO();
        }
    }

    /* renamed from: OoooOƟOoooOˡƟ */
    public O0ooO0oo.oOooOoOooO m2323OoooOOoooO(int i, Ooo00Ooo00 ooo00Ooo00, int[][] iArr, oOOoooOOoo oooooooooo) {
        OoOoOOoOoO ooOoOOoOoO = null;
        oOoOoOoO oooooooo = null;
        int i2 = 0;
        for (int i3 = 0; i3 < ooo00Ooo00.f3322oOOoooOOoo; i3++) {
            OoOoOOoOoO ooOoOOoOoOM2675oOooooOooo = ooo00Ooo00.m2675oOooooOooo(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < ooOoOOoOoOM2675oOooooOooo.f3316oOOoooOOoo; i4++) {
                if (m2314Ooo00Ooo00(iArr2[i4], oooooooooo.f2935o0oOOo0oOO)) {
                    oOoOoOoO oooooooo2 = new oOoOoOoO(ooOoOOoOoOM2675oOooooOooo.m2670oOoOoOoO(i4), iArr2[i4]);
                    if (oooooooo == null || oooooooo2.compareTo(oooooooo) > 0) {
                        ooOoOOoOoO = ooOoOOoOoOM2675oOooooOooo;
                        i2 = i4;
                        oooooooo = oooooooo2;
                    }
                }
            }
        }
        if (ooOoOOoOoO == null) {
            return null;
        }
        return new O0ooO0oo.oOooOoOooO(ooOoOOoOoO, i2);
    }

    /* renamed from: OooooƞOooooלƞ */
    public Pair m2324OooooOoooo(OOOoOOOo.oOooOoOooO oooooooooo, int[][][] iArr, int[] iArr2, final oOOoooOOoo oooooooooo2) {
        final boolean z = false;
        int i = 0;
        while (true) {
            if (i < oooooooooo.m2440oOOoooOOoo()) {
                if (2 == oooooooooo.m2436O000oO000o(i) && oooooooooo.m2437O00ooO00oo(i).f3322oOOoooOOoo > 0) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return m2328o000o000(1, oooooooooo, iArr, new O0OOoO0OOo.oOooOoOooO() { // from class: Oo0OɗOo0Oકɗ.O0OOoŨO0OOoચŨ
            @Override // p110Oo0OOo0O.C1167O0o0oO0o0o.O0OOoO0OOo.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final List mo2292oOooOoOooO(int i2, OoOoOOoOoO ooOoOOoOoO, int[] iArr3) {
                return C1167O0o0oO0o0o.m2299O0ooO0oo(this.f2852oOooOoOooO, oooooooooo2, z, i2, ooOoOOoOoO, iArr3);
            }
        }, new Comparator() { // from class: Oo0OɗOo0Oકɗ.O0Oo0ũO0Oo0ಒũ
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C1167O0o0oO0o0o.C1169oOooooOooo.m2426oOoOoOoO((List) obj, (List) obj2);
            }
        });
    }

    /* renamed from: OoooƝOoooैƝ */
    public O0ooO0oo.oOooOoOooO[] m2325OoooOooo(OOOoOOOo.oOooOoOooO oooooooooo, int[][][] iArr, int[] iArr2, oOOoooOOoo oooooooooo2) {
        String str;
        int iM2440oOOoooOOoo = oooooooooo.m2440oOOoooOOoo();
        O0ooO0oo.oOooOoOooO[] ooooooooooArr = new O0ooO0oo.oOooOoOooO[iM2440oOOoooOOoo];
        Pair pairM2327o000Oo000O = m2327o000Oo000O(oooooooooo, iArr, iArr2, oooooooooo2);
        if (pairM2327o000Oo000O != null) {
            ooooooooooArr[((Integer) pairM2327o000Oo000O.second).intValue()] = (O0ooO0oo.oOooOoOooO) pairM2327o000Oo000O.first;
        }
        Pair pairM2324OooooOoooo = m2324OooooOoooo(oooooooooo, iArr, iArr2, oooooooooo2);
        if (pairM2324OooooOoooo != null) {
            ooooooooooArr[((Integer) pairM2324OooooOoooo.second).intValue()] = (O0ooO0oo.oOooOoOooO) pairM2324OooooOoooo.first;
        }
        if (pairM2324OooooOoooo == null) {
            str = null;
        } else {
            Object obj = pairM2324OooooOoooo.first;
            str = ((O0ooO0oo.oOooOoOooO) obj).f2979oOooOoOooO.m2670oOoOoOoO(((O0ooO0oo.oOooOoOooO) obj).f2980oOooooOooo[0]).f10911O00ooO00oo;
        }
        Pair pairM2326o0000o0000 = m2326o0000o0000(oooooooooo, iArr, oooooooooo2, str);
        if (pairM2326o0000o0000 != null) {
            ooooooooooArr[((Integer) pairM2326o0000o0000.second).intValue()] = (O0ooO0oo.oOooOoOooO) pairM2326o0000o0000.first;
        }
        for (int i = 0; i < iM2440oOOoooOOoo; i++) {
            int iM2436O000oO000o = oooooooooo.m2436O000oO000o(i);
            if (iM2436O000oO000o != 2 && iM2436O000oO000o != 1 && iM2436O000oO000o != 3) {
                ooooooooooArr[i] = m2323OoooOOoooO(iM2436O000oO000o, oooooooooo.m2437O00ooO00oo(i), iArr[i], oooooooooo2);
            }
        }
        return ooooooooooArr;
    }

    /* renamed from: o0000Ơo0000ୋƠ */
    public Pair m2326o0000o0000(OOOoOOOo.oOooOoOooO oooooooooo, int[][][] iArr, final oOOoooOOoo oooooooooo2, final String str) {
        return m2328o000o000(3, oooooooooo, iArr, new O0OOoO0OOo.oOooOoOooO() { // from class: Oo0OɗOo0Oકɗ.O0OooūO0Oooېū
            @Override // p110Oo0OOo0O.C1167O0o0oO0o0o.O0OOoO0OOo.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę */
            public final List mo2292oOooOoOooO(int i, OoOoOOoOoO ooOoOOoOoO, int[] iArr2) {
                return C1167O0o0oO0o0o.O0O0oO0O0o.m2338O000oO000o(i, ooOoOOoOoO, oooooooooo2, iArr2, str);
            }
        }, new Comparator() { // from class: Oo0OɗOo0Oકɗ.O0o00ŬO0o00̹Ŭ
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C1167O0o0oO0o0o.O0O0oO0O0o.m2339oOoOoOoO((List) obj, (List) obj2);
            }
        });
    }

    /* renamed from: o000OƢo000OཱƢ */
    public Pair m2327o000Oo000O(OOOoOOOo.oOooOoOooO oooooooooo, int[][][] iArr, final int[] iArr2, final oOOoooOOoo oooooooooo2) {
        return m2328o000o000(2, oooooooooo, iArr, new O0OOoO0OOo.oOooOoOooO() { // from class: Oo0OɗOo0Oકɗ.O00ooťO00ooӂť
            @Override // p110Oo0OOo0O.C1167O0o0oO0o0o.O0OOoO0OOo.oOooOoOooO
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final List mo2292oOooOoOooO(int i, OoOoOOoOoO ooOoOOoOoO, int[] iArr3) {
                return C1167O0o0oO0o0o.O0Oo0O0Oo0.m2347O0OOoO0OOo(i, ooOoOOoOoO, oooooooooo2, iArr3, iArr2[i]);
            }
        }, new Comparator() { // from class: Oo0OɗOo0Oકɗ.O0O0oŦO0O0oࢼŦ
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C1167O0o0oO0o0o.O0Oo0O0Oo0.m2346O0O0oO0O0o((List) obj, (List) obj2);
            }
        });
    }

    /* renamed from: o000ơo000ࠦơ */
    public final Pair m2328o000o000(int i, OOOoOOOo.oOooOoOooO oooooooooo, int[][][] iArr, O0OOoO0OOo.oOooOoOooO oooooooooo2, Comparator comparator) {
        int i2;
        RandomAccess randomAccessM10883OOOoOOOo;
        OOOoOOOo.oOooOoOooO oooooooooo3 = oooooooooo;
        ArrayList arrayList = new ArrayList();
        int iM2440oOOoooOOoo = oooooooooo3.m2440oOOoooOOoo();
        int i3 = 0;
        while (i3 < iM2440oOOoooOOoo) {
            if (i == oooooooooo3.m2436O000oO000o(i3)) {
                Ooo00Ooo00 ooo00Ooo00M2437O00ooO00oo = oooooooooo3.m2437O00ooO00oo(i3);
                for (int i4 = 0; i4 < ooo00Ooo00M2437O00ooO00oo.f3322oOOoooOOoo; i4++) {
                    OoOoOOoOoO ooOoOOoOoOM2675oOooooOooo = ooo00Ooo00M2437O00ooO00oo.m2675oOooooOooo(i4);
                    List listMo2292oOooOoOooO = oooooooooo2.mo2292oOooOoOooO(i3, ooOoOOoOoOM2675oOooooOooo, iArr[i3][i4]);
                    boolean[] zArr = new boolean[ooOoOOoOoOM2675oOooooOooo.f3316oOOoooOOoo];
                    int i5 = 0;
                    while (i5 < ooOoOOoOoOM2675oOooooOooo.f3316oOOoooOOoo) {
                        O0OOoO0OOo o0OOoO0OOo = (O0OOoO0OOo) listMo2292oOooOoOooO.get(i5);
                        int iMo2342oOooOoOooO = o0OOoO0OOo.mo2342oOooOoOooO();
                        if (zArr[i5] || iMo2342oOooOoOooO == 0) {
                            i2 = iM2440oOOoooOOoo;
                        } else {
                            if (iMo2342oOooOoOooO == 1) {
                                randomAccessM10883OOOoOOOo = Oo00oOo00o.m10883OOOoOOOo(o0OOoO0OOo);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(o0OOoO0OOo);
                                int i6 = i5 + 1;
                                while (i6 < ooOoOOoOoOM2675oOooooOooo.f3316oOOoooOOoo) {
                                    O0OOoO0OOo o0OOoO0OOo2 = (O0OOoO0OOo) listMo2292oOooOoOooO.get(i6);
                                    int i7 = iM2440oOOoooOOoo;
                                    if (o0OOoO0OOo2.mo2342oOooOoOooO() == 2 && o0OOoO0OOo.mo2343oOooooOooo(o0OOoO0OOo2)) {
                                        arrayList2.add(o0OOoO0OOo2);
                                        zArr[i6] = true;
                                    }
                                    i6++;
                                    iM2440oOOoooOOoo = i7;
                                }
                                randomAccessM10883OOOoOOOo = arrayList2;
                            }
                            i2 = iM2440oOOoooOOoo;
                            arrayList.add(randomAccessM10883OOOoOOOo);
                        }
                        i5++;
                        iM2440oOOoooOOoo = i2;
                    }
                }
            }
            i3++;
            oooooooooo3 = oooooooooo;
            iM2440oOOoooOOoo = iM2440oOOoooOOoo;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i8 = 0; i8 < list.size(); i8++) {
            iArr2[i8] = ((O0OOoO0OOo) list.get(i8)).f2889O00ooO00oo;
        }
        O0OOoO0OOo o0OOoO0OOo3 = (O0OOoO0OOo) list.get(0);
        return Pair.create(new O0ooO0oo.oOooOoOooO(o0OOoO0OOo3.f2888O000oO000o, iArr2), Integer.valueOf(o0OOoO0OOo3.f2891oOOoooOOoo));
    }

    @Override // p110Oo0OOo0O.AbstractC1178Oo0oOOo0oO
    /* renamed from: oOOooşoOOooವş */
    public boolean mo2329oOOoooOOoo() {
        return true;
    }

    public C1167O0o0oO0o0o(Context context, O0ooO0oo.InterfaceC1175oOooooOooo interfaceC1175oOooooOooo) {
        this(context, oOOoooOOoo.m2373Ooo00Ooo00(context), interfaceC1175oOooooOooo);
    }

    public C1167O0o0oO0o0o(Context context, C1177Oo0OoOo0Oo c1177Oo0OoOo0Oo, O0ooO0oo.InterfaceC1175oOooooOooo interfaceC1175oOooooOooo) {
        this(c1177Oo0OoOo0Oo, interfaceC1175oOooooOooo, context);
    }

    public C1167O0o0oO0o0o(C1177Oo0OoOo0Oo c1177Oo0OoOo0Oo, O0ooO0oo.InterfaceC1175oOooooOooo interfaceC1175oOooooOooo, Context context) {
        this.f2865oOOoooOOoo = new Object();
        this.f2859O000oO000o = context != null ? context.getApplicationContext() : null;
        this.f2860O00ooO00oo = interfaceC1175oOooooOooo;
        if (c1177Oo0OoOo0Oo instanceof oOOoooOOoo) {
            this.f2862O0OOoO0OOo = (oOOoooOOoo) c1177Oo0OoOo0Oo;
        } else {
            this.f2862O0OOoO0OOo = (context == null ? oOOoooOOoo.f2906oO000oO000 : oOOoooOOoo.m2373Ooo00Ooo00(context)).m2378OoOooOoOoo().m2404o0O0Oo0O0O(c1177Oo0OoOo0Oo).mo2398Oo0oOOo0oO();
        }
        this.f2864O0OooO0Ooo = C4810oOooOoOooO.f10311O0OooO0Ooo;
        boolean z = context != null && AbstractC6462OooOoOooOo.m17646o0oOOo0oOO(context);
        this.f2861O0O0oO0O0o = z;
        if (!z && context != null && AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 32) {
            this.f2863O0Oo0O0Oo0 = O00ooO00oo.m2331O0O0oO0O0o(context);
        }
        if (this.f2862O0OOoO0OOo.f2936o0oOo0oO && context == null) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }
}
