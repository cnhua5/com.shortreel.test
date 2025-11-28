package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public class fxn {
    protected static InterfaceC0157fxn fxn = null;
    private static boolean kg = false;

    @GuardedBy("TTPropHelper.class")
    private static ArrayMap<String, File> mvp;
    private static ArrayMap<File, fxn> rlu;
    private volatile boolean bh;
    private final File dgx;
    private final Object gff;
    private final File hie;
    private final Object hm;

    @GuardedBy("mWriteLock")
    private long jq;

    @GuardedBy("mLoadLock")
    private Properties rb;

    /* renamed from: sg, reason: collision with root package name */
    @GuardedBy("mLoadLock")
    private int f20000sg;

    @GuardedBy("this")
    private long tw;

    /* renamed from: com.bytedance.sdk.component.fxn$fxn, reason: collision with other inner class name */
    public interface InterfaceC0157fxn {
        ExecutorService getExecutorService();

        HandlerThread getSafeHandlerThread(String str, int i);
    }

    public static class kg {
        final long fxn;
        final CountDownLatch gff;

        @GuardedBy("mWritingToDiskLock")
        volatile boolean hm;
        final Properties kg;
        boolean rb;

        public void fxn(boolean z, boolean z2) {
            this.rb = z;
            this.hm = z2;
            this.gff.countDown();
        }

        private kg(long j, Properties properties) {
            this.gff = new CountDownLatch(1);
            this.hm = false;
            this.rb = false;
            this.fxn = j;
            this.kg = properties;
        }
    }

    private fxn(File file) {
        Object obj = new Object();
        this.gff = obj;
        this.hm = new Object();
        this.rb = new Properties();
        this.bh = false;
        this.f20000sg = 0;
        this.hie = file;
        this.dgx = fxn(file);
        synchronized (obj) {
            this.bh = false;
        }
        InterfaceC0157fxn interfaceC0157fxn = fxn;
        if (interfaceC0157fxn == null || interfaceC0157fxn.getExecutorService() == null) {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.fxn.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    fxn.this.fxn();
                }
            }.start();
        } else {
            fxn.getExecutorService().execute(new Runnable() { // from class: com.bytedance.sdk.component.fxn.2
                @Override // java.lang.Runnable
                public void run() {
                    fxn.this.fxn();
                }
            });
        }
    }

    public static /* synthetic */ long bh(fxn fxnVar) {
        long j = fxnVar.tw;
        fxnVar.tw = 1 + j;
        return j;
    }

    public static /* synthetic */ int jq(fxn fxnVar) {
        int i = fxnVar.f20000sg;
        fxnVar.f20000sg = i - 1;
        return i;
    }

    public static /* synthetic */ int rb(fxn fxnVar) {
        int i = fxnVar.f20000sg;
        fxnVar.f20000sg = i + 1;
        return i;
    }

    private void hm() throws InterruptedException {
        while (!this.bh) {
            try {
                this.gff.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public gff kg() {
        return new gff();
    }

    public class gff implements SharedPreferences.Editor {
        private final Object kg = new Object();

        @GuardedBy("mEditorLock")
        private final Map<String, Object> gff = new HashMap();

        @GuardedBy("mEditorLock")
        private boolean hm = false;

        public gff() {
        }

        private kg kg() {
            Properties properties;
            long j;
            Object obj;
            boolean z;
            synchronized (fxn.this.gff) {
                try {
                    if (fxn.this.f20000sg > 0) {
                        Properties properties2 = new Properties();
                        properties2.putAll(fxn.this.rb);
                        fxn.this.rb = properties2;
                    }
                    properties = fxn.this.rb;
                    fxn.rb(fxn.this);
                    synchronized (this.kg) {
                        try {
                            boolean z2 = false;
                            if (this.hm) {
                                if (properties.isEmpty()) {
                                    z = false;
                                } else {
                                    properties.clear();
                                    z = true;
                                }
                                this.hm = false;
                                z2 = z;
                            }
                            for (Map.Entry<String, Object> entry : this.gff.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value == this || value == null) {
                                    if (properties.containsKey(key)) {
                                        properties.remove(key);
                                        z2 = true;
                                    }
                                } else if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                    properties.put(key, String.valueOf(value));
                                    z2 = true;
                                }
                            }
                            this.gff.clear();
                            if (z2) {
                                fxn.bh(fxn.this);
                            }
                            j = fxn.this.tw;
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new kg(j, properties);
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            fxn.this.fxn(kg(), false);
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long jCurrentTimeMillis = fxn.kg ? System.currentTimeMillis() : 0L;
            kg kgVarKg = kg();
            fxn.this.fxn(kgVarKg, true);
            try {
                kgVarKg.gff.await();
                if (fxn.kg) {
                    Log.d("TTPropHelper", fxn.this.hie.getName() + ":" + kgVarKg.fxn + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
                return kgVarKg.hm;
            } catch (InterruptedException unused) {
                if (!fxn.kg) {
                    return false;
                }
                Log.d("TTPropHelper", fxn.this.hie.getName() + ":" + kgVarKg.fxn + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                return false;
            } catch (Throwable th) {
                if (fxn.kg) {
                    Log.d("TTPropHelper", fxn.this.hie.getName() + ":" + kgVarKg.fxn + " committed after " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                }
                throw th;
            }
        }

        public gff fxn(String str, Set<String> set) {
            synchronized (this.kg) {
                this.gff.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return fxn(str, (Set<String>) set);
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public gff putInt(String str, int i) {
            synchronized (this.kg) {
                this.gff.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public gff putLong(String str, long j) {
            synchronized (this.kg) {
                this.gff.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public gff putFloat(String str, float f) {
            synchronized (this.kg) {
                this.gff.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public gff putString(String str, String str2) {
            synchronized (this.kg) {
                this.gff.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public gff putBoolean(String str, boolean z) {
            synchronized (this.kg) {
                this.gff.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public gff remove(String str) {
            synchronized (this.kg) {
                this.gff.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: fxn, reason: merged with bridge method [inline-methods] */
        public gff clear() {
            synchronized (this.kg) {
                this.hm = true;
            }
            return this;
        }
    }

    public static void fxn(@NotNull InterfaceC0157fxn interfaceC0157fxn) {
        fxn = interfaceC0157fxn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0122 A[Catch: all -> 0x0127, TryCatch #6 {all -> 0x0127, blocks: (B:39:0x0090, B:40:0x0092, B:78:0x011e, B:80:0x0122, B:84:0x012b, B:86:0x0134, B:88:0x013c, B:90:0x0148, B:98:0x0194, B:99:0x0195, B:59:0x00f0, B:77:0x011d, B:63:0x00f7, B:97:0x0193, B:96:0x018a), top: B:118:0x0090, inners: #3, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0134 A[Catch: all -> 0x0127, TryCatch #6 {all -> 0x0127, blocks: (B:39:0x0090, B:40:0x0092, B:78:0x011e, B:80:0x0122, B:84:0x012b, B:86:0x0134, B:88:0x013c, B:90:0x0148, B:98:0x0194, B:99:0x0195, B:59:0x00f0, B:77:0x011d, B:63:0x00f7, B:97:0x0193, B:96:0x018a), top: B:118:0x0090, inners: #3, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0148 A[Catch: all -> 0x0127, TRY_LEAVE, TryCatch #6 {all -> 0x0127, blocks: (B:39:0x0090, B:40:0x0092, B:78:0x011e, B:80:0x0122, B:84:0x012b, B:86:0x0134, B:88:0x013c, B:90:0x0148, B:98:0x0194, B:99:0x0195, B:59:0x00f0, B:77:0x011d, B:63:0x00f7, B:97:0x0193, B:96:0x018a), top: B:118:0x0090, inners: #3, #10 }] */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.String] */
    @androidx.annotation.GuardedBy("mWriteLock")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void kg(com.bytedance.sdk.component.fxn.kg r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.fxn.kg(com.bytedance.sdk.component.fxn$kg, boolean):void");
    }

    @RequiresApi(api = 19)
    public static fxn fxn(@NotNull Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (fxn.class) {
            try {
                if (mvp == null) {
                    mvp = new ArrayMap<>();
                }
                File file = mvp.get(str);
                if (file == null) {
                    file = new File(context.getFilesDir(), str);
                    mvp.put(str, file);
                }
                if (rlu == null) {
                    rlu = new ArrayMap<>();
                }
                fxn fxnVar = rlu.get(file);
                if (fxnVar != null) {
                    return fxnVar;
                }
                fxn fxnVar2 = new fxn(file);
                rlu.put(file, fxnVar2);
                return fxnVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static File fxn(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn() {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.fxn.fxn():void");
    }

    public String fxn(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.gff) {
            hm();
            property = this.rb.getProperty(str, str2);
        }
        return property;
    }

    public int fxn(String str, int i) {
        int i2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.gff) {
                try {
                    try {
                        hm();
                        i2 = Integer.parseInt(this.rb.getProperty(str, String.valueOf(i)));
                    } catch (NumberFormatException e) {
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i2;
        }
        return i;
    }

    public long fxn(String str, long j) {
        long j2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.gff) {
                try {
                    try {
                        hm();
                        j2 = Long.parseLong(this.rb.getProperty(str, String.valueOf(j)));
                    } catch (NumberFormatException e) {
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return j2;
        }
        return j;
    }

    public float fxn(String str, float f) {
        float f2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.gff) {
                try {
                    try {
                        hm();
                        f2 = Float.parseFloat(this.rb.getProperty(str, String.valueOf(f)));
                    } catch (NumberFormatException e) {
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return f2;
        }
        return f;
    }

    public boolean fxn(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.gff) {
                try {
                    try {
                        hm();
                        z2 = Boolean.parseBoolean(this.rb.getProperty(str, String.valueOf(z)));
                    } catch (NumberFormatException e) {
                        Log.e("TTPropHelper", e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z2;
        }
        return z;
    }

    public boolean fxn(String str) {
        boolean zContainsKey;
        synchronized (this.gff) {
            try {
                try {
                    hm();
                    zContainsKey = this.rb.containsKey(str);
                } catch (NumberFormatException e) {
                    Log.e("TTPropHelper", e.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zContainsKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fxn(final kg kgVar, final boolean z) {
        boolean z2;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.fxn.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (fxn.this.hm) {
                    try {
                        fxn.this.kg(kgVar, z);
                    } catch (OutOfMemoryError unused) {
                    }
                }
                synchronized (fxn.this.gff) {
                    fxn.jq(fxn.this);
                }
            }
        };
        if (z) {
            synchronized (this.gff) {
                z2 = this.f20000sg == 1;
            }
            if (z2) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.kg.fxn(runnable, true ^ z);
    }
}
