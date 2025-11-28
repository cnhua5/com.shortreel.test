package com.thinkup.basead.om.om;

import android.content.Context;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.on.nno;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.m00;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public class n {
    private static volatile n m;
    private Object n = new Object();
    ConcurrentHashMap<String, ArrayList<String>> o = new ConcurrentHashMap<>();

    private n() {
    }

    public static n o() {
        if (m == null) {
            synchronized (n.class) {
                try {
                    if (m == null) {
                        m = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    public final void o(final Context context, final String str, final ooo oooVar, final oon oonVar) {
        if (oooVar.m() == 3 && (oonVar instanceof nno) && ((nno) oonVar).o() > 0) {
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.basead.om.om.n.1
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (n.this.n) {
                        nno nnoVar = (nno) oonVar;
                        ArrayList<String> arrayList = n.this.o.get(str);
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                            try {
                                JSONArray jSONArray = new JSONArray(m00.n(context, oo0.m.mm, str, ""));
                                if (jSONArray.length() > 0) {
                                    for (int i = 0; i < jSONArray.length(); i++) {
                                        arrayList.add(jSONArray.optString(i));
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            n.this.o.put(str, arrayList);
                        }
                        if (arrayList.size() >= nnoVar.o()) {
                            arrayList.remove(arrayList.size() - 1);
                        }
                        arrayList.add(0, oooVar.oom());
                        m00.m(context, oo0.m.mm, str, new JSONArray((Collection) arrayList).toString());
                    }
                }
            }, 2);
        }
    }

    public final String[] o(Context context, String str) {
        ArrayList<String> arrayList = this.o.get(str);
        if (arrayList == null) {
            try {
                JSONArray jSONArray = new JSONArray(m00.n(context, oo0.m.mm, str, ""));
                if (jSONArray.length() > 0) {
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            arrayList2.add(jSONArray.optString(i));
                        } catch (Exception unused) {
                        }
                    }
                    arrayList = arrayList2;
                }
            } catch (Exception unused2) {
            }
        }
        if (arrayList == null) {
            return null;
        }
        this.o.put(str, arrayList);
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }

    public static String o(String str, String str2) {
        return str + str2;
    }
}
