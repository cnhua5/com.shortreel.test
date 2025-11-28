package p147Ooo0OOoo0O;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.ss.texturerender.TextureRenderKeys;
import java.io.IOException;
import p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo;
import p118Oo0oOOo0oO.O0OOoO0OOo;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.OOo0OOo0;
import p146Ooo00Ooo00.C1338oOooooOooo;

/* renamed from: Ooo0OƗOoo0OઘƗ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O000oO000o implements InterfaceC1193O0OooO0Ooo {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOOoooOOoo f4249oOooOoOooO = new p126OoO0OOoO0O.O000oO000o();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m3532oOOoooOOoo(ImageDecoder.Source source, O0OOoO0OOo o0OOoO0OOo) {
        return true;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public OOo0OOo0 m3533oOoOoOoO(ImageDecoder.Source source, int i, int i2, O0OOoO0OOo o0OOoO0OOo) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new C1338oOooooOooo(i, i2, o0OOoO0OOo));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + TextureRenderKeys.KEY_IS_X + bitmapDecodeBitmap.getHeight() + "] for [" + i + TextureRenderKeys.KEY_IS_X + i2 + "]");
        }
        return new O00ooO00oo(bitmapDecodeBitmap, this.f4249oOooOoOooO);
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOooOęoOooOၑę */
    public /* bridge */ /* synthetic */ OOo0OOo0 mo2633oOooOoOooO(Object obj, int i, int i2, O0OOoO0OOo o0OOoO0OOo) {
        return m3533oOoOoOoO(C1364oOOoooOOoo.m3671oOooOoOooO(obj), i, i2, o0OOoO0OOo);
    }

    @Override // p118Oo0oOOo0oO.InterfaceC1193O0OooO0Ooo
    /* renamed from: oOoooĚoOoooюĚ */
    public /* bridge */ /* synthetic */ boolean mo2634oOooooOooo(Object obj, O0OOoO0OOo o0OOoO0OOo) {
        return m3532oOOoooOOoo(C1364oOOoooOOoo.m3671oOooOoOooO(obj), o0OOoO0OOo);
    }
}
