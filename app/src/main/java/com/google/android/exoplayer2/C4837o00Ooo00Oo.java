package com.google.android.exoplayer2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.DoNotInline;
import com.google.android.exoplayer2.AbstractC4930oooooooooo;
import com.google.android.exoplayer2.C4850o0OoOo0OoO;
import com.google.android.exoplayer2.C4890oOoOOoOoOO;
import com.google.android.exoplayer2.C4896oOooooOooo;
import com.google.android.exoplayer2.C4912oo0o0oo0o0;
import com.google.android.exoplayer2.C4926ooo0ooo0;
import com.google.android.exoplayer2.InterfaceC4786O0oooO0ooo;
import com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O;
import com.google.android.exoplayer2.O00ooO00oo;
import com.google.android.exoplayer2.audio.C4810oOooOoOooO;
import com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.O0Oo0O0Oo0;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p027O0o0O0o0.InterfaceC0936oOooOoOooO;
import p027O0o0O0o0.InterfaceC0937oOooooOooo;
import p027O0o0O0o0.o0o0o0o0;
import p039O0ooOO0ooO.O0O0oO0O0o;
import p084OOoO0OOoO0.InterfaceC1113O0oOOO0oOO;
import p084OOoO0OOoO0.O00ooO00oo;
import p110Oo0OOo0O.AbstractC1178Oo0oOOo0oO;
import p110Oo0OOo0O.C1179OoO0OoO0;
import p110Oo0OOo0O.O0ooO0oo;
import p120Oo0oOo0o.InterfaceC1209OoO0oOoO0o;
import p120Oo0oOo0o.Ooo00Ooo00;
import p184o00Oo00O.InterfaceC6180OOoOOOoO;
import p184o00Oo00O.Oo0OOOo0OO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6440O0o0OO0o0O;
import p232o0ooo0oo.C6445O0oOoO0oOo;
import p232o0ooo0oo.InterfaceC6442O0o0oO0o0o;
import p232o0ooo0oo.O0OOoO0OOo;
import p232o0ooo0oo.OoO0OOoO0O;
import p239oO00oO00.InterfaceC6478oOooOoOooO;

/* renamed from: com.google.android.exoplayer2.o00Ooƨo00Oo٨ƨ */
/* loaded from: classes4.dex */
public final class C4837o00Ooo00Oo extends O0O0oO0O0o implements InterfaceC4786O0oooO0ooo {

    /* renamed from: O000oŠO000o͗Š */
    public final Context f10712O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final InterfaceC4909oo0Ooo0O f10713O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final InterfaceC4918ooO0oooO0o[] f10714O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final AbstractC1178Oo0oOOo0oO f10715O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final InterfaceC6442O0o0oO0o0o f10716O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final C4850o0OoOo0OoO.O00ooO00oo f10717O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final C4850o0OoOo0OoO f10718O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final C6445O0oOoO0oOo f10719O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public final CopyOnWriteArraySet f10720O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public final AbstractC4930oooooooooo.C4932oOooooOooo f10721O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final List f10722O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public final boolean f10723O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final O0Oo0O0Oo0.oOooOoOooO f10724O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ */
    public final Looper f10725O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public final InterfaceC0936oOooOoOooO f10726O0ooO0oo;

    /* renamed from: OOOoźOOOoօź */
    public final p211o0Ooo0Oo.oOOoooOOoo f10727OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż */
    public final long f10728OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public final long f10729OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ */
    public final p232o0ooo0oo.O000oO000o f10730Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public final oOoOoOoO f10731Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public final oOOoooOOoo f10732Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public final C4896oOooooOooo f10733Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public final O00ooO00oo f10734Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ */
    public final C4785O0ooOO0ooO f10735OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public final O0oOO0oO f10736OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ */
    public final C4926ooo0ooo0 f10737OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ */
    public final long f10738OoOO0OoOO0;

    /* renamed from: OoOoOƓOoOoOಢƓ */
    public boolean f10739OoOoOOoOoO;

    /* renamed from: OoOooƔOoOooғƔ */
    public int f10740OoOooOoOoo;

    /* renamed from: OoOoƒOoOoतƒ */
    public int f10741OoOoOoOo;

    /* renamed from: Ooo00ƕOoo00ชƕ */
    public int f10742Ooo00Ooo00;

    /* renamed from: Ooo0OƗOoo0OઘƗ */
    public boolean f10743Ooo0OOoo0O;

    /* renamed from: Ooo0oƘOoo0oฑƘ */
    public int f10744Ooo0oOoo0o;

    /* renamed from: OooOoƛOooOo߰ƛ */
    public C4920ooOOoooOOo f10745OooOoOooOo;

    /* renamed from: Oooo0ƜOooo0भƜ */
    public InterfaceC1209OoO0oOoO0o f10746Oooo0Oooo0;

    /* renamed from: OoooOƟOoooOˡƟ */
    public C4870oO00ooO00o f10747OoooOOoooO;

    /* renamed from: OooooƞOooooלƞ */
    public InterfaceC4909oo0Ooo0O.C4911oOooooOooo f10748OooooOoooo;

    /* renamed from: OoooƝOoooैƝ */
    public boolean f10749OoooOooo;

    /* renamed from: o0000Ơo0000ୋƠ */
    public C4870oO00ooO00o f10750o0000o0000;

    /* renamed from: o000OƢo000OཱƢ */
    public C4857o0o0o0o0 f10751o000Oo000O;

    /* renamed from: o000oƣo000o০ƣ */
    public AudioTrack f10752o000oo000o;

    /* renamed from: o000ơo000ࠦơ */
    public C4857o0o0o0o0 f10753o000o000;

    /* renamed from: o00O0ƥo00O0υƥ */
    public Object f10754o00O0o00O0;

    /* renamed from: o00OOƧo00OOਹƧ */
    public SurfaceHolder f10755o00OOo00OO;

    /* renamed from: o00Ooƨo00Oo٨ƨ */
    public SphericalGLSurfaceView f10756o00Ooo00Oo;

    /* renamed from: o00OƦo00O॔Ʀ */
    public Surface f10757o00Oo00O;

    /* renamed from: o00o0Ʃo00o0శƩ */
    public boolean f10758o00o0o00o0;

    /* renamed from: o00ooƬo00ooญƬ */
    public TextureView f10759o00ooo00oo;

    /* renamed from: o0O0OƱo0O0OĦƱ */
    public int f10760o0O0Oo0O0O;

    /* renamed from: o0O0oƲo0O0oၜƲ */
    public OoO0OOoO0O f10761o0O0oo0O0o;

    /* renamed from: o0OO0ƴo0OO0आƴ */
    public p039O0ooOO0ooO.O000oO000o f10762o0OO0o0OO0;

    /* renamed from: o0OOOƶo0OOOདƶ */
    public int f10763o0OOOo0OOO;

    /* renamed from: o0OOoƷo0OOoݡƷ */
    public C4810oOooOoOooO f10764o0OOoo0OOo;

    /* renamed from: o0OOƵo0OOཱྀƵ */
    public p039O0ooOO0ooO.O000oO000o f10765o0OOo0OO;

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ */
    public float f10766o0Oo0o0Oo0;

    /* renamed from: o0OoOƺo0OoOပƺ */
    public O00ooO00oo f10767o0OoOo0OoO;

    /* renamed from: o0Oooƻo0OooԹƻ */
    public boolean f10768o0Oooo0Ooo;

    /* renamed from: o0Ooƹo0Ooൕƹ */
    public boolean f10769o0Ooo0Oo;

    /* renamed from: o0o00Ƽo0o00ҸƼ */
    public boolean f10770o0o00o0o00;

    /* renamed from: o0o0Oƾo0o0Oĉƾ */
    public boolean f10771o0o0Oo0o0O;

    /* renamed from: o0o0ƽo0o0Ȋƽ */
    public boolean f10772o0o0o0o0;

    /* renamed from: o0oO0ǁo0oO0Ҋǁ */
    public C4784O0oo0O0oo0 f10773o0oO0o0oO0;

    /* renamed from: o0oOOǃo0oOO࣒ǃ */
    public C4870oO00ooO00o f10774o0oOOo0oOO;

    /* renamed from: o0oOǂo0oOЪǂ */
    public Oo0OOOo0OO f10775o0oOo0oO;

    /* renamed from: o0oo0ǅo0oo0࣪ǅ */
    public C4904oo00Ooo00O f10776o0oo0o0oo0;

    /* renamed from: o0ooOǇo0ooO݁Ǉ */
    public int f10777o0ooOo0ooO;

    /* renamed from: o0ooǆo0ooӗǆ */
    public int f10778o0ooo0oo;

    /* renamed from: oO0O0ǊoO0O0ѰǊ */
    public long f10779oO0O0oO0O0;

    /* renamed from: oOOooşoOOooವş */
    public final O0OOoO0OOo f10780oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final InterfaceC4909oo0Ooo0O.C4911oOooooOooo f10781oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final C1179OoO0OoO0 f10782oOooooOooo;

    /* renamed from: oo000ưoo000ວư */
    public int f10783oo000oo000;

    /* renamed from: com.google.android.exoplayer2.o00Ooƨo00Oo٨ƨ$O000oŠO000o͗Š */
    public static final class O000oO000o implements InterfaceC4876oO0oOoO0oO {

        /* renamed from: oOooOęoOooOၑę */
        public final Object f10784oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public AbstractC4930oooooooooo f10785oOooooOooo;

        public O000oO000o(Object obj, AbstractC4930oooooooooo abstractC4930oooooooooo) {
            this.f10784oOooOoOooO = obj;
            this.f10785oOooooOooo = abstractC4930oooooooooo;
        }

        @Override // com.google.android.exoplayer2.InterfaceC4876oO0oOoO0oO
        public AbstractC4930oooooooooo getTimeline() {
            return this.f10785oOooooOooo;
        }

        @Override // com.google.android.exoplayer2.InterfaceC4876oO0oOoO0oO
        public Object getUid() {
            return this.f10784oOooOoOooO;
        }
    }

    /* renamed from: com.google.android.exoplayer2.o00Ooƨo00Oo٨ƨ$oOOooşoOOooವş */
    public static final class oOOoooOOoo implements p184o00Oo00O.O0Oo0O0Oo0, InterfaceC6478oOooOoOooO, C4912oo0o0oo0o0.InterfaceC4913oOooooOooo {

        /* renamed from: O000oŠO000o͗Š */
        public InterfaceC6478oOooOoOooO f10786O000oO000o;

        /* renamed from: O00ooťO00ooӂť */
        public p184o00Oo00O.O0Oo0O0Oo0 f10787O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public InterfaceC6478oOooOoOooO f10788O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş */
        public p184o00Oo00O.O0Oo0O0Oo0 f10789oOOoooOOoo;

        public oOOoooOOoo() {
        }

        @Override // com.google.android.exoplayer2.C4912oo0o0oo0o0.InterfaceC4913oOooooOooo
        public void handleMessage(int i, Object obj) {
            if (i == 7) {
                this.f10789oOOoooOOoo = (p184o00Oo00O.O0Oo0O0Oo0) obj;
                return;
            }
            if (i == 8) {
                this.f10786O000oO000o = (InterfaceC6478oOooOoOooO) obj;
                return;
            }
            if (i != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f10787O00ooO00oo = null;
                this.f10788O0O0oO0O0o = null;
            } else {
                this.f10787O00ooO00oo = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f10788O0O0oO0O0o = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }

        @Override // p184o00Oo00O.O0Oo0O0Oo0
        /* renamed from: oOooOęoOooOၑę */
        public void mo9062oOooOoOooO(long j, long j2, C4857o0o0o0o0 c4857o0o0o0o0, MediaFormat mediaFormat) {
            long j3;
            long j4;
            C4857o0o0o0o0 c4857o0o0o0o02;
            MediaFormat mediaFormat2;
            p184o00Oo00O.O0Oo0O0Oo0 o0Oo0O0Oo0 = this.f10787O00ooO00oo;
            if (o0Oo0O0Oo0 != null) {
                o0Oo0O0Oo0.mo9062oOooOoOooO(j, j2, c4857o0o0o0o0, mediaFormat);
                mediaFormat2 = mediaFormat;
                c4857o0o0o0o02 = c4857o0o0o0o0;
                j4 = j2;
                j3 = j;
            } else {
                j3 = j;
                j4 = j2;
                c4857o0o0o0o02 = c4857o0o0o0o0;
                mediaFormat2 = mediaFormat;
            }
            p184o00Oo00O.O0Oo0O0Oo0 o0Oo0O0Oo02 = this.f10789oOOoooOOoo;
            if (o0Oo0O0Oo02 != null) {
                o0Oo0O0Oo02.mo9062oOooOoOooO(j3, j4, c4857o0o0o0o02, mediaFormat2);
            }
        }

        @Override // p239oO00oO00.InterfaceC6478oOooOoOooO
        public void onCameraMotion(long j, float[] fArr) {
            InterfaceC6478oOooOoOooO interfaceC6478oOooOoOooO = this.f10788O0O0oO0O0o;
            if (interfaceC6478oOooOoOooO != null) {
                interfaceC6478oOooOoOooO.onCameraMotion(j, fArr);
            }
            InterfaceC6478oOooOoOooO interfaceC6478oOooOoOooO2 = this.f10786O000oO000o;
            if (interfaceC6478oOooOoOooO2 != null) {
                interfaceC6478oOooOoOooO2.onCameraMotion(j, fArr);
            }
        }

        @Override // p239oO00oO00.InterfaceC6478oOooOoOooO
        public void onCameraMotionReset() {
            InterfaceC6478oOooOoOooO interfaceC6478oOooOoOooO = this.f10788O0O0oO0O0o;
            if (interfaceC6478oOooOoOooO != null) {
                interfaceC6478oOooOoOooO.onCameraMotionReset();
            }
            InterfaceC6478oOooOoOooO interfaceC6478oOooOoOooO2 = this.f10786O000oO000o;
            if (interfaceC6478oOooOoOooO2 != null) {
                interfaceC6478oOooOoOooO2.onCameraMotionReset();
            }
        }

        public /* synthetic */ oOOoooOOoo(C4838oOooOoOooO c4838oOooOoOooO) {
            this();
        }
    }

