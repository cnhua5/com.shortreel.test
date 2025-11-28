package p026O0o0oO0o0o;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.airbnb.lottie.C2446Oooo0Oooo0;
import com.airbnb.lottie.InterfaceC2455oOoOoOoO;
import java.io.IOException;
import java.util.Map;
import p081OOo0OOo0.AbstractC1103O0o0oO0o0o;
import p081OOo0OOo0.O000oO000o;

/* renamed from: O0o0oůO0o0oͻů.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C0891oOooooOooo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Object f396oOOoooOOoo = new Object();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Map f397oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Context f398oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String f399oOooooOooo;

    public C0891oOooooOooo(Drawable.Callback callback, String str, InterfaceC2455oOoOoOoO interfaceC2455oOoOoOoO, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f399oOooooOooo = str;
        } else {
            this.f399oOooooOooo = str + '/';
        }
        this.f397oOoOoOoO = map;
        m285oOOoooOOoo(interfaceC2455oOoOoOoO);
        if (callback instanceof View) {
            this.f398oOooOoOooO = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f398oOooOoOooO = null;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final Bitmap m286oOoOoOoO(String str, Bitmap bitmap) {
        synchronized (f396oOOoooOOoo) {
            ((C2446Oooo0Oooo0) this.f397oOoOoOoO.get(str)).m6110O0O0oO0O0o(bitmap);
        }
        return bitmap;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Bitmap m287oOooOoOooO(String str) {
        C2446Oooo0Oooo0 c2446Oooo0Oooo0 = (C2446Oooo0Oooo0) this.f397oOoOoOoO.get(str);
        if (c2446Oooo0Oooo0 == null) {
            return null;
        }
        Bitmap bitmapM6114oOooooOooo = c2446Oooo0Oooo0.m6114oOooooOooo();
        if (bitmapM6114oOooooOooo != null) {
            return bitmapM6114oOooooOooo;
        }
        Context context = this.f398oOooOoOooO;
        if (context == null) {
            return null;
        }
        String strM6112oOoOoOoO = c2446Oooo0Oooo0.m6112oOoOoOoO();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM6112oOoOoOoO.startsWith("data:") && strM6112oOoOoOoO.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM6112oOoOoOoO.substring(strM6112oOoOoOoO.indexOf(44) + 1), 0);
                try {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    if (bitmapDecodeByteArray != null) {
                        return m286oOoOoOoO(str, AbstractC1103O0o0oO0o0o.m1695O0o0oO0o0o(bitmapDecodeByteArray, c2446Oooo0Oooo0.m6109O00ooO00oo(), c2446Oooo0Oooo0.m6111oOOoooOOoo()));
                    }
                    O000oO000o.m1626oOoOoOoO("Decoded image `" + str + "` is null.");
                    return null;
                } catch (IllegalArgumentException e) {
                    O000oO000o.m1625oOOoooOOoo("Unable to decode image `" + str + "`.", e);
                    return null;
                }
            } catch (IllegalArgumentException e2) {
                O000oO000o.m1625oOOoooOOoo("data URL did not have correct base64 format.", e2);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f399oOooooOooo)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f399oOooooOooo + strM6112oOoOoOoO), null, options);
                if (bitmapDecodeStream != null) {
                    return m286oOoOoOoO(str, AbstractC1103O0o0oO0o0o.m1695O0o0oO0o0o(bitmapDecodeStream, c2446Oooo0Oooo0.m6109O00ooO00oo(), c2446Oooo0Oooo0.m6111oOOoooOOoo()));
                }
                O000oO000o.m1626oOoOoOoO("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e3) {
                O000oO000o.m1625oOOoooOOoo("Unable to decode image `" + str + "`.", e3);
                return null;
            }
        } catch (IOException e4) {
            O000oO000o.m1625oOOoooOOoo("Unable to open asset.", e4);
            return null;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public boolean m288oOooooOooo(Context context) {
        if (context == null) {
            return this.f398oOooOoOooO == null;
        }
        if (this.f398oOooOoOooO instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f398oOooOoOooO;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m285oOOoooOOoo(InterfaceC2455oOoOoOoO interfaceC2455oOoOoOoO) {
    }
}
