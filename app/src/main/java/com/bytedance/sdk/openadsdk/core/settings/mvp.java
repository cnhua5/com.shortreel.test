package com.bytedance.sdk.openadsdk.core.settings;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.settings.rb;
import com.bytedance.sdk.openadsdk.utils.yws;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public abstract class mvp implements rb {
    private fxn hie;

    /* renamed from: sg, reason: collision with root package name */
    private final String f20164sg;
    private final ConcurrentHashMap<String, Object> gff = new ConcurrentHashMap<>();
    private final Object hm = new Object();
    private final Object rb = new Object();
    private final CountDownLatch bh = new CountDownLatch(1);
    private Properties tw = new Properties();
    private volatile boolean jq = false;

    public interface fxn {
        void fxn();

        void kg();
    }

    public mvp(String str, fxn fxnVar) {
        this.f20164sg = str;
        this.hie = fxnVar;
        yws.fxn(new com.bytedance.sdk.component.tw.tw("SetL_".concat(String.valueOf(str))) { // from class: com.bytedance.sdk.openadsdk.core.settings.mvp.1
            @Override // java.lang.Runnable
            public void run() {
                mvp.this.fxn(false);
            }
        });
    }

    private File bh() {
        return new File(rmu.fxn().getFilesDir(), this.f20164sg);
    }

    private void rb() throws InterruptedException {
        if (this.jq) {
            return;
        }
        try {
            SystemClock.elapsedRealtime();
            this.bh.await(yws.bh() ? 4 : 8, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            dx.fxn("SdkSettings.Prop", "awaitLoadedLocked: ", e);
        }
    }

    public void gff() {
        File fileBh = bh();
        if (fileBh.exists()) {
            fileBh.delete();
        }
    }

    public void hm() {
        fxn fxnVar = this.hie;
        if (fxnVar != null) {
            fxnVar.kg();
        }
    }

    public String fxn(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2;
        }
        rb();
        return this.tw.getProperty(str, str2);
    }

    public boolean kg() {
        return this.jq;
    }

    public int fxn(String str, int i) {
        if (str != null && !str.isEmpty()) {
            rb();
            try {
                return Integer.parseInt(this.tw.getProperty(str, String.valueOf(i)));
            } catch (NumberFormatException e) {
                dx.fxn("SdkSettings.Prop", "", e);
            }
        }
        return i;
    }

    public long fxn(String str, long j) {
        if (str != null && !str.isEmpty()) {
            rb();
            try {
                return Long.parseLong(this.tw.getProperty(str, String.valueOf(j)));
            } catch (NumberFormatException e) {
                dx.fxn("SdkSettings.Prop", "", e);
            }
        }
        return j;
    }

    public float fxn(String str, float f) throws InterruptedException {
        if (str != null && !str.isEmpty()) {
            rb();
            try {
                return Float.parseFloat(this.tw.getProperty(str, String.valueOf(f)));
            } catch (NumberFormatException e) {
                dx.fxn("SdkSettings.Prop", "", e);
            }
        }
        return f;
    }

    public class kg implements rb.fxn {
        private final Map<String, Object> kg = new HashMap();
        private final Object gff = new Object();

        public kg() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.fxn
        public void fxn() {
            Object obj;
            Properties properties = new Properties();
            synchronized (this.gff) {
                try {
                    properties.putAll(mvp.this.tw);
                    boolean z = false;
                    for (Map.Entry<String, Object> entry : this.kg.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != this && value != null) {
                            if (properties.containsKey(key) && (obj = properties.get(key)) != null && obj.equals(value)) {
                            }
                            properties.put(key, String.valueOf(value));
                            z = true;
                        } else if (properties.containsKey(key)) {
                            properties.remove(key);
                            z = true;
                        }
                    }
                    this.kg.clear();
                    if (z) {
                        mvp.this.fxn(properties);
                        mvp.this.tw = properties;
                        mvp.this.gff.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.fxn
        public rb.fxn fxn(String str, String str2) {
            synchronized (this.gff) {
                this.kg.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.fxn
        public rb.fxn fxn(String str, int i) {
            synchronized (this.gff) {
                this.kg.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.fxn
        public rb.fxn fxn(String str, long j) {
            synchronized (this.gff) {
                this.kg.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.fxn
        public rb.fxn fxn(String str) {
            synchronized (this.gff) {
                this.kg.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.fxn
        public rb.fxn fxn(String str, float f) {
            synchronized (this.gff) {
                this.kg.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.rb.fxn
        public rb.fxn fxn(String str, boolean z) {
            synchronized (this.gff) {
                this.kg.put(str, Boolean.valueOf(z));
            }
            return this;
        }
    }

    public boolean fxn(String str, boolean z) throws InterruptedException {
        if (str != null && !str.isEmpty()) {
            rb();
            try {
                return Boolean.parseBoolean(this.tw.getProperty(str, String.valueOf(z)));
            } catch (Exception e) {
                dx.fxn("SdkSettings.Prop", "", e);
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00f9 A[Catch: all -> 0x000b, TryCatch #6 {all -> 0x000b, blocks: (B:4:0x0003, B:7:0x0009, B:11:0x000e, B:13:0x0019, B:22:0x0049, B:30:0x0061, B:23:0x004d, B:62:0x00f5, B:64:0x00f9, B:66:0x00fd, B:67:0x0100, B:68:0x0107, B:29:0x005e, B:41:0x007a, B:42:0x007d, B:43:0x0082, B:39:0x0074, B:44:0x0083, B:46:0x008d, B:48:0x0097, B:50:0x00ac, B:51:0x00bc, B:53:0x00c2, B:55:0x00d4, B:58:0x00dc, B:60:0x00e7, B:61:0x00ea, B:27:0x0055, B:37:0x006b, B:34:0x0066), top: B:79:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(boolean r9) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.mvp.fxn(boolean):void");
    }

    public rb.fxn fxn() {
        return new kg();
    }

    public <T> T fxn(String str, T t, rb.kg<T> kgVar) throws InterruptedException {
        T tKg;
        if (str != null && !str.isEmpty()) {
            T t2 = (T) this.gff.get(str);
            if (t2 != null) {
                return t2;
            }
            rb();
            String property = this.tw.getProperty(str, null);
            if (property != null && kgVar != null && (tKg = kgVar.kg(property)) != null) {
                this.gff.put(str, tKg);
                return tKg;
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(Properties properties) {
        synchronized (this.rb) {
            File fileBh = bh();
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(fileBh);
                    try {
                        properties.store(fileOutputStream2, (String) null);
                        fileBh.getAbsolutePath();
                        com.bytedance.sdk.openadsdk.utils.rlu.fxn(fileOutputStream2);
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        dx.fxn("SdkSettings.Prop", "saveToLocal: ", e);
                        if (fileOutputStream != null) {
                            com.bytedance.sdk.openadsdk.utils.rlu.fxn(fileOutputStream);
                        }
                        rlu.oox();
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            com.bytedance.sdk.openadsdk.utils.rlu.fxn(fileOutputStream);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        rlu.oox();
    }
}
