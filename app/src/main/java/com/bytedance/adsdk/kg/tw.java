package com.bytedance.adsdk.kg;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.bytedance.adsdk.kg.rb.jz;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes3.dex */
public class tw {
    private static final Map<String, rlu<sg>> fxn = new HashMap();
    private static final Set<Object> kg = new HashSet();
    private static final byte[] gff = {80, 75, 3, 4};

    /* renamed from: com.bytedance.adsdk.kg.tw$1 */
    public static class AnonymousClass1 implements Callable<mvp<sg>> {
        final /* synthetic */ Context fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ String kg;

        public AnonymousClass1(Context context, String str, String str2) {
            context = context;
            str = str;
            str = str2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: fxn */
        public mvp<sg> call() throws Exception {
            mvp<sg> mvpVarFxn = rb.fxn(context).fxn(context, str, str);
            if (str != null && mvpVarFxn.fxn() != null) {
                com.bytedance.adsdk.kg.gff.rb.fxn().fxn(str, mvpVarFxn.fxn());
            }
            return mvpVarFxn;
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.tw$2 */
    public static class AnonymousClass2 implements dgx<sg> {
        final /* synthetic */ String fxn;
        final /* synthetic */ AtomicBoolean kg;

        public AnonymousClass2(String str, AtomicBoolean atomicBoolean) {
            str = str;
            atomicBoolean = atomicBoolean;
        }

        @Override // com.bytedance.adsdk.kg.dgx
        public void fxn(sg sgVar) {
            tw.fxn.remove(str);
            atomicBoolean.set(true);
            if (tw.fxn.size() == 0) {
                tw.kg(true);
            }
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.tw$3 */
    public static class AnonymousClass3 implements dgx<Throwable> {
        final /* synthetic */ String fxn;
        final /* synthetic */ AtomicBoolean kg;

        public AnonymousClass3(String str, AtomicBoolean atomicBoolean) {
            str = str;
            atomicBoolean = atomicBoolean;
        }

        @Override // com.bytedance.adsdk.kg.dgx
        public void fxn(Throwable th) {
            tw.fxn.remove(str);
            atomicBoolean.set(true);
            if (tw.fxn.size() == 0) {
                tw.kg(true);
            }
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.tw$4 */
    public static class AnonymousClass4 implements Callable<mvp<sg>> {
        final /* synthetic */ Context fxn;
        final /* synthetic */ String gff;
        final /* synthetic */ String kg;

        public AnonymousClass4(Context context, String str, String str2) {
            context = context;
            str = str;
            str = str2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: fxn */
        public mvp<sg> call() throws Exception {
            return tw.gff(context, str, str);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.tw$5 */
    public static class AnonymousClass5 implements Callable<mvp<sg>> {
        final /* synthetic */ WeakReference fxn;
        final /* synthetic */ int gff;
        final /* synthetic */ String hm;
        final /* synthetic */ Context kg;

        public AnonymousClass5(WeakReference weakReference, Context context, int i, String str) {
            weakReference = weakReference;
            context = context;
            i = i;
            str = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: fxn */
        public mvp<sg> call() throws Exception {
            Context context = (Context) weakReference.get();
            if (context == null) {
                context = context;
            }
            return tw.kg(context, i, str);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.tw$6 */
    public static class AnonymousClass6 implements Callable<mvp<sg>> {
        final /* synthetic */ InputStream fxn;
        final /* synthetic */ String kg;

        public AnonymousClass6(InputStream inputStream, String str) {
            inputStream = inputStream;
            str = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: fxn */
        public mvp<sg> call() throws Exception {
            return tw.kg(inputStream, str);
        }
    }

    /* renamed from: com.bytedance.adsdk.kg.tw$7 */
    public static class AnonymousClass7 implements Callable<mvp<sg>> {
        public AnonymousClass7() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: fxn */
        public mvp<sg> call() throws Exception {
            return new mvp<>(sgVar);
        }
    }

    public static mvp<sg> gff(Context context, String str) {
        return gff(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static rlu<sg> kg(Context context, String str) {
        return kg(context, str, "asset_".concat(String.valueOf(str)));
    }

    public static rlu<sg> fxn(Context context, String str) {
        return fxn(context, str, "url_".concat(String.valueOf(str)));
    }

    public static mvp<sg> gff(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return kg(context.getAssets().open(str), str2);
            }
            return fxn(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new mvp<>((Throwable) e);
        }
    }

    public static rlu<sg> kg(Context context, String str, String str2) {
        return fxn(str2, new Callable<mvp<sg>>() { // from class: com.bytedance.adsdk.kg.tw.4
            final /* synthetic */ Context fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ String kg;

            public AnonymousClass4(Context context2, String str3, String str22) {
                context = context2;
                str = str3;
                str = str22;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: fxn */
            public mvp<sg> call() throws Exception {
                return tw.gff(context, str, str);
            }
        });
    }

    public static rlu<sg> fxn(Context context, String str, String str2) {
        return fxn(str2, new Callable<mvp<sg>>() { // from class: com.bytedance.adsdk.kg.tw.1
            final /* synthetic */ Context fxn;
            final /* synthetic */ String gff;
            final /* synthetic */ String kg;

            public AnonymousClass1(Context context2, String str3, String str22) {
                context = context2;
                str = str3;
                str = str22;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: fxn */
            public mvp<sg> call() throws Exception {
                mvp<sg> mvpVarFxn = rb.fxn(context).fxn(context, str, str);
                if (str != null && mvpVarFxn.fxn() != null) {
                    com.bytedance.adsdk.kg.gff.rb.fxn().fxn(str, mvpVarFxn.fxn());
                }
                return mvpVarFxn;
            }
        });
    }

    public static rlu<sg> fxn(Context context, int i) {
        return fxn(context, i, gff(context, i));
    }

    public static mvp<sg> kg(Context context, int i) {
        return kg(context, i, gff(context, i));
    }

    public static rlu<sg> fxn(Context context, int i, String str) {
        return fxn(str, new Callable<mvp<sg>>() { // from class: com.bytedance.adsdk.kg.tw.5
            final /* synthetic */ WeakReference fxn;
            final /* synthetic */ int gff;
            final /* synthetic */ String hm;
            final /* synthetic */ Context kg;

            public AnonymousClass5(WeakReference weakReference, Context context2, int i2, String str2) {
                weakReference = weakReference;
                context = context2;
                i = i2;
                str = str2;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: fxn */
            public mvp<sg> call() throws Exception {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = context;
                }
                return tw.kg(context2, i, str);
            }
        });
    }

    public static mvp<sg> kg(Context context, int i, String str) {
        try {
            return kg(context.getResources().openRawResource(i), gff(context, i));
        } catch (Resources.NotFoundException e) {
            return new mvp<>((Throwable) e);
        }
    }

    private static String gff(Context context, int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append(fxn(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static mvp<sg> kg(InputStream inputStream, String str) {
        return fxn(inputStream, str, true);
    }

    private static boolean fxn(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static mvp<sg> kg(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        FileOutputStream fileOutputStream;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            sg sgVarFxn = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().endsWith(".json")) {
                    sgVarFxn = fxn(new JsonReader(new InputStreamReader(zipInputStream)), (String) null, false).fxn();
                } else if (!name.endsWith(PictureMimeType.PNG) && !name.endsWith(".webp") && !name.endsWith(PictureMimeType.JPG) && !name.endsWith(".jpeg")) {
                    if (!name.endsWith(".ttf") && !name.endsWith(".otf")) {
                        zipInputStream.closeEntry();
                    } else if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] strArrSplit = name.split("/");
                        String str2 = strArrSplit[strArrSplit.length - 1];
                        String str3 = str2.split("\\.")[0];
                        File file = new File(context.getCacheDir(), str2);
                        new FileOutputStream(file);
                        try {
                            fileOutputStream = new FileOutputStream(file);
                        } catch (Throwable unused) {
                        }
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                            }
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                file.getAbsolutePath();
                            }
                            map2.put(str3, typefaceCreateFromFile);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        }
                    }
                } else if (name.contains("../")) {
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                } else {
                    String[] strArrSplit2 = name.split("/");
                    map.put(strArrSplit2[strArrSplit2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (sgVarFxn == null) {
                return new mvp<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                hie hieVarFxn = fxn(sgVarFxn, (String) entry.getKey());
                if (hieVarFxn != null) {
                    hieVarFxn.fxn(com.bytedance.adsdk.kg.bh.bh.fxn((Bitmap) entry.getValue(), hieVarFxn.fxn(), hieVarFxn.kg()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z = false;
                for (com.bytedance.adsdk.kg.gff.gff gffVar : sgVarFxn.ckl().values()) {
                    if (gffVar.fxn().equals(entry2.getKey())) {
                        gffVar.fxn((Typeface) entry2.getValue());
                        z = true;
                    }
                }
                if (!z) {
                }
            }
            if (map.isEmpty()) {
                Iterator<Map.Entry<String, hie>> it = sgVarFxn.xdg().entrySet().iterator();
                while (it.hasNext()) {
                    hie value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String strJq = value.jq();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (strJq.startsWith("data:") && strJq.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strJq.substring(strJq.indexOf(44) + 1), 0);
                            value.fxn(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException unused2) {
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, hie> entry3 : sgVarFxn.xdg().entrySet()) {
                if (entry3.getValue().dgx() == null) {
                    return new mvp<>((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().jq()));
                }
            }
            if (str != null) {
                com.bytedance.adsdk.kg.gff.rb.fxn().fxn(str, sgVarFxn);
            }
            return new mvp<>(sgVarFxn);
        } catch (IOException e) {
            return new mvp<>((Throwable) e);
        }
    }

    public static rlu<sg> fxn(InputStream inputStream, String str) {
        return fxn(str, new Callable<mvp<sg>>() { // from class: com.bytedance.adsdk.kg.tw.6
            final /* synthetic */ InputStream fxn;
            final /* synthetic */ String kg;

            public AnonymousClass6(InputStream inputStream2, String str2) {
                inputStream = inputStream2;
                str = str2;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: fxn */
            public mvp<sg> call() throws Exception {
                return tw.kg(inputStream, str);
            }
        });
    }

    private static mvp<sg> fxn(InputStream inputStream, String str, boolean z) throws IOException {
        try {
            return fxn(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                com.bytedance.adsdk.kg.bh.bh.fxn(inputStream);
            }
        }
    }

    public static mvp<sg> fxn(JsonReader jsonReader, String str) {
        return fxn(jsonReader, str, true);
    }

    private static mvp<sg> fxn(JsonReader jsonReader, String str, boolean z) throws IOException {
        try {
            try {
                sg sgVarFxn = jz.fxn(jsonReader);
                com.bytedance.adsdk.kg.gff.rb.fxn().fxn(str, sgVarFxn);
                mvp<sg> mvpVar = new mvp<>(sgVarFxn);
                if (z) {
                    fxn(jsonReader);
                }
                return mvpVar;
            } catch (Exception e) {
                mvp<sg> mvpVar2 = new mvp<>(e);
                if (z) {
                    fxn(jsonReader);
                }
                return mvpVar2;
            }
        } catch (Throwable th) {
            if (z) {
                fxn(jsonReader);
            }
            throw th;
        }
    }

    public static void fxn(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static mvp<sg> fxn(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        try {
            return kg(context, zipInputStream, str);
        } finally {
            com.bytedance.adsdk.kg.bh.bh.fxn(zipInputStream);
        }
    }

    private static hie fxn(sg sgVar, String str) {
        for (hie hieVar : sgVar.xdg().values()) {
            if (hieVar.jq().equals(str)) {
                return hieVar;
            }
        }
        return null;
    }

    private static rlu<sg> fxn(String str, Callable<mvp<sg>> callable) {
        sg sgVarFxn = str == null ? null : com.bytedance.adsdk.kg.gff.rb.fxn().fxn(str);
        if (sgVarFxn != null) {
            return new rlu<>(new Callable<mvp<sg>>() { // from class: com.bytedance.adsdk.kg.tw.7
                public AnonymousClass7() {
                }

                @Override // java.util.concurrent.Callable
                /* renamed from: fxn */
                public mvp<sg> call() throws Exception {
                    return new mvp<>(sgVar);
                }
            });
        }
        if (str != null) {
            Map<String, rlu<sg>> map = fxn;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        rlu<sg> rluVar = new rlu<>(callable);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            rluVar.fxn(new dgx<sg>() { // from class: com.bytedance.adsdk.kg.tw.2
                final /* synthetic */ String fxn;
                final /* synthetic */ AtomicBoolean kg;

                public AnonymousClass2(String str2, AtomicBoolean atomicBoolean2) {
                    str = str2;
                    atomicBoolean = atomicBoolean2;
                }

                @Override // com.bytedance.adsdk.kg.dgx
                public void fxn(sg sgVar) {
                    tw.fxn.remove(str);
                    atomicBoolean.set(true);
                    if (tw.fxn.size() == 0) {
                        tw.kg(true);
                    }
                }
            });
            rluVar.gff(new dgx<Throwable>() { // from class: com.bytedance.adsdk.kg.tw.3
                final /* synthetic */ String fxn;
                final /* synthetic */ AtomicBoolean kg;

                public AnonymousClass3(String str2, AtomicBoolean atomicBoolean2) {
                    str = str2;
                    atomicBoolean = atomicBoolean2;
                }

                @Override // com.bytedance.adsdk.kg.dgx
                public void fxn(Throwable th) {
                    tw.fxn.remove(str);
                    atomicBoolean.set(true);
                    if (tw.fxn.size() == 0) {
                        tw.kg(true);
                    }
                }
            });
            if (!atomicBoolean2.get()) {
                Map<String, rlu<sg>> map2 = fxn;
                map2.put(str2, rluVar);
                if (map2.size() == 1) {
                    kg(false);
                }
            }
        }
        return rluVar;
    }

    public static void kg(boolean z) {
        ArrayList arrayList = new ArrayList(kg);
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList.get(i);
        }
    }
}
