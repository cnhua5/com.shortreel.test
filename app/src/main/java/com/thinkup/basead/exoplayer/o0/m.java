package com.thinkup.basead.exoplayer.o0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.thinkup.basead.exoplayer.o0.mm;
import com.thinkup.basead.exoplayer.o0.mo;
import com.thinkup.basead.exoplayer.o0.n;
import com.thinkup.basead.exoplayer.o0.om;
import com.thinkup.basead.exoplayer.o0.oo;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@TargetApi(18)
/* loaded from: classes7.dex */
final class m<T extends mo> implements om<T> {
    private static final int mm = 0;
    private static final int mn = 1;
    private static final String mo = "DefaultDrmSession";
    private static final int n0 = 60;
    final UUID m;
    final m<T>.HandlerC0474m n;
    private final n<T> nm;
    private final oo.o nn;
    private final mm<T> no;
    final nm o;
    private final int o00;
    private final n.o o0m;
    private final int o0n;
    private final HashMap<String, String> o0o;
    private T om0;
    private byte[] omm;
    private byte[] omn;
    private om.o omo;
    private Object on0;
    private Object ono;
    private int oo0;
    private HandlerThread oom;
    private m<T>.o oon;
    private int ooo;

    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.thinkup.basead.exoplayer.o0.m$m, reason: collision with other inner class name */
    public class HandlerC0474m extends Handler {
        public HandlerC0474m(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i = message.what;
            if (i == 0) {
                m.o(m.this, obj, obj2);
            } else {
                if (i != 1) {
                    return;
                }
                m.m(m.this, obj, obj2);
            }
        }
    }

    public interface n<T extends mo> {
        void o();

        void o(m<T> mVar);

        void o(Exception exc);
    }

    @SuppressLint({"HandlerLeak"})
    public class o extends Handler {
        public o(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object objO;
            int i;
            int i2;
            Object obj = message.obj;
            try {
                int i3 = message.what;
                if (i3 == 0) {
                    objO = m.this.o.o();
                } else {
                    if (i3 != 1) {
                        throw new RuntimeException();
                    }
                    Object obj2 = ((Pair) obj).first;
                    objO = m.this.o.m();
                }
            } catch (Exception e) {
                if (message.arg1 == 1 && (i2 = (i = message.arg2) + 1) <= m.this.o0n) {
                    Message messageObtain = Message.obtain(message);
                    messageObtain.arg2 = i2;
                    sendMessageDelayed(messageObtain, Math.min(i * 1000, 5000));
                    return;
                }
                objO = e;
            }
            m.this.n.obtainMessage(message.what, Pair.create(obj, objO)).sendToTarget();
        }

        public final void o(int i, Object obj, boolean z) {
            obtainMessage(i, z ? 1 : 0, 0, obj).sendToTarget();
        }

        private boolean o(Message message) {
            int i;
            int i2;
            if (message.arg1 != 1 || (i2 = (i = message.arg2) + 1) > m.this.o0n) {
                return false;
            }
            Message messageObtain = Message.obtain(message);
            messageObtain.arg2 = i2;
            sendMessageDelayed(messageObtain, Math.min(i * 1000, 5000));
            return true;
        }

        private static long o(int i) {
            return Math.min((i - 1) * 1000, 5000);
        }
    }

    public m(UUID uuid, mm<T> mmVar, n<T> nVar, @Nullable oo.o oVar, int i, @Nullable byte[] bArr, HashMap<String, String> map, nm nmVar, Looper looper, n.o oVar2, int i2) {
        this.m = uuid;
        this.nm = nVar;
        this.no = mmVar;
        this.o00 = i;
        this.omn = bArr;
        this.nn = bArr != null ? null : oVar;
        this.o0o = map;
        this.o = nmVar;
        this.o0n = i2;
        this.o0m = oVar2;
        this.oo0 = 2;
        this.n = new HandlerC0474m(looper);
        HandlerThread handlerThread = new HandlerThread("DrmRequestHandler");
        this.oom = handlerThread;
        handlerThread.start();
        this.oon = new o(this.oom.getLooper());
    }

