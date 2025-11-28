package com.thinkup.basead.exoplayer.o0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.o0.m;
import com.thinkup.basead.exoplayer.o0.mm;
import com.thinkup.basead.exoplayer.o0.mo;
import com.thinkup.basead.exoplayer.o0.n;
import com.thinkup.basead.exoplayer.o0.om;
import com.thinkup.basead.exoplayer.o0.oo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

@TargetApi(18)
/* loaded from: classes7.dex */
public final class o0<T extends mo> implements m.n<T>, on<T> {
    public static final int m = 0;
    private static final String m0 = "DefaultDrmSessionMgr";
    public static final int n = 1;
    public static final String o = "PRCustomData";
    public static final int o0 = 2;
    public static final int om = 3;
    public static final int oo = 3;
    private final mm<T> mm;
    private final nm mn;
    private final UUID mo;
    private final HashMap<String, String> n0;
    private final boolean nm;
    private final int nn;
    private final n.o no;
    private final List<com.thinkup.basead.exoplayer.o0.m<T>> o00;
    private Looper o0m;
    private int o0n;
    private final List<com.thinkup.basead.exoplayer.o0.m<T>> o0o;
    volatile o0<T>.n on;
    private byte[] oo0;

    public class m implements mm.om<T> {
        private m() {
        }

        @Override // com.thinkup.basead.exoplayer.o0.mm.om
        public final void o(byte[] bArr, int i) {
            if (o0.this.o0n == 0) {
                o0.this.on.obtainMessage(i, bArr).sendToTarget();
            }
        }

        public /* synthetic */ m(o0 o0Var, byte b) {
            this();
        }
    }

    @SuppressLint({"HandlerLeak"})
    public class n extends Handler {
        public n(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            for (com.thinkup.basead.exoplayer.o0.m mVar : o0.this.o00) {
                if (mVar.m(bArr)) {
                    mVar.o(message.what);
                    return;
                }
            }
        }
    }

    @Deprecated
    public interface o extends com.thinkup.basead.exoplayer.o0.n {
    }

    /* renamed from: com.thinkup.basead.exoplayer.o0.o0$o0, reason: collision with other inner class name */
    public static final class C0476o0 extends Exception {
        public /* synthetic */ C0476o0(UUID uuid, byte b) {
            this(uuid);
        }

