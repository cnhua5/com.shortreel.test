package com.thinkup.core.common.ooo;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.oo0;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class on {
    private static volatile on o0;
    private File mo;
    private String n0;
    private String no;
    private String on;
    private final String n = getClass().getSimpleName();
    private final String oo = mn.m("aHR0cHM6Ly9tb3Jlcy5tb3NzcGYubmV0L3RpbmlmeS90cG5fYWR4X2V4dF9yZXNfanNvbi50eHQ=");
    private final String om = "adx_optional_res.txt";
    private final String m0 = "thinkup_optres/";
    boolean o = false;
    final String m = "adx_optional_res_url";
    private final Object mm = new Object();
    private Map<String, String> mn = new HashMap();

    /* renamed from: com.thinkup.core.common.ooo.on$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context o;

        public AnonymousClass1(Context context) {
            context = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            on.this.o0(context);
            on onVar = on.this;
            onVar.mn = onVar.o0("adx_optional_res.txt");
        }
    }

    /* renamed from: com.thinkup.core.common.ooo.on$2 */
    public class AnonymousClass2 implements com.thinkup.core.common.n0.o0o {
        final /* synthetic */ Context o;

        public AnonymousClass2(Context context) {
            context = context;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
            on.this.o = false;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            on onVar = on.this;
            onVar.no = onVar.on;
            on onVar2 = on.this;
            onVar2.o = false;
            com.thinkup.core.common.oo0.oo.o(3, onVar2.on, adError != null ? adError.printStackTrace() : "");
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadFinish(int i, Object obj) {
            String string = obj != null ? obj.toString() : "";
            String unused = on.this.n;
            String unused2 = on.this.on;
            string.length();
            if (!TextUtils.isEmpty(string)) {
                on onVar = on.this;
                onVar.o(context, onVar.on);
                on onVar2 = on.this;
                onVar2.mn = onVar2.oo(string);
                on.o(on.this, string, "adx_optional_res.txt");
            }
            on.this.o = false;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    }

    /* renamed from: com.thinkup.core.common.ooo.on$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ String o;

        public AnonymousClass3(String str, String str2) {
            this.o = str;
            this.m = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (on.this.mm) {
                try {
                    if (!on.this.mo.exists()) {
                        on.this.mo.mkdirs();
                    }
                    File file = new File(on.this.mo, this.o);
                    if (file.exists()) {
                        file.delete();
                    }
                    oon.o(this.m.getBytes(), file);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public synchronized Map<String, String> oo(String str) {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    public synchronized Map<String, String> o0(String str) {
        Map<String, String> mapOo;
        synchronized (this.mm) {
            String strO = "";
            try {
                File file = new File(this.mo, str);
                if (file.exists() && file.canRead()) {
                    strO = oon.o(file);
                }
            } catch (Throwable unused) {
            }
            mapOo = oo(strO);
        }
        return mapOo;
    }

    public final boolean m(Context context) {
        String strNoo;
        if (this.o) {
            return false;
        }
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(context).m(com.thinkup.core.common.n.o0n.m().o00());
        if (mVarM != null && !mVarM.mno()) {
            strNoo = mVarM.noo();
        } else {
            strNoo = "";
        }
        if (TextUtils.isEmpty(strNoo)) {
            strNoo = this.oo;
        }
        if (TextUtils.isEmpty(strNoo) || TextUtils.equals(this.no, strNoo)) {
            return false;
        }
        String strM = m();
        if (!TextUtils.isEmpty(strM) && TextUtils.equals(strM, strNoo)) {
            if (this.mn.isEmpty()) {
                this.mn = o0("adx_optional_res.txt");
            }
            return false;
        }
        this.on = strNoo;
        return true;
    }

    public final void n(Context context) {
        if (m(context)) {
            String str = this.on;
            this.o = true;
            try {
                new com.thinkup.core.common.n0.m0(str).o(1, (com.thinkup.core.common.n0.o0o) new com.thinkup.core.common.n0.o0o() { // from class: com.thinkup.core.common.ooo.on.2
                    final /* synthetic */ Context o;

                    public AnonymousClass2(Context context2) {
                        context = context2;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadCanceled(int i) {
                        on.this.o = false;
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadError(int i, String str2, AdError adError) {
                        on onVar = on.this;
                        onVar.no = onVar.on;
                        on onVar2 = on.this;
                        onVar2.o = false;
                        com.thinkup.core.common.oo0.oo.o(3, onVar2.on, adError != null ? adError.printStackTrace() : "");
                    }

                    @Override // com.thinkup.core.common.n0.o0o
                    public final void onLoadFinish(int i, Object obj) {
                        String string = obj != null ? obj.toString() : "";
                        String unused = on.this.n;
                        String unused2 = on.this.on;
                        string.length();
                        if (!TextUtils.isEmpty(string)) {
                            on onVar = on.this;
                            onVar.o(context, onVar.on);
                            on onVar2 = on.this;
                            onVar2.mn = onVar2.oo(string);
                            on.o(on.this, string, "adx_optional_res.txt");
                        }
                        on.this.o = false;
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

    public static on o() {
        if (o0 == null) {
            synchronized (on.class) {
                try {
                    if (o0 == null) {
                        o0 = new on();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o0;
    }

    public synchronized void o0(Context context) {
        if (context == null) {
            try {
                context = com.thinkup.core.common.n.o0n.m().on();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.n0 = m00.n(context, oo0.m.o, "adx_optional_res_url", "");
    }

    public final Bitmap n(String str) {
        Map<String, String> map = this.mn;
        if (map == null || map.isEmpty()) {
            return null;
        }
        String str2 = this.mn.get(str);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return com.thinkup.core.common.res.m.o(com.thinkup.core.common.n.o0n.m().on()).m(new com.thinkup.core.common.res.oo(3, str2), 0, 0);
    }

    public final void o(Context context) {
        try {
            this.mo = new File(com.thinkup.core.common.n.o0n.m().on().getFilesDir().getAbsoluteFile().getAbsolutePath() + "/thinkup_optres/");
        } catch (Throwable unused) {
        }
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.ooo.on.1
            final /* synthetic */ Context o;

            public AnonymousClass1(Context context2) {
                context = context2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                on.this.o0(context);
                on onVar = on.this;
                onVar.mn = onVar.o0("adx_optional_res.txt");
            }
        }, 2);
    }

    private void o(String str, String str2) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) new AnonymousClass3(str2, str), 2);
    }

    public final boolean m(String str) {
        Map<String, String> map = this.mn;
        if (map != null && !map.isEmpty()) {
            String str2 = this.mn.get(str);
            if (!TextUtils.isEmpty(str2) && com.thinkup.core.common.res.m.o(com.thinkup.core.common.n.o0n.m().on()).m(new com.thinkup.core.common.res.oo(3, str2), 0, 0) != null) {
                return true;
            }
        }
        return false;
    }

    public final String o(String str) {
        Map<String, String> map = this.mn;
        if (map != null && !map.isEmpty()) {
            return this.mn.get(str);
        }
        return "";
    }

    private void o(List<String> list, String str) {
        if (list == null) {
            return;
        }
        String strO = o(str);
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        list.add(strO);
    }

    private synchronized String m() {
        return this.n0;
    }

    public final void o(Set<String> set, String str) {
        String strO = o(str);
        if (TextUtils.isEmpty(strO)) {
            return;
        }
        set.add(strO);
    }

    public synchronized void o(Context context, String str) {
        this.n0 = str;
        m00.m(context, oo0.m.o, "adx_optional_res_url", str);
    }

    public static /* synthetic */ void o(on onVar, String str, String str2) {
        com.thinkup.core.common.ooo.m.m.o().m((Runnable) onVar.new AnonymousClass3(str2, str), 2);
    }
}