    private boolean mm() {
        if (nm()) {
            return true;
        }
        try {
            byte[] bArrO = this.no.o();
            this.omm = bArrO;
            this.om0 = (T) this.no.o0(bArrO);
            this.oo0 = 3;
            return true;
        } catch (Exception e) {
            n(e);
            return false;
        }
    }

    private boolean mn() {
        try {
            this.no.m(this.omm, this.omn);
            return true;
        } catch (Exception e) {
            Log.e(mo, "Error trying to restore Widevine keys.", e);
            n(e);
            return false;
        }
    }

    private long n0() {
        if (!com.thinkup.basead.exoplayer.m.on0n.equals(this.m)) {
            return Long.MAX_VALUE;
        }
        Pair<Long, Long> pairO = o00.o(this);
        return Math.min(((Long) pairO.first).longValue(), ((Long) pairO.second).longValue());
    }

    private boolean nm() {
        int i = this.oo0;
        return i == 3 || i == 4;
    }

    private void no() {
        if (this.oo0 == 4) {
            this.oo0 = 3;
            n(new no());
        }
    }

    public final boolean m() {
        int i = this.ooo - 1;
        this.ooo = i;
        if (i != 0) {
            return false;
        }
        this.oo0 = 0;
        this.n.removeCallbacksAndMessages(null);
        this.oon.removeCallbacksAndMessages(null);
        this.oon = null;
        this.oom.quit();
        this.oom = null;
        this.om0 = null;
        this.omo = null;
        this.on0 = null;
        this.ono = null;
        byte[] bArr = this.omm;
        if (bArr != null) {
            this.no.o(bArr);
            this.omm = null;
        }
        return true;
    }

    @Override // com.thinkup.basead.exoplayer.o0.om
    public final Map<String, String> m0() {
        byte[] bArr = this.omm;
        if (bArr == null) {
            return null;
        }
        return this.no.n(bArr);
    }

    @Override // com.thinkup.basead.exoplayer.o0.om
    public final byte[] mo() {
        return this.omn;
    }

    public final void n() {
        mm.m0 m0VarM = this.no.m();
        this.ono = m0VarM;
        this.oon.o(0, m0VarM, true);
    }

    public final void o0() {
        if (mm()) {
            o(true);
        }
    }

    @Override // com.thinkup.basead.exoplayer.o0.om
    public final om.o om() {
        if (this.oo0 == 1) {
            return this.omo;
        }
        return null;
    }

    @Override // com.thinkup.basead.exoplayer.o0.om
    public final T on() {
        return this.om0;
    }

    @Override // com.thinkup.basead.exoplayer.o0.om
    public final int oo() {
        return this.oo0;
    }

    public final void o() {
        int i = this.ooo + 1;
        this.ooo = i;
        if (i == 1 && this.oo0 != 1 && mm()) {
            o(true);
        }
    }

    private void n(Exception exc) {
        this.omo = new om.o(exc);
        this.o0m.o(exc);
        if (this.oo0 != 4) {
            this.oo0 = 1;
        }
    }

    public final boolean o(byte[] bArr) {
        oo.o oVar = this.nn;
        return Arrays.equals(oVar != null ? oVar.n : null, bArr);
    }

    public final void o(int i) {
        if (nm()) {
            if (i == 1) {
                this.oo0 = 3;
                this.nm.o(this);
            } else {
                if (i != 2) {
                    if (i == 3 && this.oo0 == 4) {
                        this.oo0 = 3;
                        n(new no());
                        return;
                    }
                    return;
                }
                o(false);
            }
        }
    }

    public final void o(Exception exc) {
        n(exc);
    }

    private void o(Object obj, Object obj2) {
        if (obj == this.ono) {
            if (this.oo0 == 2 || nm()) {
                this.ono = null;
                if (obj2 instanceof Exception) {
                    this.nm.o((Exception) obj2);
                    return;
                }
                try {
                    this.no.m((byte[]) obj2);
                    this.nm.o();
                } catch (Exception e) {
                    this.nm.o(e);
                }
            }
        }
    }