    /* renamed from: com.google.android.exoplayer2.o00Ooƨo00Oo٨ƨ$oOoOŞoOoO๓Ş */
    public final class oOoOoOoO implements InterfaceC6180OOoOOOoO, InterfaceC4812oOooooOooo, InterfaceC1113O0oOOO0oOO, p071OOOOOOOO.oOOoooOOoo, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.InterfaceC4967oOooooOooo, O00ooO00oo.InterfaceC4775oOooooOooo, C4896oOooooOooo.InterfaceC0270oOooooOooo, C4926ooo0ooo0.InterfaceC4927oOooooOooo, InterfaceC4786O0oooO0ooo.oOooOoOooO {
        public oOoOoOoO() {
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        /* renamed from: O000oŠO000o͗Š */
        public void mo9071O000oO000o(p039O0ooOO0ooO.O000oO000o o000oO000o) {
            C4837o00Ooo00Oo.this.f10762o0OO0o0OO0 = o000oO000o;
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.mo349O000oO000o(o000oO000o);
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        /* renamed from: O00ooťO00ooӂť */
        public void mo8542O00ooO00oo(p039O0ooOO0ooO.O000oO000o o000oO000o) {
            C4837o00Ooo00Oo.this.f10765o0OOo0OO = o000oO000o;
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.mo350O00ooO00oo(o000oO000o);
        }

        @Override // com.google.android.exoplayer2.InterfaceC4786O0oooO0ooo.oOooOoOooO
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public void mo8335O0O0oO0O0o(boolean z) {
            C4837o00Ooo00Oo.this.m9057oo00ooo00o();
        }

        @Override // com.google.android.exoplayer2.O00ooO00oo.InterfaceC4775oOooooOooo
        public void executePlayerCommand(int i) {
            boolean playWhenReady = C4837o00Ooo00Oo.this.getPlayWhenReady();
            C4837o00Ooo00Oo.this.m9055oOoooOoo(playWhenReady, i, C4837o00Ooo00Oo.m9016oO0O0oO0O0(playWhenReady, i));
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        /* renamed from: oOOooşoOOooವş */
        public void mo9072oOOoooOOoo(C4857o0o0o0o0 c4857o0o0o0o0, O0O0oO0O0o o0O0oO0O0o) {
            C4837o00Ooo00Oo.this.f10753o000o000 = c4857o0o0o0o0;
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.mo375oOOoooOOoo(c4857o0o0o0o0, o0O0oO0O0o);
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        /* renamed from: oOoOŞoOoO๓Ş */
        public void mo9073oOoOoOoO(p039O0ooOO0ooO.O000oO000o o000oO000o) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.mo376oOoOoOoO(o000oO000o);
            C4837o00Ooo00Oo.this.f10753o000o000 = null;
            C4837o00Ooo00Oo.this.f10762o0OO0o0OO0 = null;
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public void mo8544oOooOoOooO(C4857o0o0o0o0 c4857o0o0o0o0, O0O0oO0O0o o0O0oO0O0o) {
            C4837o00Ooo00Oo.this.f10751o000Oo000O = c4857o0o0o0o0;
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.mo377oOooOoOooO(c4857o0o0o0o0, o0O0oO0O0o);
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo8545oOooooOooo(p039O0ooOO0ooO.O000oO000o o000oO000o) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.mo378oOooooOooo(o000oO000o);
            C4837o00Ooo00Oo.this.f10751o000Oo000O = null;
            C4837o00Ooo00Oo.this.f10765o0OOo0OO = null;
        }

        @Override // com.google.android.exoplayer2.C4896oOooooOooo.InterfaceC0270oOooooOooo
        public void onAudioBecomingNoisy() {
            C4837o00Ooo00Oo.this.m9055oOoooOoo(false, -1, 3);
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        public void onAudioCodecError(Exception exc) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onAudioCodecError(exc);
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onAudioDecoderInitialized(str, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        public void onAudioDecoderReleased(String str) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onAudioDecoderReleased(str);
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        public void onAudioPositionAdvancing(long j) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onAudioPositionAdvancing(j);
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        public void onAudioSinkError(Exception exc) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onAudioSinkError(exc);
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        public void onAudioUnderrun(int i, long j, long j2) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onAudioUnderrun(i, j, j2);
        }

        @Override // p084OOoO0OOoO0.InterfaceC1113O0oOOO0oOO
        public void onCues(final List list) {
            C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(27, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o00o0Ʃo00o0శƩ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onCues(list);
                }
            });
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        public void onDroppedFrames(int i, long j) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onDroppedFrames(i, j);
        }

        @Override // p071OOOOOOOO.oOOoooOOoo
        public void onMetadata(final Metadata metadata) {
            C4837o00Ooo00Oo c4837o00Ooo00Oo = C4837o00Ooo00Oo.this;
            c4837o00Ooo00Oo.f10774o0oOOo0oOO = c4837o00Ooo00Oo.f10774o0oOOo0oOO.m9346oOooooOooo().m9383Ooo0oOoo0o(metadata).m9380OoOooOoOoo();
            C4870oO00ooO00o c4870oO00ooO00oM9024o0Ooo0Oo = C4837o00Ooo00Oo.this.m9024o0Ooo0Oo();
            if (!c4870oO00ooO00oM9024o0Ooo0Oo.equals(C4837o00Ooo00Oo.this.f10747OoooOOoooO)) {
                C4837o00Ooo00Oo.this.f10747OoooOOoooO = c4870oO00ooO00oM9024o0Ooo0Oo;
                C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(14, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.oo000ưoo000ວư
                    @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                    public final void invoke(Object obj) {
                        ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onMediaMetadataChanged(C4837o00Ooo00Oo.this.f10747OoooOOoooO);
                    }
                });
            }
            C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(28, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o0O0OƱo0O0OĦƱ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onMetadata(metadata);
                }
            });
            C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17395O00ooO00oo();
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        public void onRenderedFirstFrame(Object obj, long j) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onRenderedFirstFrame(obj, j);
            if (C4837o00Ooo00Oo.this.f10754o00O0o00O0 == obj) {
                C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(26, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o0OOƵo0OOཱྀƵ
                    @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                    public final void invoke(Object obj2) {
                        ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo
        public void onSkipSilenceEnabledChanged(final boolean z) {
            if (C4837o00Ooo00Oo.this.f10769o0Ooo0Oo == z) {
                return;
            }
            C4837o00Ooo00Oo.this.f10769o0Ooo0Oo = z;
            C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(23, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o0OOOƶo0OOOདƶ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onSkipSilenceEnabledChanged(z);
                }
            });
        }

        @Override // com.google.android.exoplayer2.C4926ooo0ooo0.InterfaceC4927oOooooOooo
        public void onStreamTypeChanged(int i) {
            final C4784O0oo0O0oo0 c4784O0oo0O0oo0M9014o0Oooo0Ooo = C4837o00Ooo00Oo.m9014o0Oooo0Ooo(C4837o00Ooo00Oo.this.f10737OoO0OoO0);
            if (c4784O0oo0O0oo0M9014o0Oooo0Ooo.equals(C4837o00Ooo00Oo.this.f10773o0oO0o0oO0)) {
                return;
            }
            C4837o00Ooo00Oo.this.f10773o0oO0o0oO0 = c4784O0oo0O0oo0M9014o0Oooo0Ooo;
            C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(29, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o0OO0ƴo0OO0आƴ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onDeviceInfoChanged(c4784O0oo0O0oo0M9014o0Oooo0Ooo);
                }
            });
        }

