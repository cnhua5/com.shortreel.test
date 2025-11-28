package com.tramini.plugin.o.o;

import android.content.Intent;
import com.thinkup.core.common.n.mo;
import com.tramini.plugin.o.m.m;
import com.tramini.plugin.o.m.n;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {

    /* renamed from: com.tramini.plugin.o.o.o$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ JSONObject o;

        public AnonymousClass1(JSONObject jSONObject) {
            this.o = jSONObject;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Intent intent = new Intent();
                intent.setAction(mo.om0);
                intent.putExtra(mo.omo, this.o.toString());
                m.o(n.o().m()).o(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public static void o(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", "1004688");
            jSONObject.put("msg", "3");
            jSONObject.put("msg1", str);
            jSONObject.put("msg2", str2);
            jSONObject.put("msg3", str3);
            n.o();
            n.o(new AnonymousClass1(jSONObject));
        } catch (Throwable unused) {
        }
    }

    private static void o(JSONObject jSONObject) {
        n.o();
        n.o(new AnonymousClass1(jSONObject));
    }
}