    public final boolean m(byte[] bArr) {
        return Arrays.equals(this.omm, bArr);
    }

    private void m(Object obj, Object obj2) {
        if (obj == this.on0 && nm()) {
            this.on0 = null;
            if (obj2 instanceof Exception) {
                m((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.o00 == 3) {
                    this.no.o(this.omn, bArr);
                    this.o0m.n();
                    return;
                }
                byte[] bArrO = this.no.o(this.omm, bArr);
                int i = this.o00;
                if ((i == 2 || (i == 0 && this.omn != null)) && bArrO != null && bArrO.length != 0) {
                    this.omn = bArrO;
                }
                this.oo0 = 4;
                this.o0m.o();
            } catch (Exception e) {
                m(e);
            }
        }
    }

    private void o(boolean z) {
        int i = this.o00;
        if (i != 0 && i != 1) {
            if (i != 2) {
                if (i == 3 && mn()) {
                    o(3, z);
                    return;
                }
                return;
            }
            if (this.omn == null) {
                o(2, z);
                return;
            } else {
                if (mn()) {
                    o(2, z);
                    return;
                }
                return;
            }
        }
        if (this.omn == null) {
            o(1, z);
            return;
        }
        if (this.oo0 == 4 || mn()) {
            long jN0 = n0();
            if (this.o00 == 0 && jN0 <= 60) {
                Log.d(mo, "Offline license has expired or will expire soon. Remaining seconds: ".concat(String.valueOf(jN0)));
                o(2, z);
            } else if (jN0 <= 0) {
                n(new no());
            } else {
                this.oo0 = 4;
                this.o0m.m();
            }
        }
    }

    private void m(Exception exc) {
        if (exc instanceof NotProvisionedException) {
            this.nm.o(this);
        } else {
            n(exc);
        }
    }

    public static /* synthetic */ void m(m mVar, Object obj, Object obj2) {
        if (obj == mVar.on0 && mVar.nm()) {
            mVar.on0 = null;
            if (obj2 instanceof Exception) {
                mVar.m((Exception) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (mVar.o00 == 3) {
                    mVar.no.o(mVar.omn, bArr);
                    mVar.o0m.n();
                    return;
                }
                byte[] bArrO = mVar.no.o(mVar.omm, bArr);
                int i = mVar.o00;
                if ((i == 2 || (i == 0 && mVar.omn != null)) && bArrO != null && bArrO.length != 0) {
                    mVar.omn = bArrO;
                }
                mVar.oo0 = 4;
                mVar.o0m.o();
            } catch (Exception e) {
                mVar.m(e);
            }
        }
    }

    private void o(int i, boolean z) {
        String str;
        byte[] bArr;
        String str2;
        byte[] bArr2 = i == 3 ? this.omn : this.omm;
        oo.o oVar = this.nn;
        if (oVar != null) {
            byte[] bArr3 = oVar.n;
            String str3 = oVar.m;
            str = oVar.o;
            str2 = str3;
            bArr = bArr3;
        } else {
            str = null;
            bArr = null;
            str2 = null;
        }
        try {
            Pair pairCreate = Pair.create(this.no.o(bArr2, bArr, str2, i, this.o0o), str);
            this.on0 = pairCreate;
            this.oon.o(1, pairCreate, z);
        } catch (Exception e) {
            m(e);
        }
    }

    public static /* synthetic */ void o(m mVar, Object obj, Object obj2) {
        if (obj == mVar.ono) {
            if (mVar.oo0 == 2 || mVar.nm()) {
                mVar.ono = null;
                if (obj2 instanceof Exception) {
                    mVar.nm.o((Exception) obj2);
                    return;
                }
                try {
                    mVar.no.m((byte[]) obj2);
                    mVar.nm.o();
                } catch (Exception e) {
                    mVar.nm.o(e);
                }
            }
        }
    }
}