        private C0476o0(UUID uuid) {
            super("Media does not support uuid: ".concat(String.valueOf(uuid)));
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface oo {
    }

    @Deprecated
    private o0(UUID uuid, mm<T> mmVar, nm nmVar, HashMap<String, String> map, Handler handler, com.thinkup.basead.exoplayer.o0.n nVar) {
        this(uuid, mmVar, nmVar, map);
        if (handler == null || nVar == null) {
            return;
        }
        o(handler, nVar);
    }

    private byte[] m(String str) {
        return this.mm.m(str);
    }

    private static o0<mn> o(nm nmVar, HashMap<String, String> map) {
        return o(com.thinkup.basead.exoplayer.m.on0n, nmVar, map);
    }

    private o0(UUID uuid, mm<T> mmVar, nm nmVar, HashMap<String, String> map) {
        this(uuid, (mm) mmVar, nmVar, map, false, 3);
    }

    private static o0<mn> o(nm nmVar, String str) {
        HashMap map;
        if (TextUtils.isEmpty(str)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("PRCustomData", str);
        }
        return o(com.thinkup.basead.exoplayer.m.ono0, nmVar, (HashMap<String, String>) map);
    }

    @Deprecated
    private o0(UUID uuid, mm<T> mmVar, nm nmVar, HashMap<String, String> map, Handler handler, com.thinkup.basead.exoplayer.o0.n nVar, boolean z) {
        this(uuid, mmVar, nmVar, map, z);
        if (handler == null || nVar == null) {
            return;
        }
        o(handler, nVar);
    }

    private o0(UUID uuid, mm<T> mmVar, nm nmVar, HashMap<String, String> map, boolean z) {
        this(uuid, mmVar, nmVar, map, z, 3);
    }

    @Deprecated
    private o0(UUID uuid, mm<T> mmVar, nm nmVar, HashMap<String, String> map, Handler handler, com.thinkup.basead.exoplayer.o0.n nVar, boolean z, int i) {
        this(uuid, mmVar, nmVar, map, z, i);
        if (handler == null || nVar == null) {
            return;
        }
        o(handler, nVar);
    }

    @Deprecated
    private static o0<mn> o(UUID uuid, nm nmVar, HashMap<String, String> map, Handler handler, com.thinkup.basead.exoplayer.o0.n nVar) {
        o0<mn> o0VarO = o(uuid, nmVar, map);
        if (handler != null && nVar != null) {
            o0VarO.o(handler, nVar);
        }
        return o0VarO;
    }

    private o0(UUID uuid, mm<T> mmVar, nm nmVar, HashMap<String, String> map, boolean z, int i) {
        com.thinkup.basead.exoplayer.mn.o.o(uuid);
        com.thinkup.basead.exoplayer.mn.o.o(mmVar);
        com.thinkup.basead.exoplayer.mn.o.o(!com.thinkup.basead.exoplayer.m.on0o.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.mo = uuid;
        this.mm = mmVar;
        this.mn = nmVar;
        this.n0 = map;
        this.no = new n.o();
        this.nm = z;
        this.nn = i;
        byte b = 0;
        this.o0n = 0;
        this.o00 = new ArrayList();
        this.o0o = new ArrayList();
        if (z) {
            mmVar.o("sessionSharing", "enable");
        }
        mmVar.o(new m(this, b));
    }

    private static o0<mn> o(UUID uuid, nm nmVar, HashMap<String, String> map) {
        return new o0<>(uuid, (mm) n0.o(uuid), nmVar, map, false, 3);
    }

    public final void o(Handler handler, com.thinkup.basead.exoplayer.o0.n nVar) {
        this.no.o(handler, nVar);
    }

    private void o(com.thinkup.basead.exoplayer.o0.n nVar) {
        this.no.o(nVar);
    }

    private String o(String str) {
        return this.mm.o(str);
    }

    private void o(String str, String str2) {
        this.mm.o(str, str2);
    }

    private void o(String str, byte[] bArr) {
        this.mm.o(str, bArr);
    }

    private void o(int i, byte[] bArr) {
        com.thinkup.basead.exoplayer.mn.o.m(this.o00.isEmpty());
        if (i == 1 || i == 3) {
            com.thinkup.basead.exoplayer.mn.o.o(bArr);
        }
        this.o0n = i;
        this.oo0 = bArr;
    }

    @Override // com.thinkup.basead.exoplayer.o0.on
    public final boolean o(@NonNull com.thinkup.basead.exoplayer.o0.oo ooVar) {
        if (this.oo0 != null) {
            return true;
        }
        if (o(ooVar, this.mo, true) == null) {
            if (ooVar.m != 1 || !ooVar.o(0).o(com.thinkup.basead.exoplayer.m.on0o)) {
                return false;
            }
            Log.w(m0, "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.mo);
        }
        String str = ooVar.o;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return !("cbc1".equals(str) || "cbcs".equals(str) || "cens".equals(str)) || m00.o >= 25;
    }

    @Override // com.thinkup.basead.exoplayer.o0.on
    public final om<T> o(Looper looper, com.thinkup.basead.exoplayer.o0.oo ooVar) {
        oo.o oVar;
        Looper looper2 = this.o0m;
        byte b = 0;
        com.thinkup.basead.exoplayer.mn.o.m(looper2 == null || looper2 == looper);
        if (this.o00.isEmpty()) {
            this.o0m = looper;
            if (this.on == null) {
                this.on = new n(looper);
            }
        }
        com.thinkup.basead.exoplayer.o0.m<T> mVar = null;
        if (this.oo0 == null) {
            oo.o oVarO = o(ooVar, this.mo, false);
            if (oVarO == null) {
                C0476o0 c0476o0 = new C0476o0(this.mo, b);
                this.no.o(c0476o0);
                return new m0(new om.o(c0476o0));
            }
            oVar = oVarO;
        } else {
            oVar = null;
        }
        if (!this.nm) {
            if (!this.o00.isEmpty()) {
                mVar = this.o00.get(0);
            }
        } else {
            byte[] bArr = oVar != null ? oVar.n : null;
            Iterator<com.thinkup.basead.exoplayer.o0.m<T>> it = this.o00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.thinkup.basead.exoplayer.o0.m<T> next = it.next();
                if (next.o(bArr)) {
                    mVar = next;
                    break;
                }
            }
        }
        if (mVar == null) {
            com.thinkup.basead.exoplayer.o0.m<T> mVar2 = new com.thinkup.basead.exoplayer.o0.m<>(this.mo, this.mm, this, oVar, this.o0n, this.oo0, this.n0, this.mn, looper, this.no, this.nn);
            this.o00.add(mVar2);
            mVar = mVar2;
        }
        mVar.o();
        return mVar;
    }

    @Override // com.thinkup.basead.exoplayer.o0.on
    public final void o(om<T> omVar) {
        if (omVar instanceof m0) {
            return;
        }
        com.thinkup.basead.exoplayer.o0.m<T> mVar = (com.thinkup.basead.exoplayer.o0.m) omVar;
        if (mVar.m()) {
            this.o00.remove(mVar);
            if (this.o0o.size() > 1 && this.o0o.get(0) == mVar) {
                this.o0o.get(1).n();
            }
            this.o0o.remove(mVar);
        }
    }

    @Override // com.thinkup.basead.exoplayer.o0.m.n
    public final void o(com.thinkup.basead.exoplayer.o0.m<T> mVar) {
        this.o0o.add(mVar);
        if (this.o0o.size() == 1) {
            mVar.n();
        }
    }

    @Override // com.thinkup.basead.exoplayer.o0.m.n
    public final void o() {
        Iterator<com.thinkup.basead.exoplayer.o0.m<T>> it = this.o0o.iterator();
        while (it.hasNext()) {
            it.next().o0();
        }
        this.o0o.clear();
    }

    @Override // com.thinkup.basead.exoplayer.o0.m.n
    public final void o(Exception exc) {
        Iterator<com.thinkup.basead.exoplayer.o0.m<T>> it = this.o0o.iterator();
        while (it.hasNext()) {
            it.next().o(exc);
        }
        this.o0o.clear();
    }

    private static oo.o o(com.thinkup.basead.exoplayer.o0.oo ooVar, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(ooVar.m);
        for (int i = 0; i < ooVar.m; i++) {
            oo.o oVarO = ooVar.o(i);
            if ((oVarO.o(uuid) || (com.thinkup.basead.exoplayer.m.on0m.equals(uuid) && oVarO.o(com.thinkup.basead.exoplayer.m.on0o))) && (oVarO.n != null || z)) {
                arrayList.add(oVarO);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (com.thinkup.basead.exoplayer.m.on0n.equals(uuid)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                oo.o oVar = (oo.o) arrayList.get(i2);
                int iM = oVar.o() ? com.thinkup.basead.exoplayer.oo.o.m0.m(oVar.n) : -1;
                int i3 = m00.o;
                if ((i3 < 23 && iM == 0) || (i3 >= 23 && iM == 1)) {
                    return oVar;
                }
            }
        }
        return (oo.o) arrayList.get(0);
    }

    @Deprecated
    private static o0<mn> o(nm nmVar, HashMap<String, String> map, Handler handler, com.thinkup.basead.exoplayer.o0.n nVar) {
        o0<mn> o0VarO = o(com.thinkup.basead.exoplayer.m.on0n, nmVar, map);
        if (handler != null && nVar != null) {
            o0VarO.o(handler, nVar);
        }
        return o0VarO;
    }

    @Deprecated
    private static o0<mn> o(nm nmVar, String str, Handler handler, com.thinkup.basead.exoplayer.o0.n nVar) {
        HashMap map;
        if (TextUtils.isEmpty(str)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("PRCustomData", str);
        }
        o0<mn> o0VarO = o(com.thinkup.basead.exoplayer.m.ono0, nmVar, (HashMap<String, String>) map);
        if (handler != null && nVar != null) {
            o0VarO.o(handler, nVar);
        }
        return o0VarO;
    }
}
