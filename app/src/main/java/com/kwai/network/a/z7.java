package com.kwai.network.a;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class z7 {
    public static Map<String, WeakReference<a>> a = new ConcurrentHashMap();

    public static class a {
        public HandlerThread a;
        public Handler b;

        public a(String str) {
            String str2;
            if (TextUtils.isEmpty(str)) {
                str2 = "ksad-HT";
            } else {
                str2 = "ksad-" + str;
            }
            HandlerThread handlerThread = new HandlerThread(str2);
            this.a = handlerThread;
            handlerThread.start();
            this.b = new Handler(this.a.getLooper());
        }
    }

    public static synchronized Handler a() {
        a aVar;
        try {
            WeakReference<a> weakReference = a.get("commonHT");
            if (weakReference == null || weakReference.get() == null) {
                a aVar2 = new a("commonHT");
                a.put("commonHT", new WeakReference<>(aVar2));
                aVar = aVar2;
            } else {
                aVar = weakReference.get();
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar.b;
    }
}
