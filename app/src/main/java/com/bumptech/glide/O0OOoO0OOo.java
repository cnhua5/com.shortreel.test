package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.tracing.Trace;
import com.airbnb.lottie.O0ooO0oo;
import com.bumptech.glide.load.data.O0o00O0o00;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.oOoOoOoO;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p126OoO0OOoO0O.oOOoooOOoo;
import p137OoOoOOoOoO.C1284O0o0OO0o0O;
import p137OoOoOOoOoO.C1292O0oooO0ooo;
import p137OoOoOOoOoO.C1296OOoOOOoO;
import p137OoOoOOoOoO.C1301Oo0OoOo0Oo;
import p137OoOoOOoOoO.C1303oOoOoOoO;
import p137OoOoOOoOoO.C1304oOooOoOooO;
import p137OoOoOOoOoO.C1305oOooooOooo;
import p137OoOoOOoOoO.InterfaceC1289O0oOOO0oOO;
import p137OoOoOOoOoO.O000oO000o;
import p137OoOoOOoOoO.O0O0oO0O0o;
import p137OoOoOOoOoO.OOOoOOOo;
import p137OoOoOOoOoO.Oo00oOo00o;
import p137OoOoOOoOoO.Oo0OOOo0OO;
import p137OoOoOOoOoO.oOOoooOOoo;
import p138OoOooOoOoo.C1308oOooOoOooO;
import p138OoOooOoOoo.C1309oOooooOooo;
import p138OoOooOoOoo.O000oO000o;
import p138OoOooOoOoo.oOOoooOOoo;
import p138OoOooOoOoo.oOoOoOoO;
import p147Ooo0OOoo0O.C1356OoO0OoO0;
import p147Ooo0OOoo0O.C1357OoOooOoOoo;
import p147Ooo0OOoo0O.C1358OoOoOoOo;
import p147Ooo0OOoo0O.C1360Ooo0OOoo0O;
import p147Ooo0OOoo0O.C1361Ooo0oOoo0o;
import p147Ooo0OOoo0O.C1365oOoOoOoO;
import p147Ooo0OOoo0O.C1366oOooOoOooO;
import p147Ooo0OOoo0O.C1367oOooooOooo;
import p147Ooo0OOoo0O.O0Oo0O0Oo0;
import p147Ooo0OOoo0O.OOo0OOo0;
import p147Ooo0OOoo0O.OoO0OOoO0O;
import p148Ooo0oOoo0o.oOooOoOooO;
import p154OooOoOooOo.O0O0oO0O0o;
import p162OooooOoooo.C1439oOooOoOooO;
import p162OooooOoooo.C1440oOooooOooo;
import p163OoooOooo.C1441oOooOoOooO;
import p163OoooOooo.O00ooO00oo;
import p172o0000o0000.AbstractC6139oOooOoOooO;
import p180o00OOo00OO.O000oO000o;

