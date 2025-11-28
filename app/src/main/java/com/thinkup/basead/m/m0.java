package com.thinkup.basead.m;

import android.content.Context;
import android.content.IntentFilter;
import com.thinkup.core.common.n0;
import com.thinkup.core.common.on.ooo;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class m0 {
    private static volatile m0 m;
    private Context n;
    on o;
    private ConcurrentHashMap<String, ooo> o0 = new ConcurrentHashMap<>();

    private m0(Context context) {
        this.n = context;
    }

    private void m() {
        if (this.o != null) {
            n0.o(this.n).o(this.o);
            this.o = null;
        }
    }

    public static m0 o(Context context) {
        if (m == null) {
            synchronized (m0.class) {
                try {
                    if (m == null) {
                        m = new m0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final void n(String str, String str2) {
        ooo oooVar = this.o0.get(str);
        if (oooVar != null) {
            com.thinkup.basead.o0.mm mmVar = new com.thinkup.basead.o0.mm("", "");
            com.thinkup.basead.o0.m mVar = new com.thinkup.basead.o0.m();
            mmVar.mn = mVar;
            mVar.o = str2;
            m.o(20, oooVar, mmVar);
        }
    }

    public final void o0(String str, String str2) {
        ooo oooVarRemove = this.o0.remove(str);
        if (oooVarRemove != null) {
            com.thinkup.basead.o0.mm mmVar = new com.thinkup.basead.o0.mm("", "");
            com.thinkup.basead.o0.m mVar = new com.thinkup.basead.o0.m();
            mmVar.mn = mVar;
            mVar.o = str2;
            m.o(21, oooVarRemove, mmVar);
        }
        if (this.o0.size() != 0 || this.o == null) {
            return;
        }
        n0.o(this.n).o(this.o);
        this.o = null;
    }

    public final void m(String str, String str2) {
        ooo oooVar = this.o0.get(str);
        if (oooVar != null) {
            com.thinkup.basead.o0.mm mmVar = new com.thinkup.basead.o0.mm("", "");
            com.thinkup.basead.o0.m mVar = new com.thinkup.basead.o0.m();
            mmVar.mn = mVar;
            mVar.o = str2;
            m.o(19, oooVar, mmVar);
        }
    }

    public final void o() {
        if (this.n != null && this.o == null) {
            this.o = new on();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("at_offer_action_1");
            intentFilter.addAction("at_offer_action_2");
            intentFilter.addAction("at_offer_action_3");
            intentFilter.addAction("at_offer_action_4");
            n0.o(this.n).o(this.o, intentFilter);
        }
    }

    public final void o(String str, ooo oooVar) {
        this.o0.put(str, oooVar);
    }

    public final void o(String str, String str2) {
        ooo oooVar = this.o0.get(str);
        if (oooVar != null) {
            com.thinkup.basead.o0.mm mmVar = new com.thinkup.basead.o0.mm("", "");
            com.thinkup.basead.o0.m mVar = new com.thinkup.basead.o0.m();
            mmVar.mn = mVar;
            mVar.o = str2;
            m.o(18, oooVar, mmVar);
        }
    }
}
