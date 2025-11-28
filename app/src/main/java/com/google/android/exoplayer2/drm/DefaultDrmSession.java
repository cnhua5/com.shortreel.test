package com.google.android.exoplayer2.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.O0o00O0o00;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.InterfaceC4823oOooooOooo;
import com.google.android.exoplayer2.drm.O0O0oO0O0o;
import com.google.android.exoplayer2.upstream.O00ooO00oo;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p027O0o0O0o0.C0933o0oO0o0oO0;
import p039O0ooOO0ooO.InterfaceC0972oOooooOooo;
import p041O0oooO0ooo.OOo0OOo0;
import p120Oo0oOo0o.C1201O0oO0O0oO0;
import p120Oo0oOo0o.C1202O0oOOO0oOO;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6439O0OooO0Ooo;
import p232o0ooo0oo.O0Oo0O0Oo0;

/* loaded from: classes4.dex */
public class DefaultDrmSession implements DrmSession {

    /* renamed from: O000oŠO000o͗Š */
    public final int f10339O000oO000o;

    /* renamed from: O00ooťO00ooӂť */
    public final boolean f10340O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final boolean f10341O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final HashMap f10342O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final C6439O0OooO0Ooo f10343O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū */
    public final O00ooO00oo f10344O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final C0933o0oO0o0oO0 f10345O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final InterfaceC4819O0OooO0Ooo f10346O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů */
    public final UUID f10347O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű */
    public final Looper f10348O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public final O000oO000o f10349O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų */
    public int f10350O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public int f10351O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ */
    public oOoOoOoO f10352O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ */
    public HandlerThread f10353O0ooO0oo;

    /* renamed from: OOOoźOOOoօź */
    public InterfaceC0972oOooooOooo f10354OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż */
    public DrmSession.DrmSessionException f10355OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ */
    public byte[] f10356OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ */
    public byte[] f10357Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public O0O0oO0O0o.C4817oOooOoOooO f10358Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public O0O0oO0O0o.oOOoooOOoo f10359Oo0OoOo0Oo;

