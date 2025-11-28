package com.google.android.exoplayer2.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.O0o00O0o00;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.drm.O0O0oO0O0o;
import com.google.android.exoplayer2.drm.oOoOoOoO;
import com.google.common.collect.AbstractC5192Oo0oOOo0oO;
import com.google.common.collect.AbstractC5219o00Ooo00Oo;
import com.google.common.collect.AbstractC5226o0O0oo0O0o;
import com.google.common.collect.Oo00oOo00o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p041O0oooO0ooo.O0ooO0oo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.OOo0OOo0;

/* loaded from: classes4.dex */
public class DefaultDrmSessionManager implements com.google.android.exoplayer2.drm.oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final InterfaceC4819O0OooO0Ooo f10372O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final HashMap f10373O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final boolean f10374O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final int[] f10375O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final boolean f10376O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final O00ooO00oo f10377O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final com.google.android.exoplayer2.upstream.O00ooO00oo f10378O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final O0O0oO0O0o f10379O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final long f10380O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final List f10381O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final Set f10382O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final Set f10383O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f10384O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public DefaultDrmSession f10385O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public com.google.android.exoplayer2.drm.O0O0oO0O0o f10386O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public DefaultDrmSession f10387OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public Looper f10388OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public Handler f10389OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public int f10390Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public byte[] f10391Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public C0933o0oO0o0oO0 f10392Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public volatile oOOoooOOoo f10393Oo0o0Oo0o0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final O0O0oO0O0o.oOoOoOoO f10394oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final UUID f10395oOoOoOoO;

    public static final class MissingSchemeDataException extends Exception {
        public MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$O000oŠO000o͗Š, reason: invalid class name */
    public class O000oO000o implements oOoOoOoO.InterfaceC4821oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f10397oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public DrmSession f10398oOoOoOoO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final InterfaceC4823oOooooOooo.oOooOoOooO f10399oOooooOooo;

        public O000oO000o(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo) {
            this.f10399oOooooOooo = oooooooooo;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public static /* synthetic */ void m8639oOoOoOoO(O000oO000o o000oO000o) {
            if (o000oO000o.f10397oOOoooOOoo) {
                return;
            }
            DrmSession drmSession = o000oO000o.f10398oOoOoOoO;
            if (drmSession != null) {
                drmSession.mo8599oOooOoOooO(o000oO000o.f10399oOooooOooo);
            }
            DefaultDrmSessionManager.this.f10382O0oOOO0oOO.remove(o000oO000o);
            o000oO000o.f10397oOOoooOOoo = true;
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public static /* synthetic */ void m8640oOooooOooo(O000oO000o o000oO000o, C4857o0o0o0o0 c4857o0o0o0o0) {
            if (DefaultDrmSessionManager.this.f10384O0oo0O0oo0 == 0 || o000oO000o.f10397oOOoooOOoo) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            o000oO000o.f10398oOoOoOoO = defaultDrmSessionManager.m8622O0oooO0ooo((Looper) AbstractC6466oOooOoOooO.m17693O000oO000o(defaultDrmSessionManager.f10388OOo0OOo0), o000oO000o.f10399oOooooOooo, c4857o0o0o0o0, false);
            DefaultDrmSessionManager.this.f10382O0oOOO0oOO.add(o000oO000o);
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void m8641oOOoooOOoo(final C4857o0o0o0o0 c4857o0o0o0o0) {
            ((Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(DefaultDrmSessionManager.this.f10389OOoOOOoO)).post(new Runnable() { // from class: O0oooȭO0oooжȭ.O0O0oŦO0O0oࢼŦ
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.O000oO000o.m8640oOooooOooo(this.f1094oOOoooOOoo, c4857o0o0o0o0);
                }
            });
        }

        @Override // com.google.android.exoplayer2.drm.oOoOoOoO.InterfaceC4821oOooooOooo
        public void release() {
            AbstractC6462OooOoOooOo.m17678ooO00ooO00((Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(DefaultDrmSessionManager.this.f10389OOoOOOoO), new Runnable() { // from class: O0oooȭO0oooжȭ.O0OOoŨO0OOoચŨ
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.O000oO000o.m8639oOoOoOoO(this.f1095oOOoooOOoo);
                }
            });
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$O00ooťO00ooӂť, reason: invalid class name */
    public class O00ooO00oo implements DefaultDrmSession.InterfaceC4813oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Set f10400oOooOoOooO = new HashSet();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public DefaultDrmSession f10401oOooooOooo;

        public O00ooO00oo(DefaultDrmSessionManager defaultDrmSessionManager) {
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.InterfaceC4813oOooOoOooO
        /* renamed from: oOooOęoOooOၑę */
        public void mo8603oOooOoOooO(DefaultDrmSession defaultDrmSession) {
            this.f10400oOooOoOooO.add(defaultDrmSession);
            if (this.f10401oOooooOooo != null) {
                return;
            }
            this.f10401oOooooOooo = defaultDrmSession;
            defaultDrmSession.m8595Oo0oOOo0oO();
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m8642oOooooOooo(DefaultDrmSession defaultDrmSession) {
            this.f10400oOooOoOooO.remove(defaultDrmSession);
            if (this.f10401oOooooOooo == defaultDrmSession) {
                this.f10401oOooooOooo = null;
                if (this.f10400oOooOoOooO.isEmpty()) {
                    return;
                }
                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) this.f10400oOooOoOooO.iterator().next();
                this.f10401oOooooOooo = defaultDrmSession2;
                defaultDrmSession2.m8595Oo0oOOo0oO();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.InterfaceC4813oOooOoOooO
        public void onProvisionCompleted() {
            this.f10401oOooooOooo = null;
            Oo00oOo00o oo00oOo00oM10879O0oO0O0oO0 = Oo00oOo00o.m10879O0oO0O0oO0(this.f10400oOooOoOooO);
            this.f10400oOooOoOooO.clear();
            AbstractC5226o0O0oo0O0o it = oo00oOo00oM10879O0oO0O0oO0.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m8590OOoOOOoO();
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.InterfaceC4813oOooOoOooO
        public void onProvisionError(Exception exc, boolean z) {
            this.f10401oOooooOooo = null;
            Oo00oOo00o oo00oOo00oM10879O0oO0O0oO0 = Oo00oOo00o.m10879O0oO0O0oO0(this.f10400oOooOoOooO);
            this.f10400oOooOoOooO.clear();
            AbstractC5226o0O0oo0O0o it = oo00oOo00oM10879O0oO0O0oO0.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).m8591Oo00oOo00o(exc, z);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public class O0O0oO0O0o implements DefaultDrmSession.InterfaceC4814oOooooOooo {
        public O0O0oO0O0o() {
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.InterfaceC4814oOooooOooo
        /* renamed from: oOooOęoOooOၑę */
        public void mo8604oOooOoOooO(final DefaultDrmSession defaultDrmSession, int i) {
            if (i == 1 && DefaultDrmSessionManager.this.f10384O0oo0O0oo0 > 0 && DefaultDrmSessionManager.this.f10380O0o0oO0o0o != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f10383O0oOoO0oOo.add(defaultDrmSession);
                ((Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(DefaultDrmSessionManager.this.f10389OOoOOOoO)).postAtTime(new Runnable() { // from class: O0oooȭO0oooжȭ.O0Oo0ũO0Oo0ಒũ
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.mo8599oOooOoOooO(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f10380O0o0oO0o0o);
            } else if (i == 0) {
                DefaultDrmSessionManager.this.f10381O0oO0O0oO0.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f10385O0oooO0ooo == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f10385O0oooO0ooo = null;
                }
                if (DefaultDrmSessionManager.this.f10387OOOoOOOo == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f10387OOOoOOOo = null;
                }
                DefaultDrmSessionManager.this.f10377O0OooO0Ooo.m8642oOooooOooo(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f10380O0o0oO0o0o != -9223372036854775807L) {
                    ((Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(DefaultDrmSessionManager.this.f10389OOoOOOoO)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f10383O0oOoO0oOo.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.m8631OoO0OoO0();
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.InterfaceC4814oOooooOooo
        /* renamed from: oOoooĚoOoooюĚ */
        public void mo8605oOooooOooo(DefaultDrmSession defaultDrmSession, int i) {
            if (DefaultDrmSessionManager.this.f10380O0o0oO0o0o != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f10383O0oOoO0oOo.remove(defaultDrmSession);
                ((Handler) AbstractC6466oOooOoOooO.m17693O000oO000o(DefaultDrmSessionManager.this.f10389OOoOOOoO)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo extends Handler {
        public oOOoooOOoo(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f10381O0oO0O0oO0) {
                if (defaultDrmSession.m8583O0oOOO0oOO(bArr)) {
                    defaultDrmSession.m8589OOo0OOo0(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements O0O0oO0O0o.InterfaceC4818oOooooOooo {
        public oOoOoOoO() {
        }

        @Override // com.google.android.exoplayer2.drm.O0O0oO0O0o.InterfaceC4818oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public void mo8644oOooOoOooO(com.google.android.exoplayer2.drm.O0O0oO0O0o o0O0oO0O0o, byte[] bArr, int i, int i2, byte[] bArr2) {
            ((oOOoooOOoo) AbstractC6466oOooOoOooO.m17693O000oO000o(DefaultDrmSessionManager.this.f10393Oo0o0Oo0o0)).obtainMessage(i, bArr).sendToTarget();
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSessionManager$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4816oOooooOooo {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public boolean f10406O00ooO00oo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f10409oOOoooOOoo;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final HashMap f10411oOooOoOooO = new HashMap();

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public UUID f10412oOooooOooo = O0o00O0o00.f9954oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public O0O0oO0O0o.oOoOoOoO f10410oOoOoOoO = O0OOoO0OOo.f10428oOOoooOOoo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public com.google.android.exoplayer2.upstream.O00ooO00oo f10407O0O0oO0O0o = new com.google.android.exoplayer2.upstream.oOOoooOOoo();

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int[] f10405O000oO000o = new int[0];

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public long f10408O0OOoO0OOo = 300000;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public C4816oOooooOooo m8645O000oO000o(UUID uuid, O0O0oO0O0o.oOoOoOoO oooooooo) {
            this.f10412oOooooOooo = (UUID) AbstractC6466oOooOoOooO.m17693O000oO000o(uuid);
            this.f10410oOoOoOoO = (O0O0oO0O0o.oOoOoOoO) AbstractC6466oOooOoOooO.m17693O000oO000o(oooooooo);
            return this;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public C4816oOooooOooo m8646oOOoooOOoo(int... iArr) {
            for (int i : iArr) {
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                AbstractC6466oOooOoOooO.m17701oOooOoOooO(z);
            }
            this.f10405O000oO000o = (int[]) iArr.clone();
            return this;
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public C4816oOooooOooo m8647oOoOoOoO(boolean z) {
            this.f10406O00ooO00oo = z;
            return this;
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public DefaultDrmSessionManager m8648oOooOoOooO(InterfaceC4819O0OooO0Ooo interfaceC4819O0OooO0Ooo) {
            return new DefaultDrmSessionManager(this.f10412oOooooOooo, this.f10410oOoOoOoO, interfaceC4819O0OooO0Ooo, this.f10411oOooOoOooO, this.f10409oOOoooOOoo, this.f10405O000oO000o, this.f10406O00ooO00oo, this.f10407O0O0oO0O0o, this.f10408O0OOoO0OOo);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public C4816oOooooOooo m8649oOooooOooo(boolean z) {
            this.f10409oOOoooOOoo = z;
            return this;
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static boolean m8620OOOoOOOo(DrmSession drmSession) {
        if (drmSession.getState() == 1) {
            return AbstractC6462OooOoOooOo.f17702oOooOoOooO < 19 || (((DrmSession.DrmSessionException) AbstractC6466oOooOoOooO.m17693O000oO000o(drmSession.getError())).getCause() instanceof ResourceBusyException);
        }
        return false;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static List m8621Oo0OOOo0OO(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.f10415O0O0oO0O0o);
        for (int i = 0; i < drmInitData.f10415O0O0oO0O0o; i++) {
            DrmInitData.SchemeData schemeDataM8650O000oO000o = drmInitData.m8650O000oO000o(i);
            if ((schemeDataM8650O000oO000o.m8653oOoOoOoO(uuid) || (O0o00O0o00.f9955oOoOoOoO.equals(uuid) && schemeDataM8650O000oO000o.m8653oOoOoOoO(O0o00O0o00.f9957oOooooOooo))) && (schemeDataM8650O000oO000o.f10420O0OOoO0OOo != null || z)) {
                arrayList.add(schemeDataM8650O000oO000o);
            }
        }
        return arrayList;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public final DrmSession m8622O0oooO0ooo(Looper looper, InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0, boolean z) {
        List listM8621Oo0OOOo0OO;
        m8628Oo0oOOo0oO(looper);
        DrmInitData drmInitData = c4857o0o0o0o0.f10924O0ooO0oo;
        if (drmInitData == null) {
            return m8627Oo0o0Oo0o0(OOo0OOo0.m17426O00ooO00oo(c4857o0o0o0o0.f10920O0oOOO0oOO), z);
        }
        DefaultDrmSession defaultDrmSession = null;
        byte b = 0;
        if (this.f10391Oo0OOOo0OO == null) {
            listM8621Oo0OOOo0OO = m8621Oo0OOOo0OO((DrmInitData) AbstractC6466oOooOoOooO.m17693O000oO000o(drmInitData), this.f10395oOoOoOoO, false);
            if (listM8621Oo0OOOo0OO.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f10395oOoOoOoO);
                AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (oooooooooo != null) {
                    oooooooooo.m8707O0o0OO0o0O(missingSchemeDataException);
                }
                return new com.google.android.exoplayer2.drm.O00ooO00oo(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listM8621Oo0OOOo0OO = null;
        }
        if (this.f10374O0O0oO0O0o) {
            Iterator it = this.f10381O0oO0O0oO0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) it.next();
                if (AbstractC6462OooOoOooOo.m17674oOoOoOoO(defaultDrmSession2.f10362oOooOoOooO, listM8621Oo0OOOo0OO)) {
                    defaultDrmSession = defaultDrmSession2;
                    break;
                }
            }
        } else {
            defaultDrmSession = this.f10387OOOoOOOo;
        }
        if (defaultDrmSession != null) {
            defaultDrmSession.mo8598oOoOoOoO(oooooooooo);
            return defaultDrmSession;
        }
        DefaultDrmSession defaultDrmSessionM8625Oo00oOo00o = m8625Oo00oOo00o(listM8621Oo0OOOo0OO, false, oooooooooo, z);
        if (!this.f10374O0O0oO0O0o) {
            this.f10387OOOoOOOo = defaultDrmSessionM8625Oo00oOo00o;
        }
        this.f10381O0oO0O0oO0.add(defaultDrmSessionM8625Oo00oOo00o);
        return defaultDrmSessionM8625Oo00oOo00o;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public final boolean m8623OOo0OOo0(DrmInitData drmInitData) {
        if (this.f10391Oo0OOOo0OO != null) {
            return true;
        }
        if (m8621Oo0OOOo0OO(drmInitData, this.f10395oOoOoOoO, true).isEmpty()) {
            if (drmInitData.f10415O0O0oO0O0o != 1 || !drmInitData.m8650O000oO000o(0).m8653oOoOoOoO(O0o00O0o00.f9957oOooooOooo)) {
                return false;
            }
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f10395oOoOoOoO);
        }
        String str = drmInitData.f10414O00ooO00oo;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final DefaultDrmSession m8624OOoOOOoO(List list, boolean z, InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10386O0ooO0oo);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f10395oOoOoOoO, this.f10386O0ooO0oo, this.f10377O0OooO0Ooo, this.f10379O0o0OO0o0O, list, this.f10390Oo00oOo00o, this.f10376O0Oo0O0Oo0 | z, z, this.f10391Oo0OOOo0OO, this.f10373O00ooO00oo, this.f10372O000oO000o, (Looper) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10388OOo0OOo0), this.f10378O0o00O0o00, (C0933o0oO0o0oO0) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10392Oo0OoOo0Oo));
        defaultDrmSession.mo8598oOoOoOoO(oooooooooo);
        if (this.f10380O0o0oO0o0o != -9223372036854775807L) {
            defaultDrmSession.mo8598oOoOoOoO(null);
        }
        return defaultDrmSession;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final DefaultDrmSession m8625Oo00oOo00o(List list, boolean z, InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo, boolean z2) {
        DefaultDrmSession defaultDrmSessionM8624OOoOOOoO = m8624OOoOOOoO(list, z, oooooooooo);
        if (m8620OOOoOOOo(defaultDrmSessionM8624OOoOOOoO) && !this.f10383O0oOoO0oOo.isEmpty()) {
            m8630OoO0oOoO0o();
            m8634OoOoOoOo(defaultDrmSessionM8624OOoOOOoO, oooooooooo);
            defaultDrmSessionM8624OOoOOOoO = m8624OOoOOOoO(list, z, oooooooooo);
        }
        if (!m8620OOOoOOOo(defaultDrmSessionM8624OOoOOOoO) || !z2 || this.f10382O0oOOO0oOO.isEmpty()) {
            return defaultDrmSessionM8624OOoOOOoO;
        }
        m8629OoO0OOoO0O();
        if (!this.f10383O0oOoO0oOo.isEmpty()) {
            m8630OoO0oOoO0o();
        }
        m8634OoOoOoOo(defaultDrmSessionM8624OOoOOOoO, oooooooooo);
        return m8624OOoOOOoO(list, z, oooooooooo);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public final synchronized void m8626Oo0OoOo0Oo(Looper looper) {
        try {
            Looper looper2 = this.f10388OOo0OOo0;
            if (looper2 == null) {
                this.f10388OOo0OOo0 = looper;
                this.f10389OOoOOOoO = new Handler(looper);
            } else {
                AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(looper2 == looper);
                AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10389OOoOOOoO);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final DrmSession m8627Oo0o0Oo0o0(int i, boolean z) {
        com.google.android.exoplayer2.drm.O0O0oO0O0o o0O0oO0O0o = (com.google.android.exoplayer2.drm.O0O0oO0O0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10386O0ooO0oo);
        if ((o0O0oO0O0o.getCryptoType() == 2 && O0ooO0oo.f1111oOOoooOOoo) || AbstractC6462OooOoOooOo.m17648o0oo0o0oo0(this.f10375O0OOoO0OOo, i) == -1 || o0O0oO0O0o.getCryptoType() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f10385O0oooO0ooo;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionM8625Oo00oOo00o = m8625Oo00oOo00o(Oo00oOo00o.m10882O0oooO0ooo(), true, null, z);
            this.f10381O0oO0O0oO0.add(defaultDrmSessionM8625Oo00oOo00o);
            this.f10385O0oooO0ooo = defaultDrmSessionM8625Oo00oOo00o;
        } else {
            defaultDrmSession.mo8598oOoOoOoO(null);
        }
        return this.f10385O0oooO0ooo;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final void m8628Oo0oOOo0oO(Looper looper) {
        if (this.f10393Oo0o0Oo0o0 == null) {
            this.f10393Oo0o0Oo0o0 = new oOOoooOOoo(looper);
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public final void m8629OoO0OOoO0O() {
        AbstractC5226o0O0oo0O0o it = AbstractC5192Oo0oOOo0oO.m10947O0o0OO0o0O(this.f10382O0oOOO0oOO).iterator();
        while (it.hasNext()) {
            ((O000oO000o) it.next()).release();
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final void m8630OoO0oOoO0o() {
        AbstractC5226o0O0oo0O0o it = AbstractC5192Oo0oOOo0oO.m10947O0o0OO0o0O(this.f10383O0oOoO0oOo).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).mo8599oOooOoOooO(null);
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final void m8631OoO0OoO0() {
        if (this.f10386O0ooO0oo != null && this.f10384O0oo0O0oo0 == 0 && this.f10381O0oO0O0oO0.isEmpty() && this.f10382O0oOOO0oOO.isEmpty()) {
            ((com.google.android.exoplayer2.drm.O0O0oO0O0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10386O0ooO0oo)).release();
            this.f10386O0ooO0oo = null;
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public void m8632OoOO0OoOO0(int i, byte[] bArr) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f10381O0oO0O0oO0.isEmpty());
        if (i == 1 || i == 3) {
            AbstractC6466oOooOoOooO.m17693O000oO000o(bArr);
        }
        this.f10390Oo00oOo00o = i;
        this.f10391Oo0OOOo0OO = bArr;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public final void m8633OoOoOOoOoO(boolean z) {
        if (z && this.f10388OOo0OOo0 == null) {
            AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10388OOo0OOo0)).getThread()) {
            AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f10388OOo0OOo0.getThread().getName(), new IllegalStateException());
        }
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public final void m8634OoOoOoOo(DrmSession drmSession, InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo) {
        drmSession.mo8599oOooOoOooO(oooooooooo);
        if (this.f10380O0o0oO0o0o != -9223372036854775807L) {
            drmSession.mo8599oOooOoOooO(null);
        }
    }

    @Override // com.google.android.exoplayer2.drm.oOoOoOoO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int mo8635oOOoooOOoo(C4857o0o0o0o0 c4857o0o0o0o0) {
        m8633OoOoOOoOoO(false);
        int cryptoType = ((com.google.android.exoplayer2.drm.O0O0oO0O0o) AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10386O0ooO0oo)).getCryptoType();
        DrmInitData drmInitData = c4857o0o0o0o0.f10924O0ooO0oo;
        if (drmInitData == null) {
            if (AbstractC6462OooOoOooOo.m17648o0oo0o0oo0(this.f10375O0OOoO0OOo, OOo0OOo0.m17426O00ooO00oo(c4857o0o0o0o0.f10920O0oOOO0oOO)) == -1) {
                return 0;
            }
        } else if (!m8623OOo0OOo0(drmInitData)) {
            return 1;
        }
        return cryptoType;
    }

    @Override // com.google.android.exoplayer2.drm.oOoOoOoO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public oOoOoOoO.InterfaceC4821oOooooOooo mo8636oOoOoOoO(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0) {
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f10384O0oo0O0oo0 > 0);
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f10388OOo0OOo0);
        O000oO000o o000oO000o = new O000oO000o(oooooooooo);
        o000oO000o.m8641oOOoooOOoo(c4857o0o0o0o0);
        return o000oO000o;
    }

    @Override // com.google.android.exoplayer2.drm.oOoOoOoO
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void mo8637oOooOoOooO(Looper looper, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
        m8626Oo0OoOo0Oo(looper);
        this.f10392Oo0OoOo0Oo = c0933o0oO0o0oO0;
    }

    @Override // com.google.android.exoplayer2.drm.oOoOoOoO
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public DrmSession mo8638oOooooOooo(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo, C4857o0o0o0o0 c4857o0o0o0o0) {
        m8633OoOoOOoOoO(false);
        AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f10384O0oo0O0oo0 > 0);
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f10388OOo0OOo0);
        return m8622O0oooO0ooo(this.f10388OOo0OOo0, oooooooooo, c4857o0o0o0o0, true);
    }

    @Override // com.google.android.exoplayer2.drm.oOoOoOoO
    public final void prepare() {
        m8633OoOoOOoOoO(true);
        int i = this.f10384O0oo0O0oo0;
        this.f10384O0oo0O0oo0 = i + 1;
        if (i != 0) {
            return;
        }
        if (this.f10386O0ooO0oo == null) {
            com.google.android.exoplayer2.drm.O0O0oO0O0o o0O0oO0O0oAcquireExoMediaDrm = this.f10394oOOoooOOoo.acquireExoMediaDrm(this.f10395oOoOoOoO);
            this.f10386O0ooO0oo = o0O0oO0O0oAcquireExoMediaDrm;
            o0O0oO0O0oAcquireExoMediaDrm.mo8660oOooooOooo(new oOoOoOoO());
        } else if (this.f10380O0o0oO0o0o != -9223372036854775807L) {
            for (int i2 = 0; i2 < this.f10381O0oO0O0oO0.size(); i2++) {
                ((DefaultDrmSession) this.f10381O0oO0O0oO0.get(i2)).mo8598oOoOoOoO(null);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.oOoOoOoO
    public final void release() {
        m8633OoOoOOoOoO(true);
        int i = this.f10384O0oo0O0oo0 - 1;
        this.f10384O0oo0O0oo0 = i;
        if (i != 0) {
            return;
        }
        if (this.f10380O0o0oO0o0o != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f10381O0oO0O0oO0);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((DefaultDrmSession) arrayList.get(i2)).mo8599oOooOoOooO(null);
            }
        }
        m8629OoO0OOoO0O();
        m8631OoO0OoO0();
    }

    public DefaultDrmSessionManager(UUID uuid, O0O0oO0O0o.oOoOoOoO oooooooo, InterfaceC4819O0OooO0Ooo interfaceC4819O0OooO0Ooo, HashMap map, boolean z, int[] iArr, boolean z2, com.google.android.exoplayer2.upstream.O00ooO00oo o00ooO00oo, long j) {
        AbstractC6466oOooOoOooO.m17693O000oO000o(uuid);
        AbstractC6466oOooOoOooO.m17702oOooooOooo(!O0o00O0o00.f9957oOooooOooo.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f10395oOoOoOoO = uuid;
        this.f10394oOOoooOOoo = oooooooo;
        this.f10372O000oO000o = interfaceC4819O0OooO0Ooo;
        this.f10373O00ooO00oo = map;
        this.f10374O0O0oO0O0o = z;
        this.f10375O0OOoO0OOo = iArr;
        this.f10376O0Oo0O0Oo0 = z2;
        this.f10378O0o00O0o00 = o00ooO00oo;
        this.f10377O0OooO0Ooo = new O00ooO00oo(this);
        this.f10379O0o0OO0o0O = new O0O0oO0O0o();
        this.f10390Oo00oOo00o = 0;
        this.f10381O0oO0O0oO0 = new ArrayList();
        this.f10382O0oOOO0oOO = AbstractC5219o00Ooo00Oo.m11085O0OOoO0OOo();
        this.f10383O0oOoO0oOo = AbstractC5219o00Ooo00Oo.m11085O0OOoO0OOo();
        this.f10380O0o0oO0o0o = j;
    }
}
