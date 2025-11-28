package com.bytedance.sdk.shortplay.a.b;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.shortplay.a.g;
import com.bytedance.sdk.shortplay.a.k;
import com.bytedance.sdk.shortplay.a.l;
import com.thinkup.core.common.o0.nn;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Okio;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a implements Interceptor {
    private final ConcurrentHashMap<String, C0231a> a = new ConcurrentHashMap<>();
    private File b;
    private String c;

    /* renamed from: com.bytedance.sdk.shortplay.a.b.a$a, reason: collision with other inner class name */
    public static class C0231a {
        public final long a;
        public final int b;

        public C0231a(JSONObject jSONObject) {
            this.a = jSONObject.optLong(nn.o.on, 0L) * 1000;
            this.b = jSONObject.optInt(MetricsSQLiteCacheKt.METRICS_COUNT, 0);
        }

        public final String toString() {
            return super.toString();
        }
    }

    public static class b {
        public static a a = new a();
    }

    public static a a() {
        return b.a;
    }

    private void b() {
        String strA = com.bytedance.sdk.shortplay.a.d.a.a("req_cache_strategy", "");
        String str = this.c;
        if (str == null || !str.equals(strA)) {
            this.c = strA;
            this.a.clear();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strA);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.a.put(next, new C0231a(jSONObject.getJSONObject(next)));
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public final Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        File fileA;
        Request request = chain.request();
        request.url();
        com.bytedance.sdk.shortplay.a.b.b bVar = (com.bytedance.sdk.shortplay.a.b.b) request.tag(com.bytedance.sdk.shortplay.a.b.b.class);
        if (bVar != null) {
            b();
            C0231a c0231a = this.a.get(bVar.a);
            if (c0231a != null && c0231a.b > 0 && c0231a.a > 0 && (fileA = a(bVar.a())) != null && fileA.exists()) {
                if (fileA.lastModified() + c0231a.a > System.currentTimeMillis()) {
                    return new Response.Builder().code(200).request(request).protocol(Protocol.HTTP_1_1).message("OK").addHeader("X-From-Cache", "1").body(ResponseBody.create(Okio.buffer(Okio.source(new FileInputStream(fileA))), k.a, fileA.length())).build();
                }
                fileA.delete();
            }
        }
        try {
            return chain.proceed(chain.request());
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException(th);
        }
    }

    @Nullable
    private File a(@Nullable String str) {
        Context contextA;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.b == null && (contextA = l.a()) != null) {
            this.b = new File(contextA.getCacheDir(), "pssdk" + File.separator + "rq");
        }
        File file = this.b;
        if (file == null) {
            return null;
        }
        if (!file.exists()) {
            this.b.mkdirs();
        }
        return new File(this.b, str);
    }

    public final void a(Response response, String str) throws IOException {
        final com.bytedance.sdk.shortplay.a.b.b bVar;
        File fileA;
        File[] fileArrListFiles;
        if (response.receivedResponseAtMillis() == 0 || TextUtils.isEmpty(g.k()) || (bVar = (com.bytedance.sdk.shortplay.a.b.b) response.request().tag(com.bytedance.sdk.shortplay.a.b.b.class)) == null) {
            return;
        }
        b();
        C0231a c0231a = this.a.get(bVar.a);
        if (c0231a == null || c0231a.b <= 0 || c0231a.a <= 0 || (fileA = a(bVar.a())) == null) {
            return;
        }
        File parentFile = fileA.getParentFile();
        if (parentFile != null && parentFile.exists() && parentFile.isDirectory() && (fileArrListFiles = parentFile.listFiles(new FilenameFilter() { // from class: com.bytedance.sdk.shortplay.a.b.a.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(bVar.a);
            }
        })) != null && fileArrListFiles.length >= c0231a.b) {
            Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.bytedance.sdk.shortplay.a.b.a.2
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(File file, File file2) {
                    return Long.compare(file.lastModified(), file2.lastModified());
                }
            });
            for (int i = 0; i < fileArrListFiles.length && fileArrListFiles.length - i >= c0231a.b; i++) {
                fileArrListFiles[i].delete();
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileA);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
        } catch (IOException unused) {
        }
    }
}
