package com.kwai.network.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.JsonReader;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes6.dex */
public class vd {
    public static final Map<String, de<ud>> a = new HashMap();

    public static class a implements yd<Throwable> {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.kwai.network.a.yd
        public void a(Throwable th) {
            vd.a.remove(this.a);
        }
    }

    public static class b implements Callable<be<ud>> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public b(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        public be<ud> call() {
            Context context = this.a;
            String str = this.b;
            try {
                String str2 = "asset_" + str;
                return str.endsWith(".zip") ? vd.a(new ZipInputStream(context.getAssets().open(str)), str2) : vd.a(context.getAssets().open(str), str2, true);
            } catch (IOException e) {
                return new be<>((Throwable) e);
            }
        }
    }

    public static class c implements Callable<be<ud>> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ int b;

        public c(Context context, int i) {
            this.a = context;
            this.b = i;
        }

        @Override // java.util.concurrent.Callable
        public be<ud> call() throws Resources.NotFoundException {
            Context context = this.a;
            int i = this.b;
            try {
                return vd.a(context.getResources().openRawResource(i), "rawRes_" + i, true);
            } catch (Resources.NotFoundException e) {
                return new be<>((Throwable) e);
            }
        }
    }

    public static class d implements Callable<be<ud>> {
        public final /* synthetic */ JsonReader a;
        public final /* synthetic */ String b;

        public d(JsonReader jsonReader, String str) {
            this.a = jsonReader;
            this.b = str;
        }

        @Override // java.util.concurrent.Callable
        public be<ud> call() {
            JsonReader jsonReader = this.a;
            String str = this.b;
            try {
                ud udVarA = ph.a(jsonReader);
                vf.b.a(str, udVarA);
                return new be<>(udVarA);
            } catch (Exception e) {
                return new be<>((Throwable) e);
            }
        }
    }

    public static class e implements Callable<be<ud>> {
        public final /* synthetic */ ud a;

        public e(ud udVar) {
            this.a = udVar;
        }

        @Override // java.util.concurrent.Callable
        public be<ud> call() {
            Log.d("Gabe", "call\treturning from cache");
            return new be<>(this.a);
        }
    }

    public static class f implements yd<ud> {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // com.kwai.network.a.yd
        public void a(ud udVar) {
            ud udVar2 = udVar;
            String str = this.a;
            if (str != null) {
                vf.b.a(str, udVar2);
            }
            vd.a.remove(this.a);
        }
    }

    @WorkerThread
    public static be<ud> a(ZipInputStream zipInputStream, @Nullable String str) {
        try {
            return b(zipInputStream, str);
        } finally {
            com.kwai.network.a.f.a(zipInputStream);
        }
    }

    public static de<ud> b(Context context, String str) {
        return new de<>(new mh(new nh(context, str)), false);
    }

    public static de<ud> a(Context context, String str) {
        return a(str, new b(context.getApplicationContext(), str));
    }

    public static de<ud> a(JsonReader jsonReader, @Nullable String str) {
        return a(str, new d(jsonReader, str));
    }

    public static de<ud> a(@Nullable String str, Callable<be<ud>> callable) {
        vf vfVar = vf.b;
        vfVar.getClass();
        ud udVar = str == null ? null : vfVar.a.get(str);
        if (udVar != null) {
            return new de<>(new e(udVar), false);
        }
        Map<String, de<ud>> map = a;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        de<ud> deVar = new de<>(callable, false);
        deVar.b(new f(str));
        deVar.a(new a(str));
        map.put(str, deVar);
        return deVar;
    }

    @WorkerThread
    public static be<ud> b(ZipInputStream zipInputStream, @Nullable String str) throws IOException {
        xd next;
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            ud udVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (!name.contains("../")) {
                    if (!name.contains("__MACOSX")) {
                        if (name.contains(".json")) {
                            udVar = a(zipInputStream, str, false).a;
                        } else if (name.contains(PictureMimeType.PNG)) {
                            map.put(nextEntry.getName().split("/")[r1.length - 1], BitmapFactory.decodeStream(zipInputStream));
                        }
                        nextEntry = zipInputStream.getNextEntry();
                    }
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                }
            }
            if (udVar == null) {
                return new be<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator<xd> it = udVar.d.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.b.equals(str2)) {
                        break;
                    }
                }
                if (next != null) {
                    next.c = (Bitmap) entry.getValue();
                }
            }
            for (Map.Entry<String, xd> entry2 : udVar.d.entrySet()) {
                if (entry2.getValue().c == null) {
                    return new be<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().b));
                }
            }
            vf.b.a(str, udVar);
            return new be<>(udVar);
        } catch (IOException e2) {
            return new be<>((Throwable) e2);
        }
    }

    @WorkerThread
    public static be<ud> a(InputStream inputStream, @Nullable String str, boolean z) {
        be<ud> beVar;
        try {
            try {
                ud udVarA = ph.a(new JsonReader(new InputStreamReader(inputStream)));
                vf.b.a(str, udVarA);
                beVar = new be<>(udVarA);
            } catch (Exception e2) {
                beVar = new be<>(e2);
            }
            return beVar;
        } finally {
            if (z) {
                com.kwai.network.a.f.a(inputStream);
            }
        }
    }

    public static de<ud> a(Context context, @RawRes int i) {
        return a("rawRes_" + i, new c(context.getApplicationContext(), i));
    }
}
