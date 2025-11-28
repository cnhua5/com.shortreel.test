package com.kwai.network.a;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.b8;
import com.kwai.network.a.dc;
import com.kwai.network.a.fc;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import p062OO0oOO0o.EnumC1054oOooooOooo;

@tw({EnumC1054oOooooOooo.MAX})
/* loaded from: classes6.dex */
public class hx extends bx {

    public class a extends ad {
        public a(hx hxVar, Context context) {
            super(context);
        }

        @Override // com.kwai.network.a.ad
        public HttpURLConnection b(String str, Object obj) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(Uri.encode(str, "@#&=*+-_.,:!?()/~'%")).openConnection();
            f.b(httpURLConnection);
            httpURLConnection.setConnectTimeout(this.b);
            httpURLConnection.setReadTimeout(this.c);
            return httpURLConnection;
        }
    }

    @Override // com.kwai.network.a.bx
    public int a() {
        return 1002002;
    }

    @Override // com.kwai.network.a.bx
    public String b() {
        return "ImageInitTask";
    }

    @Override // com.kwai.network.a.bx
    public String a(@Nullable Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("图片库初始化失败。t = ");
        sb.append(th != null ? th.toString() : "");
        return sb.toString();
    }

    @Override // com.kwai.network.a.bx
    public void a(@NonNull Context context) {
        rb ubVar;
        fc.a aVar = new fc.a(context.getApplicationContext());
        ExecutorService executorServiceC = b8.c();
        if (aVar.l != 3 || aVar.m != 3 || aVar.o != fc.a.A) {
            jd.c("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
        }
        aVar.g = executorServiceC;
        ExecutorService executorServiceB = b8.b();
        if (aVar.l != 3 || aVar.m != 3 || aVar.o != fc.a.A) {
            jd.c("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
        }
        aVar.h = executorServiceB;
        nd.a(b8.c, "forKsImageLoaderTaskDistributor");
        aVar.i = b8.a("imageLoaderDistributor", new b8.b());
        aVar.n = true;
        xb xbVar = new xb();
        if (aVar.t != null) {
            jd.c("diskCache() and diskCacheFileNameGenerator() calls overlap each other", new Object[0]);
        }
        aVar.u = xbVar;
        if (aVar.t != null) {
            jd.c("diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other", new Object[0]);
        }
        aVar.q = 52428800;
        rc rcVar = rc.LIFO;
        if (aVar.g != null || aVar.h != null) {
            jd.c("threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls.", new Object[0]);
        }
        aVar.o = rcVar;
        Intrinsics.checkNotNullParameter(context, "context");
        File fileB = f.b(context);
        Intrinsics.checkNotNullExpressionValue(fileB, "SDKStoryUtils.getBaseCacheDir(context)");
        String path = fileB.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "SDKStoryUtils.getBaseCacheDir(context).path");
        aVar.v = path;
        aVar.w = new a(this, context);
        ec ecVarA = ec.a();
        if (aVar.g == null) {
            aVar.g = aa.a(aVar.l, aVar.m, aVar.o);
        } else {
            aVar.j = true;
        }
        if (aVar.h == null) {
            aVar.h = aa.a(aVar.l, aVar.m, aVar.o);
        } else {
            aVar.k = true;
        }
        if (aVar.i == null) {
            aVar.i = Executors.newCachedThreadPool(new bc(5, "uil-pool-d-"));
        }
        if (aVar.t == null) {
            if (aVar.u == null) {
                aVar.u = new wb();
            }
            if (aVar.v == null) {
                aVar.v = aVar.a.getExternalCacheDir().getPath();
            }
            vb vbVar = aVar.u;
            long j = aVar.q;
            int i = aVar.r;
            String str = aVar.v;
            File file = new File(str);
            File file2 = new File(file, "ksad-images");
            File file3 = (file2.exists() || file2.mkdir()) ? file2 : file;
            if (j > 0 || i > 0) {
                File file4 = new File(str);
                File file5 = new File(str, "ksad-images");
                try {
                    ubVar = new ub((file5.exists() || file5.mkdir()) ? file5 : file4, file3, vbVar, j, i);
                } catch (IOException e) {
                    jd.a(e);
                }
                aVar.t = ubVar;
            } else {
                ubVar = new tb(new File(str), file3, vbVar);
                aVar.t = ubVar;
            }
        }
        if (aVar.s == null) {
            Context context2 = aVar.a;
            int i2 = aVar.p;
            if (i2 == 0) {
                ActivityManager activityManager = (ActivityManager) context2.getSystemService("activity");
                int memoryClass = activityManager.getMemoryClass();
                if ((context2.getApplicationInfo().flags & 1048576) != 0) {
                    memoryClass = activityManager.getLargeMemoryClass();
                }
                i2 = (memoryClass * 1048576) / 8;
            }
            aVar.s = new ac(i2);
        }
        if (aVar.n) {
            aVar.s = new zb(aVar.s, new kd());
        }
        if (aVar.w == null) {
            aVar.w = new ad(aVar.a, 5000, 20000);
        }
        if (aVar.x == null) {
            aVar.x = new wc(aVar.z);
        }
        if (aVar.y == null) {
            aVar.y = new dc(new dc.a());
        }
        ecVarA.a(new fc(aVar));
        ServiceManager.register(b0.class, new dw());
    }
}