        @Override // com.google.android.exoplayer2.C4926ooo0ooo0.InterfaceC4927oOooooOooo
        public void onStreamVolumeChanged(final int i, final boolean z) {
            C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(30, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o0O0oƲo0O0oၜƲ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onDeviceVolumeChanged(i, z);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            C4837o00Ooo00Oo.this.m9048oOOo0oOOo0(surfaceTexture);
            C4837o00Ooo00Oo.this.m9039oO0oooO0oo(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C4837o00Ooo00Oo.this.m9049oOOooOOo(null);
            C4837o00Ooo00Oo.this.m9039oO0oooO0oo(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            C4837o00Ooo00Oo.this.m9039oO0oooO0oo(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        public void onVideoCodecError(Exception exc) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onVideoCodecError(exc);
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onVideoDecoderInitialized(str, j, j2);
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        public void onVideoDecoderReleased(String str) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onVideoDecoderReleased(str);
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        public void onVideoFrameProcessingOffset(long j, int i) {
            C4837o00Ooo00Oo.this.f10726O0ooO0oo.onVideoFrameProcessingOffset(j, i);
        }

        @Override // p184o00Oo00O.InterfaceC6180OOoOOOoO
        public void onVideoSizeChanged(final Oo0OOOo0OO oo0OOOo0OO) {
            C4837o00Ooo00Oo.this.f10775o0oOo0oO = oo0OOOo0OO;
            C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(25, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o0OOoƷo0OOoݡƷ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onVideoSizeChanged(oo0OOOo0OO);
                }
            });
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.InterfaceC4967oOooooOooo
        public void onVideoSurfaceCreated(Surface surface) {
            C4837o00Ooo00Oo.this.m9049oOOooOOo(surface);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.InterfaceC4967oOooooOooo
        public void onVideoSurfaceDestroyed(Surface surface) {
            C4837o00Ooo00Oo.this.m9049oOOooOOo(null);
        }

        @Override // com.google.android.exoplayer2.O00ooO00oo.InterfaceC4775oOooooOooo
        public void setVolumeMultiplier(float f) {
            C4837o00Ooo00Oo.this.m9045oOOOOoOOOO();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            C4837o00Ooo00Oo.this.m9039oO0oooO0oo(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (C4837o00Ooo00Oo.this.f10758o00o0o00o0) {
                C4837o00Ooo00Oo.this.m9049oOOooOOo(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (C4837o00Ooo00Oo.this.f10758o00o0o00o0) {
                C4837o00Ooo00Oo.this.m9049oOOooOOo(null);
            }
            C4837o00Ooo00Oo.this.m9039oO0oooO0oo(0, 0);
        }

        public /* synthetic */ oOoOoOoO(C4837o00Ooo00Oo c4837o00Ooo00Oo, C4838oOooOoOooO c4838oOooOoOooO) {
            this();
        }

        @Override // p084OOoO0OOoO0.InterfaceC1113O0oOOO0oOO
        public void onCues(final p084OOoO0OOoO0.O00ooO00oo o00ooO00oo) {
            C4837o00Ooo00Oo.this.f10767o0OoOo0OoO = o00ooO00oo;
            C4837o00Ooo00Oo.this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(27, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o00ooƬo00ooญƬ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onCues(o00ooO00oo);
                }
            });
        }
    }

    /* renamed from: com.google.android.exoplayer2.o00Ooƨo00Oo٨ƨ$oOoooĚoOoooюĚ */
    public static final class C4839oOooooOooo {
        @DoNotInline
        /* renamed from: oOooOęoOooOၑę */
        public static C0933o0oO0o0oO0 m9074oOooOoOooO(Context context, C4837o00Ooo00Oo c4837o00Ooo00Oo, boolean z) {
            o0o0o0o0 o0o0o0o0VarM421oO00OoO00O = o0o0o0o0.m421oO00OoO00O(context);
            if (o0o0o0o0VarM421oO00OoO00O == null) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new C0933o0oO0o0oO0(LogSessionId.LOG_SESSION_ID_NONE);
            }
            if (z) {
                c4837o00Ooo00Oo.m9021o0OOo0OO(o0o0o0o0VarM421oO00OoO00O);
            }
            return new C0933o0oO0o0oO0(o0o0o0o0VarM421oO00OoO00O.m438oO0oOoO0oO());
        }
    }

    static {
        AbstractC4853o0Oooo0Ooo.m9197oOooOoOooO("goog.exo.exoplayer");
    }

    public C4837o00Ooo00Oo(InterfaceC4786O0oooO0ooo.C4787oOooooOooo c4787oOooooOooo, InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O) {
        O0OOoO0OOo o0OOoO0OOo = new O0OOoO0OOo();
        this.f10780oOOoooOOoo = o0OOoO0OOo;
        try {
            AbstractC6447O0oo0O0oo0.m17407O00ooO00oo("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.7] [" + AbstractC6462OooOoOooOo.f17689O000oO000o + "]");
            Context applicationContext = c4787oOooooOooo.f10062oOooOoOooO.getApplicationContext();
            this.f10712O000oO000o = applicationContext;
            InterfaceC0936oOooOoOooO interfaceC0936oOooOoOooO = (InterfaceC0936oOooOoOooO) c4787oOooooOooo.f10040O0Oo0O0Oo0.apply(c4787oOooooOooo.f10063oOooooOooo);
            this.f10726O0ooO0oo = interfaceC0936oOooOoOooO;
            this.f10764o0OOoo0OOo = c4787oOooooOooo.f10042O0o00O0o00;
            this.f10783oo000oo000 = c4787oOooooOooo.f10047O0oOoO0oOo;
            this.f10760o0O0Oo0O0O = c4787oOooooOooo.f10048O0oo0O0oo0;
            this.f10769o0Ooo0Oo = c4787oOooooOooo.f10046O0oOOO0oOO;
            this.f10738OoOO0OoOO0 = c4787oOooooOooo.f10055Oo0OOOo0OO;
            oOoOoOoO oooooooo = new oOoOoOoO();
            this.f10731Oo0OOOo0OO = oooooooo;
            oOOoooOOoo oooooooooo = new oOOoooOOoo();
            this.f10732Oo0OoOo0Oo = oooooooooo;
            Handler handler = new Handler(c4787oOooooOooo.f10041O0OooO0Ooo);
            InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArrMo8326oOooOoOooO = ((InterfaceC4919ooOOOooOOO) c4787oOooooOooo.f10060oOOoooOOoo.get()).mo8326oOooOoOooO(handler, oooooooo, oooooooo, oooooooo, oooooooo);
            this.f10714O0O0oO0O0o = interfaceC4918ooO0oooO0oArrMo8326oOooOoOooO;
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(interfaceC4918ooO0oooO0oArrMo8326oOooOoOooO.length > 0);
            AbstractC1178Oo0oOOo0oO abstractC1178Oo0oOOo0oO = (AbstractC1178Oo0oOOo0oO) c4787oOooooOooo.f10037O00ooO00oo.get();
            this.f10715O0OOoO0OOo = abstractC1178Oo0oOOo0oO;
            this.f10724O0oo0O0oo0 = (O0Oo0O0Oo0.oOooOoOooO) c4787oOooooOooo.f10036O000oO000o.get();
            p211o0Ooo0Oo.oOOoooOOoo oooooooooo2 = (p211o0Ooo0Oo.oOOoooOOoo) c4787oOooooOooo.f10039O0OOoO0OOo.get();
            this.f10727OOOoOOOo = oooooooooo2;
            this.f10723O0oOoO0oOo = c4787oOooooOooo.f10050O0ooO0oo;
            this.f10745OooOoOooOo = c4787oOooooOooo.f10049O0oooO0ooo;
            this.f10728OOo0OOo0 = c4787oOooooOooo.f10051OOOoOOOo;
            this.f10729OOoOOOoO = c4787oOooooOooo.f10052OOo0OOo0;
            this.f10749OoooOooo = c4787oOooooOooo.f10056Oo0OoOo0Oo;
            Looper looper = c4787oOooooOooo.f10041O0OooO0Ooo;
            this.f10725O0oooO0ooo = looper;
            p232o0ooo0oo.O000oO000o o000oO000o = c4787oOooooOooo.f10063oOooooOooo;
            this.f10730Oo00oOo00o = o000oO000o;
            InterfaceC4909oo0Ooo0O interfaceC4909oo0Ooo0O2 = interfaceC4909oo0Ooo0O == null ? this : interfaceC4909oo0Ooo0O;
            this.f10713O00ooO00oo = interfaceC4909oo0Ooo0O2;
            this.f10719O0o0OO0o0O = new C6445O0oOoO0oOo(looper, o000oO000o, new C6445O0oOoO0oOo.InterfaceC6446oOooooOooo() { // from class: com.google.android.exoplayer2.Ooo0OƗOoo0OઘƗ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.InterfaceC6446oOooooOooo
                /* renamed from: oOooOęoOooOၑę */
                public final void mo289oOooOoOooO(Object obj, C6440O0o0OO0o0O c6440O0o0OO0o0O) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onEvents(this.f10091oOooOoOooO.f10713O00ooO00oo, new InterfaceC4909oo0Ooo0O.oOoOoOoO(c6440O0o0OO0o0O));
                }
            });
            this.f10720O0o0oO0o0o = new CopyOnWriteArraySet();
            this.f10722O0oOOO0oOO = new ArrayList();
            this.f10746Oooo0Oooo0 = new InterfaceC1209OoO0oOoO0o.oOooOoOooO(0);
            C1179OoO0OoO0 c1179OoO0OoO0 = new C1179OoO0OoO0(new C4921ooOOooOO[interfaceC4918ooO0oooO0oArrMo8326oOooOoOooO.length], new O0ooO0oo[interfaceC4918ooO0oooO0oArrMo8326oOooOoOooO.length], O0oO0o.f10064O000oO000o, null);
            this.f10782oOooooOooo = c1179OoO0OoO0;
            this.f10721O0oO0O0oO0 = new AbstractC4930oooooooooo.C4932oOooooOooo();
            InterfaceC4909oo0Ooo0O.C4911oOooooOooo c4911oOooooOoooM9650O000oO000o = new InterfaceC4909oo0Ooo0O.C4911oOooooOooo.oOooOoOooO().m9652oOoOoOoO(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28).m9651oOOoooOOoo(29, abstractC1178Oo0oOOo0oO.mo2329oOOoooOOoo()).m9650O000oO000o();
            this.f10781oOoOoOoO = c4911oOooooOoooM9650O000oO000o;
            this.f10748OooooOoooo = new InterfaceC4909oo0Ooo0O.C4911oOooooOooo.oOooOoOooO().m9654oOooooOooo(c4911oOooooOoooM9650O000oO000o).m9653oOooOoOooO(4).m9653oOooOoOooO(10).m9650O000oO000o();
            this.f10716O0Oo0O0Oo0 = o000oO000o.createHandler(looper, null);
            C4850o0OoOo0OoO.O00ooO00oo o00ooO00oo = new C4850o0OoOo0OoO.O00ooO00oo() { // from class: com.google.android.exoplayer2.Ooo0oƘOoo0oฑƘ
                @Override // com.google.android.exoplayer2.C4850o0OoOo0OoO.O00ooO00oo
                /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
                public final void mo8354oOooOoOooO(C4850o0OoOo0OoO.O000oO000o o000oO000o2) {
                    C4837o00Ooo00Oo c4837o00Ooo00Oo = this.f10092oOooOoOooO;
                    c4837o00Ooo00Oo.f10716O0Oo0O0Oo0.post(new Runnable() { // from class: com.google.android.exoplayer2.OoooƝOoooैƝ
                        @Override // java.lang.Runnable
                        public final void run() {
                            c4837o00Ooo00Oo.m9060ooO00ooO00(o000oO000o2);
                        }
                    });
                }
            };
            this.f10717O0OooO0Ooo = o00ooO00oo;
            this.f10776o0oo0o0oo0 = C4904oo00Ooo00O.m9630O0OooO0Ooo(c1179OoO0OoO0);
            interfaceC0936oOooOoOooO.mo351O0O0oO0O0o(interfaceC4909oo0Ooo0O2, looper);
            int i = AbstractC6462OooOoOooOo.f17702oOooOoOooO;
            C4850o0OoOo0OoO c4850o0OoOo0OoO = new C4850o0OoOo0OoO(interfaceC4918ooO0oooO0oArrMo8326oOooOoOooO, abstractC1178Oo0oOOo0oO, c1179OoO0OoO0, (InterfaceC4862o0oo0o0oo0) c4787oOooooOooo.f10038O0O0oO0O0o.get(), oooooooooo2, this.f10741OoOoOoOo, this.f10739OoOoOOoOoO, interfaceC0936oOooOoOooO, this.f10745OooOoOooOo, c4787oOooooOooo.f10053OOoOOOoO, c4787oOooooOooo.f10054Oo00oOo00o, this.f10749OoooOooo, looper, o000oO000o, o00ooO00oo, i < 31 ? new C0933o0oO0o0oO0() : C4839oOooooOooo.m9074oOooOoOooO(applicationContext, this, c4787oOooooOooo.f10057Oo0o0Oo0o0), c4787oOooooOooo.f10058Oo0oOOo0oO);
            this.f10718O0o00O0o00 = c4850o0OoOo0OoO;
            this.f10766o0Oo0o0Oo0 = 1.0f;
            this.f10741OoOoOoOo = 0;
            C4870oO00ooO00o c4870oO00ooO00o = C4870oO00ooO00o.f11088OooOoOooOo;
            this.f10747OoooOOoooO = c4870oO00ooO00o;
            this.f10750o0000o0000 = c4870oO00ooO00o;
            this.f10774o0oOOo0oOO = c4870oO00ooO00o;
            this.f10778o0ooo0oo = -1;
            if (i < 21) {
                this.f10763o0OOOo0OOO = m9037oO0OooO0Oo(0);
            } else {
                this.f10763o0OOOo0OOO = AbstractC6462OooOoOooOo.m17608OoO0oOoO0o(applicationContext);
            }
            this.f10767o0OoOo0OoO = p084OOoO0OOoO0.O00ooO00oo.f2242O00ooO00oo;
            this.f10768o0Oooo0Ooo = true;
            mo9054oOooooOooo(interfaceC0936oOooOoOooO);
            oooooooooo2.mo16936oOooooOooo(new Handler(looper), interfaceC0936oOooOoOooO);
            m9019o0OOOo0OOO(oooooooo);
            long j = c4787oOooooOooo.f10061oOoOoOoO;
            if (j > 0) {
                c4850o0OoOo0OoO.m9099O0ooO0oo(j);
            }
            C4896oOooooOooo c4896oOooooOooo = new C4896oOooooOooo(c4787oOooooOooo.f10062oOooOoOooO, handler, oooooooo);
            this.f10733Oo0o0Oo0o0 = c4896oOooooOooo;
            c4896oOooooOooo.m9509oOooooOooo(c4787oOooooOooo.f10045O0oO0O0oO0);
            O00ooO00oo o00ooO00oo2 = new O00ooO00oo(c4787oOooooOooo.f10062oOooOoOooO, handler, oooooooo);
            this.f10734Oo0oOOo0oO = o00ooO00oo2;
            o00ooO00oo2.m8262O0o0oO0o0o(c4787oOooooOooo.f10043O0o0OO0o0O ? this.f10764o0OOoo0OOo : null);
            C4926ooo0ooo0 c4926ooo0ooo0 = new C4926ooo0ooo0(c4787oOooooOooo.f10062oOooOoOooO, handler, oooooooo);
            this.f10737OoO0OoO0 = c4926ooo0ooo0;
            c4926ooo0ooo0.m9707O0OOoO0OOo(AbstractC6462OooOoOooOo.m17631o00ooo00oo(this.f10764o0OOoo0OOo.f10319O00ooO00oo));
            O0oOO0oO o0oOO0oO = new O0oOO0oO(c4787oOooooOooo.f10062oOooOoOooO);
            this.f10736OoO0oOoO0o = o0oOO0oO;
            o0oOO0oO.m8329oOooOoOooO(c4787oOooooOooo.f10044O0o0oO0o0o != 0);
            C4785O0ooOO0ooO c4785O0ooOO0ooO = new C4785O0ooOO0ooO(c4787oOooooOooo.f10062oOooOoOooO);
            this.f10735OoO0OOoO0O = c4785O0ooOO0ooO;
            c4785O0ooOO0ooO.m8333oOooOoOooO(c4787oOooooOooo.f10044O0o0oO0o0o == 2);
            this.f10773o0oO0o0oO0 = m9014o0Oooo0Ooo(c4926ooo0ooo0);
            this.f10775o0oOo0oO = Oo0OOOo0OO.f16352O0OOoO0OOo;
            this.f10761o0O0oo0O0o = OoO0OOoO0O.f17657oOoOoOoO;
            abstractC1178Oo0oOOo0oO.mo2319O0OOoO0OOo(this.f10764o0OOoo0OOo);
            m9047oOOOoOOO(1, 10, Integer.valueOf(this.f10763o0OOOo0OOO));
            m9047oOOOoOOO(2, 10, Integer.valueOf(this.f10763o0OOOo0OOO));
            m9047oOOOoOOO(1, 3, this.f10764o0OOoo0OOo);
            m9047oOOOoOOO(2, 4, Integer.valueOf(this.f10783oo000oo000));
            m9047oOOOoOOO(2, 5, Integer.valueOf(this.f10760o0O0Oo0O0O));
            m9047oOOOoOOO(1, 9, Boolean.valueOf(this.f10769o0Ooo0Oo));
            m9047oOOOoOOO(2, 7, oooooooooo);
            m9047oOOOoOOO(6, 8, oooooooooo);
            o0OOoO0OOo.m17372O00ooO00oo();
        } catch (Throwable th) {
            this.f10780oOOoooOOoo.m17372O00ooO00oo();
            throw th;
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static /* synthetic */ void m8976O0oooO0ooo(int i, InterfaceC4909oo0Ooo0O.O000oO000o o000oO000o, InterfaceC4909oo0Ooo0O.O000oO000o o000oO000o2, InterfaceC4909oo0Ooo0O.oOOoooOOoo oooooooooo) {
        oooooooooo.onPositionDiscontinuity(i);
        oooooooooo.onPositionDiscontinuity(o000oO000o, o000oO000o2, i);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public static /* synthetic */ void m8985Oo0oOOo0oO(C4904oo00Ooo00O c4904oo00Ooo00O, InterfaceC4909oo0Ooo0O.oOOoooOOoo oooooooooo) {
        oooooooooo.onLoadingChanged(c4904oo00Ooo00O.f11379O0O0oO0O0o);
        oooooooooo.onIsLoadingChanged(c4904oo00Ooo00O.f11379O0O0oO0O0o);
    }

    /* renamed from: o0Oooƻo0OooԹƻ */
    public static C4784O0oo0O0oo0 m9014o0Oooo0Ooo(C4926ooo0ooo0 c4926ooo0ooo0) {
        return new C4784O0oo0O0oo0(0, c4926ooo0ooo0.m9709oOOoooOOoo(), c4926ooo0ooo0.m9710oOoOoOoO());
    }

    /* renamed from: oO00oǏoO00oӊǏ */
    public static long m9015oO00ooO00o(C4904oo00Ooo00O c4904oo00Ooo00O) {
        AbstractC4930oooooooooo.oOOoooOOoo oooooooooo = new AbstractC4930oooooooooo.oOOoooOOoo();
        AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo = new AbstractC4930oooooooooo.C4932oOooooOooo();
        c4904oo00Ooo00O.f11393oOooOoOooO.mo9498O0o0OO0o0O(c4904oo00Ooo00O.f11394oOooooOooo.f3259oOooOoOooO, c4932oOooooOooo);
        return c4904oo00Ooo00O.f11392oOoOoOoO == -9223372036854775807L ? c4904oo00Ooo00O.f11393oOooOoOooO.m9722O0ooO0oo(c4932oOooooOooo.f11544O00ooO00oo, oooooooooo).m9727O000oO000o() : c4932oOooooOooo.m9749O0oo0O0oo0() + c4904oo00Ooo00O.f11392oOoOoOoO;
    }

    /* renamed from: oO0O0ǊoO0O0ѰǊ */
    public static int m9016oO0O0oO0O0(boolean z, int i) {
        return (!z || i == 1) ? 1 : 2;
    }

    /* renamed from: oO0o0ǔoO0o0Цǔ */
    public static boolean m9017oO0o0oO0o0(C4904oo00Ooo00O c4904oo00Ooo00O) {
        return c4904oo00Ooo00O.f11377O000oO000o == 3 && c4904oo00Ooo00O.f11384O0o0OO0o0O && c4904oo00Ooo00O.f11385O0o0oO0o0o == 0;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public void addMediaItems(int i, List list) {
        m9059oo0O0oo0O0();
        m9022o0Oo0o0Oo0(i, m9027o0o0o0o0(list));
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public long getContentPosition() {
        m9059oo0O0oo0O0();
        if (!isPlayingAd()) {
            return getCurrentPosition();
        }
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10776o0oo0o0oo0;
        c4904oo00Ooo00O.f11393oOooOoOooO.mo9498O0o0OO0o0O(c4904oo00Ooo00O.f11394oOooooOooo.f3259oOooOoOooO, this.f10721O0oO0O0oO0);
        C4904oo00Ooo00O c4904oo00Ooo00O2 = this.f10776o0oo0o0oo0;
        return c4904oo00Ooo00O2.f11392oOoOoOoO == -9223372036854775807L ? c4904oo00Ooo00O2.f11393oOooOoOooO.m9722O0ooO0oo(getCurrentMediaItemIndex(), this.f9937oOooOoOooO).m9732oOOoooOOoo() : this.f10721O0oO0O0oO0.m9748O0oOoO0oOo() + AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(this.f10776o0oo0o0oo0.f11392oOoOoOoO);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public int getCurrentAdGroupIndex() {
        m9059oo0O0oo0O0();
        if (isPlayingAd()) {
            return this.f10776o0oo0o0oo0.f11394oOooooOooo.f3260oOooooOooo;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public int getCurrentAdIndexInAdGroup() {
        m9059oo0O0oo0O0();
        if (isPlayingAd()) {
            return this.f10776o0oo0o0oo0.f11394oOooooOooo.f3258oOoOoOoO;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public int getCurrentMediaItemIndex() {
        m9059oo0O0oo0O0();
        int iM9033o0ooo0oo = m9033o0ooo0oo();
        if (iM9033o0ooo0oo == -1) {
            return 0;
        }
        return iM9033o0ooo0oo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public int getCurrentPeriodIndex() {
        m9059oo0O0oo0O0();
        if (this.f10776o0oo0o0oo0.f11393oOooOoOooO.m9723OOo0OOo0()) {
            return this.f10777o0ooOo0ooO;
        }
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10776o0oo0o0oo0;
        return c4904oo00Ooo00O.f11393oOooOoOooO.mo2643O00ooO00oo(c4904oo00Ooo00O.f11394oOooooOooo.f3259oOooOoOooO);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public long getCurrentPosition() {
        m9059oo0O0oo0O0();
        return AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(m9031o0oo0o0oo0(this.f10776o0oo0o0oo0));
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public AbstractC4930oooooooooo getCurrentTimeline() {
        m9059oo0O0oo0O0();
        return this.f10776o0oo0o0oo0.f11393oOooOoOooO;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public O0oO0o getCurrentTracks() {
        m9059oo0O0oo0O0();
        return this.f10776o0oo0o0oo0.f11381O0Oo0O0Oo0.f3078oOOoooOOoo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public long getDuration() {
        m9059oo0O0oo0O0();
        if (!isPlayingAd()) {
            return m8274oOOoooOOoo();
        }
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10776o0oo0o0oo0;
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = c4904oo00Ooo00O.f11394oOooooOooo;
        c4904oo00Ooo00O.f11393oOooOoOooO.mo9498O0o0OO0o0O(c4936oOooooOooo.f3259oOooOoOooO, this.f10721O0oO0O0oO0);
        return AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(this.f10721O0oO0O0oO0.m9737O000oO000o(c4936oOooooOooo.f3260oOooooOooo, c4936oOooooOooo.f3258oOoOoOoO));
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public boolean getPlayWhenReady() {
        m9059oo0O0oo0O0();
        return this.f10776o0oo0o0oo0.f11384O0o0OO0o0O;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public int getPlaybackState() {
        m9059oo0O0oo0O0();
        return this.f10776o0oo0o0oo0.f11377O000oO000o;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public int getPlaybackSuppressionReason() {
        m9059oo0O0oo0O0();
        return this.f10776o0oo0o0oo0.f11385O0o0oO0o0o;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public int getRepeatMode() {
        m9059oo0O0oo0O0();
        return this.f10741OoOoOoOo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public boolean getShuffleModeEnabled() {
        m9059oo0O0oo0O0();
        return this.f10739OoOoOOoOoO;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public long getTotalBufferedDuration() {
        m9059oo0O0oo0O0();
        return AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(this.f10776o0oo0o0oo0.f11389O0oo0O0oo0);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4786O0oooO0ooo
    public C4857o0o0o0o0 getVideoFormat() {
        m9059oo0O0oo0O0();
        return this.f10753o000o000;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public float getVolume() {
        m9059oo0O0oo0O0();
        return this.f10766o0Oo0o0Oo0;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public boolean isPlayingAd() {
        m9059oo0O0oo0O0();
        return this.f10776o0oo0o0oo0.f11394oOooooOooo.m2654oOooooOooo();
    }

    /* renamed from: o0OOOƶo0OOOདƶ */
    public void m9019o0OOOo0OOO(InterfaceC4786O0oooO0ooo.oOooOoOooO oooooooooo) {
        this.f10720O0o0oO0o0o.add(oooooooooo);
    }

    /* renamed from: o0OOoƷo0OOoݡƷ */
    public final List m9020o0OOoo0OOo(int i, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4890oOoOOoOoOO.oOoOoOoO oooooooo = new C4890oOoOOoOoOO.oOoOoOoO((O0Oo0O0Oo0) list.get(i2), this.f10723O0oOoO0oOo);
            arrayList.add(oooooooo);
            this.f10722O0oOOO0oOO.add(i2 + i, new O000oO000o(oooooooo.f11267oOooooOooo, oooooooo.f11266oOooOoOooO.m9805OoooOOoooO()));
        }
        this.f10746Oooo0Oooo0 = this.f10746Oooo0Oooo0.cloneAndInsert(i, arrayList.size());
        return arrayList;
    }

    /* renamed from: o0OOƵo0OOཱྀƵ */
    public void m9021o0OOo0OO(InterfaceC0937oOooooOooo interfaceC0937oOooooOooo) {
        this.f10726O0ooO0oo.mo360O0oo0O0oo0((InterfaceC0937oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(interfaceC0937oOooooOooo));
    }

    /* renamed from: o0Oo0Ƹo0Oo0۝Ƹ */
    public void m9022o0Oo0o0Oo0(int i, List list) {
        m9059oo0O0oo0O0();
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(i >= 0);
        int iMin = Math.min(i, this.f10722O0oOOO0oOO.size());
        AbstractC4930oooooooooo currentTimeline = getCurrentTimeline();
        this.f10740OoOooOoOoo++;
        List listM9020o0OOoo0OOo = m9020o0OOoo0OOo(iMin, list);
        AbstractC4930oooooooooo abstractC4930ooooooooooM9025o0o00o0o00 = m9025o0o00o0o00();
        C4904oo00Ooo00O c4904oo00Ooo00OM9040oO0ooO0o = m9040oO0ooO0o(this.f10776o0oo0o0oo0, abstractC4930ooooooooooM9025o0o00o0o00, m9032o0ooOo0ooO(currentTimeline, abstractC4930ooooooooooM9025o0o00o0o00));
        this.f10718O0o00O0o00.m9089O0Oo0O0Oo0(iMin, listM9020o0OOoo0OOo, this.f10746Oooo0Oooo0);
        m9058oo00oo00(c4904oo00Ooo00OM9040oO0ooO0o, 0, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    /* renamed from: o0OoOƺo0OoOပƺ */
    public void m9023o0OoOo0OoO() {
        m9059oo0O0oo0O0();
        m9044oOOO0oOOO0();
        m9049oOOooOOo(null);
        m9039oO0oooO0oo(0, 0);
    }

    /* renamed from: o0Ooƹo0Ooൕƹ */
    public final C4870oO00ooO00o m9024o0Ooo0Oo() {
        AbstractC4930oooooooooo currentTimeline = getCurrentTimeline();
        if (currentTimeline.m9723OOo0OOo0()) {
            return this.f10774o0oOOo0oOO;
        }
        return this.f10774o0oOOo0oOO.m9346oOooooOooo().m9382Ooo0OOoo0O(currentTimeline.m9722O0ooO0oo(getCurrentMediaItemIndex(), this.f9937oOooOoOooO).f11517O00ooO00oo.f10991O0OOoO0OOo).m9380OoOooOoOoo();
    }

    /* renamed from: o0o00Ƽo0o00ҸƼ */
    public final AbstractC4930oooooooooo m9025o0o00o0o00() {
        return new C4915oo0ooo0o(this.f10722O0oOOO0oOO, this.f10746Oooo0Oooo0);
    }

    /* renamed from: o0o0Oƾo0o0Oĉƾ */
    public final C4912oo0o0oo0o0 m9026o0o0Oo0o0O(C4912oo0o0oo0o0.InterfaceC4913oOooooOooo interfaceC4913oOooooOooo) {
        int iM9033o0ooo0oo = m9033o0ooo0oo();
        C4850o0OoOo0OoO c4850o0OoOo0OoO = this.f10718O0o00O0o00;
        AbstractC4930oooooooooo abstractC4930oooooooooo = this.f10776o0oo0o0oo0.f11393oOooOoOooO;
        if (iM9033o0ooo0oo == -1) {
            iM9033o0ooo0oo = 0;
        }
        return new C4912oo0o0oo0o0(c4850o0OoOo0OoO, interfaceC4913oOooooOooo, abstractC4930oooooooooo, iM9033o0ooo0oo, this.f10730Oo00oOo00o, c4850o0OoOo0OoO.m9104Oo0OoOo0Oo());
    }

    /* renamed from: o0o0ƽo0o0Ȋƽ */
    public final List m9027o0o0o0o0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.f10724O0oo0O0oo0.mo9821oOoOoOoO((C4863o0ooOo0ooO) list.get(i)));
        }
        return arrayList;
    }

    /* renamed from: o0oO0ǁo0oO0Ҋǁ */
    public final Pair m9028o0oO0o0oO0(C4904oo00Ooo00O c4904oo00Ooo00O, C4904oo00Ooo00O c4904oo00Ooo00O2, boolean z, int i, boolean z2, boolean z3) {
        AbstractC4930oooooooooo abstractC4930oooooooooo = c4904oo00Ooo00O2.f11393oOooOoOooO;
        AbstractC4930oooooooooo abstractC4930oooooooooo2 = c4904oo00Ooo00O.f11393oOooOoOooO;
        if (abstractC4930oooooooooo2.m9723OOo0OOo0() && abstractC4930oooooooooo.m9723OOo0OOo0()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i2 = 3;
        if (abstractC4930oooooooooo2.m9723OOo0OOo0() != abstractC4930oooooooooo.m9723OOo0OOo0()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (abstractC4930oooooooooo.m9722O0ooO0oo(abstractC4930oooooooooo.mo9498O0o0OO0o0O(c4904oo00Ooo00O2.f11394oOooooOooo.f3259oOooOoOooO, this.f10721O0oO0O0oO0).f11544O00ooO00oo, this.f9937oOooOoOooO).f11532oOOoooOOoo.equals(abstractC4930oooooooooo2.m9722O0ooO0oo(abstractC4930oooooooooo2.mo9498O0o0OO0o0O(c4904oo00Ooo00O.f11394oOooooOooo.f3259oOooOoOooO, this.f10721O0oO0O0oO0).f11544O00ooO00oo, this.f9937oOooOoOooO).f11532oOOoooOOoo)) {
            return (z && i == 0 && c4904oo00Ooo00O2.f11394oOooooOooo.f3257oOOoooOOoo < c4904oo00Ooo00O.f11394oOooooOooo.f3257oOOoooOOoo) ? new Pair(Boolean.TRUE, 0) : (z && i == 1 && z3) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        if (z && i == 0) {
            i2 = 1;
        } else if (z && i == 1) {
            i2 = 2;
        } else if (!z2) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i2));
    }

    /* renamed from: o0oOOǃo0oOO࣒ǃ */
    public Looper m9029o0oOOo0oOO() {
        return this.f10725O0oooO0ooo;
    }

    /* renamed from: o0oOǂo0oOЪǂ */
    public boolean m9030o0oOo0oO() {
        m9059oo0O0oo0O0();
        return this.f10776o0oo0o0oo0.f11387O0oOOO0oOO;
    }

    /* renamed from: o0oo0ǅo0oo0࣪ǅ */
    public final long m9031o0oo0o0oo0(C4904oo00Ooo00O c4904oo00Ooo00O) {
        return c4904oo00Ooo00O.f11393oOooOoOooO.m9723OOo0OOo0() ? AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(this.f10779oO0O0oO0O0) : c4904oo00Ooo00O.f11394oOooooOooo.m2654oOooooOooo() ? c4904oo00Ooo00O.f11390O0ooO0oo : m9041oOO00oOO00(c4904oo00Ooo00O.f11393oOooOoOooO, c4904oo00Ooo00O.f11394oOooooOooo, c4904oo00Ooo00O.f11390O0ooO0oo);
    }

    /* renamed from: o0ooOǇo0ooO݁Ǉ */
    public final Pair m9032o0ooOo0ooO(AbstractC4930oooooooooo abstractC4930oooooooooo, AbstractC4930oooooooooo abstractC4930oooooooooo2) {
        long contentPosition = getContentPosition();
        if (abstractC4930oooooooooo.m9723OOo0OOo0() || abstractC4930oooooooooo2.m9723OOo0OOo0()) {
            boolean z = !abstractC4930oooooooooo.m9723OOo0OOo0() && abstractC4930oooooooooo2.m9723OOo0OOo0();
            int iM9033o0ooo0oo = z ? -1 : m9033o0ooo0oo();
            if (z) {
                contentPosition = -9223372036854775807L;
            }
            return m9038oO0oOoO0oO(abstractC4930oooooooooo2, iM9033o0ooo0oo, contentPosition);
        }
        Pair pairM9720O0oO0O0oO0 = abstractC4930oooooooooo.m9720O0oO0O0oO0(this.f9937oOooOoOooO, this.f10721O0oO0O0oO0, getCurrentMediaItemIndex(), AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(contentPosition));
        Object obj = ((Pair) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(pairM9720O0oO0O0oO0)).first;
        if (abstractC4930oooooooooo2.mo2643O00ooO00oo(obj) != -1) {
            return pairM9720O0oO0O0oO0;
        }
        Object objM9085o0ooOo0ooO = C4850o0OoOo0OoO.m9085o0ooOo0ooO(this.f9937oOooOoOooO, this.f10721O0oO0O0oO0, this.f10741OoOoOoOo, this.f10739OoOoOOoOoO, obj, abstractC4930oooooooooo, abstractC4930oooooooooo2);
        if (objM9085o0ooOo0ooO == null) {
            return m9038oO0oOoO0oO(abstractC4930oooooooooo2, -1, -9223372036854775807L);
        }
        abstractC4930oooooooooo2.mo9498O0o0OO0o0O(objM9085o0ooOo0ooO, this.f10721O0oO0O0oO0);
        int i = this.f10721O0oO0O0oO0.f11544O00ooO00oo;
        return m9038oO0oOoO0oO(abstractC4930oooooooooo2, i, abstractC4930oooooooooo2.m9722O0ooO0oo(i, this.f9937oOooOoOooO).m9732oOOoooOOoo());
    }

    /* renamed from: o0ooǆo0ooӗǆ */
    public final int m9033o0ooo0oo() {
        if (this.f10776o0oo0o0oo0.f11393oOooOoOooO.m9723OOo0OOo0()) {
            return this.f10778o0ooo0oo;
        }
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10776o0oo0o0oo0;
        return c4904oo00Ooo00O.f11393oOooOoOooO.mo9498O0o0OO0o0O(c4904oo00Ooo00O.f11394oOooooOooo.f3259oOooOoOooO, this.f10721O0oO0O0oO0).f11544O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    /* renamed from: oO000ǋoO000ٷǋ */
    public ExoPlaybackException getPlayerError() {
        m9059oo0O0oo0O0();
        return this.f10776o0oo0o0oo0.f11378O00ooO00oo;
    }

    /* renamed from: oO00OǍoO00O߾Ǎ */
    public final InterfaceC4909oo0Ooo0O.O000oO000o m9035oO00OoO00O(long j) {
        Object obj;
        int iMo2643O00ooO00oo;
        C4863o0ooOo0ooO c4863o0ooOo0ooO;
        Object obj2;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (this.f10776o0oo0o0oo0.f11393oOooOoOooO.m9723OOo0OOo0()) {
            obj = null;
            iMo2643O00ooO00oo = -1;
            c4863o0ooOo0ooO = null;
            obj2 = null;
        } else {
            C4904oo00Ooo00O c4904oo00Ooo00O = this.f10776o0oo0o0oo0;
            Object obj3 = c4904oo00Ooo00O.f11394oOooooOooo.f3259oOooOoOooO;
            c4904oo00Ooo00O.f11393oOooOoOooO.mo9498O0o0OO0o0O(obj3, this.f10721O0oO0O0oO0);
            iMo2643O00ooO00oo = this.f10776o0oo0o0oo0.f11393oOooOoOooO.mo2643O00ooO00oo(obj3);
            obj2 = obj3;
            obj = this.f10776o0oo0o0oo0.f11393oOooOoOooO.m9722O0ooO0oo(currentMediaItemIndex, this.f9937oOooOoOooO).f11532oOOoooOOoo;
            c4863o0ooOo0ooO = this.f9937oOooOoOooO.f11517O00ooO00oo;
        }
        int i = iMo2643O00ooO00oo;
        long jM17672oOo0OoOo0O = AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(j);
        long jM17672oOo0OoOo0O2 = this.f10776o0oo0o0oo0.f11394oOooooOooo.m2654oOooooOooo() ? AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(m9015oO00ooO00o(this.f10776o0oo0o0oo0)) : jM17672oOo0OoOo0O;
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = this.f10776o0oo0o0oo0.f11394oOooooOooo;
        return new InterfaceC4909oo0Ooo0O.O000oO000o(obj, currentMediaItemIndex, c4863o0ooOo0ooO, obj2, i, jM17672oOo0OoOo0O, jM17672oOo0OoOo0O2, c4936oOooooOooo.f3260oOooooOooo, c4936oOooooOooo.f3258oOoOoOoO);
    }

    /* renamed from: oO0OOǎoO0OOĚǎ */
    public final InterfaceC4909oo0Ooo0O.O000oO000o m9036oO0OOoO0OO(int i, C4904oo00Ooo00O c4904oo00Ooo00O, int i2) {
        int i3;
        Object obj;
        C4863o0ooOo0ooO c4863o0ooOo0ooO;
        Object obj2;
        int i4;
        long jM9015oO00ooO00o;
        long jM9015oO00ooO00o2;
        AbstractC4930oooooooooo.C4932oOooooOooo c4932oOooooOooo = new AbstractC4930oooooooooo.C4932oOooooOooo();
        if (c4904oo00Ooo00O.f11393oOooOoOooO.m9723OOo0OOo0()) {
            i3 = i2;
            obj = null;
            c4863o0ooOo0ooO = null;
            obj2 = null;
            i4 = -1;
        } else {
            Object obj3 = c4904oo00Ooo00O.f11394oOooooOooo.f3259oOooOoOooO;
            c4904oo00Ooo00O.f11393oOooOoOooO.mo9498O0o0OO0o0O(obj3, c4932oOooooOooo);
            int i5 = c4932oOooooOooo.f11544O00ooO00oo;
            int iMo2643O00ooO00oo = c4904oo00Ooo00O.f11393oOooOoOooO.mo2643O00ooO00oo(obj3);
            Object obj4 = c4904oo00Ooo00O.f11393oOooOoOooO.m9722O0ooO0oo(i5, this.f9937oOooOoOooO).f11532oOOoooOOoo;
            c4863o0ooOo0ooO = this.f9937oOooOoOooO.f11517O00ooO00oo;
            obj2 = obj3;
            i4 = iMo2643O00ooO00oo;
            obj = obj4;
            i3 = i5;
        }
        if (i == 0) {
            if (c4904oo00Ooo00O.f11394oOooooOooo.m2654oOooooOooo()) {
                O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = c4904oo00Ooo00O.f11394oOooooOooo;
                jM9015oO00ooO00o = c4932oOooooOooo.m9737O000oO000o(c4936oOooooOooo.f3260oOooooOooo, c4936oOooooOooo.f3258oOoOoOoO);
                jM9015oO00ooO00o2 = m9015oO00ooO00o(c4904oo00Ooo00O);
            } else {
                jM9015oO00ooO00o = c4904oo00Ooo00O.f11394oOooooOooo.f3256O000oO000o != -1 ? m9015oO00ooO00o(this.f10776o0oo0o0oo0) : c4932oOooooOooo.f11546O0OOoO0OOo + c4932oOooooOooo.f11545O0O0oO0O0o;
                jM9015oO00ooO00o2 = jM9015oO00ooO00o;
            }
        } else if (c4904oo00Ooo00O.f11394oOooooOooo.m2654oOooooOooo()) {
            jM9015oO00ooO00o = c4904oo00Ooo00O.f11390O0ooO0oo;
            jM9015oO00ooO00o2 = m9015oO00ooO00o(c4904oo00Ooo00O);
        } else {
            jM9015oO00ooO00o = c4932oOooooOooo.f11546O0OOoO0OOo + c4904oo00Ooo00O.f11390O0ooO0oo;
            jM9015oO00ooO00o2 = jM9015oO00ooO00o;
        }
        long jM17672oOo0OoOo0O = AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(jM9015oO00ooO00o);
        long jM17672oOo0OoOo0O2 = AbstractC6462OooOoOooOo.m17672oOo0OoOo0O(jM9015oO00ooO00o2);
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2 = c4904oo00Ooo00O.f11394oOooooOooo;
        return new InterfaceC4909oo0Ooo0O.O000oO000o(obj, i3, c4863o0ooOo0ooO, obj2, i4, jM17672oOo0OoOo0O, jM17672oOo0OoOo0O2, c4936oOooooOooo2.f3260oOooooOooo, c4936oOooooOooo2.f3258oOoOoOoO);
    }

    /* renamed from: oO0OoǓoO0Oo̯Ǔ */
    public final int m9037oO0OooO0Oo(int i) {
        AudioTrack audioTrack = this.f10752o000oo000o;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i) {
            this.f10752o000oo000o.release();
            this.f10752o000oo000o = null;
        }
        if (this.f10752o000oo000o == null) {
            this.f10752o000oo000o = new AudioTrack(3, 4000, 4, 2, 2, 0, i);
        }
        return this.f10752o000oo000o.getAudioSessionId();
    }

    /* renamed from: oO0oOǖoO0oOฒǖ */
    public final Pair m9038oO0oOoO0oO(AbstractC4930oooooooooo abstractC4930oooooooooo, int i, long j) {
        if (abstractC4930oooooooooo.m9723OOo0OOo0()) {
            this.f10778o0ooo0oo = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f10779oO0O0oO0O0 = j;
            this.f10777o0ooOo0ooO = 0;
            return null;
        }
        if (i == -1 || i >= abstractC4930oooooooooo.mo2651OOOoOOOo()) {
            i = abstractC4930oooooooooo.mo2642O000oO000o(this.f10739OoOoOOoOoO);
            j = abstractC4930oooooooooo.m9722O0ooO0oo(i, this.f9937oOooOoOooO).m9732oOOoooOOoo();
        }
        return abstractC4930oooooooooo.m9720O0oO0O0oO0(this.f9937oOooOoOooO, this.f10721O0oO0O0oO0, i, AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(j));
    }

    /* renamed from: oO0ooǗoO0ooԍǗ */
    public final void m9039oO0oooO0oo(final int i, final int i2) {
        if (i == this.f10761o0O0oo0O0o.m17536oOooooOooo() && i2 == this.f10761o0O0oo0O0o.m17535oOooOoOooO()) {
            return;
        }
        this.f10761o0O0oo0O0o = new OoO0OOoO0O(i, i2);
        this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(24, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OooOoƛOooOo߰ƛ
            @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
            public final void invoke(Object obj) {
                ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onSurfaceSizeChanged(i, i2);
            }
        });
    }

    /* renamed from: oO0oǕoO0oՏǕ */
    public final C4904oo00Ooo00O m9040oO0ooO0o(C4904oo00Ooo00O c4904oo00Ooo00O, AbstractC4930oooooooooo abstractC4930oooooooooo, Pair pair) {
        AbstractC6466oOooOoOooO.m17701oOooOoOooO(abstractC4930oooooooooo.m9723OOo0OOo0() || pair != null);
        AbstractC4930oooooooooo abstractC4930oooooooooo2 = c4904oo00Ooo00O.f11393oOooOoOooO;
        C4904oo00Ooo00O c4904oo00Ooo00OM9636O0Oo0O0Oo0 = c4904oo00Ooo00O.m9636O0Oo0O0Oo0(abstractC4930oooooooooo);
        if (abstractC4930oooooooooo.m9723OOo0OOo0()) {
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOoooM9631O0o00O0o00 = C4904oo00Ooo00O.m9631O0o00O0o00();
            long jM17649o0ooOo0ooO = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(this.f10779oO0O0oO0O0);
            C4904oo00Ooo00O c4904oo00Ooo00OM9640oOooooOooo = c4904oo00Ooo00OM9636O0Oo0O0Oo0.m9638oOoOoOoO(c4936oOooooOoooM9631O0o00O0o00, jM17649o0ooOo0ooO, jM17649o0ooOo0ooO, jM17649o0ooOo0ooO, 0L, Ooo00Ooo00.f3317O0O0oO0O0o, this.f10782oOooooOooo, Oo00oOo00o.m10882O0oooO0ooo()).m9640oOooooOooo(c4936oOooooOoooM9631O0o00O0o00);
            c4904oo00Ooo00OM9640oOooooOooo.f11388O0oOoO0oOo = c4904oo00Ooo00OM9640oOooooOooo.f11390O0ooO0oo;
            return c4904oo00Ooo00OM9640oOooooOooo;
        }
        Object obj = c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11394oOooooOooo.f3259oOooOoOooO;
        boolean zEquals = obj.equals(((Pair) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(pair)).first);
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo = !zEquals ? new O0Oo0O0Oo0.C4936oOooooOooo(pair.first) : c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11394oOooooOooo;
        long jLongValue = ((Long) pair.second).longValue();
        long jM17649o0ooOo0ooO2 = AbstractC6462OooOoOooOo.m17649o0ooOo0ooO(getContentPosition());
        if (!abstractC4930oooooooooo2.m9723OOo0OOo0()) {
            jM17649o0ooOo0ooO2 -= abstractC4930oooooooooo2.mo9498O0o0OO0o0O(obj, this.f10721O0oO0O0oO0).m9749O0oo0O0oo0();
        }
        if (!zEquals || jLongValue < jM17649o0ooOo0ooO2) {
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo2 = c4936oOooooOooo;
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!c4936oOooooOooo2.m2654oOooooOooo());
            C4904oo00Ooo00O c4904oo00Ooo00OM9640oOooooOooo2 = c4904oo00Ooo00OM9636O0Oo0O0Oo0.m9638oOoOoOoO(c4936oOooooOooo2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? Ooo00Ooo00.f3317O0O0oO0O0o : c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11380O0OOoO0OOo, !zEquals ? this.f10782oOooooOooo : c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11381O0Oo0O0Oo0, !zEquals ? Oo00oOo00o.m10882O0oooO0ooo() : c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11382O0OooO0Ooo).m9640oOooooOooo(c4936oOooooOooo2);
            c4904oo00Ooo00OM9640oOooooOooo2.f11388O0oOoO0oOo = jLongValue;
            return c4904oo00Ooo00OM9640oOooooOooo2;
        }
        if (jLongValue != jM17649o0ooOo0ooO2) {
            O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo3 = c4936oOooooOooo;
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(!c4936oOooooOooo3.m2654oOooooOooo());
            long jMax = Math.max(0L, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11389O0oo0O0oo0 - (jLongValue - jM17649o0ooOo0ooO2));
            long j = c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11388O0oOoO0oOo;
            if (c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11383O0o00O0o00.equals(c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11394oOooooOooo)) {
                j = jLongValue + jMax;
            }
            C4904oo00Ooo00O c4904oo00Ooo00OM9638oOoOoOoO = c4904oo00Ooo00OM9636O0Oo0O0Oo0.m9638oOoOoOoO(c4936oOooooOooo3, jLongValue, jLongValue, jLongValue, jMax, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11380O0OOoO0OOo, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11381O0Oo0O0Oo0, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11382O0OooO0Ooo);
            c4904oo00Ooo00OM9638oOoOoOoO.f11388O0oOoO0oOo = j;
            return c4904oo00Ooo00OM9638oOoOoOoO;
        }
        int iMo2643O00ooO00oo = abstractC4930oooooooooo.mo2643O00ooO00oo(c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11383O0o00O0o00.f3259oOooOoOooO);
        if (iMo2643O00ooO00oo != -1 && abstractC4930oooooooooo.m9719O0OooO0Ooo(iMo2643O00ooO00oo, this.f10721O0oO0O0oO0).f11544O00ooO00oo == abstractC4930oooooooooo.mo9498O0o0OO0o0O(c4936oOooooOooo.f3259oOooOoOooO, this.f10721O0oO0O0oO0).f11544O00ooO00oo) {
            return c4904oo00Ooo00OM9636O0Oo0O0Oo0;
        }
        abstractC4930oooooooooo.mo9498O0o0OO0o0O(c4936oOooooOooo.f3259oOooOoOooO, this.f10721O0oO0O0oO0);
        long jM9737O000oO000o = c4936oOooooOooo.m2654oOooooOooo() ? this.f10721O0oO0O0oO0.m9737O000oO000o(c4936oOooooOooo.f3260oOooooOooo, c4936oOooooOooo.f3258oOoOoOoO) : this.f10721O0oO0O0oO0.f11545O0O0oO0O0o;
        O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo4 = c4936oOooooOooo;
        C4904oo00Ooo00O c4904oo00Ooo00OM9640oOooooOooo3 = c4904oo00Ooo00OM9636O0Oo0O0Oo0.m9638oOoOoOoO(c4936oOooooOooo4, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11390O0ooO0oo, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11390O0ooO0oo, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11391oOOoooOOoo, jM9737O000oO000o - c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11390O0ooO0oo, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11380O0OOoO0OOo, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11381O0Oo0O0Oo0, c4904oo00Ooo00OM9636O0Oo0O0Oo0.f11382O0OooO0Ooo).m9640oOooooOooo(c4936oOooooOooo4);
        c4904oo00Ooo00OM9640oOooooOooo3.f11388O0oOoO0oOo = jM9737O000oO000o;
        return c4904oo00Ooo00OM9640oOooooOooo3;
    }

    /* renamed from: oOO00ǚoOO00ྰǚ */
    public final long m9041oOO00oOO00(AbstractC4930oooooooooo abstractC4930oooooooooo, O0Oo0O0Oo0.C4936oOooooOooo c4936oOooooOooo, long j) {
        abstractC4930oooooooooo.mo9498O0o0OO0o0O(c4936oOooooOooo.f3259oOooOoOooO, this.f10721O0oO0O0oO0);
        return j + this.f10721O0oO0O0oO0.m9749O0oo0O0oo0();
    }

    /* renamed from: oOO0OǜoOO0Oβǜ */
    public final void m9042oOO0OoOO0O(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.f10722O0oOOO0oOO.remove(i3);
        }
        this.f10746Oooo0Oooo0 = this.f10746Oooo0Oooo0.cloneAndRemove(i, i2);
    }

    /* renamed from: oOO0ǛoOO0ĝǛ */
    public final C4904oo00Ooo00O m9043oOO0oOO0(int i, int i2) {
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        AbstractC4930oooooooooo currentTimeline = getCurrentTimeline();
        int size = this.f10722O0oOOO0oOO.size();
        this.f10740OoOooOoOoo++;
        m9042oOO0OoOO0O(i, i2);
        AbstractC4930oooooooooo abstractC4930ooooooooooM9025o0o00o0o00 = m9025o0o00o0o00();
        C4904oo00Ooo00O c4904oo00Ooo00OM9040oO0ooO0o = m9040oO0ooO0o(this.f10776o0oo0o0oo0, abstractC4930ooooooooooM9025o0o00o0o00, m9032o0ooOo0ooO(currentTimeline, abstractC4930ooooooooooM9025o0o00o0o00));
        int i3 = c4904oo00Ooo00OM9040oO0ooO0o.f11377O000oO000o;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && currentMediaItemIndex >= c4904oo00Ooo00OM9040oO0ooO0o.f11393oOooOoOooO.mo2651OOOoOOOo()) {
            c4904oo00Ooo00OM9040oO0ooO0o = c4904oo00Ooo00OM9040oO0ooO0o.m9634O0O0oO0O0o(4);
        }
        this.f10718O0o00O0o00.m9138o0Ooo0Oo(i, i2, this.f10746Oooo0Oooo0);
        return c4904oo00Ooo00OM9040oO0ooO0o;
    }

    /* renamed from: oOOO0ǟoOOO0ࠡǟ */
    public final void m9044oOOO0oOOO0() {
        if (this.f10756o00Ooo00Oo != null) {
            m9026o0o0Oo0o0O(this.f10732Oo0OoOo0Oo).m9664O0oO0O0oO0(10000).m9663O0o0oO0o0o(null).m9662O0o0OO0o0O();
            this.f10756o00Ooo00Oo.m10172O0O0oO0O0o(this.f10731Oo0OOOo0OO);
            this.f10756o00Ooo00Oo = null;
        }
        TextureView textureView = this.f10759o00ooo00oo;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f10731Oo0OOOo0OO) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f10759o00ooo00oo.setSurfaceTextureListener(null);
            }
            this.f10759o00ooo00oo = null;
        }
        SurfaceHolder surfaceHolder = this.f10755o00OOo00OO;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f10731Oo0OOOo0OO);
            this.f10755o00OOo00OO = null;
        }
    }

    /* renamed from: oOOOOǡoOOOOՔǡ */
    public final void m9045oOOOOoOOOO() {
        m9047oOOOoOOO(1, 2, Float.valueOf(this.f10766o0Oo0o0Oo0 * this.f10734Oo0oOOo0oO.m8256O0O0oO0O0o()));
    }

    /* renamed from: oOOOoǢoOOOoӿǢ */
    public final void m9046oOOOooOOOo(SurfaceHolder surfaceHolder) {
        this.f10758o00o0o00o0 = false;
        this.f10755o00OOo00OO = surfaceHolder;
        surfaceHolder.addCallback(this.f10731Oo0OOOo0OO);
        Surface surface = this.f10755o00OOo00OO.getSurface();
        if (surface == null || !surface.isValid()) {
            m9039oO0oooO0oo(0, 0);
        } else {
            Rect surfaceFrame = this.f10755o00OOo00OO.getSurfaceFrame();
            m9039oO0oooO0oo(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* renamed from: oOOOǠoOOOྺǠ */
    public final void m9047oOOOoOOO(int i, int i2, Object obj) {
        for (InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o : this.f10714O0O0oO0O0o) {
            if (interfaceC4918ooO0oooO0o.getTrackType() == i) {
                m9026o0o0Oo0o0O(interfaceC4918ooO0oooO0o).m9664O0oO0O0oO0(i2).m9663O0o0oO0o0o(obj).m9662O0o0OO0o0O();
            }
        }
    }

    /* renamed from: oOOo0ǣoOOo0̞ǣ */
    public final void m9048oOOo0oOOo0(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m9049oOOooOOo(surface);
        this.f10757o00Oo00O = surface;
    }

    /* renamed from: oOOoǤoOOoʬǤ */
    public final void m9049oOOooOOo(Object obj) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        InterfaceC4918ooO0oooO0o[] interfaceC4918ooO0oooO0oArr = this.f10714O0O0oO0O0o;
        int length = interfaceC4918ooO0oooO0oArr.length;
        int i = 0;
        while (true) {
            z = true;
            if (i >= length) {
                break;
            }
            InterfaceC4918ooO0oooO0o interfaceC4918ooO0oooO0o = interfaceC4918ooO0oooO0oArr[i];
            if (interfaceC4918ooO0oooO0o.getTrackType() == 2) {
                arrayList.add(m9026o0o0Oo0o0O(interfaceC4918ooO0oooO0o).m9664O0oO0O0oO0(1).m9663O0o0oO0o0o(obj).m9662O0o0OO0o0O());
            }
            i++;
        }
        Object obj2 = this.f10754o00O0o00O0;
        if (obj2 == null || obj2 == obj) {
            z = false;
        } else {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C4912oo0o0oo0o0) it.next()).m9667oOooOoOooO(this.f10738OoOO0OoOO0);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
            }
            z = false;
            Object obj3 = this.f10754o00O0o00O0;
            Surface surface = this.f10757o00Oo00O;
            if (obj3 == surface) {
                surface.release();
                this.f10757o00Oo00O = null;
            }
        }
        this.f10754o00O0o00O0 = obj;
        if (z) {
            m9052oOoOOoOoOO(false, ExoPlaybackException.m8248O0Oo0O0Oo0(new ExoTimeoutException(3), 1003));
        }
    }

    /* renamed from: oOo00ǦoOo00ႎǦ */
    public void m9050oOo00oOo00(SurfaceHolder surfaceHolder) {
        m9059oo0O0oo0O0();
        if (surfaceHolder == null) {
            m9023o0OoOo0OoO();
            return;
        }
        m9044oOOO0oOOO0();
        this.f10758o00o0o00o0 = true;
        this.f10755o00OOo00OO = surfaceHolder;
        surfaceHolder.addCallback(this.f10731Oo0OOOo0OO);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            m9049oOOooOOo(null);
            m9039oO0oooO0oo(0, 0);
        } else {
            m9049oOOooOOo(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            m9039oO0oooO0oo(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* renamed from: oOo0OǨoOo0OకǨ */
    public void m9051oOo0OoOo0O(boolean z) {
        m9059oo0O0oo0O0();
        this.f10734Oo0oOOo0oO.m8265O0oOoO0oOo(getPlayWhenReady(), 1);
        m9052oOoOOoOoOO(z, null);
        this.f10767o0OoOo0OoO = new p084OOoO0OOoO0.O00ooO00oo(Oo00oOo00o.m10882O0oooO0ooo(), this.f10776o0oo0o0oo0.f11390O0ooO0oo);
    }

    /* renamed from: oOoOOǫoOoOOͧǫ */
    public final void m9052oOoOOoOoOO(boolean z, ExoPlaybackException exoPlaybackException) {
        C4904oo00Ooo00O c4904oo00Ooo00OM9640oOooooOooo;
        if (z) {
            c4904oo00Ooo00OM9640oOooooOooo = m9043oOO0oOO0(0, this.f10722O0oOOO0oOO.size()).m9632O000oO000o(null);
        } else {
            C4904oo00Ooo00O c4904oo00Ooo00O = this.f10776o0oo0o0oo0;
            c4904oo00Ooo00OM9640oOooooOooo = c4904oo00Ooo00O.m9640oOooooOooo(c4904oo00Ooo00O.f11394oOooooOooo);
            c4904oo00Ooo00OM9640oOooooOooo.f11388O0oOoO0oOo = c4904oo00Ooo00OM9640oOooooOooo.f11390O0ooO0oo;
            c4904oo00Ooo00OM9640oOooooOooo.f11389O0oo0O0oo0 = 0L;
        }
        C4904oo00Ooo00O c4904oo00Ooo00OM9634O0O0oO0O0o = c4904oo00Ooo00OM9640oOooooOooo.m9634O0O0oO0O0o(1);
        if (exoPlaybackException != null) {
            c4904oo00Ooo00OM9634O0O0oO0O0o = c4904oo00Ooo00OM9634O0O0oO0O0o.m9632O000oO000o(exoPlaybackException);
        }
        C4904oo00Ooo00O c4904oo00Ooo00O2 = c4904oo00Ooo00OM9634O0O0oO0O0o;
        this.f10740OoOooOoOoo++;
        this.f10718O0o00O0o00.m9177oo0Ooo0O();
        m9058oo00oo00(c4904oo00Ooo00O2, 0, 1, false, c4904oo00Ooo00O2.f11393oOooOoOooO.m9723OOo0OOo0() && !this.f10776o0oo0o0oo0.f11393oOooOoOooO.m9723OOo0OOo0(), 4, m9031o0oo0o0oo0(c4904oo00Ooo00O2), -1, false);
    }

    /* renamed from: oOoo0ǬoOoo0ŒǬ */
    public final void m9053oOoo0oOoo0() {
        InterfaceC4909oo0Ooo0O.C4911oOooooOooo c4911oOooooOooo = this.f10748OooooOoooo;
        InterfaceC4909oo0Ooo0O.C4911oOooooOooo c4911oOooooOoooM17610OoOO0OoOO0 = AbstractC6462OooOoOooOo.m17610OoOO0OoOO0(this.f10713O00ooO00oo, this.f10781oOoOoOoO);
        this.f10748OooooOoooo = c4911oOooooOoooM17610OoOO0OoOO0;
        if (c4911oOooooOoooM17610OoOO0OoOO0.equals(c4911oOooooOooo)) {
            return;
        }
        this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(13, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OooooƞOooooלƞ
            @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
            public final void invoke(Object obj) {
                ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onAvailableCommandsChanged(this.f10099oOooOoOooO.f10748OooooOoooo);
            }
        });
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo9054oOooooOooo(InterfaceC4909oo0Ooo0O.oOOoooOOoo oooooooooo) {
        this.f10719O0o0OO0o0O.m17402oOoOoOoO((InterfaceC4909oo0Ooo0O.oOOoooOOoo) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooooo));
    }

    /* renamed from: oOooǭoOooୢǭ */
    public final void m9055oOoooOoo(boolean z, int i, int i2) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10776o0oo0o0oo0;
        if (c4904oo00Ooo00O.f11384O0o0OO0o0O == z2 && c4904oo00Ooo00O.f11385O0o0oO0o0o == i3) {
            return;
        }
        this.f10740OoOooOoOoo++;
        C4904oo00Ooo00O c4904oo00Ooo00OM9637oOOoooOOoo = c4904oo00Ooo00O.m9637oOOoooOOoo(z2, i3);
        this.f10718O0o00O0o00.m9159oOOOoOOO(z2, i3);
        m9058oo00oo00(c4904oo00Ooo00OM9637oOOoooOOoo, 0, i2, false, false, 5, -9223372036854775807L, -1, false);
    }

    /* renamed from: oo00Oǯoo00Oڻǯ */
    public final void m9056oo00Ooo00O(boolean z) {
    }

    /* renamed from: oo00oǰoo00o݂ǰ */
    public final void m9057oo00ooo00o() {
        int playbackState = getPlaybackState();
        boolean z = false;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                boolean zM9030o0oOo0oO = m9030o0oOo0oO();
                O0oOO0oO o0oOO0oO = this.f10736OoO0oOoO0o;
                if (getPlayWhenReady() && !zM9030o0oOo0oO) {
                    z = true;
                }
                o0oOO0oO.m8330oOooooOooo(z);
                this.f10735OoO0OOoO0O.m8334oOooooOooo(getPlayWhenReady());
                return;
            }
            if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.f10736OoO0oOoO0o.m8330oOooooOooo(false);
        this.f10735OoO0OOoO0O.m8334oOooooOooo(false);
    }

    /* renamed from: oo00Ǯoo00ൾǮ */
    public final void m9058oo00oo00(final C4904oo00Ooo00O c4904oo00Ooo00O, final int i, final int i2, boolean z, boolean z2, final int i3, long j, int i4, boolean z3) {
        C4904oo00Ooo00O c4904oo00Ooo00O2 = this.f10776o0oo0o0oo0;
        this.f10776o0oo0o0oo0 = c4904oo00Ooo00O;
        boolean zEquals = c4904oo00Ooo00O2.f11393oOooOoOooO.equals(c4904oo00Ooo00O.f11393oOooOoOooO);
        Pair pairM9028o0oO0o0oO0 = m9028o0oO0o0oO0(c4904oo00Ooo00O, c4904oo00Ooo00O2, z2, i3, !zEquals, z3);
        boolean zBooleanValue = ((Boolean) pairM9028o0oO0o0oO0.first).booleanValue();
        final int iIntValue = ((Integer) pairM9028o0oO0o0oO0.second).intValue();
        C4870oO00ooO00o c4870oO00ooO00oM9024o0Ooo0Oo = this.f10747OoooOOoooO;
        if (zBooleanValue) {
            c4863o0ooOo0ooO = c4904oo00Ooo00O.f11393oOooOoOooO.m9723OOo0OOo0() ? null : c4904oo00Ooo00O.f11393oOooOoOooO.m9722O0ooO0oo(c4904oo00Ooo00O.f11393oOooOoOooO.mo9498O0o0OO0o0O(c4904oo00Ooo00O.f11394oOooooOooo.f3259oOooOoOooO, this.f10721O0oO0O0oO0).f11544O00ooO00oo, this.f9937oOooOoOooO).f11517O00ooO00oo;
            this.f10774o0oOOo0oOO = C4870oO00ooO00o.f11088OooOoOooOo;
        }
        if (zBooleanValue || !c4904oo00Ooo00O2.f11382O0OooO0Ooo.equals(c4904oo00Ooo00O.f11382O0OooO0Ooo)) {
            this.f10774o0oOOo0oOO = this.f10774o0oOOo0oOO.m9346oOooooOooo().m9384OooOoOooOo(c4904oo00Ooo00O.f11382O0OooO0Ooo).m9380OoOooOoOoo();
            c4870oO00ooO00oM9024o0Ooo0Oo = m9024o0Ooo0Oo();
        }
        boolean zEquals2 = c4870oO00ooO00oM9024o0Ooo0Oo.equals(this.f10747OoooOOoooO);
        this.f10747OoooOOoooO = c4870oO00ooO00oM9024o0Ooo0Oo;
        boolean z4 = c4904oo00Ooo00O2.f11384O0o0OO0o0O != c4904oo00Ooo00O.f11384O0o0OO0o0O;
        boolean z5 = c4904oo00Ooo00O2.f11377O000oO000o != c4904oo00Ooo00O.f11377O000oO000o;
        if (z5 || z4) {
            m9057oo00ooo00o();
        }
        boolean z6 = c4904oo00Ooo00O2.f11379O0O0oO0O0o;
        boolean z7 = c4904oo00Ooo00O.f11379O0O0oO0O0o;
        boolean z8 = z6 != z7;
        if (z8) {
            m9056oo00Ooo00O(z7);
        }
        if (!zEquals) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(0, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.Oooo0ƜOooo0भƜ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    InterfaceC4909oo0Ooo0O.oOOoooOOoo oooooooooo = (InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj;
                    oooooooooo.onTimelineChanged(c4904oo00Ooo00O.f11393oOooOoOooO, i);
                }
            });
        }
        if (z2) {
            final InterfaceC4909oo0Ooo0O.O000oO000o o000oO000oM9036oO0OOoO0OO = m9036oO0OOoO0OO(i3, c4904oo00Ooo00O2, i4);
            final InterfaceC4909oo0Ooo0O.O000oO000o o000oO000oM9035oO00OoO00O = m9035oO00OoO00O(j);
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(11, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o00O0ƥo00O0υƥ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    C4837o00Ooo00Oo.m8976O0oooO0ooo(i3, o000oO000oM9036oO0OOoO0OO, o000oO000oM9035oO00OoO00O, (InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(1, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o00OƦo00O॔Ʀ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onMediaItemTransition(c4863o0ooOo0ooO, iIntValue);
                }
            });
        }
        if (c4904oo00Ooo00O2.f11378O00ooO00oo != c4904oo00Ooo00O.f11378O00ooO00oo) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(10, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o00OOƧo00OOਹƧ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onPlayerErrorChanged(c4904oo00Ooo00O.f11378O00ooO00oo);
                }
            });
            if (c4904oo00Ooo00O.f11378O00ooO00oo != null) {
                this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(10, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OoO0oƋOoO0oǯƋ
                    @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                    public final void invoke(Object obj) {
                        ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onPlayerError(c4904oo00Ooo00O.f11378O00ooO00oo);
                    }
                });
            }
        }
        C1179OoO0OoO0 c1179OoO0OoO0 = c4904oo00Ooo00O2.f11381O0Oo0O0Oo0;
        C1179OoO0OoO0 c1179OoO0OoO02 = c4904oo00Ooo00O.f11381O0Oo0O0Oo0;
        if (c1179OoO0OoO0 != c1179OoO0OoO02) {
            this.f10715O0OOoO0OOo.mo2434O000oO000o(c1179OoO0OoO02.f3077O000oO000o);
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(2, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OoO0OƌOoO0Oҏƌ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onTracksChanged(c4904oo00Ooo00O.f11381O0Oo0O0Oo0.f3078oOOoooOOoo);
                }
            });
        }
        if (!zEquals2) {
            final C4870oO00ooO00o c4870oO00ooO00o = this.f10747OoooOOoooO;
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(14, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OoOO0ƏOoOO0ҞƏ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onMediaMetadataChanged(c4870oO00ooO00o);
                }
            });
        }
        if (z8) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(3, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OoOoƒOoOoतƒ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    C4837o00Ooo00Oo.m8985Oo0oOOo0oO(c4904oo00Ooo00O, (InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj);
                }
            });
        }
        if (z5 || z4) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(-1, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OoOoOƓOoOoOಢƓ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    C4904oo00Ooo00O c4904oo00Ooo00O3 = c4904oo00Ooo00O;
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onPlayerStateChanged(c4904oo00Ooo00O3.f11384O0o0OO0o0O, c4904oo00Ooo00O3.f11377O000oO000o);
                }
            });
        }
        if (z5) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(4, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OoOooƔOoOooғƔ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onPlaybackStateChanged(c4904oo00Ooo00O.f11377O000oO000o);
                }
            });
        }
        if (z4) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(5, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OoooOƟOoooOˡƟ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    InterfaceC4909oo0Ooo0O.oOOoooOOoo oooooooooo = (InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj;
                    oooooooooo.onPlayWhenReadyChanged(c4904oo00Ooo00O.f11384O0o0OO0o0O, i2);
                }
            });
        }
        if (c4904oo00Ooo00O2.f11385O0o0oO0o0o != c4904oo00Ooo00O.f11385O0o0oO0o0o) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(6, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o0000Ơo0000ୋƠ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onPlaybackSuppressionReasonChanged(c4904oo00Ooo00O.f11385O0o0oO0o0o);
                }
            });
        }
        if (m9017oO0o0oO0o0(c4904oo00Ooo00O2) != m9017oO0o0oO0o0(c4904oo00Ooo00O)) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(7, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o000ơo000ࠦơ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onIsPlayingChanged(C4837o00Ooo00Oo.m9017oO0o0oO0o0(c4904oo00Ooo00O));
                }
            });
        }
        if (!c4904oo00Ooo00O2.f11386O0oO0O0oO0.equals(c4904oo00Ooo00O.f11386O0oO0O0oO0)) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(12, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o000OƢo000OཱƢ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onPlaybackParametersChanged(c4904oo00Ooo00O.f11386O0oO0O0oO0);
                }
            });
        }
        if (z) {
            this.f10719O0o0OO0o0O.m17397O0OOoO0OOo(-1, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.o000oƣo000o০ƣ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onSeekProcessed();
                }
            });
        }
        m9053oOoo0oOoo0();
        this.f10719O0o0OO0o0O.m17395O00ooO00oo();
        if (c4904oo00Ooo00O2.f11387O0oOOO0oOO != c4904oo00Ooo00O.f11387O0oOOO0oOO) {
            Iterator it = this.f10720O0o0oO0o0o.iterator();
            while (it.hasNext()) {
                ((InterfaceC4786O0oooO0ooo.oOooOoOooO) it.next()).mo8335O0O0oO0O0o(c4904oo00Ooo00O.f11387O0oOOO0oOO);
            }
        }
    }

    /* renamed from: oo0O0ǲoo0O0෯ǲ */
    public final void m9059oo0O0oo0O0() {
        this.f10780oOOoooOOoo.m17374oOoOoOoO();
        if (Thread.currentThread() != m9029o0oOOo0oOO().getThread()) {
            String strM17605Oo0o0Oo0o0 = AbstractC6462OooOoOooOo.m17605Oo0o0Oo0o0("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), m9029o0oOOo0oOO().getThread().getName());
            if (this.f10768o0Oooo0Ooo) {
                throw new IllegalStateException(strM17605Oo0o0Oo0o0);
            }
            AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("ExoPlayerImpl", strM17605Oo0o0Oo0o0, this.f10770o0o00o0o00 ? null : new IllegalStateException());
            this.f10770o0o00o0o00 = true;
        }
    }

    /* renamed from: ooO00ǒooO00Οǒ */
    public final void m9060ooO00ooO00(C4850o0OoOo0OoO.O000oO000o o000oO000o) {
        long jM9041oOO00oOO00;
        int i = this.f10740OoOooOoOoo - o000oO000o.f10849oOoOoOoO;
        this.f10740OoOooOoOoo = i;
        boolean z = true;
        if (o000oO000o.f10848oOOoooOOoo) {
            this.f10742Ooo00Ooo00 = o000oO000o.f10845O000oO000o;
            this.f10743Ooo0OOoo0O = true;
        }
        if (o000oO000o.f10846O00ooO00oo) {
            this.f10744Ooo0oOoo0o = o000oO000o.f10847O0O0oO0O0o;
        }
        if (i == 0) {
            AbstractC4930oooooooooo abstractC4930oooooooooo = o000oO000o.f10851oOooooOooo.f11393oOooOoOooO;
            if (!this.f10776o0oo0o0oo0.f11393oOooOoOooO.m9723OOo0OOo0() && abstractC4930oooooooooo.m9723OOo0OOo0()) {
                this.f10778o0ooo0oo = -1;
                this.f10779oO0O0oO0O0 = 0L;
                this.f10777o0ooOo0ooO = 0;
            }
            if (!abstractC4930oooooooooo.m9723OOo0OOo0()) {
                List listM9669Ooo00Ooo00 = ((C4915oo0ooo0o) abstractC4930oooooooooo).m9669Ooo00Ooo00();
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(listM9669Ooo00Ooo00.size() == this.f10722O0oOOO0oOO.size());
                for (int i2 = 0; i2 < listM9669Ooo00Ooo00.size(); i2++) {
                    ((O000oO000o) this.f10722O0oOOO0oOO.get(i2)).f10785oOooooOooo = (AbstractC4930oooooooooo) listM9669Ooo00Ooo00.get(i2);
                }
            }
            long j = -9223372036854775807L;
            if (this.f10743Ooo0OOoo0O) {
                if (o000oO000o.f10851oOooooOooo.f11394oOooooOooo.equals(this.f10776o0oo0o0oo0.f11394oOooooOooo) && o000oO000o.f10851oOooooOooo.f11391oOOoooOOoo == this.f10776o0oo0o0oo0.f11390O0ooO0oo) {
                    z = false;
                }
                if (z) {
                    if (abstractC4930oooooooooo.m9723OOo0OOo0() || o000oO000o.f10851oOooooOooo.f11394oOooooOooo.m2654oOooooOooo()) {
                        jM9041oOO00oOO00 = o000oO000o.f10851oOooooOooo.f11391oOOoooOOoo;
                    } else {
                        C4904oo00Ooo00O c4904oo00Ooo00O = o000oO000o.f10851oOooooOooo;
                        jM9041oOO00oOO00 = m9041oOO00oOO00(abstractC4930oooooooooo, c4904oo00Ooo00O.f11394oOooooOooo, c4904oo00Ooo00O.f11391oOOoooOOoo);
                    }
                    j = jM9041oOO00oOO00;
                }
            } else {
                z = false;
            }
            long j2 = j;
            this.f10743Ooo0OOoo0O = false;
            m9058oo00oo00(o000oO000o.f10851oOooooOooo, 1, this.f10744Ooo0oOoo0o, false, z, this.f10742Ooo00Ooo00, j2, -1, false);
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public void prepare() {
        m9059oo0O0oo0O0();
        boolean playWhenReady = getPlayWhenReady();
        int iM8265O0oOoO0oOo = this.f10734Oo0oOOo0oO.m8265O0oOoO0oOo(playWhenReady, 2);
        m9055oOoooOoo(playWhenReady, iM8265O0oOoO0oOo, m9016oO0O0oO0O0(playWhenReady, iM8265O0oOoO0oOo));
        C4904oo00Ooo00O c4904oo00Ooo00O = this.f10776o0oo0o0oo0;
        if (c4904oo00Ooo00O.f11377O000oO000o != 1) {
            return;
        }
        C4904oo00Ooo00O c4904oo00Ooo00OM9632O000oO000o = c4904oo00Ooo00O.m9632O000oO000o(null);
        C4904oo00Ooo00O c4904oo00Ooo00OM9634O0O0oO0O0o = c4904oo00Ooo00OM9632O000oO000o.m9634O0O0oO0O0o(c4904oo00Ooo00OM9632O000oO000o.f11393oOooOoOooO.m9723OOo0OOo0() ? 4 : 2);
        this.f10740OoOooOoOoo++;
        this.f10718O0o00O0o00.m9131o0OO0o0OO0();
        m9058oo00oo00(c4904oo00Ooo00OM9634O0O0oO0O0o, 1, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public void release() {
        AudioTrack audioTrack;
        AbstractC6447O0oo0O0oo0.m17407O00ooO00oo("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.7] [" + AbstractC6462OooOoOooOo.f17689O000oO000o + "] [" + AbstractC4853o0Oooo0Ooo.m9198oOooooOooo() + "]");
        m9059oo0O0oo0O0();
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 21 && (audioTrack = this.f10752o000oo000o) != null) {
            audioTrack.release();
            this.f10752o000oo000o = null;
        }
        this.f10733Oo0o0Oo0o0.m9509oOooooOooo(false);
        this.f10737OoO0OoO0.m9706O0O0oO0O0o();
        this.f10736OoO0oOoO0o.m8330oOooooOooo(false);
        this.f10735OoO0OOoO0O.m8334oOooooOooo(false);
        this.f10734Oo0oOOo0oO.m8258O0Oo0O0Oo0();
        if (!this.f10718O0o00O0o00.m9132o0OOOo0OOO()) {
            this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(10, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.OoO0ƊOoO0јƊ
                @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
                public final void invoke(Object obj) {
                    ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onPlayerError(ExoPlaybackException.m8248O0Oo0O0Oo0(new ExoTimeoutException(1), 1003));
                }
            });
        }
        this.f10719O0o0OO0o0O.m17398O0Oo0O0Oo0();
        this.f10716O0Oo0O0Oo0.removeCallbacksAndMessages(null);
        this.f10727OOOoOOOo.mo16928O000oO000o(this.f10726O0ooO0oo);
        C4904oo00Ooo00O c4904oo00Ooo00OM9634O0O0oO0O0o = this.f10776o0oo0o0oo0.m9634O0O0oO0O0o(1);
        this.f10776o0oo0o0oo0 = c4904oo00Ooo00OM9634O0O0oO0O0o;
        C4904oo00Ooo00O c4904oo00Ooo00OM9640oOooooOooo = c4904oo00Ooo00OM9634O0O0oO0O0o.m9640oOooooOooo(c4904oo00Ooo00OM9634O0O0oO0O0o.f11394oOooooOooo);
        this.f10776o0oo0o0oo0 = c4904oo00Ooo00OM9640oOooooOooo;
        c4904oo00Ooo00OM9640oOooooOooo.f11388O0oOoO0oOo = c4904oo00Ooo00OM9640oOooooOooo.f11390O0ooO0oo;
        this.f10776o0oo0o0oo0.f11389O0oo0O0oo0 = 0L;
        this.f10726O0ooO0oo.release();
        this.f10715O0OOoO0OOo.mo2318O00ooO00oo();
        m9044oOOO0oOOO0();
        Surface surface = this.f10757o00Oo00O;
        if (surface != null) {
            surface.release();
            this.f10757o00Oo00O = null;
        }
        if (this.f10772o0o0o0o0) {
            com.airbnb.lottie.O0ooO0oo.m6003oOooOoOooO(AbstractC6466oOooOoOooO.m17693O000oO000o(null));
            throw null;
        }
        this.f10767o0OoOo0OoO = p084OOoO0OOoO0.O00ooO00oo.f2242O00ooO00oo;
        this.f10771o0o0Oo0o0O = true;
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public void setPlayWhenReady(boolean z) {
        m9059oo0O0oo0O0();
        int iM8265O0oOoO0oOo = this.f10734Oo0oOOo0oO.m8265O0oOoO0oOo(z, getPlaybackState());
        m9055oOoooOoo(z, iM8265O0oOoO0oOo, m9016oO0O0oO0O0(z, iM8265O0oOoO0oOo));
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        m9059oo0O0oo0O0();
        if (surfaceView instanceof p184o00Oo00O.O0OOoO0OOo) {
            m9044oOOO0oOOO0();
            m9049oOOooOOo(surfaceView);
            m9046oOOOooOOOo(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                m9050oOo00oOo00(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            m9044oOOO0oOOO0();
            this.f10756o00Ooo00Oo = (SphericalGLSurfaceView) surfaceView;
            m9026o0o0Oo0o0O(this.f10732Oo0OoOo0Oo).m9664O0oO0O0oO0(10000).m9663O0o0oO0o0o(this.f10756o00Ooo00Oo).m9662O0o0OO0o0O();
            this.f10756o00Ooo00Oo.m10174oOOoooOOoo(this.f10731Oo0OOOo0OO);
            m9049oOOooOOo(this.f10756o00Ooo00Oo.getVideoSurface());
            m9046oOOOooOOOo(surfaceView.getHolder());
        }
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public void setVolume(float f) {
        m9059oo0O0oo0O0();
        final float fM17594O0oOOO0oOO = AbstractC6462OooOoOooOo.m17594O0oOOO0oOO(f, 0.0f, 1.0f);
        if (this.f10766o0Oo0o0Oo0 == fM17594O0oOOO0oOO) {
            return;
        }
        this.f10766o0Oo0o0Oo0 = fM17594O0oOOO0oOO;
        m9045oOOOOoOOOO();
        this.f10719O0o0OO0o0O.m17399O0OooO0Ooo(22, new C6445O0oOoO0oOo.oOooOoOooO() { // from class: com.google.android.exoplayer2.Ooo00ƕOoo00ชƕ
            @Override // p232o0ooo0oo.C6445O0oOoO0oOo.oOooOoOooO
            public final void invoke(Object obj) {
                ((InterfaceC4909oo0Ooo0O.oOOoooOOoo) obj).onVolumeChanged(fM17594O0oOOO0oOO);
            }
        });
    }

    @Override // com.google.android.exoplayer2.InterfaceC4909oo0Ooo0O
    public void stop() {
        m9059oo0O0oo0O0();
        m9051oOo0OoOo0O(false);
    }
}
