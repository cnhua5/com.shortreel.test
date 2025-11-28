package p163OoooOooo;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.oOooOoOooO;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.ss.texturerender.TextureRenderKeys;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO;
import p116Oo0o0Oo0o0.O000oO000o;
import p116Oo0o0Oo0o0.oOOoooOOoo;
import p116Oo0o0Oo0o0.oOoOoOoO;
import p118Oo0oOOo0oO.EnumC1196oOooooOooo;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p180o00OOo00OO.O00ooO00oo;
import p180o00OOo00OO.O0o00O0o00;

/* renamed from: OoooƝOoooैƝ.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1441oOooOoOooO implements InterfaceC1193O0OooO0Ooo {

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final C0067oOooOoOooO f4706O00ooO00oo = new C0067oOooOoOooO();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final oOooooOooo f4707O0O0oO0O0o = new oOooooOooo();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final C1442oOooooOooo f4708O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C0067oOooOoOooO f4709oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOooooOooo f4710oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f4711oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final List f4712oOooooOooo;

    /* renamed from: OoooƝOoooैƝ.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static class C0067oOooOoOooO {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public InterfaceC1189oOooOoOooO m4089oOooOoOooO(InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO interfaceC0033oOooOoOooO, oOoOoOoO oooooooo, ByteBuffer byteBuffer, int i) {
            return new O000oO000o(interfaceC0033oOooOoOooO, oooooooo, byteBuffer, i);
        }
    }

    /* renamed from: OoooƝOoooैƝ.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public static class oOooooOooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Queue f4713oOooOoOooO = O0o00O0o00.m16107O00ooO00oo(0);

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public synchronized oOOoooOOoo m4090oOooOoOooO(ByteBuffer byteBuffer) {
            oOOoooOOoo oooooooooo;
            try {
                oooooooooo = (oOOoooOOoo) this.f4713oOooOoOooO.poll();
                if (oooooooooo == null) {
                    oooooooooo = new oOOoooOOoo();
                }
            } catch (Throwable th) {
                throw th;
            }
            return oooooooooo.m2579O0oOoO0oOo(byteBuffer);
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public synchronized void m4091oOooooOooo(oOOoooOOoo oooooooooo) {
            oooooooooo.m2584oOooOoOooO();
            this.f4713oOooOoOooO.offer(oooooooooo);
        }
    }

    public C1441oOooOoOooO(Context context, List list, p126OoO0OOoO0O.oOOoooOOoo oooooooooo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        this(context, list, oooooooooo, interfaceC1233oOooooOooo, f4707O0O0oO0O0o, f4706O00ooO00oo);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static int m4085O000oO000o(oOoOoOoO oooooooo, int i, int i2) {
        int iMin = Math.min(oooooooo.m2588oOooOoOooO() / i2, oooooooo.m2586oOOoooOOoo() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + TextureRenderKeys.KEY_IS_X + i2 + "], actual dimens: [" + oooooooo.m2586oOOoooOOoo() + TextureRenderKeys.KEY_IS_X + oooooooo.m2588oOooOoOooO() + "]");
        }
        return iMax;
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean mo2634oOooooOooo(ByteBuffer byteBuffer, O0OOoO0OOo o0OOoO0OOo) {
        return !((Boolean) o0OOoO0OOo.m2631oOoOoOoO(O0O0oO0O0o.f4702oOooooOooo)).booleanValue() && oOooOoOooO.m6812O0O0oO0O0o(this.f4712oOooooOooo, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public oOOoooOOoo mo2633oOooOoOooO(ByteBuffer byteBuffer, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        oOOoooOOoo ooooooooooM4090oOooOoOooO = this.f4710oOoOoOoO.m4090oOooOoOooO(byteBuffer);
        try {
            return m4088oOoOoOoO(byteBuffer, i, i2, ooooooooooM4090oOooOoOooO, o0OOoO0OOo);
        } finally {
            this.f4710oOoOoOoO.m4091oOooooOooo(ooooooooooM4090oOooOoOooO);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOOoooOOoo m4088oOoOoOoO(ByteBuffer byteBuffer, int i, int i2, oOOoooOOoo oooooooooo, O0OOoO0OOo o0OOoO0OOo) {
        StringBuilder sb;
        long jM16089oOooooOooo = O00ooO00oo.m16089oOooooOooo();
        try {
            oOoOoOoO ooooooooM2583oOoOoOoO = oooooooooo.m2583oOoOoOoO();
            if (ooooooooM2583oOoOoOoO.m2589oOooooOooo() > 0 && ooooooooM2583oOoOoOoO.m2587oOoOoOoO() == 0) {
                Bitmap.Config config = o0OOoO0OOo.m2631oOoOoOoO(O0O0oO0O0o.f4701oOooOoOooO) == EnumC1196oOooooOooo.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                InterfaceC1189oOooOoOooO interfaceC1189oOooOoOooOM4089oOooOoOooO = this.f4709oOOoooOOoo.m4089oOooOoOooO(this.f4708O000oO000o, ooooooooM2583oOoOoOoO, byteBuffer, m4085O000oO000o(ooooooooM2583oOoOoOoO, i, i2));
                interfaceC1189oOooOoOooOM4089oOooOoOooO.mo2564oOOoooOOoo(config);
                interfaceC1189oOooOoOooOM4089oOooOoOooO.mo2554O0Oo0O0Oo0();
                Bitmap bitmapMo2553O0OOoO0OOo = interfaceC1189oOooOoOooOM4089oOooOoOooO.mo2553O0OOoO0OOo();
                if (bitmapMo2553O0OOoO0OOo == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder();
                    }
                    return null;
                }
                oOOoooOOoo oooooooooo2 = new oOOoooOOoo(new GifDrawable(this.f4711oOooOoOooO, interfaceC1189oOooOoOooOM4089oOooOoOooO, p146Ooo00Ooo00.oOOoooOOoo.m3530oOoOoOoO(), i, i2, bitmapMo2553O0OOoO0OOo));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + O00ooO00oo.m16088oOooOoOooO(jM16089oOooooOooo));
                }
                return oooooooooo2;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb = new StringBuilder();
            sb.append("Decoded GIF from stream in ");
            sb.append(O00ooO00oo.m16088oOooOoOooO(jM16089oOooooOooo));
            Log.v("BufferGifDecoder", sb.toString());
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + O00ooO00oo.m16088oOooOoOooO(jM16089oOooooOooo));
            }
            throw th;
        }
    }

    public C1441oOooOoOooO(Context context, List list, p126OoO0OOoO0O.oOOoooOOoo oooooooooo, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo, oOooooOooo oooooooooo2, C0067oOooOoOooO c0067oOooOoOooO) {
        this.f4711oOooOoOooO = context.getApplicationContext();
        this.f4712oOooooOooo = list;
        this.f4709oOOoooOOoo = c0067oOooOoOooO;
        this.f4708O000oO000o = new C1442oOooooOooo(oooooooooo, interfaceC1233oOooooOooo);
        this.f4710oOoOoOoO = oooooooooo2;
    }
}
