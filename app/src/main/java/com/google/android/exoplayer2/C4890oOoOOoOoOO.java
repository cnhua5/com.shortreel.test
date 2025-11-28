package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.C4890oOoOOoOoOO;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo;
import com.google.android.exoplayer2.source.O00ooO00oo;
import com.google.android.exoplayer2.source.O0O0oO0O0o;
import com.google.android.exoplayer2.source.O0OOoO0OOo;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p027O0o0O0o0.InterfaceC0936oOooOoOooO;
import p120Oo0oOo0o.C1201O0oO0O0oO0;
import p120Oo0oOo0o.C1202O0oOOO0oOO;
import p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o;
import p211o0Ooo0Oo.InterfaceC6373Oo0OoOo0Oo;
import p211o0Ooo0Oo.InterfaceC6376oOooooOooo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.InterfaceC6442O0o0oO0o0o;

/* renamed from: com.google.android.exoplayer2.oOoOOǫoOoOOͧǫ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4890oOoOOoOoOO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOOoooOOoo f11251O000oO000o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final InterfaceC0936oOooOoOooO f11254O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final InterfaceC6442O0o0oO0o0o f11255O0Oo0O0Oo0;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f11257O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public InterfaceC6373Oo0OoOo0Oo f11258O0o0OO0o0O;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C0933o0oO0o0oO0 f11261oOooOoOooO;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public InterfaceC1209OoO0oOoO0o f11256O0OooO0Ooo = new InterfaceC1209OoO0oOoO0o.oOooOoOooO(0);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final IdentityHashMap f11260oOoOoOoO = new IdentityHashMap();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Map f11259oOOoooOOoo = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List f11262oOooooOooo = new ArrayList();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final HashMap f11252O00ooO00oo = new HashMap();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final Set f11253O0O0oO0O0o = new HashSet();

    /* renamed from: com.google.android.exoplayer2.oOoOOǫoOoOOͧǫ$oOOooşoOOooವş, reason: invalid class name */
    public interface oOOoooOOoo {
        void onPlaylistUpdateRequested();
    }

    /* renamed from: com.google.android.exoplayer2.oOoOOǫoOoOOͧǫ$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements InterfaceC4876oO0oOoO0oO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean f11263O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public int f11264oOOoooOOoo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final O0O0oO0O0o f11266oOooOoOooO;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final List f11265oOoOoOoO = new ArrayList();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final Object f11267oOooooOooo = new Object();

        public oOoOoOoO(O0Oo0O0Oo0 o0Oo0O0Oo0, boolean z) {
            this.f11266oOooOoOooO = new O0O0oO0O0o(o0Oo0O0Oo0, z);
        }

        @Override // com.google.android.exoplayer2.InterfaceC4876oO0oOoO0oO
        public AbstractC4930oooooooooo getTimeline() {
            return this.f11266oOooOoOooO.m9805OoooOOoooO();
        }

        @Override // com.google.android.exoplayer2.InterfaceC4876oO0oOoO0oO
        public Object getUid() {
            return this.f11267oOooooOooo;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void m9481oOooOoOooO(int i) {
            this.f11264oOOoooOOoo = i;
            this.f11263O000oO000o = false;
            this.f11265oOoOoOoO.clear();
        }
    }

    /* renamed from: com.google.android.exoplayer2.oOoOOǫoOoOOͧǫ$oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
    public final class C4891oOooOoOooO implements InterfaceC4937O0OooO0Ooo, InterfaceC4823oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final oOoOoOoO f11269oOOoooOOoo;

        public C4891oOooOoOooO(oOoOoOoO oooooooo) {
            this.f11269oOOoooOOoo = oooooooo;
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: O0OOoŨO0OOoચŨ */
        public void mo352O0OOoO0OOo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, final C1201O0oO0O0oO0 c1201O0oO0O0oO0, final C1202O0oOOO0oOO c1202O0oOOO0oOO, final IOException iOException, final boolean z) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOOOOǡoOOOOՔǡ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11234oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo352O0OOoO0OOo(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second, c1201O0oO0O0oO0, c1202O0oOOO0oOO, iOException, z);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public void mo353O0Oo0O0Oo0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, final C1201O0oO0O0oO0 c1201O0oO0O0oO0, final C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOO00ǚoOO00ྰǚ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11219oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo353O0Oo0O0Oo0(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second, c1201O0oO0O0oO0, c1202O0oOOO0oOO);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0OooūO0Oooېū */
        public void mo354O0OooO0Ooo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOO0ǛoOO0ĝǛ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11224oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo354O0OooO0Ooo(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: O0o00ŬO0o00̹Ŭ */
        public void mo355O0o00O0o00(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, final C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOO0OǜoOO0Oβǜ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11222oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo355O0o00O0o00(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second, c1202O0oOOO0oOO);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0o0OŮO0o0OࢎŮ */
        public void mo356O0o0OO0o0O(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, final int i2) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOOoǤoOOoʬǤ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11246oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo356O0o0OO0o0O(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second, i2);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0o0oůO0o0oͻů */
        public void mo357O0o0oO0o0o(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOo00ǦoOo00ႎǦ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11248oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo357O0o0oO0o0o(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: O0oO0űO0oO0ƙű */
        public void mo358O0oO0O0oO0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, final C1201O0oO0O0oO0 c1201O0oO0O0oO0, final C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOOOǠoOOOྺǠ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11240oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo358O0oO0O0oO0(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second, c1201O0oO0O0oO0, c1202O0oOOO0oOO);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0oOOŲO0oOOࢲŲ */
        public void mo359O0oOOO0oOO(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOo0OǨoOo0OకǨ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11250oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo359O0oOOO0oOO(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: O0ooŵO0ooॷŵ */
        public void mo362O0ooO0oo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, final Exception exc) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOOo0ǣoOOo0̞ǣ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11243oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo362O0ooO0oo(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second, exc);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo
        /* renamed from: OOOoźOOOoօź */
        public void mo363OOOoOOOo(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOOOoǢoOOOoӿǢ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11236oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo363OOOoOOOo(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second);
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.source.InterfaceC4937O0OooO0Ooo
        /* renamed from: OOo0ŻOOo0૭Ż */
        public void mo364OOo0OOo0(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, final C1201O0oO0O0oO0 c1201O0oO0O0oO0, final C1202O0oOOO0oOO c1202O0oOOO0oOO) {
            final Pair pairM9493OoOoOOoOoO = m9493OoOoOOoOoO(i, c4936oOooooOooo);
            if (pairM9493OoOoOOoOoO != null) {
                C4890oOoOOoOoOO.this.f11255O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.oOOO0ǟoOOO0ࠡǟ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4890oOoOOoOoOO.C4891oOooOoOooO c4891oOooOoOooO = this.f11228oOOoooOOoo;
                        Pair pair = pairM9493OoOoOOoOoO;
                        C4890oOoOOoOoOO.this.f11254O0OOoO0OOo.mo364OOo0OOo0(((Integer) pair.first).intValue(), (O0Oo0O0Oo0.C4936oOooooOooo) pair.second, c1201O0oO0O0oO0, c1202O0oOOO0oOO);
                    }
                });
            }
        }

        /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
        public final Pair m9493OoOoOOoOoO(int i, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2 = null;
            if (c4936oOooooOooo != null) {
                O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOoooM9455O0oO0O0oO0 = C4890oOoOOoOoOO.m9455O0oO0O0oO0(this.f11269oOOoooOOoo, c4936oOooooOooo);
                if (c4936oOooooOoooM9455O0oO0O0oO0 == null) {
                    return null;
                }
                c4936oOooooOooo2 = c4936oOooooOoooM9455O0oO0O0oO0;
            }
            return Pair.create(Integer.valueOf(C4890oOoOOoOoOO.m9458O0ooO0oo(this.f11269oOOoooOOoo, i)), c4936oOooooOooo2);
        }
    }

    /* renamed from: com.google.android.exoplayer2.oOoOOǫoOoOOͧǫ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4892oOooooOooo {

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final C4891oOooOoOooO f11270oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final O0Oo0O0Oo0 f11271oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final O0Oo0O0Oo0.oOoOoOoO f11272oOooooOooo;

        public C4892oOooooOooo(O0Oo0O0Oo0 o0Oo0O0Oo0, O0Oo0O0Oo0.oOoOoOoO oooooooo, C4891oOooOoOooO c4891oOooOoOooO) {
            this.f11271oOooOoOooO = o0Oo0O0Oo0;
            this.f11272oOooooOooo = oooooooo;
            this.f11270oOoOoOoO = c4891oOooOoOooO;
        }
    }

    public C4890oOoOOoOoOO(oOOoooOOoo oooooooooo, InterfaceC0936oOooOoOooO interfaceC0936oOooOoOooO, InterfaceC6442O0o0oO0o0o interfaceC6442O0o0oO0o0o, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
        this.f11261oOooOoOooO = c0933o0oO0o0oO0;
        this.f11251O000oO000o = oooooooooo;
        this.f11254O0OOoO0OOo = interfaceC0936oOooOoOooO;
        this.f11255O0Oo0O0Oo0 = interfaceC6442O0o0oO0o0o;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static Object m9454O0o0oO0o0o(Object obj) {
        return AbstractC4895oOooOoOooO.m9495Oo0o0Oo0o0(obj);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static O0Oo0O0Oo0.C4936oOooooOooo m9455O0oO0O0oO0(oOoOoOoO oooooooo, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo) {
        for (int i = 0; i < oooooooo.f11265oOoOoOoO.size(); i++) {
            if (((O0Oo0O0Oo0.C4936oOooooOooo) oooooooo.f11265oOoOoOoO.get(i)).f3257oOOoooOOoo == c4936oOooooOooo.f3257oOOoooOOoo) {
                return c4936oOooooOooo.m9824oOoOoOoO(m9457O0oOoO0oOo(oooooooo, c4936oOooooOooo.f3259oOooOoOooO));
            }
        }
        return null;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static Object m9456O0oOOO0oOO(Object obj) {
        return AbstractC4895oOooOoOooO.m9496Oo0oOOo0oO(obj);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static Object m9457O0oOoO0oOo(oOoOoOoO oooooooo, Object obj) {
        return AbstractC4895oOooOoOooO.m9497OoO0oOoO0o(oooooooo.f11267oOooooOooo, obj);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static int m9458O0ooO0oo(oOoOoOoO oooooooo, int i) {
        return i + oooooooo.f11264oOOoooOOoo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public AbstractC4930oooooooooo m9463O00ooO00oo(int i, List list, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) {
        if (!list.isEmpty()) {
            this.f11256O0OooO0Ooo = interfaceC1209OoO0oOoO0o;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                oOoOoOoO oooooooo = (oOoOoOoO) list.get(i2 - i);
                if (i2 > 0) {
                    oOoOoOoO oooooooo2 = (oOoOoOoO) this.f11262oOooooOooo.get(i2 - 1);
                    oooooooo.m9481oOooOoOooO(oooooooo2.f11264oOOoooOOoo + oooooooo2.f11266oOooOoOooO.m9805OoooOOoooO().mo2651OOOoOOOo());
                } else {
                    oooooooo.m9481oOooOoOooO(0);
                }
                m9464O0O0oO0O0o(i2, oooooooo.f11266oOooOoOooO.m9805OoooOOoooO().mo2651OOOoOOOo());
                this.f11262oOooooOooo.add(i2, oooooooo);
                this.f11259oOOoooOOoo.put(oooooooo.f11267oOooooOooo, oooooooo);
                if (this.f11257O0o00O0o00) {
                    m9474OOoOOOoO(oooooooo);
                    if (this.f11260oOoOoOoO.isEmpty()) {
                        this.f11253O0O0oO0O0o.add(oooooooo);
                    } else {
                        m9467O0OooO0Ooo(oooooooo);
                    }
                }
            }
        }
        return m9466O0Oo0O0Oo0();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m9464O0O0oO0O0o(int i, int i2) {
        while (i < this.f11262oOooooOooo.size()) {
            ((oOoOoOoO) this.f11262oOooooOooo.get(i)).f11264oOOoooOOoo += i2;
            i++;
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public O0OOoO0OOo m9465O0OOoO0OOo(O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, InterfaceC6376oOooooOooo interfaceC6376oOooooOooo, long j) {
        Object objM9456O0oOOO0oOO = m9456O0oOOO0oOO(c4936oOooooOooo.f3259oOooOoOooO);
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOoooM9824oOoOoOoO = c4936oOooooOooo.m9824oOoOoOoO(m9454O0o0oO0o0o(c4936oOooooOooo.f3259oOooOoOooO));
        oOoOoOoO oooooooo = (oOoOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o((oOoOoOoO) this.f11259oOOoooOOoo.get(objM9456O0oOOO0oOO));
        m9469O0o0OO0o0O(oooooooo);
        oooooooo.f11265oOoOoOoO.add(c4936oOooooOoooM9824oOoOoOoO);
        O00ooO00oo o00ooO00ooMo9776oOoOoOoO = oooooooo.f11266oOooOoOooO.mo9776oOoOoOoO(c4936oOooooOoooM9824oOoOoOoO, interfaceC6376oOooooOooo, j);
        this.f11260oOoOoOoO.put(o00ooO00ooMo9776oOoOoOoO, oooooooo);
        m9468O0o00O0o00();
        return o00ooO00ooMo9776oOoOoOoO;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public AbstractC4930oooooooooo m9466O0Oo0O0Oo0() {
        if (this.f11262oOooooOooo.isEmpty()) {
            return AbstractC4930oooooooooo.f11498oOOoooOOoo;
        }
        int iMo2651OOOoOOOo = 0;
        for (int i = 0; i < this.f11262oOooooOooo.size(); i++) {
            oOoOoOoO oooooooo = (oOoOoOoO) this.f11262oOooooOooo.get(i);
            oooooooo.f11264oOOoooOOoo = iMo2651OOOoOOOo;
            iMo2651OOOoOOOo += oooooooo.f11266oOooOoOooO.m9805OoooOOoooO().mo2651OOOoOOOo();
        }
        return new C4915oo0ooo0o(this.f11262oOooooOooo, this.f11256O0OooO0Ooo);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m9467O0OooO0Ooo(oOoOoOoO oooooooo) {
        C4892oOooooOooo c4892oOooooOooo = (C4892oOooooOooo) this.f11252O00ooO00oo.get(oooooooo);
        if (c4892oOooooOooo != null) {
            c4892oOooooOooo.f11271oOooOoOooO.mo9814O0O0oO0O0o(c4892oOooooOooo.f11272oOooooOooo);
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m9468O0o00O0o00() {
        Iterator it = this.f11253O0O0oO0O0o.iterator();
        while (it.hasNext()) {
            oOoOoOoO oooooooo = (oOoOoOoO) it.next();
            if (oooooooo.f11265oOoOoOoO.isEmpty()) {
                m9467O0OooO0Ooo(oooooooo);
                it.remove();
            }
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m9469O0o0OO0o0O(oOoOoOoO oooooooo) {
        this.f11253O0O0oO0O0o.add(oooooooo);
        C4892oOooooOooo c4892oOooooOooo = (C4892oOooooOooo) this.f11252O00ooO00oo.get(oooooooo);
        if (c4892oOooooOooo != null) {
            c4892oOooooOooo.f11271oOooOoOooO.mo9813O00ooO00oo(c4892oOooooOooo.f11272oOooooOooo);
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int m9470O0oo0O0oo0() {
        return this.f11262oOooooOooo.size();
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public boolean m9471O0oooO0ooo() {
        return this.f11257O0o00O0o00;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final void m9472OOOoOOOo(oOoOoOoO oooooooo) {
        if (oooooooo.f11263O000oO000o && oooooooo.f11265oOoOoOoO.isEmpty()) {
            C4892oOooooOooo c4892oOooooOooo = (C4892oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o((C4892oOooooOooo) this.f11252O00ooO00oo.remove(oooooooo));
            c4892oOooooOooo.f11271oOooOoOooO.mo9819oOooOoOooO(c4892oOooooOooo.f11272oOooooOooo);
            c4892oOooooOooo.f11271oOooOoOooO.mo9820oOooooOooo(c4892oOooooOooo.f11270oOoOoOoO);
            c4892oOooooOooo.f11271oOooOoOooO.mo9817O0o00O0o00(c4892oOooooOooo.f11270oOoOoOoO);
            this.f11253O0O0oO0O0o.remove(oooooooo);
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m9473OOo0OOo0(InterfaceC6373Oo0OoOo0Oo interfaceC6373Oo0OoOo0Oo) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!this.f11257O0o00O0o00);
        this.f11258O0o0OO0o0O = interfaceC6373Oo0OoOo0Oo;
        for (int i = 0; i < this.f11262oOooooOooo.size(); i++) {
            oOoOoOoO oooooooo = (oOoOoOoO) this.f11262oOooooOooo.get(i);
            m9474OOoOOOoO(oooooooo);
            this.f11253O0O0oO0O0o.add(oooooooo);
        }
        this.f11257O0o00O0o00 = true;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m9474OOoOOOoO(oOoOoOoO oooooooo) {
        O0O0oO0O0o o0O0oO0O0o = oooooooo.f11266oOooOoOooO;
        O0Oo0O0Oo0.oOoOoOoO oooooooo2 = new O0Oo0O0Oo0.oOoOoOoO() { // from class: com.google.android.exoplayer2.oO0ooǗoO0ooԍǗ
            @Override // com.google.android.exoplayer2.source.O0Oo0O0Oo0.oOoOoOoO
            /* renamed from: oOooOęoOooOၑę */
            public final void mo2678oOooOoOooO(O0Oo0O0Oo0 o0Oo0O0Oo0, AbstractC4930oooooooooo abstractC4930oooooooooo) {
                this.f11202oOooOoOooO.f11251O000oO000o.onPlaylistUpdateRequested();
            }
        };
        C4891oOooOoOooO c4891oOooOoOooO = new C4891oOooOoOooO(oooooooo);
        this.f11252O00ooO00oo.put(oooooooo, new C4892oOooooOooo(o0O0oO0O0o, oooooooo2, c4891oOooOoOooO));
        o0O0oO0O0o.mo9818oOOoooOOoo(AbstractC6462OooOoOooOo.m17602Oo00oOo00o(), c4891oOooOoOooO);
        o0O0oO0O0o.mo9816O0OooO0Ooo(AbstractC6462OooOoOooOo.m17602Oo00oOo00o(), c4891oOooOoOooO);
        o0O0oO0O0o.mo9815O0Oo0O0Oo0(oooooooo2, this.f11258O0o0OO0o0O, this.f11261oOooOoOooO);
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public void m9475Oo00oOo00o() {
        for (C4892oOooooOooo c4892oOooooOooo : this.f11252O00ooO00oo.values()) {
            try {
                c4892oOooooOooo.f11271oOooOoOooO.mo9819oOooOoOooO(c4892oOooooOooo.f11272oOooooOooo);
            } catch (RuntimeException e) {
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("MediaSourceList", "Failed to release child source.", e);
            }
            c4892oOooooOooo.f11271oOooOoOooO.mo9820oOooooOooo(c4892oOooooOooo.f11270oOoOoOoO);
            c4892oOooooOooo.f11271oOooOoOooO.mo9817O0o00O0o00(c4892oOooooOooo.f11270oOoOoOoO);
        }
        this.f11252O00ooO00oo.clear();
        this.f11253O0O0oO0O0o.clear();
        this.f11257O0o00O0o00 = false;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public void m9476Oo0OOOo0OO(O0OOoO0OOo o0OOoO0OOo) {
        oOoOoOoO oooooooo = (oOoOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o((oOoOoOoO) this.f11260oOoOoOoO.remove(o0OOoO0OOo));
        oooooooo.f11266oOooOoOooO.mo9772O000oO000o(o0OOoO0OOo);
        oooooooo.f11265oOoOoOoO.remove(((O00ooO00oo) o0OOoO0OOo).f11597oOOoooOOoo);
        if (!this.f11260oOoOoOoO.isEmpty()) {
            m9468O0o00O0o00();
        }
        m9472OOOoOOOo(oooooooo);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public AbstractC4930oooooooooo m9477Oo0OoOo0Oo(int i, int i2, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= 0 && i <= i2 && i2 <= m9470O0oo0O0oo0());
        this.f11256O0OooO0Ooo = interfaceC1209OoO0oOoO0o;
        m9478Oo0o0Oo0o0(i, i2);
        return m9466O0Oo0O0Oo0();
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m9478Oo0o0Oo0o0(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            oOoOoOoO oooooooo = (oOoOoOoO) this.f11262oOooooOooo.remove(i3);
            this.f11259oOOoooOOoo.remove(oooooooo.f11267oOooooOooo);
            m9464O0O0oO0O0o(i3, -oooooooo.f11266oOooOoOooO.m9805OoooOOoooO().mo2651OOOoOOOo());
            oooooooo.f11263O000oO000o = true;
            if (this.f11257O0o00O0o00) {
                m9472OOOoOOOo(oooooooo);
            }
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public AbstractC4930oooooooooo m9479Oo0oOOo0oO(List list, InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) {
        m9478Oo0o0Oo0o0(0, this.f11262oOooooOooo.size());
        return m9463O00ooO00oo(this.f11262oOooooOooo.size(), list, interfaceC1209OoO0oOoO0o);
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public AbstractC4930oooooooooo m9480OoO0OoO0(InterfaceC1209OoO0oOoO0o interfaceC1209OoO0oOoO0o) {
        int iM9470O0oo0O0oo0 = m9470O0oo0O0oo0();
        if (interfaceC1209OoO0oOoO0o.getLength() != iM9470O0oo0O0oo0) {
            interfaceC1209OoO0oOoO0o = interfaceC1209OoO0oOoO0o.cloneAndClear().cloneAndInsert(0, iM9470O0oo0O0oo0);
        }
        this.f11256O0OooO0Ooo = interfaceC1209OoO0oOoO0o;
        return m9466O0Oo0O0Oo0();
    }
}
