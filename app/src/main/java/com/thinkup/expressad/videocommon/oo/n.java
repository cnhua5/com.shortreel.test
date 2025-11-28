package com.thinkup.expressad.videocommon.oo;

import android.text.TextUtils;
import com.thinkup.expressad.videocommon.m.on;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n {
    private static final String n = "RewardSettingManager";
    public static final String o = "reward";
    private static volatile n om;
    private static Map<String, o0> oo = new HashMap(3);
    public o m;
    private Object o0 = new Object();

    /* renamed from: com.thinkup.expressad.videocommon.oo.n$1 */
    public class AnonymousClass1 implements on.o0 {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str) {
        }

        @Override // com.thinkup.expressad.videocommon.m.on.o
        public final void o(String str, String str2) {
        }
    }

    private n() {
        this.m = null;
        this.m = n();
    }

    public static o n() {
        o oVar = new o();
        HashMap map = new HashMap(5);
        map.put("1", 1000);
        map.put("9", 1000);
        map.put("8", 1000);
        HashMap map2 = new HashMap(3);
        map2.put("1", new com.thinkup.expressad.videocommon.n.n("Virtual Item", 1));
        oVar.o(map);
        oVar.m(map2);
        oVar.o();
        oVar.m();
        oVar.o0();
        oVar.om();
        oVar.m0();
        return oVar;
    }

    public static n o() {
        if (om == null) {
            synchronized (n.class) {
                try {
                    if (om == null) {
                        om = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return om;
    }

    public final o m() {
        o oVar = this.m;
        return oVar == null ? n() : oVar;
    }

    private static boolean m(String str) {
        JSONArray jSONArrayOptJSONArray;
        try {
            if (!TextUtils.isEmpty(str) && (jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("unitSetting")) != null) {
                String strOptString = jSONArrayOptJSONArray.optJSONObject(0).optString("unitId");
                if (jSONArrayOptJSONArray.length() > 0) {
                    if (!TextUtils.isEmpty(strOptString)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final o0 o(String str, String str2) {
        synchronized (this.o0) {
            try {
                String str3 = "reward_" + str + "_" + str2;
                if (oo.containsKey(str3)) {
                    return oo.get(str3);
                }
                o0 o0VarN = o0.n(com.thinkup.expressad.foundation.o.o.o.o().o(str3));
                oo.put(str3, o0VarN);
                return o0VarN;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final o0 o(String str, String str2, boolean z) {
        o0 o0VarO;
        synchronized (this.o0) {
            try {
                String str3 = "reward_" + str + "_" + str2;
                o0VarO = oo.get(str3);
                if (o0VarO == null) {
                    o0VarO = o(z);
                    oo.put(str3, o0VarO);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0VarO;
    }

    public final void o(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strMo0 = o().o(com.thinkup.expressad.foundation.m.m.n().om(), str, z) != null ? o0.mo0() : "";
        if (TextUtils.isEmpty(strMo0) || !TextUtils.isEmpty(on.o().m(strMo0)) || TextUtils.isEmpty(strMo0)) {
            return;
        }
        on.o().m(strMo0, (on.o) new AnonymousClass1());
    }

    private void o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        on.o().m(str, (on.o) new AnonymousClass1());
    }

    private static o0 o(boolean z) {
        o0 o0Var = new o0();
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new com.thinkup.expressad.videocommon.n.m(1, 60, null));
            o0Var.o((List<com.thinkup.expressad.videocommon.n.m>) arrayList);
            o0Var.on0();
            o0Var.omm();
            o0Var.ono();
            o0Var.m0m();
            o0Var.onn();
            o0Var.m0o();
            o0Var.oo0();
            o0Var.ooo();
            o0Var.oon();
            o0Var.omo();
            o0Var.o0n();
            o0Var.mo();
            o0Var.mnm();
            o0Var.on();
            if (z) {
                o0Var.o(5);
            } else {
                o0Var.o(-1);
            }
            o0Var.o0();
            o0Var.n();
            o0Var.o0o();
            o0Var.mm0();
            o0Var.mmm();
            ArrayList<Integer> arrayList2 = new ArrayList<>();
            arrayList2.add(4);
            arrayList2.add(6);
            o0Var.o(arrayList2);
            return o0Var;
        } catch (Exception e) {
            e.printStackTrace();
            return o0Var;
        }
    }
}
