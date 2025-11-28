package com.thinkup.basead.m.oo;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.n0.m0;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.common.ooo.mn;
import com.thinkup.core.common.ooo.oon;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {
    private static final String n = mn.m("eyJkc3BfY2xpY2tfbWFjcm9fY29uZmlnIjp7IjQ5Ijp7Im1hcHBpbmdzIjpbeyJtYWNybyI6Il9fUkVfQ19ET1dOX1hfXyIsImFjdGlvbiI6IjMiLCJ2YWx1ZSI6IiRkeCQifSx7Im1hY3JvIjoiX19SRV9DX0RPV05fWV9fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJGR5JCJ9LHsibWFjcm8iOiJfX1JFX0NfVVBfWF9fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJHV4JCJ9LHsibWFjcm8iOiJfX1JFX0NfVVBfWV9fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJHV5JCJ9LHsibWFjcm8iOiJfX01fWF9BQ0NfXyIsImFjdGlvbiI6IjMiLCJ2YWx1ZSI6IiR6bWEkIn0seyJtYWNybyI6Il9fTV9ZX0FDQ19fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJHltYSQifSx7Im1hY3JvIjoiX19NX1pfQUNDX18iLCJhY3Rpb24iOiIzIiwidmFsdWUiOiIkem1hJCJ9XX19fQ==");
    private final String m;
    private final String m0;
    private Map<String, m> mm;
    private final String mo;
    boolean o;
    private volatile String o0;
    private final Object om;
    private final String on;
    private File oo;

    /* renamed from: com.thinkup.basead.m.oo.o$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String o;

        public AnonymousClass3(String str) {
            this.o = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (o.this.om) {
                try {
                    if (!o.this.oo.exists()) {
                        o.this.oo.mkdirs();
                    }
                    File file = new File(o.this.oo, "tracker_mapping.txt");
                    if (file.exists()) {
                        file.delete();
                    }
                    oon.o(this.o.getBytes(), file);
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: com.thinkup.basead.m.oo.o$o, reason: collision with other inner class name */
    public static class C0489o {
        private static final o o = new o(0);

        private C0489o() {
        }
    }

    public /* synthetic */ o(byte b) {
        this();
    }

    private static void m() {
    }

    private o() {
        this.m = o.class.getSimpleName();
        this.om = new Object();
        this.on = "tracker_mapping";
        this.m0 = "thinkup_tracker_mapping/";
        this.mo = "tracker_mapping.txt";
        this.o = false;
        try {
            this.oo = new File(o0n.m().on().getFilesDir().getAbsoluteFile().getAbsolutePath() + "/thinkup_tracker_mapping/");
        } catch (Throwable unused) {
        }
        this.mm = new HashMap();
        com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.basead.m.oo.o.1
            @Override // java.lang.Runnable
            public final void run() {
                o oVar = o.this;
                oVar.o0 = oVar.n();
                o oVar2 = o.this;
                oVar2.m(oVar2.o0);
            }
        }, 2);
    }

    private void n(String str) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new AnonymousClass3(str), 2);
    }

    public static o o() {
        return C0489o.o;
    }

    public final void m(String str) {
        JSONArray jSONArrayOptJSONArray;
        try {
            Map<String, m> map = this.mm;
            if (map == null) {
                return;
            }
            map.clear();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("dsp_click_macro_config");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("mappings")) != null) {
                        m mVar = new m();
                        mVar.o(jSONArrayOptJSONArray);
                        this.mm.put(next, mVar);
                    }
                }
            }
            Objects.toString(jSONObjectOptJSONObject);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String n() {
        String strO;
        synchronized (this.om) {
            strO = n;
            try {
                File file = new File(this.oo, "tracker_mapping.txt");
                if (file.exists() && file.canRead()) {
                    strO = oon.o(file);
                }
            } catch (Throwable unused) {
            }
        }
        return strO;
    }

    public final synchronized void o(Context context, final String str) {
        if (this.o) {
            return;
        }
        if (context == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        String strN = m00.n(applicationContext, oo0.m.o, "tracker_mapping", "");
        if (TextUtils.isEmpty(strN) || !TextUtils.equals(strN, str)) {
            this.o = true;
            try {
                new m0(str).o(1, new o0o() { // from class: com.thinkup.basead.m.oo.o.2
                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadCanceled(int i) {
                        o.this.o = false;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadError(int i, String str2, AdError adError) {
                        o oVar = o.this;
                        oVar.o = false;
                        String unused = oVar.m;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadFinish(int i, Object obj) {
                        String string = obj != null ? obj.toString() : "";
                        if (!TextUtils.isEmpty(string)) {
                            String unused = o.this.m;
                            o.this.o0 = string;
                            o.m(o.this, string);
                            m00.m(applicationContext, oo0.m.o, "tracker_mapping", str);
                            o oVar = o.this;
                            oVar.m(oVar.o0);
                        }
                        o.this.o = false;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadStart(int i) {
                    }
                });
            } catch (Throwable unused) {
                this.o = false;
            }
        }
    }

    public static /* synthetic */ void m(o oVar, String str) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) oVar.new AnonymousClass3(str), 2);
    }

    public final m o(String str) {
        Map<String, m> map = this.mm;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }
}