/* renamed from: com.bumptech.glide.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class O0OOoO0OOo {

    /* renamed from: com.bumptech.glide.O0OOoŨO0OOoચŨ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements O000oO000o.InterfaceC6159oOooooOooo {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final /* synthetic */ AbstractC6139oOooOoOooO f7994oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final /* synthetic */ List f7995oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean f7996oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ ComponentCallbacks2C2758oOooooOooo f7997oOooooOooo;

        public oOooOoOooO(ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, List list, AbstractC6139oOooOoOooO abstractC6139oOooOoOooO) {
            this.f7997oOooooOooo = componentCallbacks2C2758oOooooOooo;
            this.f7995oOoOoOoO = list;
            this.f7994oOOoooOOoo = abstractC6139oOooOoOooO;
        }

        @Override // p180o00OOo00OO.O000oO000o.InterfaceC6159oOooooOooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f7996oOooOoOooO) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            Trace.beginSection("Glide registry");
            this.f7996oOooOoOooO = true;
            try {
                return O0OOoO0OOo.m6703oOooOoOooO(this.f7997oOooooOooo, this.f7995oOoOoOoO, this.f7994oOOoooOOoo);
            } finally {
                this.f7996oOooOoOooO = false;
                Trace.endSection();
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static O000oO000o.InterfaceC6159oOooooOooo m6701oOOoooOOoo(ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, List list, AbstractC6139oOooOoOooO abstractC6139oOooOoOooO) {
        return new oOooOoOooO(componentCallbacks2C2758oOooooOooo, list, abstractC6139oOooOoOooO);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m6702oOoOoOoO(Context context, ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, Registry registry, List list, AbstractC6139oOooOoOooO abstractC6139oOooOoOooO) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            O0ooO0oo.m6003oOooOoOooO(it.next());
            throw null;
        }
        if (abstractC6139oOooOoOooO != null) {
            abstractC6139oOooOoOooO.m15868oOooOoOooO(context, componentCallbacks2C2758oOooooOooo, registry);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Registry m6703oOooOoOooO(ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, List list, AbstractC6139oOooOoOooO abstractC6139oOooOoOooO) {
        oOOoooOOoo ooooooooooM6904O00ooO00oo = componentCallbacks2C2758oOooooOooo.m6904O00ooO00oo();
        InterfaceC1233oOooooOooo interfaceC1233oOooooOoooM6903O000oO000o = componentCallbacks2C2758oOooooOooo.m6903O000oO000o();
        Context applicationContext = componentCallbacks2C2758oOooooOooo.m6907O0Oo0O0Oo0().getApplicationContext();
        O000oO000o o000oO000oM6884O0O0oO0O0o = componentCallbacks2C2758oOooooOooo.m6907O0Oo0O0Oo0().m6884O0O0oO0O0o();
        Registry registry = new Registry();
        m6704oOooooOooo(applicationContext, registry, ooooooooooM6904O00ooO00oo, interfaceC1233oOooooOoooM6903O000oO000o, o000oO000oM6884O0O0oO0O0o);
        m6702oOoOoOoO(applicationContext, componentCallbacks2C2758oOooooOooo, registry, list, abstractC6139oOooOoOooO);
        return registry;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m6704oOooooOooo(Context context, Registry registry, oOOoooOOoo oooooooooo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo, O000oO000o o000oO000o) {
        InterfaceC1193O0OooO0Ooo o0OOoO0OOo;
        InterfaceC1193O0OooO0Ooo c1357OoOooOoOoo;
        String str;
        Registry registry2;
        registry.m6754O0oOOO0oOO(new DefaultImageHeaderParser());
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            registry.m6754O0oOOO0oOO(new OOo0OOo0());
        }
        Resources resources = context.getResources();
        List listM6746O0O0oO0O0o = registry.m6746O0O0oO0O0o();
        C1441oOooOoOooO c1441oOooOoOooO = new C1441oOooOoOooO(context, listM6746O0O0oO0O0o, oooooooooo, interfaceC1233oOooooOooo);
        InterfaceC1193O0OooO0Ooo interfaceC1193O0OooO0OooM3654O0o0oO0o0o = C1361Ooo0oOoo0o.m3654O0o0oO0o0o(oooooooooo);
        p147Ooo0OOoo0O.O0ooO0oo o0ooO0oo = new p147Ooo0OOoo0O.O0ooO0oo(registry.m6746O0O0oO0O0o(), resources.getDisplayMetrics(), oooooooooo, interfaceC1233oOooooOooo);
        if (i < 28 || !o000oO000o.m6696oOooOoOooO(oOoOoOoO.C2756oOooooOooo.class)) {
            o0OOoO0OOo = new p147Ooo0OOoo0O.O0OOoO0OOo(o0ooO0oo);
            c1357OoOooOoOoo = new C1357OoOooOoOoo(o0ooO0oo, interfaceC1233oOooooOooo);
        } else {
            c1357OoOooOoOoo = new C1356OoO0OoO0();
            o0OOoO0OOo = new O0Oo0O0Oo0();
        }
        if (i >= 28) {
            registry.m6744O000oO000o("Animation", InputStream.class, Drawable.class, p154OooOoOooOo.oOoOoOoO.m3981O00ooO00oo(listM6746O0O0oO0O0o, interfaceC1233oOooooOooo));
            registry.m6744O000oO000o("Animation", ByteBuffer.class, Drawable.class, p154OooOoOooOo.oOoOoOoO.m3982oOooOoOooO(listM6746O0O0oO0O0o, interfaceC1233oOooooOooo));
        }
        O0O0oO0O0o o0O0oO0O0o = new O0O0oO0O0o(context);
        C1365oOoOoOoO c1365oOoOoOoO = new C1365oOoOoOoO(interfaceC1233oOooooOooo);
        C1439oOooOoOooO c1439oOooOoOooO = new C1439oOooOoOooO();
        p162OooooOoooo.oOOoooOOoo oooooooooo2 = new p162OooooOoooo.oOOoooOOoo();
        ContentResolver contentResolver = context.getContentResolver();
        registry.m6760oOooOoOooO(ByteBuffer.class, new C1303oOoOoOoO()).m6760oOooOoOooO(InputStream.class, new p137OoOoOOoOoO.OOo0OOo0(interfaceC1233oOooooOooo)).m6744O000oO000o("Bitmap", ByteBuffer.class, Bitmap.class, o0OOoO0OOo).m6744O000oO000o("Bitmap", InputStream.class, Bitmap.class, c1357OoOooOoOoo);
        if (ParcelFileDescriptorRewinder.m6791oOoOoOoO()) {
            str = "Animation";
            registry.m6744O000oO000o("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new OoO0OOoO0O(o0ooO0oo));
        } else {
            str = "Animation";
        }
        registry.m6744O000oO000o("Bitmap", AssetFileDescriptor.class, Bitmap.class, C1361Ooo0oOoo0o.m3656oOoOoOoO(oooooooooo));
        String str2 = str;
        registry.m6744O000oO000o("Bitmap", ParcelFileDescriptor.class, Bitmap.class, interfaceC1193O0OooO0OooM3654O0o0oO0o0o).m6758oOOoooOOoo(Bitmap.class, Bitmap.class, Oo00oOo00o.oOooOoOooO.m3328oOooOoOooO()).m6744O000oO000o("Bitmap", Bitmap.class, Bitmap.class, new C1360Ooo0OOoo0O()).m6761oOooooOooo(Bitmap.class, c1365oOoOoOoO).m6744O000oO000o("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C1366oOooOoOooO(resources, o0OOoO0OOo)).m6744O000oO000o("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C1366oOooOoOooO(resources, c1357OoOooOoOoo)).m6744O000oO000o("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C1366oOooOoOooO(resources, interfaceC1193O0OooO0OooM3654O0o0oO0o0o)).m6761oOooooOooo(BitmapDrawable.class, new C1367oOooooOooo(oooooooooo, c1365oOoOoOoO)).m6744O000oO000o(str2, InputStream.class, GifDrawable.class, new p163OoooOooo.O0OOoO0OOo(listM6746O0O0oO0O0o, c1441oOooOoOooO, interfaceC1233oOooooOooo)).m6744O000oO000o(str2, ByteBuffer.class, GifDrawable.class, c1441oOooOoOooO).m6761oOooooOooo(GifDrawable.class, new p163OoooOooo.oOoOoOoO()).m6758oOOoooOOoo(InterfaceC1189oOooOoOooO.class, InterfaceC1189oOooOoOooO.class, Oo00oOo00o.oOooOoOooO.m3328oOooOoOooO()).m6744O000oO000o("Bitmap", InterfaceC1189oOooOoOooO.class, Bitmap.class, new O00ooO00oo(oooooooooo)).m6759oOoOoOoO(Uri.class, Drawable.class, o0O0oO0O0o).m6759oOoOoOoO(Uri.class, Bitmap.class, new C1358OoOoOoOo(o0O0oO0O0o, oooooooooo)).m6755O0oOoO0oOo(new oOooOoOooO.C0061oOooOoOooO()).m6758oOOoooOOoo(File.class, ByteBuffer.class, new oOOoooOOoo.C1302oOooooOooo()).m6758oOOoooOOoo(File.class, InputStream.class, new O0O0oO0O0o.O000oO000o()).m6759oOoOoOoO(File.class, File.class, new p160Oooo0Oooo0.oOooOoOooO()).m6758oOOoooOOoo(File.class, ParcelFileDescriptor.class, new O0O0oO0O0o.C1281oOooooOooo()).m6758oOOoooOOoo(File.class, File.class, Oo00oOo00o.oOooOoOooO.m3328oOooOoOooO()).m6755O0oOoO0oOo(new O0o00O0o00.oOooOoOooO(interfaceC1233oOooooOooo));
        if (ParcelFileDescriptorRewinder.m6791oOoOoOoO()) {
            registry2 = registry;
            registry2.m6755O0oOoO0oOo(new ParcelFileDescriptorRewinder.oOooOoOooO());
        } else {
            registry2 = registry;
        }
        InterfaceC1289O0oOOO0oOO interfaceC1289O0oOOO0oOOM3252O0O0oO0O0o = p137OoOoOOoOoO.O00ooO00oo.m3252O0O0oO0O0o(context);
        InterfaceC1289O0oOOO0oOO interfaceC1289O0oOOO0oOOM3253oOoOoOoO = p137OoOoOOoOoO.O00ooO00oo.m3253oOoOoOoO(context);
        InterfaceC1289O0oOOO0oOO interfaceC1289O0oOOO0oOOM3251O000oO000o = p137OoOoOOoOoO.O00ooO00oo.m3251O000oO000o(context);
        Class cls = Integer.TYPE;
        registry2.m6758oOOoooOOoo(cls, InputStream.class, interfaceC1289O0oOOO0oOOM3252O0O0oO0O0o).m6758oOOoooOOoo(Integer.class, InputStream.class, interfaceC1289O0oOOO0oOOM3252O0O0oO0O0o).m6758oOOoooOOoo(cls, AssetFileDescriptor.class, interfaceC1289O0oOOO0oOOM3253oOoOoOoO).m6758oOOoooOOoo(Integer.class, AssetFileDescriptor.class, interfaceC1289O0oOOO0oOOM3253oOoOoOoO).m6758oOOoooOOoo(cls, Drawable.class, interfaceC1289O0oOOO0oOOM3251O000oO000o).m6758oOOoooOOoo(Integer.class, Drawable.class, interfaceC1289O0oOOO0oOOM3251O000oO000o).m6758oOOoooOOoo(Uri.class, InputStream.class, OOOoOOOo.m3317O00ooO00oo(context)).m6758oOOoooOOoo(Uri.class, AssetFileDescriptor.class, OOOoOOOo.m3316O000oO000o(context));
        C1292O0oooO0ooo.oOoOoOoO oooooooo = new C1292O0oooO0ooo.oOoOoOoO(resources);
        C1292O0oooO0ooo.oOooOoOooO oooooooooo3 = new C1292O0oooO0ooo.oOooOoOooO(resources);
        C1292O0oooO0ooo.C1293oOooooOooo c1293oOooooOooo = new C1292O0oooO0ooo.C1293oOooooOooo(resources);
        registry2.m6758oOOoooOOoo(Integer.class, Uri.class, oooooooo).m6758oOOoooOOoo(cls, Uri.class, oooooooo).m6758oOOoooOOoo(Integer.class, AssetFileDescriptor.class, oooooooooo3).m6758oOOoooOOoo(cls, AssetFileDescriptor.class, oooooooooo3).m6758oOOoooOOoo(Integer.class, InputStream.class, c1293oOooooOooo).m6758oOOoooOOoo(cls, InputStream.class, c1293oOooooOooo);
        registry2.m6758oOOoooOOoo(String.class, InputStream.class, new O000oO000o.oOoOoOoO()).m6758oOOoooOOoo(Uri.class, InputStream.class, new O000oO000o.oOoOoOoO()).m6758oOOoooOOoo(String.class, InputStream.class, new C1296OOoOOOoO.oOoOoOoO()).m6758oOOoooOOoo(String.class, ParcelFileDescriptor.class, new C1296OOoOOOoO.C1297oOooooOooo()).m6758oOOoooOOoo(String.class, AssetFileDescriptor.class, new C1296OOoOOOoO.oOooOoOooO()).m6758oOOoooOOoo(Uri.class, InputStream.class, new C1304oOooOoOooO.oOoOoOoO(context.getAssets())).m6758oOOoooOOoo(Uri.class, AssetFileDescriptor.class, new C1304oOooOoOooO.oOooooOooo(context.getAssets())).m6758oOOoooOOoo(Uri.class, InputStream.class, new C1309oOooooOooo.oOooOoOooO(context)).m6758oOOoooOOoo(Uri.class, InputStream.class, new oOoOoOoO.oOooOoOooO(context));
        if (i >= 29) {
            registry2.m6758oOOoooOOoo(Uri.class, InputStream.class, new oOOoooOOoo.oOoOoOoO(context));
            registry2.m6758oOOoooOOoo(Uri.class, ParcelFileDescriptor.class, new oOOoooOOoo.C1307oOooooOooo(context));
        }
        boolean zM6696oOooOoOooO = o000oO000o.m6696oOooOoOooO(oOoOoOoO.O000oO000o.class);
        registry2.m6758oOOoooOOoo(Uri.class, InputStream.class, new Oo0OOOo0OO.oOOoooOOoo(contentResolver, zM6696oOooOoOooO)).m6758oOOoooOOoo(Uri.class, ParcelFileDescriptor.class, new Oo0OOOo0OO.C1300oOooooOooo(contentResolver, zM6696oOooOoOooO)).m6758oOOoooOOoo(Uri.class, AssetFileDescriptor.class, new Oo0OOOo0OO.C1299oOooOoOooO(contentResolver, zM6696oOooOoOooO)).m6758oOOoooOOoo(Uri.class, InputStream.class, new C1301Oo0OoOo0Oo.oOooOoOooO()).m6758oOOoooOOoo(URL.class, InputStream.class, new O000oO000o.oOooOoOooO()).m6758oOOoooOOoo(Uri.class, File.class, new C1284O0o0OO0o0O.oOooOoOooO(context)).m6758oOOoooOOoo(p137OoOoOOoOoO.O0OOoO0OOo.class, InputStream.class, new C1308oOooOoOooO.C0053oOooOoOooO()).m6758oOOoooOOoo(byte[].class, ByteBuffer.class, new C1305oOooooOooo.C1306oOooOoOooO()).m6758oOOoooOOoo(byte[].class, InputStream.class, new C1305oOooooOooo.oOOoooOOoo()).m6758oOOoooOOoo(Uri.class, Uri.class, Oo00oOo00o.oOooOoOooO.m3328oOooOoOooO()).m6758oOOoooOOoo(Drawable.class, Drawable.class, Oo00oOo00o.oOooOoOooO.m3328oOooOoOooO()).m6759oOoOoOoO(Drawable.class, Drawable.class, new p154OooOoOooOo.O0OOoO0OOo()).m6756O0oo0O0oo0(Bitmap.class, BitmapDrawable.class, new C1440oOooooOooo(resources)).m6756O0oo0O0oo0(Bitmap.class, byte[].class, c1439oOooOoOooO).m6756O0oo0O0oo0(Drawable.class, byte[].class, new p162OooooOoooo.oOoOoOoO(oooooooooo, c1439oOooOoOooO, oooooooooo2)).m6756O0oo0O0oo0(GifDrawable.class, byte[].class, oooooooooo2);
        InterfaceC1193O0OooO0Ooo interfaceC1193O0OooO0OooM3655oOOoooOOoo = C1361Ooo0oOoo0o.m3655oOOoooOOoo(oooooooooo);
        registry2.m6759oOoOoOoO(ByteBuffer.class, Bitmap.class, interfaceC1193O0OooO0OooM3655oOOoooOOoo);
        registry2.m6759oOoOoOoO(ByteBuffer.class, BitmapDrawable.class, new C1366oOooOoOooO(resources, interfaceC1193O0OooO0OooM3655oOOoooOOoo));
    }
}
