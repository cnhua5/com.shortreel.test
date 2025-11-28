package p180o00OOo00OO;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import kotlin.UByte;
import p173o000Oo000O.AbstractC6141oOooOoOooO;

/* renamed from: o00OOƧo00OOਹƧ.O0o00ŬO0o00̹Ŭ */
/* loaded from: classes3.dex */
public abstract class O0o00O0o00 {

    /* renamed from: oOoOŞoOoO๓Ş */
    public static volatile Handler f16199oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public static final char[] f16200oOooOoOooO = "0123456789abcdef".toCharArray();

    /* renamed from: oOoooĚoOoooюĚ */
    public static final char[] f16201oOooooOooo = new char[64];

    /* renamed from: o00OOƧo00OOਹƧ.O0o00ŬO0o00̹Ŭ$oOooOęoOooOၑę */
    public static /* synthetic */ class oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ int[] f16202oOooOoOooO;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f16202oOooOoOooO = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16202oOooOoOooO[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16202oOooOoOooO[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16202oOooOoOooO[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16202oOooOoOooO[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š */
    public static String m16106O000oO000o(byte[] bArr, char[] cArr) {
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = b & UByte.MAX_VALUE;
            int i3 = i * 2;
            char[] cArr2 = f16200oOooOoOooO;
            cArr[i3] = cArr2[i2 >>> 4];
            cArr[i3 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    /* renamed from: O00ooťO00ooӂť */
    public static Queue m16107O00ooO00oo(int i) {
        return new ArrayDeque(i);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public static int m16108O0O0oO0O0o(int i, int i2, Bitmap.Config config) {
        return i * i2 * m16110O0Oo0O0Oo0(config);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public static int m16109O0OOoO0OOo(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + TextureRenderKeys.KEY_IS_X + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public static int m16110O0Oo0O0Oo0(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = oOooOoOooO.f16202oOooOoOooO[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                return i != 4 ? 4 : 8;
            }
        }
        return i2;
    }

    /* renamed from: O0OooūO0Oooېū */
    public static List m16111O0OooO0Ooo(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public static Handler m16112O0o00O0o00() {
        if (f16199oOoOoOoO == null) {
            synchronized (O0o00O0o00.class) {
                try {
                    if (f16199oOoOoOoO == null) {
                        f16199oOoOoOoO = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f16199oOoOoOoO;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public static int m16113O0o0OO0o0O(float f) {
        return m16114O0o0oO0o0o(f, 17);
    }

    /* renamed from: O0o0oůO0o0oͻů */
    public static int m16114O0o0oO0o0o(float f, int i) {
        return m16116O0oOOO0oOO(Float.floatToIntBits(f), i);
    }

    /* renamed from: O0oO0űO0oO0ƙű */
    public static int m16115O0oO0O0oO0(int i) {
        return m16116O0oOOO0oOO(i, 17);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ */
    public static int m16116O0oOOO0oOO(int i, int i2) {
        return (i2 * 31) + i;
    }

    /* renamed from: O0oOoųO0oOoৈų */
    public static int m16117O0oOoO0oOo(Object obj, int i) {
        return m16116O0oOOO0oOO(obj == null ? 0 : obj.hashCode(), i);
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public static int m16118O0oo0O0oo0(boolean z, int i) {
        return m16116O0oOOO0oOO(z ? 1 : 0, i);
    }

    /* renamed from: O0oooŷO0oooـŷ */
    public static boolean m16119O0oooO0ooo() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: O0ooŵO0ooॷŵ */
    public static boolean m16120O0ooO0oo() {
        return !m16119O0oooO0ooo();
    }

    /* renamed from: OOOoźOOOoօź */
    public static boolean m16121OOOoOOOo(int i) {
        return i > 0 || i == Integer.MIN_VALUE;
    }

    /* renamed from: OOo0ŻOOo0૭Ż */
    public static boolean m16122OOo0OOo0(int i, int i2) {
        return m16121OOOoOOOo(i) && m16121OOOoOOOo(i2);
    }

    /* renamed from: OOoOŽOOoOࣗŽ */
    public static void m16123OOoOOOoO(Runnable runnable) {
        m16112O0o00O0o00().postAtFrontOfQueue(runnable);
    }

    /* renamed from: Oo00oƀOo00oરƀ */
    public static void m16124Oo00oOo00o(Runnable runnable) {
        m16112O0o00O0o00().post(runnable);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ */
    public static void m16125Oo0OOOo0OO(Runnable runnable) {
        m16112O0o00O0o00().removeCallbacks(runnable);
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    public static String m16126Oo0OoOo0Oo(byte[] bArr) {
        String strM16106O000oO000o;
        char[] cArr = f16201oOooooOooo;
        synchronized (cArr) {
            strM16106O000oO000o = m16106O000oO000o(bArr, cArr);
        }
        return strM16106O000oO000o;
    }

    /* renamed from: oOOooşoOOooವş */
    public static boolean m16127oOOoooOOoo(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public static boolean m16128oOoOoOoO(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: oOooOęoOooOၑę */
    public static void m16129oOooOoOooO() {
        if (!m16119O0oooO0ooo()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public static boolean m16130oOooooOooo(AbstractC6141oOooOoOooO abstractC6141oOooOoOooO, AbstractC6141oOooOoOooO abstractC6141oOooOoOooO2) {
        return abstractC6141oOooOoOooO == null ? abstractC6141oOooOoOooO2 == null : abstractC6141oOooOoOooO.m15940OoO0OoO0(abstractC6141oOooOoOooO2);
    }
}