    /* renamed from: oOOooşoOOooವş */
    public final InterfaceC4814oOooooOooo f10360oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final InterfaceC4813oOooOoOooO f10361oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public final List f10362oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final O0O0oO0O0o f10363oOooooOooo;

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSession$O000oŠO000o͗Š */
    public class O000oO000o extends Handler {
        public O000oO000o(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                DefaultDrmSession.this.m8592Oo0OOOo0OO(obj, obj2);
            } else {
                if (i != 1) {
                    return;
                }
                DefaultDrmSession.this.m8587O0ooO0oo(obj, obj2);
            }
        }
    }

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th) {
            super(th);
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSession$oOOooşoOOooವş */
    public static final class oOOoooOOoo {

        /* renamed from: O000oŠO000o͗Š */
        public int f10365O000oO000o;

        /* renamed from: oOOooşoOOooವş */
        public final Object f10366oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş */
        public final long f10367oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę */
        public final long f10368oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ */
        public final boolean f10369oOooooOooo;

        public oOOoooOOoo(long j, boolean z, long j2, Object obj) {
            this.f10368oOooOoOooO = j;
            this.f10369oOooooOooo = z;
            this.f10367oOoOoOoO = j2;
            this.f10366oOOoooOOoo = obj;
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSession$oOoOŞoOoO๓Ş */
    public class oOoOoOoO extends Handler {

        /* renamed from: oOooOęoOooOၑę */
        public boolean f10370oOooOoOooO;

        public oOoOoOoO(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Throwable thMo8686oOooooOooo;
            oOOoooOOoo oooooooooo = (oOOoooOOoo) message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    thMo8686oOooooOooo = DefaultDrmSession.this.f10346O0o0OO0o0O.mo8686oOooooOooo(DefaultDrmSession.this.f10347O0o0oO0o0o, (O0O0oO0O0o.oOOoooOOoo) oooooooooo.f10366oOOoooOOoo);
                } else {
                    if (i != 1) {
                        throw new RuntimeException();
                    }
                    thMo8686oOooooOooo = DefaultDrmSession.this.f10346O0o0OO0o0O.mo8685oOooOoOooO(DefaultDrmSession.this.f10347O0o0oO0o0o, (O0O0oO0O0o.C4817oOooOoOooO) oooooooooo.f10366oOOoooOOoo);
                }
            } catch (MediaDrmCallbackException e) {
                boolean zM8601oOooOoOooO = m8601oOooOoOooO(message, e);
                thMo8686oOooooOooo = e;
                if (zM8601oOooOoOooO) {
                    return;
                }
            } catch (Exception e2) {
                AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                thMo8686oOooooOooo = e2;
            }
            DefaultDrmSession.this.f10344O0OooO0Ooo.onLoadTaskConcluded(oooooooooo.f10368oOooOoOooO);
            synchronized (this) {
                try {
                    if (!this.f10370oOooOoOooO) {
                        DefaultDrmSession.this.f10349O0oOOO0oOO.obtainMessage(message.what, Pair.create(oooooooooo.f10366oOOoooOOoo, thMo8686oOooooOooo)).sendToTarget();
                    }
                } finally {
                }
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş */
        public synchronized void m8600oOoOoOoO() {
            removeCallbacksAndMessages(null);
            this.f10370oOooOoOooO = true;
        }

        /* renamed from: oOooOęoOooOၑę */
        public final boolean m8601oOooOoOooO(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            oOOoooOOoo oooooooooo = (oOOoooOOoo) message.obj;
            if (!oooooooooo.f10369oOooooOooo) {
                return false;
            }
            int i = oooooooooo.f10365O000oO000o + 1;
            oooooooooo.f10365O000oO000o = i;
            if (i > DefaultDrmSession.this.f10344O0OooO0Ooo.getMinimumLoadableRetryCount(3)) {
                return false;
            }
            long jMo10055oOooOoOooO = DefaultDrmSession.this.f10344O0OooO0Ooo.mo10055oOooOoOooO(new O00ooO00oo.oOooOoOooO(new C1201O0oO0O0oO0(oooooooooo.f10368oOooOoOooO, mediaDrmCallbackException.dataSpec, mediaDrmCallbackException.uriAfterRedirects, mediaDrmCallbackException.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - oooooooooo.f10367oOoOoOoO, mediaDrmCallbackException.bytesLoaded), new C1202O0oOOO0oOO(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), oooooooooo.f10365O000oO000o));
            if (jMo10055oOooOoOooO == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f10370oOooOoOooO) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo10055oOooOoOooO);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: oOoooĚoOoooюĚ */
        public void m8602oOooooOooo(int i, Object obj, boolean z) {
            obtainMessage(i, new oOOoooOOoo(C1201O0oO0O0oO0.m2652oOooOoOooO(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSession$oOooOęoOooOၑę */
    public interface InterfaceC4813oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę */
        void mo8603oOooOoOooO(DefaultDrmSession defaultDrmSession);

        void onProvisionCompleted();

        void onProvisionError(Exception exc, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.drm.DefaultDrmSession$oOoooĚoOoooюĚ */
    public interface InterfaceC4814oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        void mo8604oOooOoOooO(DefaultDrmSession defaultDrmSession, int i);

        /* renamed from: oOoooĚoOoooюĚ */
        void mo8605oOooooOooo(DefaultDrmSession defaultDrmSession, int i);
    }

    public DefaultDrmSession(UUID uuid, O0O0oO0O0o o0O0oO0O0o, InterfaceC4813oOooOoOooO interfaceC4813oOooOoOooO, InterfaceC4814oOooooOooo interfaceC4814oOooooOooo, List list, int i, boolean z, boolean z2, byte[] bArr, HashMap map, InterfaceC4819O0OooO0Ooo interfaceC4819O0OooO0Ooo, Looper looper, O00ooO00oo o00ooO00oo, C0933o0oO0o0oO0 c0933o0oO0o0oO0) {
        if (i == 1 || i == 3) {
            AbstractC6466oOooOoOooO.m17693O000oO000o(bArr);
        }
        this.f10347O0o0oO0o0o = uuid;
        this.f10361oOoOoOoO = interfaceC4813oOooOoOooO;
        this.f10360oOOoooOOoo = interfaceC4814oOooooOooo;
        this.f10363oOooooOooo = o0O0oO0O0o;
        this.f10339O000oO000o = i;
        this.f10340O00ooO00oo = z;
        this.f10341O0O0oO0O0o = z2;
        if (bArr != null) {
            this.f10357Oo00oOo00o = bArr;
            this.f10362oOooOoOooO = null;
        } else {
            this.f10362oOooOoOooO = Collections.unmodifiableList((List) AbstractC6466oOooOoOooO.m17693O000oO000o(list));
        }
        this.f10342O0OOoO0OOo = map;
        this.f10346O0o0OO0o0O = interfaceC4819O0OooO0Ooo;
        this.f10343O0Oo0O0Oo0 = new C6439O0OooO0Ooo();
        this.f10344O0OooO0Ooo = o00ooO00oo;
        this.f10345O0o00O0o00 = c0933o0oO0o0oO0;
        this.f10350O0oOoO0oOo = 2;
        this.f10348O0oO0O0oO0 = looper;
        this.f10349O0oOOO0oOO = new O000oO000o(looper);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final void m8580O0o0OO0o0O(O0Oo0O0Oo0 o0Oo0O0Oo0) {
        Iterator it = this.f10343O0Oo0O0Oo0.elementSet().iterator();
        while (it.hasNext()) {
            o0Oo0O0Oo0.accept((InterfaceC4823oOooooOooo.oOooOoOooO) it.next());
        }
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public final void m8581O0o0oO0o0o(boolean z) {
        if (this.f10341O0O0oO0O0o) {
            return;
        }
        byte[] bArr = (byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10356OOoOOOoO);
        int i = this.f10339O000oO000o;
        if (i != 0 && i != 1) {
            if (i == 2) {
                if (this.f10357Oo00oOo00o == null || m8597OoO0OoO0()) {
                    m8594Oo0o0Oo0o0(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i != 3) {
                return;
            }
            AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10357Oo00oOo00o);
            AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10356OOoOOOoO);
            m8594Oo0o0Oo0o0(this.f10357Oo00oOo00o, 3, z);
            return;
        }
        if (this.f10357Oo00oOo00o == null) {
            m8594Oo0o0Oo0o0(bArr, 1, z);
            return;
        }
        if (this.f10350O0oOoO0oOo == 4 || m8597OoO0OoO0()) {
            long jM8582O0oO0O0oO0 = m8582O0oO0O0oO0();
            if (this.f10339O000oO000o != 0 || jM8582O0oO0O0oO0 > 60) {
                if (jM8582O0oO0O0oO0 <= 0) {
                    m8585O0oo0O0oo0(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f10350O0oOoO0oOo = 4;
                    m8580O0o0OO0o0O(new O0Oo0O0Oo0() { // from class: O0oooȭO0oooжȭ.oOoOŞoOoO๓Ş
                        @Override // p232o0ooo0oo.O0Oo0O0Oo0
                        public final void accept(Object obj) {
                            ((InterfaceC4823oOooooOooo.oOooOoOooO) obj).m8705O0OooO0Ooo();
                        }
                    });
                    return;
                }
            }
            AbstractC6447O0oo0O0oo0.m17415oOooooOooo("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jM8582O0oO0O0oO0);
            m8594Oo0o0Oo0o0(bArr, 2, z);
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public final long m8582O0oO0O0oO0() {
        if (!O0o00O0o00.f9954oOOoooOOoo.equals(this.f10347O0o0oO0o0o)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) AbstractC6466oOooOoOooO.m17693O000oO000o(OOo0OOo0.m913oOooooOooo(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public boolean m8583O0oOOO0oOO(byte[] bArr) {
        m8596OoO0oOoO0o();
        return Arrays.equals(this.f10356OOoOOOoO, bArr);
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public final boolean m8584O0oOoO0oOo() {
        int i = this.f10350O0oOoO0oOo;
        return i == 3 || i == 4;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public final void m8585O0oo0O0oo0(final Exception exc, int i) {
        this.f10355OOo0OOo0 = new DrmSession.DrmSessionException(exc, com.google.android.exoplayer2.drm.oOOoooOOoo.m8687oOooOoOooO(exc, i));
        AbstractC6447O0oo0O0oo0.m17412oOOoooOOoo("DefaultDrmSession", "DRM session error", exc);
        m8580O0o0OO0o0O(new O0Oo0O0Oo0() { // from class: O0oooȭO0oooжȭ.oOOooşoOOooವş
            @Override // p232o0ooo0oo.O0Oo0O0Oo0
            public final void accept(Object obj) {
                ((InterfaceC4823oOooooOooo.oOooOoOooO) obj).m8707O0o0OO0o0O(exc);
            }
        });
        if (this.f10350O0oOoO0oOo != 4) {
            this.f10350O0oOoO0oOo = 1;
        }
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public final void m8586O0oooO0ooo(Exception exc, boolean z) {
        if (exc instanceof NotProvisionedException) {
            this.f10361oOoOoOoO.mo8603oOooOoOooO(this);
        } else {
            m8585O0oo0O0oo0(exc, z ? 1 : 2);
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public final void m8587O0ooO0oo(Object obj, Object obj2) {
        if (obj == this.f10358Oo0OOOo0OO && m8584O0oOoO0oOo()) {
            this.f10358Oo0OOOo0OO = null;
            if (obj2 instanceof Exception) {
                m8586O0oooO0ooo((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f10339O000oO000o == 3) {
                    this.f10363oOooooOooo.provideKeyResponse((byte[]) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10357Oo00oOo00o), bArr);
                    m8580O0o0OO0o0O(new O0Oo0O0Oo0() { // from class: O0oooȭO0oooжȭ.O000oŠO000o͗Š
                        @Override // p232o0ooo0oo.O0Oo0O0Oo0
                        public final void accept(Object obj3) {
                            ((InterfaceC4823oOooooOooo.oOooOoOooO) obj3).m8704O0Oo0O0Oo0();
                        }
                    });
                    return;
                }
                byte[] bArrProvideKeyResponse = this.f10363oOooooOooo.provideKeyResponse(this.f10356OOoOOOoO, bArr);
                int i = this.f10339O000oO000o;
                if ((i == 2 || (i == 0 && this.f10357Oo00oOo00o != null)) && bArrProvideKeyResponse != null && bArrProvideKeyResponse.length != 0) {
                    this.f10357Oo00oOo00o = bArrProvideKeyResponse;
                }
                this.f10350O0oOoO0oOo = 4;
                m8580O0o0OO0o0O(new O0Oo0O0Oo0() { // from class: O0oooȭO0oooжȭ.O00ooťO00ooӂť
                    @Override // p232o0ooo0oo.O0Oo0O0Oo0
                    public final void accept(Object obj3) {
                        ((InterfaceC4823oOooooOooo.oOooOoOooO) obj3).m8703O0OOoO0OOo();
                    }
                });
            } catch (Exception e) {
                m8586O0oooO0ooo(e, true);
            }
        }
    }

    /* renamed from: OOOoźOOOoօź */
    public final void m8588OOOoOOOo() {
        if (this.f10339O000oO000o == 0 && this.f10350O0oOoO0oOo == 4) {
            AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10356OOoOOOoO);
            m8581O0o0oO0o0o(false);
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public void m8589OOo0OOo0(int i) {
        if (i != 2) {
            return;
        }
        m8588OOOoOOOo();
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public void m8590OOoOOOoO() {
        if (m8593Oo0OoOo0Oo()) {
            m8581O0o0oO0o0o(true);
        }
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public void m8591Oo00oOo00o(Exception exc, boolean z) {
        m8585O0oo0O0oo0(exc, z ? 1 : 3);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public final void m8592Oo0OOOo0OO(Object obj, Object obj2) {
        if (obj == this.f10359Oo0OoOo0Oo) {
            if (this.f10350O0oOoO0oOo == 2 || m8584O0oOoO0oOo()) {
                this.f10359Oo0OoOo0Oo = null;
                if (obj2 instanceof Exception) {
                    this.f10361oOoOoOoO.onProvisionError((Exception) obj2, false);
                    return;
                }
                try {
                    this.f10363oOooooOooo.provideProvisionResponse((byte[]) obj2);
                    this.f10361oOoOoOoO.onProvisionCompleted();
                } catch (Exception e) {
                    this.f10361oOoOoOoO.onProvisionError(e, true);
                }
            }
        }
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public final boolean m8593Oo0OoOo0Oo() {
        if (m8584O0oOoO0oOo()) {
            return true;
        }
        try {
            byte[] bArrOpenSession = this.f10363oOooooOooo.openSession();
            this.f10356OOoOOOoO = bArrOpenSession;
            this.f10363oOooooOooo.mo8661oOooOoOooO(bArrOpenSession, this.f10345O0o00O0o00);
            this.f10354OOOoOOOo = this.f10363oOooooOooo.createCryptoConfig(this.f10356OOoOOOoO);
            final int i = 3;
            this.f10350O0oOoO0oOo = 3;
            m8580O0o0OO0o0O(new O0Oo0O0Oo0() { // from class: O0oooȭO0oooжȭ.oOoooĚoOoooюĚ
                @Override // p232o0ooo0oo.O0Oo0O0Oo0
                public final void accept(Object obj) {
                    ((InterfaceC4823oOooooOooo.oOooOoOooO) obj).m8706O0o00O0o00(i);
                }
            });
            AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10356OOoOOOoO);
            return true;
        } catch (NotProvisionedException unused) {
            this.f10361oOoOoOoO.mo8603oOooOoOooO(this);
            return false;
        } catch (Exception e) {
            m8585O0oo0O0oo0(e, 1);
            return false;
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ */
    public final void m8594Oo0o0Oo0o0(byte[] bArr, int i, boolean z) {
        try {
            this.f10358Oo0OOOo0OO = this.f10363oOooooOooo.getKeyRequest(bArr, this.f10362oOooOoOooO, i, this.f10342O0OOoO0OOo);
            ((oOoOoOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10352O0oooO0ooo)).m8602oOooooOooo(1, AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10358Oo0OOOo0OO), z);
        } catch (Exception e) {
            m8586O0oooO0ooo(e, true);
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ */
    public void m8595Oo0oOOo0oO() {
        this.f10359Oo0OoOo0Oo = this.f10363oOooooOooo.getProvisionRequest();
        ((oOoOoOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10352O0oooO0ooo)).m8602oOooooOooo(0, AbstractC6466oOooOoOooO.m17693O000oO000o(this.f10359Oo0OoOo0Oo), true);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ */
    public final void m8596OoO0oOoO0o() {
        if (Thread.currentThread() != this.f10348O0oO0O0oO0.getThread()) {
            AbstractC6447O0oo0O0oo0.m17411O0OooO0Ooo("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f10348O0oO0O0oO0.getThread().getName(), new IllegalStateException());
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ */
    public final boolean m8597OoO0OoO0() {
        try {
            this.f10363oOooooOooo.restoreKeys(this.f10356OOoOOOoO, this.f10357Oo00oOo00o);
            return true;
        } catch (Exception e) {
            m8585O0oo0O0oo0(e, 1);
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final InterfaceC0972oOooooOooo getCryptoConfig() {
        m8596OoO0oOoO0o();
        return this.f10354OOOoOOOo;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final DrmSession.DrmSessionException getError() {
        m8596OoO0oOoO0o();
        if (this.f10350O0oOoO0oOo == 1) {
            return this.f10355OOo0OOo0;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final UUID getSchemeUuid() {
        m8596OoO0oOoO0o();
        return this.f10347O0o0oO0o0o;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        m8596OoO0oOoO0o();
        return this.f10350O0oOoO0oOo;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo8598oOoOoOoO(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo) {
        m8596OoO0oOoO0o();
        if (this.f10351O0oo0O0oo0 < 0) {
            AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("DefaultDrmSession", "Session reference count less than zero: " + this.f10351O0oo0O0oo0);
            this.f10351O0oo0O0oo0 = 0;
        }
        if (oooooooooo != null) {
            this.f10343O0Oo0O0Oo0.m17378oOooOoOooO(oooooooooo);
        }
        int i = this.f10351O0oo0O0oo0 + 1;
        this.f10351O0oo0O0oo0 = i;
        if (i == 1) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f10350O0oOoO0oOo == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f10353O0ooO0oo = handlerThread;
            handlerThread.start();
            this.f10352O0oooO0ooo = new oOoOoOoO(this.f10353O0ooO0oo.getLooper());
            if (m8593Oo0OoOo0Oo()) {
                m8581O0o0oO0o0o(true);
            }
        } else if (oooooooooo != null && m8584O0oOoO0oOo() && this.f10343O0Oo0O0Oo0.m17379oOooooOooo(oooooooooo) == 1) {
            oooooooooo.m8706O0o00O0o00(this.f10350O0oOoO0oOo);
        }
        this.f10360oOOoooOOoo.mo8605oOooooOooo(this, this.f10351O0oo0O0oo0);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    /* renamed from: oOooOęoOooOၑę */
    public void mo8599oOooOoOooO(InterfaceC4823oOooooOooo.oOooOoOooO oooooooooo) {
        m8596OoO0oOoO0o();
        int i = this.f10351O0oo0O0oo0;
        if (i <= 0) {
            AbstractC6447O0oo0O0oo0.m17413oOoOoOoO("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.f10351O0oo0O0oo0 = i2;
        if (i2 == 0) {
            this.f10350O0oOoO0oOo = 0;
            ((O000oO000o) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10349O0oOOO0oOO)).removeCallbacksAndMessages(null);
            ((oOoOoOoO) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10352O0oooO0ooo)).m8600oOoOoOoO();
            this.f10352O0oooO0ooo = null;
            ((HandlerThread) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(this.f10353O0ooO0oo)).quit();
            this.f10353O0ooO0oo = null;
            this.f10354OOOoOOOo = null;
            this.f10355OOo0OOo0 = null;
            this.f10358Oo0OOOo0OO = null;
            this.f10359Oo0OoOo0Oo = null;
            byte[] bArr = this.f10356OOoOOOoO;
            if (bArr != null) {
                this.f10363oOooooOooo.closeSession(bArr);
                this.f10356OOoOOOoO = null;
            }
        }
        if (oooooooooo != null) {
            this.f10343O0Oo0O0Oo0.m17377oOoOoOoO(oooooooooo);
            if (this.f10343O0Oo0O0Oo0.m17379oOooooOooo(oooooooooo) == 0) {
                oooooooooo.m8708O0o0oO0o0o();
            }
        }
        this.f10360oOOoooOOoo.mo8604oOooOoOooO(this, this.f10351O0oo0O0oo0);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
        m8596OoO0oOoO0o();
        return this.f10340O00ooO00oo;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public Map queryKeyStatus() {
        m8596OoO0oOoO0o();
        byte[] bArr = this.f10356OOoOOOoO;
        if (bArr == null) {
            return null;
        }
        return this.f10363oOooooOooo.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean requiresSecureDecoder(String str) {
        m8596OoO0oOoO0o();
        return this.f10363oOooooOooo.requiresSecureDecoder((byte[]) AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(this.f10356OOoOOOoO), str);
    }
}
