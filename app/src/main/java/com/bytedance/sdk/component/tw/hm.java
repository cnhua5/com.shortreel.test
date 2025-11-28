package com.bytedance.sdk.component.tw;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.ckl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public class hm {
    private static AtomicInteger gff = new AtomicInteger(0);
    public static final String[] fxn = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};
    public static final String[] kg = {"tt_pangle", "bd_tracker"};
    private static int hm = 0;
    private static int rb = 0;

    public static class fxn {
        public int fxn;
        public String gff;
        public String hm;
        public String kg;

        public fxn(String str, int i, String str2, String str3) {
            this.gff = str;
            this.fxn = i;
            this.hm = str2;
            this.kg = str3;
        }

        public void fxn(int i) {
            this.fxn = i;
        }

        public String toString() {
            return "ThreadModel{times=" + this.fxn + ", name='" + this.kg + "', lastStackStack='" + this.gff + '\'' + AbstractJsonLexerKt.END_OBJ;
        }

        public int fxn() {
            return this.fxn;
        }
    }

    public static void fxn() {
        try {
            kg();
        } catch (Throwable unused) {
        }
    }

    private static void kg() {
        int i;
        String str;
        gff gffVarJq = bh.jq();
        if (gffVarJq == null) {
            return;
        }
        int i2 = 1;
        int iAddAndGet = gff.addAndGet(1);
        int i3 = bh.gff;
        if (i3 < 0 || iAddAndGet % i3 != 0 || Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        HashMap map = new HashMap();
        if (allStackTraces == null) {
            return;
        }
        boolean zFxn = ckl.fxn();
        int size = allStackTraces.size();
        if (size > rb) {
            rb = size;
        }
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            Map.Entry<Thread, StackTraceElement[]> next = it.next();
            i5 += i2;
            Thread key = next.getKey();
            StackTraceElement[] value = next.getValue();
            StringBuilder sb = new StringBuilder("\n");
            if (zFxn) {
                sb.append("Thread Name is : " + key.getName());
                sb.append("\n");
            }
            int length = value.length;
            String str2 = null;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i2;
                String string = value[i6].toString();
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = it;
                if (zFxn) {
                    sb.append(string + "\n");
                }
                if (TextUtils.isEmpty(str2)) {
                    if (fxn(string, fxn)) {
                        str = string;
                    } else {
                        str = string;
                        if (fxn(key.getName(), kg)) {
                        }
                    }
                    i4++;
                    str2 = str;
                }
                i6++;
                it = it2;
                i2 = i7;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it;
            int i8 = i2;
            if (zFxn) {
                if (TextUtils.isEmpty(str2)) {
                    i = i8;
                } else {
                    String str3 = str2 + "&" + key.getName();
                    fxn fxnVar = (fxn) map.get(str3);
                    if (fxnVar != null) {
                        fxnVar.fxn(fxnVar.fxn() + 1);
                        i = i8;
                    } else {
                        String string2 = sb.toString();
                        String name = key.getName();
                        i = i8;
                        fxnVar = new fxn(str3, i, string2, name);
                    }
                    map.put(str3, fxnVar);
                }
                if (!TextUtils.isEmpty(sb.toString())) {
                    Log.e("PoolTaskStatistics", "Thread index = " + i5 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    Log.w("PoolTaskStatistics", sb.toString());
                }
            } else {
                i = i8;
            }
            i2 = i;
            it = it3;
        }
        if (i4 > hm) {
            hm = i4;
        }
        if (zFxn) {
            Log.e("PoolTaskStatistics", "SDK current threads=" + i4 + ", SDK Max threads=" + hm + ", Application threads = " + size + ", Application max threads = " + rb);
            Iterator it4 = map.entrySet().iterator();
            while (it4.hasNext()) {
                Log.i("PoolTaskStatistics", ((fxn) ((Map.Entry) it4.next()).getValue()).toString());
            }
        }
        gffVarJq.fxn(new com.bytedance.sdk.component.tw.kg.fxn(i4, hm, size, rb));
    }

    private static boolean fxn(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
