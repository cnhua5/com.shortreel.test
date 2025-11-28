package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.luck.picture.lib.config.PictureMimeType;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;
import p031O0oO0O0oO0.O0O0oO0O0o;
import p040O0oooO0ooo.Oo00oOo00o;
import p074OOOoOOOo.oOoOoOoO;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;
import p081OOo0OOo0.O000oO000o;

/* renamed from: com.airbnb.lottie.O0oooŷO0oooـŷ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2434O0oooO0ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final Map f7032oOooOoOooO = new HashMap();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Set f7033oOooooOooo = new HashSet();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final byte[] f7031oOoOoOoO = {80, 75, 3, 4};

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final byte[] f7030oOOoooOOoo = {31, -117, 8};

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static /* synthetic */ void m5969O0O0oO0O0o(String str, AtomicBoolean atomicBoolean, C2427O0OooO0Ooo c2427O0OooO0Ooo) {
        Map map = f7032oOooOoOooO;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m5997Ooo00Ooo00(true);
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static C2451o000oo000o m5970O0OOoO0OOo(final String str, Callable callable, Runnable runnable) {
        C2427O0OooO0Ooo c2427O0OooO0OooM536oOooOoOooO = str == null ? null : O0O0oO0O0o.m534oOooooOooo().m536oOooOoOooO(str);
        C2451o000oo000o c2451o000oo000o = c2427O0OooO0OooM536oOooOoOooO != null ? new C2451o000oo000o(c2427O0OooO0OooM536oOooOoOooO) : null;
        if (str != null) {
            Map map = f7032oOooOoOooO;
            if (map.containsKey(str)) {
                c2451o000oo000o = (C2451o000oo000o) map.get(str);
            }
        }
        if (c2451o000oo000o != null) {
            if (runnable != null) {
                runnable.run();
            }
            return c2451o000oo000o;
        }
        C2451o000oo000o c2451o000oo000o2 = new C2451o000oo000o(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c2451o000oo000o2.m6126oOOoooOOoo(new InterfaceC2449OoooOooo() { // from class: com.airbnb.lottie.O0oOOŲO0oOOࢲŲ
                @Override // com.airbnb.lottie.InterfaceC2449OoooOooo
                public final void onResult(Object obj) {
                    AbstractC2434O0oooO0ooo.m5969O0O0oO0O0o(str, atomicBoolean, (C2427O0OooO0Ooo) obj);
                }
            });
            c2451o000oo000o2.m6127oOoOoOoO(new InterfaceC2449OoooOooo() { // from class: com.airbnb.lottie.O0oOoųO0oOoৈų
                @Override // com.airbnb.lottie.InterfaceC2449OoooOooo
                public final void onResult(Object obj) {
                    AbstractC2434O0oooO0ooo.m6001oOooOoOooO(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map map2 = f7032oOooOoOooO;
                map2.put(str, c2451o000oo000o2);
                if (map2.size() == 1) {
                    m5997Ooo00Ooo00(false);
                }
            }
        }
        return c2451o000oo000o2;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static C2446Oooo0Oooo0 m5971O0Oo0O0Oo0(C2427O0OooO0Ooo c2427O0OooO0Ooo, String str) {
        for (C2446Oooo0Oooo0 c2446Oooo0Oooo0 : c2427O0OooO0Ooo.m5950O0OooO0Ooo().values()) {
            if (c2446Oooo0Oooo0.m6112oOoOoOoO().equals(str)) {
                return c2446Oooo0Oooo0;
            }
        }
        return null;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static C2451o000oo000o m5972O0OooO0Ooo(Context context, String str) {
        return m5973O0o00O0o00(context, str, "asset_" + str);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static C2451o000oo000o m5973O0o00O0o00(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m5970O0OOoO0OOo(str2, new Callable() { // from class: com.airbnb.lottie.O0oO0űO0oO0ƙű
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC2434O0oooO0ooo.m5975O0o0oO0o0o(applicationContext, str, str2);
            }
        }, null);
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static o000o000 m5974O0o0OO0o0O(Context context, String str) {
        return m5975O0o0oO0o0o(context, str, "asset_" + str);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static o000o000 m5975O0o0oO0o0o(Context context, String str, String str2) {
        C2427O0OooO0Ooo c2427O0OooO0OooM536oOooOoOooO = str2 == null ? null : O0O0oO0O0o.m534oOooooOooo().m536oOooOoOooO(str2);
        if (c2427O0OooO0OooM536oOooOoOooO != null) {
            return new o000o000(c2427O0OooO0OooM536oOooOoOooO);
        }
        try {
            return m5976O0oO0O0oO0(context, context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new o000o000((Throwable) e);
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static o000o000 m5976O0oO0O0oO0(Context context, InputStream inputStream, String str) {
        C2427O0OooO0Ooo c2427O0OooO0OooM536oOooOoOooO = str == null ? null : O0O0oO0O0o.m534oOooooOooo().m536oOooOoOooO(str);
        if (c2427O0OooO0OooM536oOooOoOooO != null) {
            return new o000o000(c2427O0OooO0OooM536oOooOoOooO);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
            return m5994OoOoOOoOoO(bufferedSourceBuffer).booleanValue() ? m5992OoO0OoO0(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str) : m5993OoOO0OoOO0(bufferedSourceBuffer).booleanValue() ? m5978O0oOoO0oOo(new GZIPInputStream(bufferedSourceBuffer.inputStream()), str) : m5981O0ooO0oo(oOoOoOoO.m1564Oo0oOOo0oO(bufferedSourceBuffer), str);
        } catch (IOException e) {
            return new o000o000((Throwable) e);
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static C2451o000oo000o m5977O0oOOO0oOO(final InputStream inputStream, final String str) {
        return m5970O0OOoO0OOo(str, new Callable() { // from class: com.airbnb.lottie.O0o0OŮO0o0OࢎŮ
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC2434O0oooO0ooo.m5978O0oOoO0oOo(inputStream, str);
            }
        }, new Runnable() { // from class: com.airbnb.lottie.O0o0oůO0o0oͻů
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                AbstractC1103O0o0oO0o0o.m1699oOoOoOoO(inputStream);
            }
        });
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static o000o000 m5978O0oOoO0oOo(InputStream inputStream, String str) {
        return m5979O0oo0O0oo0(inputStream, str, true);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static o000o000 m5979O0oo0O0oo0(InputStream inputStream, String str, boolean z) {
        return m5983OOo0OOo0(Okio.source(inputStream), str, z);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static o000o000 m5980O0oooO0ooo(oOoOoOoO oooooooo, String str, boolean z) {
        return m5982OOOoOOOo(oooooooo, str, z);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static o000o000 m5981O0ooO0oo(oOoOoOoO oooooooo, String str) {
        return m5980O0oooO0ooo(oooooooo, str, true);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static o000o000 m5982OOOoOOOo(oOoOoOoO oooooooo, String str, boolean z) throws IOException {
        C2427O0OooO0Ooo c2427O0OooO0OooM536oOooOoOooO;
        try {
            if (str == null) {
                c2427O0OooO0OooM536oOooOoOooO = null;
            } else {
                try {
                    c2427O0OooO0OooM536oOooOoOooO = O0O0oO0O0o.m534oOooooOooo().m536oOooOoOooO(str);
                } catch (Exception e) {
                    o000o000 o000o000Var = new o000o000((Throwable) e);
                    if (z) {
                        AbstractC1103O0o0oO0o0o.m1699oOoOoOoO(oooooooo);
                    }
                    return o000o000Var;
                }
            }
            if (c2427O0OooO0OooM536oOooOoOooO != null) {
                o000o000 o000o000Var2 = new o000o000(c2427O0OooO0OooM536oOooOoOooO);
                if (z) {
                    AbstractC1103O0o0oO0o0o.m1699oOoOoOoO(oooooooo);
                }
                return o000o000Var2;
            }
            C2427O0OooO0Ooo c2427O0OooO0OooM870oOooOoOooO = Oo00oOo00o.m870oOooOoOooO(oooooooo);
            if (str != null) {
                O0O0oO0O0o.m534oOooooOooo().m535oOoOoOoO(str, c2427O0OooO0OooM870oOooOoOooO);
            }
            o000o000 o000o000Var3 = new o000o000(c2427O0OooO0OooM870oOooOoOooO);
            if (z) {
                AbstractC1103O0o0oO0o0o.m1699oOoOoOoO(oooooooo);
            }
            return o000o000Var3;
        } catch (Throwable th) {
            if (z) {
                AbstractC1103O0o0oO0o0o.m1699oOoOoOoO(oooooooo);
            }
            throw th;
        }
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static o000o000 m5983OOo0OOo0(Source source, String str, boolean z) {
        return m5982OOOoOOOo(oOoOoOoO.m1564Oo0oOOo0oO(Okio.buffer(source)), str, z);
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static C2451o000oo000o m5984OOoOOOoO(Context context, int i) {
        return m5985Oo00oOo00o(context, i, m5998Ooo0OOoo0O(context, i));
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public static C2451o000oo000o m5985Oo00oOo00o(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m5970O0OOoO0OOo(str, new Callable() { // from class: com.airbnb.lottie.O0oo0ŴO0oo0ဉŴ
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC2434O0oooO0ooo.m6000oOoOoOoO(weakReference, applicationContext, i, str);
            }
        }, null);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static o000o000 m5986Oo0OOOo0OO(Context context, int i) {
        return m5987Oo0OoOo0Oo(context, i, m5998Ooo0OOoo0O(context, i));
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static o000o000 m5987Oo0OoOo0Oo(Context context, int i, String str) {
        C2427O0OooO0Ooo c2427O0OooO0OooM536oOooOoOooO = str == null ? null : O0O0oO0O0o.m534oOooooOooo().m536oOooOoOooO(str);
        if (c2427O0OooO0OooM536oOooOoOooO != null) {
            return new o000o000(c2427O0OooO0OooM536oOooOoOooO);
        }
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            if (m5994OoOoOOoOoO(bufferedSourceBuffer).booleanValue()) {
                return m5992OoO0OoO0(context, new ZipInputStream(bufferedSourceBuffer.inputStream()), str);
            }
            if (!m5993OoOO0OoOO0(bufferedSourceBuffer).booleanValue()) {
                return m5981O0ooO0oo(oOoOoOoO.m1564Oo0oOOo0oO(bufferedSourceBuffer), str);
            }
            try {
                return m5978O0oOoO0oOo(new GZIPInputStream(bufferedSourceBuffer.inputStream()), str);
            } catch (IOException e) {
                return new o000o000((Throwable) e);
            }
        } catch (Resources.NotFoundException e2) {
            return new o000o000((Throwable) e2);
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public static C2451o000oo000o m5988Oo0o0Oo0o0(Context context, String str) {
        return m5989Oo0oOOo0oO(context, str, "url_" + str);
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public static C2451o000oo000o m5989Oo0oOOo0oO(final Context context, final String str, final String str2) {
        return m5970O0OOoO0OOo(str2, new Callable() { // from class: com.airbnb.lottie.O0o00ŬO0o00̹Ŭ
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC2434O0oooO0ooo.m6002oOooooOooo(context, str, str2);
            }
        }, null);
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static o000o000 m5990OoO0OOoO0O(Context context, ZipInputStream zipInputStream, String str) throws IOException {
        C2427O0OooO0Ooo c2427O0OooO0OooM536oOooOoOooO;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            c2427O0OooO0OooM536oOooOoOooO = null;
        } else {
            try {
                c2427O0OooO0OooM536oOooOoOooO = O0O0oO0O0o.m534oOooooOooo().m536oOooOoOooO(str);
            } catch (IOException e) {
                return new o000o000((Throwable) e);
            }
        }
        if (c2427O0OooO0OooM536oOooOoOooO != null) {
            return new o000o000(c2427O0OooO0OooM536oOooOoOooO);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C2427O0OooO0Ooo c2427O0OooO0Ooo = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                c2427O0OooO0Ooo = (C2427O0OooO0Ooo) m5982OOOoOOOo(oOoOoOoO.m1564Oo0oOOo0oO(Okio.buffer(Okio.source(zipInputStream))), null, false).m6129oOooooOooo();
            } else if (name.contains(PictureMimeType.PNG) || name.contains(".webp") || name.contains(PictureMimeType.JPG) || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new o000o000((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } finally {
                    }
                } catch (Throwable th3) {
                    O000oO000o.m1625oOOoooOOoo("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    O000oO000o.m1626oOoOoOoO("Failed to delete temp font file " + file.getAbsolutePath() + mo.on0);
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c2427O0OooO0Ooo == null) {
            return new o000o000((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            C2446Oooo0Oooo0 c2446Oooo0Oooo0M5971O0Oo0O0Oo0 = m5971O0Oo0O0Oo0(c2427O0OooO0Ooo, (String) entry.getKey());
            if (c2446Oooo0Oooo0M5971O0Oo0O0Oo0 != null) {
                c2446Oooo0Oooo0M5971O0Oo0O0Oo0.m6110O0O0oO0O0o(AbstractC1103O0o0oO0o0o.m1695O0o0oO0o0o((Bitmap) entry.getValue(), c2446Oooo0Oooo0M5971O0Oo0O0Oo0.m6109O00ooO00oo(), c2446Oooo0Oooo0M5971O0Oo0O0Oo0.m6111oOOoooOOoo()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (p031O0oO0O0oO0.oOoOoOoO oooooooo : c2427O0OooO0Ooo.m5947O0O0oO0O0o().values()) {
                if (oooooooo.m546oOooOoOooO().equals(entry2.getKey())) {
                    oooooooo.m543O000oO000o((Typeface) entry2.getValue());
                    z = true;
                }
            }
            if (!z) {
                O000oO000o.m1626oOoOoOoO("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it = c2427O0OooO0Ooo.m5950O0OooO0Ooo().entrySet().iterator();
            while (it.hasNext()) {
                C2446Oooo0Oooo0 c2446Oooo0Oooo0 = (C2446Oooo0Oooo0) ((Map.Entry) it.next()).getValue();
                if (c2446Oooo0Oooo0 == null) {
                    return null;
                }
                String strM6112oOoOoOoO = c2446Oooo0Oooo0.m6112oOoOoOoO();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (strM6112oOoOoOoO.startsWith("data:") && strM6112oOoOoOoO.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strM6112oOoOoOoO.substring(strM6112oOoOoOoO.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            c2446Oooo0Oooo0.m6110O0O0oO0O0o(AbstractC1103O0o0oO0o0o.m1695O0o0oO0o0o(bitmapDecodeByteArray, c2446Oooo0Oooo0.m6109O00ooO00oo(), c2446Oooo0Oooo0.m6111oOOoooOOoo()));
                        }
                    } catch (IllegalArgumentException e2) {
                        O000oO000o.m1625oOOoooOOoo("data URL did not have correct base64 format.", e2);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            O0O0oO0O0o.m534oOooooOooo().m535oOoOoOoO(str, c2427O0OooO0Ooo);
        }
        return new o000o000(c2427O0OooO0Ooo);
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public static o000o000 m5991OoO0oOoO0o(Context context, ZipInputStream zipInputStream, String str, boolean z) throws IOException {
        try {
            return m5990OoO0OOoO0O(context, zipInputStream, str);
        } finally {
            if (z) {
                AbstractC1103O0o0oO0o0o.m1699oOoOoOoO(zipInputStream);
            }
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public static o000o000 m5992OoO0OoO0(Context context, ZipInputStream zipInputStream, String str) {
        return m5991OoO0oOoO0o(context, zipInputStream, str, true);
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static Boolean m5993OoOO0OoOO0(BufferedSource bufferedSource) {
        return m5995OoOooOoOoo(bufferedSource, f7030oOOoooOOoo);
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public static Boolean m5994OoOoOOoOoO(BufferedSource bufferedSource) {
        return m5995OoOooOoOoo(bufferedSource, f7031oOoOoOoO);
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public static Boolean m5995OoOooOoOoo(BufferedSource bufferedSource, byte[] bArr) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b : bArr) {
                if (bufferedSourcePeek.readByte() != b) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            O000oO000o.m1628oOooooOooo("Failed to check zip file header", e);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public static boolean m5996OoOoOoOo(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public static void m5997Ooo00Ooo00(boolean z) {
        ArrayList arrayList = new ArrayList(f7033oOooooOooo);
        if (arrayList.size() <= 0) {
            return;
        }
        O0ooO0oo.m6003oOooOoOooO(arrayList.get(0));
        throw null;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public static String m5998Ooo0OOoo0O(Context context, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(m5996OoOoOoOo(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static /* synthetic */ o000o000 m6000oOoOoOoO(WeakReference weakReference, Context context, int i, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m5987Oo0OoOo0Oo(context, i, str);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m6001oOooOoOooO(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map map = f7032oOooOoOooO;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m5997Ooo00Ooo00(true);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static /* synthetic */ o000o000 m6002oOooooOooo(Context context, String str, String str2) {
        o000o000 o000o000VarM931oOoOoOoO = O000oO000o.m5940O0OooO0Ooo(context).m931oOoOoOoO(context, str, str2);
        if (str2 != null && o000o000VarM931oOoOoOoO.m6129oOooooOooo() != null) {
            O0O0oO0O0o.m534oOooooOooo().m535oOoOoOoO(str2, (C2427O0OooO0Ooo) o000o000VarM931oOoOoOoO.m6129oOooooOooo());
        }
        return o000o000VarM931oOoOoOoO;
    }
}
